#!/usr/bin/env pwsh
# Military Warehouse Management System - Start Script

Write-Host "Starting Military Warehouse Project..." -ForegroundColor Cyan

# Step 1: Start PostgreSQL
Write-Host "`n[1/4] Starting PostgreSQL..." -ForegroundColor Yellow
docker-compose up -d postgres
Start-Sleep -Seconds 3

# Step 2: Build project
Write-Host "`n[2/4] Building project with Maven..." -ForegroundColor Yellow
docker run --rm -v F:\RSK:/workspace -v $env:USERPROFILE\.m2:/root/.m2 -w /workspace `
  maven:3.9-eclipse-temurin-21 mvn clean package -DskipTests -q

if ($LASTEXITCODE -ne 0) {
  Write-Host "Build failed!" -ForegroundColor Red
  exit 1
}
Write-Host "Build completed" -ForegroundColor Green

# Step 3: Start Spring Boot container
Write-Host "`n[3/4] Starting Spring Boot application..." -ForegroundColor Yellow
docker rm -f warehouse-api 2>$null | Out-Null
docker run -d -p 8080:8080 --name warehouse-api `
  -e SPRING_DATASOURCE_URL="jdbc:postgresql://host.docker.internal:5432/military_db" `
  -e SPRING_DATASOURCE_USERNAME="military_user" `
  -e SPRING_DATASOURCE_PASSWORD="military_pass" `
  -e SPRING_LIQUIBASE_ENABLED="false" `
  -v F:\RSK\target\military-template-1.0.0.jar:/app.jar `
  eclipse-temurin:21 java -jar /app.jar > $null

Write-Host "Container started" -ForegroundColor Green

# Step 4: Wait for application to be ready
Write-Host "`n[4/4] Waiting for application to start..." -ForegroundColor Yellow
$maxAttempts = 30
$attempt = 0
$ready = $false

while ($attempt -lt $maxAttempts) {
  try {
    $response = Invoke-WebRequest -Uri "http://localhost:8080/actuator/health" -Method GET -TimeoutSec 2 -ErrorAction SilentlyContinue
    if ($response.StatusCode -eq 200) {
      $ready = $true
      break
    }
  } catch {
    # Silently continue
  }
  $attempt++
  Start-Sleep -Seconds 1
  Write-Host "." -NoNewline -ForegroundColor Yellow
}

if ($ready) {
  Write-Host "`nApplication is ready!" -ForegroundColor Green
  Write-Host "`nSwagger UI: http://localhost:8080/swagger-ui.html" -ForegroundColor Cyan
  Write-Host "API Docs: http://localhost:8080/v3/api-docs" -ForegroundColor Cyan
  Write-Host "Health: http://localhost:8080/actuator/health`n" -ForegroundColor Cyan
} else {
  Write-Host "`nApplication startup timeout. Check logs with: docker logs warehouse-api" -ForegroundColor Yellow
}
