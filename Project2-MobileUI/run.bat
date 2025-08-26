@echo off
echo ===================================================
echo MakeMyTrip Mobile UI Automation Test Execution
echo ===================================================
echo.

echo Checking for Maven installation...
where mvn >nul 2>nul
if %ERRORLEVEL% neq 0 (
    echo Maven is not installed or not in PATH. Please install Maven and try again.
    goto :end
)

echo Maven found. Starting test execution...
echo.

cd %~dp0
echo Current directory: %CD%
echo.

echo Running tests with TestNG XML configuration...
mvn clean test -f makemytrip-mobile-automation/pom.xml

echo.
if %ERRORLEVEL% equ 0 (
    echo ===================================================
    echo Test execution completed successfully!
    echo ===================================================
) else (
    echo ===================================================
    echo Test execution completed with errors.
    echo Please check the logs for details.
    echo ===================================================
)

:end
echo.
echo Press any key to exit...
pause > nul