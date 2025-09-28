@echo off
echo ========================================
echo Word Document Text Replacement Tool
echo ========================================
echo.
echo Starting application...
echo.

REM 检查Java是否安装
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: Java is not installed or not in PATH
    echo Please install Java 8 or higher and try again
    echo.
    pause
    exit /b 1
)

REM 检查JAR文件是否存在
if not exist "target\WordDocumentReplacer.jar" (
    echo ERROR: JAR file not found
    echo Please run 'mvn clean package' first to build the application
    echo.
    pause
    exit /b 1
)

REM 启动应用
echo Launching Word Document Text Replacement Tool...
java -jar target\WordDocumentReplacer.jar

REM 如果程序异常退出，暂停以查看错误信息
if %errorlevel% neq 0 (
    echo.
    echo Application exited with error code %errorlevel%
    pause
)
