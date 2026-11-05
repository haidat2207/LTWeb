# ---------------------------------------------------
# STAGE 1: Build ứng dụng Java Web bằng Maven (JDK 21)
# ---------------------------------------------------
FROM maven:3.9.6-eclipse-temurin-21 AS builder

# Thiết lập thư mục làm việc trong container
WORKDIR /app

# Copy toàn bộ dự án vào container
COPY Buoi2 .

# Chuyển vào thư mục bài tập Buoi2 và đóng gói file WAR
WORKDIR /app/Buoi2
RUN mvn clean package -DskipTests

# ---------------------------------------------------
# STAGE 2: Khởi chạy trên Apache Tomcat 11 (JDK 21)
# ---------------------------------------------------
FROM tomcat:11.0-jdk21-slim

# Xóa các app mặc định của Tomcat để tránh xung đột
RUN rm -rf /usr/local/tomcat/webapps/*

# Copy file WAR đã build từ Stage 1 vào thư mục webapps của Tomcat
# Đổi tên thành ROOT.war để web chạy ngay tại đường dẫn gốc (/)
COPY --from=builder /app/Buoi2/target/*.war /usr/local/tomcat/webapps/ROOT.war

# Mở cổng 8080
EXPOSE 8080

# Lệnh khởi chạy Tomcat
CMD ["catalina.sh", "run"]