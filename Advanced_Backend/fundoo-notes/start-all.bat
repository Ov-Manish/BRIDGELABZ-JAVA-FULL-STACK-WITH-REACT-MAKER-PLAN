@echo off
title Fundoo Notes Microservices Startup Runner
echo =============================================================
echo               FUNDOO NOTES MICROSERVICES RUNNER             
echo =============================================================
echo.

echo 1. Starting Service Registry (Eureka) on Port 8761...
cd service-registry
start "Service Registry (8761)" cmd /k "mvnw spring-boot:run"
cd ..

echo Waiting 15 seconds for Eureka Registry to initialize...
timeout /t 15 /nobreak > nul

echo 2. Starting Config Server...
cd config-server
start "Config Server" cmd /k "mvnw spring-boot:run"
cd ..
timeout /t 5 /nobreak > nul

echo 3. Starting API Gateway on Port 8080...
cd api-gateway
start "API Gateway (8080)" cmd /k "mvnw spring-boot:run"
cd ..

echo 4. Starting Auth Service on Port 8081...
cd auth-service
start "Auth Service (8081)" cmd /k "mvnw spring-boot:run"
cd ..

echo 5. Starting Notes Service on Port 8082...
cd notes-service
start "Notes Service (8082)" cmd /k "mvnw spring-boot:run"
cd ..

echo 6. Starting User Service on Port 8083...
cd user-service
start "User Service (8083)" cmd /k "mvnw spring-boot:run"
cd ..

echo 7. Starting Label Service on Port 8085...
cd label-service
start "Label Service (8085)" cmd /k "mvnw spring-boot:run"
cd ..

echo 8. Starting Search Service on Port 8087...
cd search-service
start "Search Service (8087)" cmd /k "mvnw spring-boot:run"
cd ..

echo 9. Starting Notification Service on Port 8088...
cd notification-service
start "Notification Service (8088)" cmd /k "mvnw spring-boot:run"
cd ..

echo.
echo =============================================================
echo All 9 services have been triggered in separate CMD windows!
echo Check each window to ensure they boot successfully.
echo =============================================================
pause
