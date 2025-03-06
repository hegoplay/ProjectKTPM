FROM maven:3.9.9-eclipse-temurin-23-alpine as BUILDER

WORKDIR /build

COPY pom.xml .

COPY src/ ./src/

RUN mvn clean package -DskipTests

FROM bellsoft/liberica-openjdk-alpine:23

WORKDIR /app

COPY --from=BUILDER /build/target/*.jar ./app.jar

EXPOSE 8080

RUN apk add --no-cache curl

# Chạy ứng dụng
ENTRYPOINT ["java", "-jar", "app.jar"]