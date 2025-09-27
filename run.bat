@echo off
cd /d "%~dp0"
echo Starting Word Document Text Replacement Tool...
mvn exec:java
pause


