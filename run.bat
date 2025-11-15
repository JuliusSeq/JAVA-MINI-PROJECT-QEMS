@echo off
REM QEMS - Quality Education Management System
REM Windows Run Script

echo ========================================
echo QEMS - Starting Application
echo ========================================
echo.

REM Check if Java is installed
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: Java is not installed or not in PATH
    echo Please install JDK 8 or higher
    pause
    exit /b 1
)

echo Java detected successfully!
echo.

REM Set classpath
set CLASSPATH=lib\*;src

REM Compile Java files (if not already compiled)
echo Compiling Java source files...
javac -d bin -cp %CLASSPATH% src\main\SplashScreen.java src\main\LoginFrame.java src\main\RegisterFrame.java src\main\AdminDashboard.java src\main\FacultyDashboard.java src\main\StudentDashboard.java src\database\*.java src\models\*.java src\controllers\*.java src\utils\*.java

if %errorlevel% neq 0 (
    echo.
    echo ERROR: Compilation failed!
    echo Please check for errors in source code
    pause
    exit /b 1
)

echo Compilation successful!
echo.

REM Update classpath to include compiled classes
set CLASSPATH=bin;lib\*;resources

REM Run the application
echo Starting QEMS Application...
echo.
java -cp %CLASSPATH% main.SplashScreen

if %errorlevel% neq 0 (
    echo.
    echo ERROR: Application failed to start!
    echo Please check database configuration and MySQL server
    pause
    exit /b 1
)

pause
