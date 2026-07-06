Write-Host "=============================================================" -ForegroundColor Cyan
Write-Host "             FUNDOO NOTES MICROSERVICES RUNNER             " -ForegroundColor Cyan
Write-Host "=============================================================" -ForegroundColor Cyan
Write-Host ""

Write-Host "1. Starting Service Registry (Eureka) on Port 8761..." -ForegroundColor Green
Start-Process powershell -ArgumentList "-NoExit", "-Command", "cd service-registry; .\mvnw spring-boot:run"

Write-Host "Waiting 15 seconds for Eureka Registry to initialize..." -ForegroundColor Yellow
Start-Sleep -Seconds 15

Write-Host "2. Starting Config Server..." -ForegroundColor Green
Start-Process powershell -ArgumentList "-NoExit", "-Command", "cd config-server; .\mvnw spring-boot:run"
Start-Sleep -Seconds 5

Write-Host "3. Starting API Gateway on Port 8080..." -ForegroundColor Green
Start-Process powershell -ArgumentList "-NoExit", "-Command", "cd api-gateway; .\mvnw spring-boot:run"

Write-Host "4. Starting Auth Service on Port 8081..." -ForegroundColor Green
Start-Process powershell -ArgumentList "-NoExit", "-Command", "cd auth-service; .\mvnw spring-boot:run"

Write-Host "5. Starting Notes Service on Port 8082..." -ForegroundColor Green
Start-Process powershell -ArgumentList "-NoExit", "-Command", "cd notes-service; .\mvnw spring-boot:run"

Write-Host "6. Starting User Service on Port 8083..." -ForegroundColor Green
Start-Process powershell -ArgumentList "-NoExit", "-Command", "cd user-service; .\mvnw spring-boot:run"

Write-Host "7. Starting Label Service on Port 8085..." -ForegroundColor Green
Start-Process powershell -ArgumentList "-NoExit", "-Command", "cd label-service; .\mvnw spring-boot:run"

Write-Host "8. Starting Search Service on Port 8087..." -ForegroundColor Green
Start-Process powershell -ArgumentList "-NoExit", "-Command", "cd search-service; .\mvnw spring-boot:run"

Write-Host "9. Starting Notification Service on Port 8088..." -ForegroundColor Green
Start-Process powershell -ArgumentList "-NoExit", "-Command", "cd notification-service; .\mvnw spring-boot:run"

Write-Host ""
Write-Host "=============================================================" -ForegroundColor Cyan
Write-Host "All 9 services have been triggered in separate PowerShell windows!" -ForegroundColor Cyan
Write-Host "=============================================================" -ForegroundColor Cyan
