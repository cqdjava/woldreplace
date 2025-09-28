@echo off
echo ========================================
echo Word Document Text Replacement Tool
echo Installation Script
echo ========================================
echo.

REM 检查Java是否安装
echo Checking Java installation...
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: Java is not installed or not in PATH
    echo.
    echo Please install Java 8 or higher from:
    echo https://www.oracle.com/java/technologies/downloads/
    echo or
    echo https://adoptium.net/
    echo.
    pause
    exit /b 1
)

echo Java is installed ✓
echo.

REM 检查JAR文件是否存在
if not exist "target\WordDocumentReplacer.jar" (
    echo ERROR: Application JAR file not found
    echo Please run build.bat first to build the application
    echo.
    pause
    exit /b 1
)

echo Application JAR file found ✓
echo.

REM 创建桌面快捷方式
echo Creating desktop shortcut...
set "desktop=%USERPROFILE%\Desktop"
set "shortcutPath=%desktop%\Word Document Replacer.bat"

echo @echo off > "%shortcutPath%"
echo cd /d "%~dp0" >> "%shortcutPath%"
echo start.bat >> "%shortcutPath%"

echo Desktop shortcut created ✓
echo.

echo ========================================
echo Installation completed successfully!
echo ========================================
echo.
echo You can now:
echo 1. Double-click "start.bat" to run the application
echo 2. Use the desktop shortcut "Word Document Replacer"
echo 3. Run: java -jar target\WordDocumentReplacer.jar
echo.
echo Application features:
echo - Smart placeholder replacement with format preservation
echo - Support for ${placeholder} format
echo - Preserves underlines, bold, italic, fonts, and colors
echo - Cross-run placeholder handling
echo - Batch replacement support
echo.
pause
