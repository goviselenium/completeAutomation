@ECHO OFF
REM Script to run Regression Tests locally on Windows
REM Author: Testers Talk

SETLOCAL ENABLEDELAYEDEXPANSION

REM Set environment variable
SET TEST_EXECUTION_ENV=qa

ECHO.
ECHO ====================================================
ECHO Running Regression Tests
ECHO Environment: %TEST_EXECUTION_ENV%
ECHO ====================================================
ECHO.

REM Run Maven regression tests
mvn clean test -Dgroups="RegressionTesting" -DTEST_EXECUTION_ENV=%TEST_EXECUTION_ENV%

IF %ERRORLEVEL% EQU 0 (
    ECHO.
    ECHO ====================================================
    ECHO Regression tests completed successfully!
    ECHO ====================================================
) ELSE (
    ECHO.
    ECHO ====================================================
    ECHO Regression tests failed. Check the logs.
    ECHO ====================================================
    EXIT /B 1
)

ENDLOCAL
PAUSE
