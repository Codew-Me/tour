@echo off
echo ========================================
echo   Starting Tour Guide System Backend
echo ========================================
echo.
echo Checking prerequisites...
echo.

REM Check if Java is installed
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: Java is not installed or not in PATH
    echo Please install Java 17 or higher
    pause
    exit /b 1
)

echo ✓ Java is installed
echo.

REM Check if Maven is installed
mvn -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: Maven is not installed or not in PATH
    echo Please install Maven 3.6 or higher
    pause
    exit /b 1
)

echo ✓ Maven is installed
echo.

echo Starting Spring Boot application...
echo Please wait...
echo.
echo Backend will be available at: http://localhost:8080
echo Frontend: Open frontend/index.html in your browser
echo.
echo Press Ctrl+C to stop the server
echo ========================================
echo.

mvn spring-boot:run

