# Build stage
FROM maven:3.9.9-eclipse-temurin-21-alpine as BUILDER

WORKDIR /build

COPY pom.xml .

COPY src/ ./src/

RUN mvn clean package -DskipTests

# Runtime stage
FROM bellsoft/liberica-openjdk-alpine:21

WORKDIR /app

COPY --from=BUILDER /build/target/*.jar ./app.jar

# Install dependencies for Alpine Linux
RUN apk add --no-cache \
    curl \
    tesseract-ocr \
    tesseract-ocr-dev \
    leptonica-dev \
    # Thư viện phụ thuộc cho tess4j
    libstdc++ \
    glib \
    libx11 \
    libxext \
    libxrender \
    libxtst \
    # Fonts (cần cho OCR)
    ttf-freefont

EXPOSE 8007

ENTRYPOINT ["java", "-jar", "app.jar"]