@echo off
Title Project_Exporter

if not defined JAVA_HOME (
    echo Please set the JAVA_HOME Environmental variable
    goto end
)

set "path=%path%;%JAVA_HOME%\bin\"
set "src=%cd%"
set "project_name=Stock Management 2.1"
set "dest=E:\%project_name%"
set "dependencies="

cd /d "%src%"
javac -sourcepath "%src%" -cp ".;%dependencies%" -d "%dest%" "App\Main.java"
javac -sourcepath "%src%" -cp ".;%dependencies%" -d "%dest%" "Installer\Main.java"

if %errorlevel% == 0 (
    echo:
    echo ####.....Compiled the project Successfully.....####
) else (
    goto end
)

cd /d "%dest%"
echo @echo off> Run.bat
echo set "path=%%path%%;%%cd%%\JDK\bin\">> Run.bat
echo:>> Run.bat
echo if exist "Installer" (>> Run.bat
echo    javaw -cp ".;%dependencies%" Installer/Main>> Run.bat
echo    if %%ERRORLEVEL%% equ 0 (>> Run.bat
echo        RMDIR /S /Q Installer>> Run.bat
echo    ) else (>> Run.bat
echo        exit>>Run.bat
echo    )>>Run.bat
echo )>> Run.bat
echo:>> Run.bat
echo start javaw -cp ".;%dependencies%" App/Main>> Run.bat
echo exit>> Run.bat

echo ####..............Copying Dependencies..............####
setlocal enabledelayedexpansion
set "dependencies=!dependencies:;= !"

for %%A in (!dependencies!) do (
    echo Copying %%A
    copy "%src%\%%A" "%dest%\" >nul
)

endlocal

echo ####..............Copying the JDK..............####
XCOPY "%JAVA_HOME%\" "JDK\" /E /C /I /Q /H /Y
echo ####..............Creating Launchers..............####
echo CreateObject("WScript.Shell").Run "Run.bat",0,True > "%project_name%.vbs"
echo ####.................Success...................####

:end
echo:
pause
exit