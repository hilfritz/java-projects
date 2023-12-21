@ECHO OFF

REM The following directory is for .NET 4.0
set DOTNETFX4.0=%SystemRoot%\Microsoft.NET\Framework\v4.0.30319
set PATH=%PATH%;%DOTNETFX4.0%


set INITIAL_DIR=%CD% 
set INITIAL_DIR=%INITIAL_DIR: =%
set INSTALLLOG=%INITIAL_DIR%\..\setup.log

echo *************************** > %INSTALLLOG%
echo Starting  Uninstall Windows Services >> %INSTALLLOG%
echo %DATE% %TIME% >> %INSTALLLOG%
echo. >> %INSTALLLOG%
echo. >> %INSTALLLOG%

REM ##############Stop Running Windows Services ############################
echo %TIME% Stop PFTS Services... >> %INSTALLLOG% 2>&1
net stop "PFTS Vehicle Locator Service" >> %INSTALLLOG% 2>&1
if %ERRORLEVEL% EQU 0 echo %TIME% PFTS VehLocator Service stoppped successfully. >> %INSTALLLOG% 2>&1
REM if %ERRORLEVEL% NEQ 0 goto error
echo. >> %INSTALLLOG%
echo. >> %INSTALLLOG%
net stop "PFTS ETA Service" >> %INSTALLLOG% 2>&1
if %ERRORLEVEL% EQU 0 echo %TIME% PFTS ETA Service stoppped successfully. >> %INSTALLLOG% 2>&1
REM if %ERRORLEVEL% NEQ 0 goto error
echo. >> %INSTALLLOG%
echo. >> %INSTALLLOG%

REM ##############Uninstall Windows Services ############################
cd ..\..
echo %TIME% Removing ETA Service >> %INSTALLLOG% 2>&1
Msiexec /X "current\ETAServiceSetup.msi" /qn >> %INSTALLLOG% 2>&1
if %ERRORLEVEL% EQU 0 echo %TIME% PFTS ETA Service uninstalled successfully. >> %INSTALLLOG% 2>&1
echo. >> %INSTALLLOG%
echo. >> %INSTALLLOG%

echo %TIME% Removing Vehicle Locator Service >> %INSTALLLOG% 2>&1
Msiexec /X "current\VehLocatorSetup.msi" /qn >> %INSTALLLOG% 2>&1
if %ERRORLEVEL% EQU 0 echo %TIME% PFTS VehLocator Service uninstalled successfully. >> %INSTALLLOG% 2>&1
echo. >> %INSTALLLOG%
echo. >> %INSTALLLOG%


REM ##############End of script ############################
echo %TIME% Unninstall windows service script successfully done. >> %INSTALLLOG% 2>&1
cd %INITIAL_DIR%
