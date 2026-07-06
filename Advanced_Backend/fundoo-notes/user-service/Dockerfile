# Stage 1: Build the JAR using Maven
FROM maven:3.8.5-openjdk-17-slim AS builder
WORKDIR /build

# Copy only the user-service project folder
COPY user-service user-service

# Build directly inside the user-service directory
WORKDIR /build/user-service
RUN mvn clean package -DskipTests

# Stage 2: Create the runtime JRE image
FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY --from=builder /build/user-service/target/*.jar app.jar
ENTRYPOINT ["java", "-Xmx300m", "-jar", "app.jar"]
