# Build stage
FROM maven:3.9.9-eclipse-temurin-21 as BUILDER

WORKDIR /build
COPY pom.xml .
COPY src/ ./src/
RUN mvn clean package -DskipTests

# Runtime stage
FROM bellsoft/liberica-openjdk-debian:21

WORKDIR /app
COPY --from=BUILDER /build/target/*.jar ./app.jar

# Cài đặt các phụ thuộc cần thiết
RUN apt-get update && \
    apt-get install -y \
    tesseract-ocr \
    libleptonica-dev \
    libtesseract-dev \
    libtesseract4 \
    tesseract-ocr-vie && \ # Thêm ngôn ngữ tiếng Việt
    apt-get clean && \
    rm -rf /var/lib/apt/lists/*

EXPOSE 8007
ENTRYPOINT ["java", "-jar", "app.jar"]