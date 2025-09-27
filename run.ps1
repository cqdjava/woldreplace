# Word Document Text Replacement Tool Launcher
Write-Host "Starting Word Document Text Replacement Tool..." -ForegroundColor Green
Write-Host "Please wait while the application loads..." -ForegroundColor Yellow

# Change to script directory
Set-Location $PSScriptRoot

# Run the application
mvn exec:java

Write-Host "Application closed." -ForegroundColor Red
Read-Host "Press Enter to exit"


