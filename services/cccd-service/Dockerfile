# Build stage
FROM maven:3.9.9-eclipse-temurin-21 AS BUILDER

WORKDIR /build
COPY pom.xml .
COPY src/ ./src/
RUN mvn clean package -DskipTests

# Runtime stage
FROM bellsoft/liberica-openjdk-debian:21

# Cài đặt các phụ thuộc cần thiết
RUN apt-get update && \
    apt-get install -y \
    tesseract-ocr \
    unzip \
    libtesseract-dev \
    libleptonica-dev \
    libjpeg-dev \
    libpng-dev \
    libtiff-dev \
    wget && \
    apt-get clean && \
    rm -rf /var/lib/apt/lists/*

# 2. Tải file ngôn ngữ chuẩn (phiên bản mới nhất cho Tesseract 5.x)
RUN mkdir -p /app/tessdata && \
    wget -O /app/tessdata/vie.traineddata https://github.com/tesseract-ocr/tessdata/raw/main/vie.traineddata && \
    wget -O /app/tessdata/eng.traineddata https://github.com/tesseract-ocr/tessdata/raw/main/eng.traineddata && \
    chmod -R 755 /app/tessdata
# 3. Thiết lập môi trường
ENV TESSDATA_PREFIX=/app/tessdata

# Kiểm tra thư viện Tesseract và Leptonica
RUN ls -l /usr/lib/x86_64-linux-gnu/libtesseract.so* /usr/lib/x86_64-linux-gnu/libleptonica.so* || echo "Libraries not found" && \
    ldd /usr/lib/x86_64-linux-gnu/libtesseract.so || echo "libtesseract.so not found" && \
    ldd /usr/lib/x86_64-linux-gnu/libleptonica.so || echo "libleptonica.so not found"

# Kiểm tra vie.traineddata
RUN ls -l /app/tessdata/vie.traineddata || echo "vie.traineddata not found"

WORKDIR /app
COPY --from=BUILDER /build/target/*.jar ./app.jar

EXPOSE 8007
ENTRYPOINT ["java", "-Djava.library.path=/usr/lib/x86_64-linux-gnu", "-Djna.library.path=/usr/lib/x86_64-linux-gnu", "-jar", "app.jar"]