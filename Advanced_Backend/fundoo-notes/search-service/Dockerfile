FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY search-service/target/*.jar app.jar
ENTRYPOINT ["java", "-Xmx300m", "-jar", "app.jar"]
