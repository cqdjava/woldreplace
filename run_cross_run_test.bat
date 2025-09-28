@echo off
echo Running Cross-Run Test Generator...
mvn exec:java -Dexec.mainClass=com.yupi.CrossRunTestGenerator
pause
