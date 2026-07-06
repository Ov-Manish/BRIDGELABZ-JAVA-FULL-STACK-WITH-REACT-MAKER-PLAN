FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY notes-service/target/*.jar app.jar
ENTRYPOINT ["java", "-Xmx300m", "-jar", "app.jar"]
