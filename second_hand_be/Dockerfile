# Sử dụng image OpenJDK 21
FROM openjdk:21-jdk

# Thư mục làm việc bên trong container
WORKDIR /app

# Copy file jar đã build vào container
COPY build/libs/*.jar app.jar
# COPY target/*.jar app.jar    # nếu dùng Maven

# Lệnh chạy ứng dụng
ENTRYPOINT ["java", "-jar", "app.jar"]
