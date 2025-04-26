FROM maven:3.9.9-eclipse-temurin-21-alpine as BUILDER

WORKDIR /build

COPY pom.xml .

COPY src/ ./src/

RUN mvn clean package -DskipTests

FROM bellsoft/liberica-openjdk-alpine:21

WORKDIR /app

COPY --from=BUILDER /build/target/*.jar ./app.jar

EXPOSE 8000
RUN apk add --no-cache curl
RUN mkdir -p /app/libs
RUN curl -L -o /app/libs/opentelemetry-javaagent.jar \
    https://github.com/open-telemetry/opentelemetry-java-instrumentation/releases/download/v1.32.0/opentelemetry-javaagent.jar \
    && chmod 644 /app/libs/opentelemetry-javaagent.jar 

ENTRYPOINT ["java", "-javaagent:/app/libs/opentelemetry-javaagent.jar", "-jar", "app.jar"]