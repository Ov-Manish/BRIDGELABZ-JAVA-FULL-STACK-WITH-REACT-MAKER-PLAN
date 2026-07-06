FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY auth-service/target/*.jar app.jar
ENTRYPOINT ["java", "-Xmx300m", "-jar", "app.jar"]
