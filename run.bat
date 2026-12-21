@echo off
setlocal

echo Checking Java version...
java -version
if %errorlevel% neq 0 (
    echo Java is not installed or not in PATH.
    pause
    exit /b %errorlevel%
)

echo Checking Javac version...
javac -version
if %errorlevel% neq 0 (
    echo Javac is not installed or not in PATH.
    pause
    exit /b %errorlevel%
)

if not exist lib\postgresql-42.7.5.jar (
    echo Error: lib\postgresql-42.7.5.jar not found!
    pause
    exit /b 1
)

if exist out rmdir /s /q out
mkdir out

echo Compiling Java source files...
if exist sources.txt del sources.txt
javac -d out -cp "lib\postgresql-42.7.5.jar" src\placementportal\*.java src\placementportal\dao\*.java src\placementportal\database\*.java src\placementportal\gui\*.java src\placementportal\model\*.java
if %errorlevel% neq 0 (
    echo Compilation failed.
    del sources.txt
    pause
    exit /b %errorlevel%
)
del sources.txt

echo Starting Application...
java -cp "out;lib\postgresql-42.7.5.jar" placementportal.PlacementPortalApp

pause
