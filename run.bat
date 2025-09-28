@echo off
echo 启动Word文档文本替换工具...
mvn exec:java -Dexec.mainClass="com.yupi.WordReplacer"
pause
