@echo off
echo Generating format test document...
mvn exec:java -Dexec.mainClass=com.yupi.FormatTestDocumentGenerator
pause
