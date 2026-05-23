# =========================================================
# [1단계] Maven으로 소스코드를 컴파일하고 WAR 파일을 만드는 단계
#
# maven:3.8-openjdk-11 이미지에는 Java 11과 Maven이 이미 설치되어 있습니다.
# 'AS build'로 이 단계에 이름을 붙여 두 번째 단계에서 결과물만 가져올 수 있습니다.
#   → 이렇게 하면 최종 이미지에 Maven이 포함되지 않아 용량이 줄어듭니다. (멀티스테이지 빌드)
# =========================================================
FROM maven:3.8-openjdk-11 AS build
WORKDIR /app

# pom.xml(빌드 설정)과 src(소스코드)를 컨테이너 안으로 복사합니다.
COPY pom.xml .
COPY src ./src

# db.properties를 빌드 시 직접 생성합니다.
# 이 파일은 .gitignore에 포함되어 Git에 올라가지 않으므로,
# Docker 빌드 시 이 명령어로 DB 접속 정보를 만들어 줍니다.
# "db"는 docker-compose.yml에 정의된 DB 컨테이너의 서비스 이름입니다.
RUN printf "db.driverClass=com.mysql.cj.jdbc.Driver\ndb.url=jdbc:mysql://db:3306/grade_system?serverTimezone=UTC&useSSL=false&allowPublicKeyRetrieval=true\ndb.username=grade_user\ndb.password=grade_password\n" > src/main/resources/db.properties

# Maven으로 WAR 파일을 빌드합니다. (-DskipTests: 테스트는 건너뜁니다.)
RUN mvn clean package -DskipTests

# =========================================================
# [2단계] 완성된 WAR 파일을 Tomcat 서버에 배포하는 단계
#
# 1단계의 Maven 환경은 버리고, 가벼운 Tomcat 이미지만 사용합니다.
# ROOT.war로 배포하면 컨텍스트 경로 없이 바로 /로 접근 가능합니다. (예: /student/register)
# =========================================================
FROM tomcat:9.0-jdk11
COPY --from=build /app/target/GradePjt-1.0-SNAPSHOT.war /usr/local/tomcat/webapps/ROOT.war
EXPOSE 8080
