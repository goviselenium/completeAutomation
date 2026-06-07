@ECHO OFF
REM Script to run all tests locally on Windows
REM Author: Testers Talk

SETLOCAL ENABLEDELAYEDEXPANSION

REM Set environment variable
SET TEST_EXECUTION_ENV=qa

ECHO.
ECHO ====================================================
ECHO Running All Selenium TestNG Tests
ECHO Environment: %TEST_EXECUTION_ENV%
ECHO ====================================================
ECHO.

REM Run Maven tests
mvn clean test -Dgroups="" -DTEST_EXECUTION_ENV=%TEST_EXECUTION_ENV%

IF %ERRORLEVEL% EQU 0 (
    ECHO.
    ECHO ====================================================
    ECHO All tests completed successfully!
    ECHO ====================================================
) ELSE (
    ECHO.
    ECHO ====================================================
    ECHO Some tests failed. Check the logs.
    ECHO ====================================================
    EXIT /B 1
)

ENDLOCAL
PAUSE
