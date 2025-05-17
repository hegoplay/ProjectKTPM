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

# Cài đặt các phụ thuộc cần thiết
RUN apk add --no-cache \
    curl \
    tesseract-ocr \
    tesseract-ocr-dev \
    leptonica-dev \
    # Các thư viện hệ thống cần thiết
    libstdc++ \
    glib \
    libx11 \
    libxext \
    libxrender \
    libxtst \
    # Font chữ
    ttf-freefont \
    # Ngôn ngữ OCR (thêm ngôn ngữ cần thiết)
    tesseract-ocr-data-vie

# Tạo symlink cho thư viện Leptonica (quan trọng)
RUN ln -s /usr/lib/libleptonica.so /usr/lib/libleptonica.so.6

EXPOSE 8007
ENTRYPOINT ["java", "-jar", "app.jar"]