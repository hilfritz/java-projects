@echo off
setlocal

rem Call the first batch file and wait for it to finish
call script_generate_jar.bat

rem Call the second batch file and wait for it to finish
call script_run.bat

rem Continue with the rest of your script after both batch files have finished

endlocal








