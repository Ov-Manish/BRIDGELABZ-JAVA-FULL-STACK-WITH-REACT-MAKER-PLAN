# Stage 1: Build the JAR using Maven
FROM maven:3.8.5-openjdk-17-slim AS builder
WORKDIR /build

# Copy only the config-server project folder
COPY config-server config-server

# Build directly inside the config-server directory
WORKDIR /build/config-server
RUN mvn clean package -DskipTests

# Stage 2: Create the runtime JRE image
FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY --from=builder /build/config-server/target/*.jar app.jar
ENTRYPOINT ["java", "-Xmx300m", "-jar", "app.jar"]
