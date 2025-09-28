@echo off
echo 测试Word文档替换功能
echo.

echo 1. 编译项目...
call mvn compile -q
if %errorlevel% neq 0 (
    echo 编译失败
    pause
    exit /b 1
)

echo 2. 创建测试文档...
call mvn exec:java -Dexec.mainClass="com.yupi.SimpleTestDocument" -q
if %errorlevel% neq 0 (
    echo 创建测试文档失败
    pause
    exit /b 1
)

echo 3. 测试文档已创建: test_template.docx
echo.

echo 4. 测试替换功能...
echo 使用以下替换规则:
type test_replacements.txt
echo.

echo 5. 运行主程序进行替换测试...
echo 请手动运行主程序，选择 test_template.docx 作为模板文件
echo 将 test_replacements.txt 的内容复制到替换规则文本框中
echo 然后点击"开始处理"按钮进行测试
echo.

pause
