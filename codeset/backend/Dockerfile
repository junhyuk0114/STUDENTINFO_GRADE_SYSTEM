# 1단계: Maven으로 WAR 빌드
FROM maven:3.8-openjdk-11 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
# Docker 환경의 DB 접속 정보 (서비스명 db 사용)
RUN printf "db.driverClass=com.mysql.cj.jdbc.Driver\ndb.url=jdbc:mysql://db:3306/grade_system?serverTimezone=UTC&useSSL=false&allowPublicKeyRetrieval=true\ndb.username=grade_user\ndb.password=grade_password\n" > src/main/resources/db.properties
RUN mvn clean package -DskipTests

# 2단계: Tomcat에 WAR 배포
FROM tomcat:9.0-jdk11
COPY --from=build /app/target/GradePjt-1.0-SNAPSHOT.war /usr/local/tomcat/webapps/ROOT.war
EXPOSE 8080
