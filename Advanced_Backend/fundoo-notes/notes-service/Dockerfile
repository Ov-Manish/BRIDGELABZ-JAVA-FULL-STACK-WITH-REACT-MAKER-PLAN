# Stage 1: Build the JAR using Maven
FROM maven:3.8.5-openjdk-17-slim AS builder
WORKDIR /build

# Copy only the notes-service project folder
COPY notes-service notes-service

# Build directly inside the notes-service directory
WORKDIR /build/notes-service
RUN mvn clean package -DskipTests

# Stage 2: Create the runtime JRE image
FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY --from=builder /build/notes-service/target/*.jar app.jar
ENTRYPOINT ["java", "-Xmx300m", "-jar", "app.jar"]
