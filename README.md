# 학생 성적 관리 시스템

학생 정보와 성적을 등록하고, 총점/평균/등급을 자동으로 계산해주는 웹 시스템입니다.


## 사용 기술

- 백엔드: Java 11, Spring MVC 5.3.6 (Legacy), Maven
- DB: MySQL 8.0, JdbcTemplate
- 프론트엔드: HTML, JavaScript (fetch API)
- 서버: Tomcat 9.0 (백엔드), Nginx (프론트엔드)
- 인프라: Docker, Docker Compose


## 전체 구조

브라우저 → nginx(80) → Spring MVC(8080) → MySQL(3306)

브라우저에서 버튼을 누르면 fetch()가 nginx로 요청을 보내고,
nginx는 /student/ 또는 /score/ 요청을 백엔드 컨테이너로 전달합니다.
백엔드는 DB에서 데이터를 꺼내 처리한 뒤 JSON으로 응답합니다.


## 백엔드 계층

Controller (요청 받기) → Service (로직 처리) → DAO (SQL 실행) → DB

- Controller: HTTP 요청을 받고 응답을 반환 (@RestController)
- Service: 등급 산출 같은 실제 처리 로직이 여기에 있음
- DAO: JdbcTemplate으로 SQL을 실행해 DB와 소통


## DB 테이블

students 테이블
- student_id (PK, 학번)
- name (이름)
- department (학과)
- grade (학년)

scores 테이블
- score_id (PK, 자동증가)
- student_id (FK → students)
- subject (과목명)
- score (점수)

학생 한 명이 여러 과목의 성적을 가질 수 있습니다. (1:N 관계)
학생이 삭제되면 해당 학생의 성적도 자동 삭제됩니다. (ON DELETE CASCADE)


## API 목록

POST /student/register  학생 등록
GET  /student/list      전체 학생 조회

POST /score/register    성적 등록
GET  /score/list        전체 성적 조회
GET  /score/grades      학생별 성적 요약 (총점, 평균, 등급)


## 등급 산출 방법

ScoreService에서 처리합니다.

1. DB에서 전체 학생 목록과 전체 성적 목록을 가져옴
2. 성적을 학번별로 그룹화 (Java Stream groupingBy 사용)
3. 각 학생마다 총점과 평균을 계산
4. 평균으로 등급 결정

등급 기준
- A: 90점 이상
- B: 80점 이상
- C: 70점 이상
- D: 60점 이상
- F: 60점 미만 (성적 없으면 F)


## Docker 구성

컨테이너 3개를 docker-compose로 한 번에 실행합니다.

- db: MySQL 8.0, init.sql로 테이블 자동 생성
- backend: Maven으로 WAR 빌드 후 Tomcat에 배포
- frontend: nginx가 index.html 서빙 + API 프록시

백엔드 Dockerfile은 멀티스테이지 빌드를 사용합니다.
1단계(maven)에서 WAR를 만들고, 2단계(tomcat)에 WAR만 복사합니다.
덕분에 최종 이미지에 Maven이 포함되지 않아 용량이 줄어듭니다.


## 실행 방법

Docker Desktop을 켠 상태에서 GradePjt 폴더 안에서 실행합니다.

    docker-compose up --build

브라우저에서 http://localhost 로 접속하면 됩니다.

종료할 때는

    docker-compose down


## 보안

- DB 접속 정보(db.properties)는 .gitignore에 추가해서 GitHub에 올라가지 않게 했습니다.
- SQL 쿼리는 ? 파라미터 방식을 써서 SQL Injection을 방지했습니다.
