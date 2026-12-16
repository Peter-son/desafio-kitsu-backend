FROM maven:3.9-eclipse-temurin-17 AS build

WORKDIR /src

COPY pom.xml .
COPY src ./src

RUN mvn -B package

FROM eclipse-temurin:17-jre

RUN groupadd --system --gid 1001 app \
    && useradd --system --uid 1001 --gid app --no-create-home --shell /usr/sbin/nologin app

WORKDIR /app

COPY --from=build --chown=1001:1001 /src/target/desafio-kitsu-0.0.1-SNAPSHOT.jar /app/app.jar

USER 1001

EXPOSE 8080

ENTRYPOINT ["java", "-Duser.home=/tmp", "-Djava.io.tmpdir=/tmp", "-jar", "/app/app.jar"]
