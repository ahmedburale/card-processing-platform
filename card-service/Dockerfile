FROM maven:3.9.9-eclipse-temurin-21 AS build
WORKDIR /workspace

COPY pom.xml .
COPY card-service/pom.xml card-service/pom.xml
COPY card-service/src card-service/src

RUN --mount=type=cache,target=/root/.m2 mvn -f card-service/pom.xml -DskipTests package

FROM eclipse-temurin:21-jre
WORKDIR /app

RUN useradd -r -u 10001 spring
COPY --from=build /workspace/card-service/target/*.jar app.jar

USER spring
EXPOSE 8082

ENTRYPOINT ["java", "-jar", "/app/app.jar"]
