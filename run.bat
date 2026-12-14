@echo off
setlocal
chcp 65001 >nul
set "PROJECT_DIR=%~dp0"
set "BUILD_DIR=%PROJECT_DIR%build\classes"
set "LOCALE=%~1"
if "%LOCALE%"=="" set "LOCALE=en-US"
where javac >nul 2>nul || (echo JDK 17+ is required & exit /b 1)
where java >nul 2>nul || (echo Java runtime is required & exit /b 1)
if exist "%PROJECT_DIR%build" rmdir /s /q "%PROJECT_DIR%build"
mkdir "%BUILD_DIR%"
dir /s /b "%PROJECT_DIR%src\*.java" > "%PROJECT_DIR%build\sources.txt"
javac --release 17 -encoding UTF-8 -d "%BUILD_DIR%" @"%PROJECT_DIR%build\sources.txt"
if errorlevel 1 exit /b 1
if not exist "%BUILD_DIR%\labs\pm\data" mkdir "%BUILD_DIR%\labs\pm\data"
copy /Y "%PROJECT_DIR%src\labs\pm\data\resources*.properties" "%BUILD_DIR%\labs\pm\data\" >nul
java -Dfile.encoding=UTF-8 -cp "%BUILD_DIR%" labs.pm.app.Shop "%LOCALE%"
exit /b %ERRORLEVEL%
