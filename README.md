# 학생 성적 관리 시스템 (Student Grade Management System)

> Java Spring MVC + MySQL + Docker 기반의 학생 성적 등록·조회·등급 산출 시스템

---

## 1. 프로젝트 개요

| 항목 | 내용 |
|------|------|
| 프로젝트명 | 학생 성적 관리 시스템 |
| 목적 | 학생 정보 및 성적을 등록하고, 과목별 총점·평균·등급을 자동으로 산출하는 웹 시스템 구현 |
| 주요 기능 | 학생 등록, 성적 입력, 성적 조회(총점 / 평균 / 등급 자동 계산) |

---

## 2. 기술 스택

| 영역 | 기술 |
|------|------|
| 백엔드 | Java 11, Spring MVC 5.3.6 (Legacy), Maven |
| DB | MySQL 8.0, JDBC (JdbcTemplate) |
| 프론트엔드 | HTML, JavaScript (fetch API) |
| 웹 서버 | Apache Tomcat 9.0, Nginx |
| 인프라 | Docker, Docker Compose |

---

## 3. 시스템 아키텍처

```
[브라우저]
    │  HTTP 요청 (포트 80)
    ▼
[Frontend 컨테이너] - nginx
    │  정적 파일(index.html) 서빙
    │  API 요청은 백엔드로 프록시 전달 (/student/, /score/)
    ▼
[Backend 컨테이너] - Tomcat + Spring MVC WAR
    │  REST API 처리 (포트 8080)
    │  Controller → Service → DAO 계층 구조
    ▼
[DB 컨테이너] - MySQL 8.0
    │  students, scores 테이블
    │  포트 3306
```

### 컨테이너 간 통신 흐름

1. 사용자가 브라우저에서 `http://localhost` 접속
2. nginx(프론트엔드 컨테이너)가 `index.html` 반환
3. 버튼 클릭 시 JavaScript `fetch()`가 `/student/` 또는 `/score/` URL로 요청
4. nginx가 요청을 `http://backend:8080`으로 프록시 전달
5. Spring Controller → Service → DAO → MySQL DB 순으로 처리
6. 결과(JSON 또는 텍스트)를 브라우저에 반환

---

## 4. 디렉토리 구조

```
GradePjt/
├── docker-compose.yml          # 3개 컨테이너 통합 실행 설정
├── docker/
│   └── init.sql                # DB 초기화 스크립트 (테이블 생성)
└── codeset/
    ├── backend/                # Spring MVC 백엔드
    │   ├── Dockerfile
    │   ├── pom.xml
    │   └── src/main/
    │       ├── java/com/grade/pjt/
    │       │   ├── controller/ # HTTP 요청 처리
    │       │   ├── service/    # 비즈니스 로직 (등급 산출)
    │       │   ├── dao/        # DB 접근
    │       │   └── model/      # VO 클래스 (StudentVO, ScoreVO, GradeVO)
    │       ├── resources/
    │       │   └── applicationContext.xml  # Spring 설정 (DataSource 등)
    │       └── webapp/WEB-INF/
    │           └── web.xml     # DispatcherServlet, 인코딩 필터 설정
    └── frontend/               # nginx 프론트엔드
        ├── Dockerfile
        ├── nginx.conf          # 정적 서빙 + API 프록시 설정
        └── index.html          # UI (학생 등록 / 성적 입력 / 성적 조회)
```

---

## 5. DB 설계

### students 테이블 (학생 정보)

| 컬럼명 | 타입 | 제약 | 설명 |
|--------|------|------|------|
| student_id | VARCHAR(20) | PRIMARY KEY | 학번 |
| name | VARCHAR(50) | NOT NULL | 이름 |
| department | VARCHAR(50) | - | 학과 |
| grade | INT | - | 학년 |

### scores 테이블 (성적 정보)

| 컬럼명 | 타입 | 제약 | 설명 |
|--------|------|------|------|
| score_id | INT | PK, AUTO_INCREMENT | 성적 고유번호 |
| student_id | VARCHAR(20) | FK → students | 학번 |
| subject | VARCHAR(50) | NOT NULL | 과목명 |
| score | INT | NOT NULL | 점수 (0~100) |

### 테이블 관계

```
students ──(1:N)── scores
  (학생 1명은 여러 과목의 성적을 가질 수 있습니다)
  (학생이 삭제되면 해당 학생의 성적도 함께 삭제됩니다 - ON DELETE CASCADE)
```

---

## 6. API 명세

### 학생 API

| 메서드 | URL | 설명 | 요청 바디 (JSON) | 응답 |
|--------|-----|------|-----------------|------|
| POST | /student/register | 학생 등록 | `{"studentId":"2024001","name":"홍길동","department":"컴퓨터공학과","grade":1}` | "SUCCESS" / "FAIL" |
| GET | /student/list | 전체 학생 조회 | - | StudentVO 배열 (JSON) |

### 성적 API

| 메서드 | URL | 설명 | 요청 바디 (JSON) | 응답 |
|--------|-----|------|-----------------|------|
| POST | /score/register | 성적 등록 | `{"studentId":"2024001","subject":"자바프로그래밍","score":95}` | "SUCCESS" / "FAIL" |
| GET | /score/list | 전체 성적 조회 | - | ScoreVO 배열 (JSON) |
| GET | /score/grades | **성적 요약 조회** | - | GradeVO 배열 (JSON) |

#### `/score/grades` 응답 예시

```json
[
  {
    "studentId": "2024001",
    "studentName": "홍길동",
    "totalScore": 253,
    "averageScore": 84.33,
    "grade": "B"
  }
]
```

---

## 7. 핵심 기능: 등급 산출 알고리즘

`ScoreService.getAllStudentGrades()` 메서드에서 처리됩니다.

```
1. DB에서 전체 학생 목록 조회
2. DB에서 전체 성적 목록 조회
3. Java Stream groupingBy로 성적을 학번별로 그룹화
   예) "2024001" → [자바 95점, DB 88점, 알고리즘 79점]
4. 각 학생마다:
   - 총점 = 모든 과목 점수의 합
   - 평균 = 총점 ÷ 과목 수 (소수점 둘째 자리 반올림)
   - 등급 = 평균으로 결정
5. 결과를 GradeVO 리스트로 반환
```

### 등급 기준

| 등급 | 평균 점수 범위 |
|------|--------------|
| A | 90점 이상 |
| B | 80점 이상 ~ 90점 미만 |
| C | 70점 이상 ~ 80점 미만 |
| D | 60점 이상 ~ 70점 미만 |
| F | 60점 미만 (또는 성적 없음) |

---

## 8. 백엔드 계층 구조 (Spring MVC)

```
[Controller]  HTTP 요청을 받고 응답을 반환하는 진입점
     │         @RestController, @RequestMapping
     ▼
[Service]     비즈니스 로직 처리 (등급 산출, 결과 가공)
     │         @Service, @Autowired
     ▼
[DAO]         SQL을 실행하여 DB와 직접 소통
     │         @Repository, JdbcTemplate, BeanPropertyRowMapper
     ▼
[MySQL DB]    students, scores 테이블에 데이터 저장
```

---

## 9. Docker 컨테이너 구성

### docker-compose.yml 서비스 구조

| 서비스명 | 이미지/빌드 | 포트 | 역할 |
|---------|------------|------|------|
| db | mysql:8.0 | 3306 | MySQL DB, init.sql로 초기화 |
| backend | ./codeset/backend (Dockerfile) | 8080 | Tomcat + Spring WAR |
| frontend | ./codeset/frontend (Dockerfile) | 80 | nginx + index.html |

### 백엔드 Dockerfile (멀티스테이지 빌드)

```
[1단계] maven:3.8-openjdk-11
  → 소스코드 컴파일 + WAR 빌드
  → db.properties 생성 (DB 접속 정보)

[2단계] tomcat:9.0-jdk11
  → 1단계에서 만든 WAR 파일만 복사
  → ROOT.war로 배포 (컨텍스트 경로 없이 / 로 접근)
```

---

## 10. 실행 방법

### 사전 준비

- Docker Desktop 설치 및 실행

### 실행 명령어

```bash
# GradePjt 폴더에서 실행
docker-compose up --build
```

### 접속

| 서비스 | URL |
|--------|-----|
| 메인 화면 | http://localhost |
| 백엔드 API | http://localhost:8080 |

### 종료

```bash
docker-compose down
```

---

## 11. 보안 고려사항

- DB 접속 정보(`db.properties`)는 `.gitignore`에 포함되어 Git에 올라가지 않습니다.
- SQL 쿼리는 `?` 파라미터 방식(PreparedStatement)을 사용하여 SQL Injection을 방지합니다.
- DB 초기화 스크립트(`init.sql`)는 `IF NOT EXISTS`를 사용하여 중복 실행에 안전합니다.
