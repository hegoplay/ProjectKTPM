FROM bellsoft/liberica-openjdk-alpine:21

WORKDIR /app

COPY /target/*.jar ./app.jar

RUN apk add --no-cache curl

EXPOSE 8000

ENTRYPOINT ["java", "-jar", "app.jar"]