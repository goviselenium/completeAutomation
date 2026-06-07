@echo off
setlocal
set ENV=%1
if "%ENV%"=="" set ENV=dev
set TEST_EXECUTION_ENV=%ENV%
dotnet test PlaywrightNUnit\PlaywrightNUnit.csproj --filter "Category!=AdoUpdate"
endlocal
