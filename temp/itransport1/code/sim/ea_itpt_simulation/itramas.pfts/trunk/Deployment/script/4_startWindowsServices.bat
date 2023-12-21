@ECHO OFF

REM The following directory is for .NET 4.0
set DOTNETFX4.0=%SystemRoot%\Microsoft.NET\Framework\v4.0.30319
set PATH=%PATH%;%DOTNETFX4.0%


set INITIAL_DIR=%CD% 
set INITIAL_DIR=%INITIAL_DIR: =%
set INSTALLLOG=%INITIAL_DIR%\..\setup.log

echo *************************** >> %INSTALLLOG%
echo Starting  Install Windows Services >> %INSTALLLOG%
echo %DATE% %TIME% >> %INSTALLLOG%
echo. >> %INSTALLLOG%
echo. >> %INSTALLLOG%

REM ##############Start Windows Services ############################
echo %TIME% Start PFTS Services... >> %INSTALLLOG% 2>&1
net start "PFTS Vehicle Locator Service" >> %INSTALLLOG% 2>&1
if %ERRORLEVEL% EQU 0 echo %TIME% PFTS Vehicle Locator Service started successfully. >> %INSTALLLOG% 2>&1
echo. >> %INSTALLLOG%
echo. >> %INSTALLLOG%

net start "PFTS ETA Service" >> %INSTALLLOG% 2>&1
if %ERRORLEVEL% EQU 0 echo %TIME% PFTS ETA Service started successfully. >> %INSTALLLOG% 2>&1
echo. >> %INSTALLLOG%
echo. >> %INSTALLLOG%

REM ##############End of script ############################
echo %TIME% Start windows service script successfully done. >> %INSTALLLOG% 2>&1
cd %INITIAL_DIR%
