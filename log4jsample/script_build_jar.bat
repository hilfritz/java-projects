@echo off

set JAVA_HOME=C:\Java\jdk-17.0.7
set PATH_DELIMITOR=\

rem Assigning to executable
set JAVA_EXECUTABLE=%JAVA_HOME%%PATH_DELIMITOR%bin%PATH_DELIMITOR%java
set JAR_EXECUTABLE=%JAVA_HOME%%PATH_DELIMITOR%bin%PATH_DELIMITOR%jar


rem UNIX -   delimitor = :
rem WIN -   delimitor = ;
set DELIMITOR=;

set APP_FOLDER=%cd%
rem Allocate all required folder and config files
set JAR_FOLDER=%APP_FOLDER%
REM set JAR_FOLDER=%APP_FOLDER%%PATH_DELIMITOR%jar
set LIB_FOLDER=%APP_FOLDER%%PATH_DELIMITOR%lib
set CONFIG_FOLDER=%APP_FOLDER%%PATH_DELIMITOR%data
set LOG_FOLDER=%APP_FOLDER%%PATH_DELIMITOR%log
set BIN_FOLDER=%APP_FOLDER%%PATH_DELIMITOR%bin

set JAR_PATH=%JAR_FOLDER%%PATH_DELIMITOR%run.jar
set CLASSPATH=%LIB_FOLDER%%PATH_DELIMITOR%log4j-core-2.3.jar
set CLASSPATH=%CLASSPATH%%DELIMITOR%%LIB_FOLDER%%PATH_DELIMITOR%log4j-1.2-api-2.3.jar
set CLASSPATH=%CLASSPATH%%DELIMITOR%%LIB_FOLDER%%PATH_DELIMITOR%log4j-api-2.3.jar

echo [prop] app folder: %APP_FOLDER%
echo [prop] jar folder: %JAR_FOLDER%
echo [prop] lib folder: %LIB_FOLDER%
echo [prop] config folder: %CONFIG_FOLDER%
echo [prop] log folder: %LOG_FOLDER%
echo [prop] jar: %JAR_EXECUTABLE%
echo [prop] classpath: %CLASSPATH%
echo [prop] jar path: %JAR_PATH%

IF EXIST "%JAR_PATH%" (
    REM Deleting the folder
    echo [check:run.jar] run.jar exists.
    echo [check:run.jar] Deleting run.jar.
    rem rd /s /q "%JAR_PATH%"
    del /s /q "%JAR_PATH%"
    echo [check:run.jar] run.jar deleted successfully.
)


echo %JAR_EXECUTABLE% -cf %JAR_PATH% -C %BIN_FOLDER% .
%JAR_EXECUTABLE% -cf %JAR_PATH% -C %BIN_FOLDER% .

IF EXIST "%JAR_PATH%" (
    REM Deleting the folder
    echo [output] Run.jar Generated successfully.
    echo [output] Run.jar at %JAR_PATH%.
)



rem jar -cf jar/run.jar -C bin . #-C indicates the compiled files