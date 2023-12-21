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


REM ##############Install Windows Services ############################
echo %TIME% Installing Vehicle Locator Service >> %INSTALLLOG% 2>&1
cd ..
Msiexec /I "VehLocatorSetup.msi" /qn >> %INSTALLLOG% 2>&1
if %ERRORLEVEL% EQU 0 echo %TIME% PFTS VehLocator Service Installed successfully. >> %INSTALLLOG% 2>&1
echo. >> %INSTALLLOG%
echo. >> %INSTALLLOG%

echo %TIME% Installing ETA Service >> %INSTALLLOG% 2>&1
Msiexec /I "ETAServiceSetup.msi" /qn >> %INSTALLLOG% 2>&1
if %ERRORLEVEL% EQU 0 echo %TIME% PFTS ETA Service Installed successfully. >> %INSTALLLOG% 2>&1
echo. >> %INSTALLLOG%
echo. >> %INSTALLLOG%

REM ##############End of script ############################
echo %TIME% Install windows service script successfully done. >> %INSTALLLOG% 2>&1
cd %INITIAL_DIR%
