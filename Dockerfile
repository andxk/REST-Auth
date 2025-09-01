#FROM adoptopenjdk/openjdk:8-jdk-alpine
#FROM openjdk:8-jdk-alpine

FROM eclipse-temurin:17-jre-alpine

LABEL authors="Andrey"

EXPOSE 8080

ADD target/AutorizationService-0.0.1-SNAPSHOT.jar app.jar

CMD ["java", "-jar", "app.jar"]

