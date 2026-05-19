@echo off

cd /d "%~dp0"



"C:\Program Files\Java\jdk-26.0.1\bin\javac.exe" ^
-cp "lib/*" ^
-d bin ^
src/*.java

if %errorlevel% neq 0 (
    echo.
    echo ❌ Compilation Failed
    pause
    exit /b
)



"C:\Program Files\Java\jdk-26.0.1\bin\java.exe" ^
-cp "bin;lib/*" ^
DownloadWatcher

pause