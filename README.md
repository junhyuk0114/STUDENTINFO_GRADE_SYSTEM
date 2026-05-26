# 학생 성적 관리 시스템

학생 정보와 성적을 등록하고, 총점/평균/등급을 자동으로 계산해주는 웹 시스템입니다.


## 사용 기술

- 백엔드: Java 11, Spring MVC 5.3.6 (Legacy), Maven
- DB: MySQL 8.0, JdbcTemplate
- 프론트엔드: HTML, JavaScript (fetch API)
- 서버: Tomcat 9.0 (백엔드), Nginx (프론트엔드)
- 인프라: Docker, Docker Compose


## 전체 구조

브라우저 → nginx(80) → Spring MVC(8080) → MySQL(3306, 호스트 노출 포트 3308)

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


## 내가 이해하고 정리한 포인트

### 왜 nginx가 필요한가 (포트 80 vs 8080 분리 이유)

브라우저는 기본적으로 포트 80으로 접속합니다.
백엔드(Tomcat)는 8080에서 실행됩니다.
만약 nginx 없이 index.html에서 바로 8080으로 fetch()를 보내면,
브라우저가 "포트가 다르다"며 CORS 에러를 냅니다.

nginx가 80포트에서 요청을 받아서
/student/, /score/ 경로는 백엔드(8080)로 프록시 전달하고,
나머지는 index.html을 내려줍니다.
이렇게 하면 브라우저 입장에서는 모든 요청이 80포트 하나로 통일되어 CORS 문제가 없습니다.


### fetch()가 어떻게 백엔드로 요청을 보내는가

index.html 안의 JavaScript가 fetch('/student/list')를 호출하면
브라우저는 현재 도메인(localhost:80)으로 GET 요청을 보냅니다.
nginx가 이 요청을 받아서 http://backend:8080/student/list 로 그대로 전달합니다.
여기서 'backend'는 IP 주소가 아니라 docker-compose에서 정의한 서비스 이름입니다.
Docker 내부 네트워크가 'backend'라는 이름을 자동으로 IP로 변환해줍니다.


### Docker 컨테이너끼리 어떻게 통신하는가 (bridge network)

docker-compose로 실행하면 자동으로 하나의 가상 네트워크(bridge)가 만들어집니다.
이 네트워크 안에서 각 컨테이너는 서비스 이름(db, backend, frontend)을 
도메인처럼 사용할 수 있습니다.

backend 컨테이너가 DB에 접속할 때 호스트를 'db'로 설정하면
Docker가 알아서 db 컨테이너의 실제 IP로 변환해줍니다.
컨테이너를 재시작해도 IP가 바뀌어도 서비스 이름은 그대로라서 문제가 없습니다.


### JdbcTemplate이 SQL Injection을 막는 원리

SQL Injection은 사용자 입력값을 SQL 문자열에 그대로 붙여넣을 때 발생합니다.
예) "SELECT * FROM students WHERE name = '" + name + "'"
name에 ' OR '1'='1 같은 값이 들어오면 SQL 구조 자체가 바뀝니다.

JdbcTemplate의 ? 파라미터 방식은 SQL 구조를 먼저 DB에 전달하고,
값은 나중에 별도로 전달합니다. (Prepared Statement)
DB는 값을 코드가 아닌 데이터로만 처리하기 때문에
어떤 문자열이 들어와도 SQL 구조를 바꿀 수 없습니다.


### 등급 계산이 DB가 아닌 Java(Service)에서 이루어지는 이유

DB에서도 CASE WHEN 같은 SQL로 등급을 계산할 수 있지만
이 프로젝트에서는 ScoreService.java에서 처리합니다.

이유는 두 가지입니다.
첫째, 등급 기준(90점→A, 80점→B 등)은 비즈니스 규칙입니다.
비즈니스 규칙은 비즈니스 로직 계층(Service)에 두는 것이 구조적으로 맞습니다.
나중에 등급 기준이 바뀌면 SQL을 고치는 것보다 Java 코드를 고치는 게 안전합니다.
둘째, Java Stream으로 학번별 그룹화와 평균 계산을 한번에 처리하는 것이
SQL 집계 함수를 여러 번 호출하는 것보다 코드가 단순합니다.


### DTO와 DAO — getter/setter가 실제로 쓰이는 방식

DTO (Data Transfer Object)는 getter/setter를 가진 클래스로, 데이터를 담아 계층 간에 전달하는 그릇입니다.
이 프로젝트에서는 StudentVO, ScoreVO, GradeVO가 DTO 역할을 합니다.

프론트엔드에서 JSON이 오면 Spring이 setter로 VO 객체에 값을 채우고,
Controller → Service → DAO 를 거치면서 이 객체가 그대로 전달됩니다.
DAO에서는 getter로 값을 꺼내 SQL의 ? 파라미터에 넣습니다.

DAO (Data Access Object)는 SQL 실행만 전담하는 클래스입니다.
이 프로젝트에서는 StudentDAO, ScoreDAO가 DAO 역할을 합니다.
비즈니스 로직은 넣지 않고 insert/select SQL만 담당합니다.
덕분에 DB 관련 변경이 생기면 DAO 파일만 수정하면 됩니다.
