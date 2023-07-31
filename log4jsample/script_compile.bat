@echo off
set JAVA_HOME=C:\Java\jdk-17.0.7
set PATH_DELIMITOR=\

rem Assigning to executable
set JAVA_EXECUTABLE=%JAVA_HOME%%PATH_DELIMITOR%bin%PATH_DELIMITOR%java
set JAVAC_EXECUTABLE=%JAVA_HOME%%PATH_DELIMITOR%bin%PATH_DELIMITOR%javac


rem UNIX -   delimitor = :
rem WIN -   delimitor = ;
set DELIMITOR=;

set APP_FOLDER=%cd%
rem Allocate all required folder and config files
set JAR_FOLDER=%APP_FOLDER%%PATH_DELIMITOR%jar
set LIB_FOLDER=%APP_FOLDER%%PATH_DELIMITOR%lib
set CONFIG_FOLDER=%APP_FOLDER%%PATH_DELIMITOR%data
set LOG_FOLDER=%APP_FOLDER%%PATH_DELIMITOR%log

rem CLASSPATH=%JAR_FOLDER%%PATH_DELIMITOR%run.jar
set CLASSPATH=%LIB_FOLDER%%PATH_DELIMITOR%log4j-core-2.3.jar
set CLASSPATH=%CLASSPATH%%DELIMITOR%%LIB_FOLDER%%PATH_DELIMITOR%log4j-1.2-api-2.3.jar
set CLASSPATH=%CLASSPATH%%DELIMITOR%%LIB_FOLDER%%PATH_DELIMITOR%log4j-api-2.3.jar

set MAIN_CLASS=src%PATH_DELIMITOR%com%PATH_DELIMITOR%hilfritz%PATH_DELIMITOR%Main.java
set BIN_FOLDER=%APP_FOLDER%%PATH_DELIMITOR%bin

echo [prop] app folder: %APP_FOLDER%
echo [prop] jar folder: %JAR_FOLDER%
echo [prop] lib folder: %LIB_FOLDER%
echo [prop] config folder: %CONFIG_FOLDER%
echo [prop] log folder: %LOG_FOLDER%
echo [prop] javac: %JAVAC_EXECUTABLE%
echo [prop] classpath: %CLASSPATH%
echo [prop] bin folder: %BIN_FOLDER%

rem DELETE BIN FOLDER FIRST

IF EXIST "%BIN_FOLDER%" (
    REM Deleting the folder
    echo Bin folder exists.
    echo Deleting Bin folder.
    rd /s /q "%BIN_FOLDER%"
    echo Bin Folder deleted successfully.
)
rem javac -d bin -cp libinfected/log4j-core-2.3.jar:libinfected/log4j-1.2-api-2.3.jar:libinfected/log4j-api-2.3.jar src/com/hilfritz/Main.java
rem javac -d bin -cp lib/log4j-core-2.3.jar:lib/log4j-1.2-api-2.3.jar:libinfected/log4j-api-2.3.jar src/com/hilfritz/Main.java
%JAVAC_EXECUTABLE% -d bin -cp %CLASSPATH% %MAIN_CLASS%
IF EXIST "%BIN_FOLDER%" (
    REM Deleting the folder
    echo Compile successful.
)