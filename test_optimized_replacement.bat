@echo off
echo ========================================
echo 测试优化后的Word文档替换功能
echo ========================================
echo.

echo 1. 编译项目...
call mvn compile -q
if %errorlevel% neq 0 (
    echo 编译失败
    pause
    exit /b 1
)
echo 编译成功！
echo.

echo 2. 运行主程序...
echo 请按照以下步骤测试：
echo.
echo 步骤1: 选择模板文件
echo   - 点击"Browse"按钮选择Word模板文件
echo.
echo 步骤2: 选择输出文件
echo   - 点击"Browse"按钮选择输出位置
echo.
echo 步骤3: 输入替换规则（复制以下内容到替换规则文本框）:
echo.
type test_replacements.txt
echo.
echo 步骤4: 点击"开始处理"按钮
echo.
echo 预期结果:
echo - 所有 ${项目名称} 应被替换为 "高速公路机电工程项目"
echo - 所有 ${文档日期} 应被替换为 "2024年9月28日"
echo - 所有 ${联系人} 应被替换为 "张工程师"
echo - 其他占位符也应被正确替换
echo - 格式（下划线、背景色等）应被保留
echo.

echo 3. 启动程序...
call mvn exec:java -Dexec.mainClass="com.yupi.Main"
