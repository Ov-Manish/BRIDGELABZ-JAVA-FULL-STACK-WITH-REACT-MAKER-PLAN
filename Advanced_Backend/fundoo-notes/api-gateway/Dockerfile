FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY api-gateway/target/*.jar app.jar
ENTRYPOINT ["java", "-Xmx300m", "-jar", "app.jar"]
