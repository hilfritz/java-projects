@ECHO OFF

set INITIAL_DIR=%CD%
set INITIAL_DIR=%INITIAL_DIR: =%
set INSTALLLOG=%INITIAL_DIR%\..\setup.log
cd ..

echo *************************** >> %INSTALLLOG%
echo Starting  Archiving Previous File >> %INSTALLLOG%
echo %DATE% %TIME% >> %INSTALLLOG%
echo. >> %INSTALLLOG%
echo. >> %INSTALLLOG%

For /f "tokens=1-4 delims=/ " %%a in ('date /t') do (set mydate=%%d-%%c-%%b)
For /f "tokens=1-2 delims=/:" %%a in ('time /t') do (set mytime=%%a%%b)
set archive_date=%mydate%_%mytime: =%
echo Date: %archive_date% >> %INSTALLLOG%

set INITIAL_DEPLOY=%CD%
cd ..
IF EXIST current (
REM -- zip is not always available
REM set PATH=%PATH%;%INITIAL_DIR%
xcopy /y %INITIAL_DIR%\zip.exe . >> %INSTALLLOG%
zip -r -9 archive_%archive_date%.zip current >> %INSTALLLOG%
rd /s /q current >> %INSTALLLOG%
del zip.exe >> %INSTALLLOG%
)

xcopy /y "%INITIAL_DEPLOY%" current\ /S /E >> %INSTALLLOG%
del current\setup.log >> %INSTALLLOG%
cd %INITIAL_DIR% >> %INSTALLLOG%

REM ##############End of script ############################
echo %TIME% Archiving Previous File Successfully Done. >> %INSTALLLOG% 2>&1
REM pause