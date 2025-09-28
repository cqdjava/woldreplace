@echo off
echo ========================================
echo Building Word Document Text Replacement Tool
echo ========================================
echo.

REM 检查Maven是否安装
mvn -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: Maven is not installed or not in PATH
    echo Please install Maven and try again
    echo.
    pause
    exit /b 1
)

echo Cleaning previous build...
call mvn clean

echo.
echo Compiling and packaging application...
call mvn package

if %errorlevel% neq 0 (
    echo.
    echo ERROR: Build failed
    pause
    exit /b 1
)

echo.
echo ========================================
echo Build completed successfully!
echo ========================================
echo.
echo Executable JAR created: target\WordDocumentReplacer.jar
echo.
echo To run the application:
echo   1. Double-click start.bat
echo   2. Or run: java -jar target\WordDocumentReplacer.jar
echo.
pause
