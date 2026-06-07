@ECHO OFF
REM Script to run Smoke Tests locally on Windows
REM Author: Testers Talk

SETLOCAL ENABLEDELAYEDEXPANSION

REM Set environment variable
SET TEST_EXECUTION_ENV=qa

ECHO.
ECHO ====================================================
ECHO Running Smoke Tests
ECHO Environment: %TEST_EXECUTION_ENV%
ECHO ====================================================
ECHO.

REM Run Maven smoke tests
mvn clean test -Dgroups="SmokeTesting" -DTEST_EXECUTION_ENV=%TEST_EXECUTION_ENV%

IF %ERRORLEVEL% EQU 0 (
    ECHO.
    ECHO ====================================================
    ECHO Smoke tests completed successfully!
    ECHO ====================================================
) ELSE (
    ECHO.
    ECHO ====================================================
    ECHO Smoke tests failed. Check the logs.
    ECHO ====================================================
    EXIT /B 1
)

ENDLOCAL
PAUSE
