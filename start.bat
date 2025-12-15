@echo off
chcp 65001 > nul
echo.
echo ========================================
echo   Military Personnel API - Variant C
echo ========================================
echo.

REM Set environment variables
set JAVA_HOME=C:\Program Files\Microsoft\jdk-17.0.17.10-hotspot
set MAVEN_HOME=C:\tools\apache-maven-3.9.6
set PATH=%JAVA_HOME%\bin;%MAVEN_HOME%\bin;%PATH%

REM Start database
echo [1/3] Starting PostgreSQL database...
docker compose up -d
if %ERRORLEVEL% NEQ 0 (
    echo ERROR: Failed to start database!
    pause
    exit /b 1
)
echo      Database started successfully!
echo.

REM Wait for database and Redis
echo [2/3] Waiting for database and Redis to be ready...
timeout /t 10 /nobreak > nul
echo      Database and Redis are ready!
echo.

REM Build JAR if not exists
echo [3/3] Ensuring JAR is built...
if not exist target\military-template-1.0.0.jar (
    call mvn clean package -DskipTests -q
    if %ERRORLEVEL% NEQ 0 (
        echo ERROR: Build failed!
        pause
        exit /b 1
    )
)
echo      JAR ready!
echo.

REM Show links before starting
echo [4/4] Starting Spring Boot application...
echo.
echo ========================================
echo   Available URLs (after startup):
echo ========================================
echo.
echo   API Base:     http://localhost:8080
echo   Swagger UI:   http://localhost:8080/swagger-ui/index.html
echo   API Docs:     http://localhost:8080/v3/api-docs
echo   Actuator:     http://localhost:8080/actuator/health
echo.
echo ========================================
echo   API Endpoints:
echo ========================================
echo.
echo   Unit Types:   http://localhost:8080/api/unit-types
echo   Units:        http://localhost:8080/api/military-units
echo   Personnel:    http://localhost:8080/api/personnel
echo.
echo ========================================
echo.
echo Press Ctrl+C to stop the server
echo.

REM Start application
java -Xmx512m -jar target/military-template-1.0.0.jar
