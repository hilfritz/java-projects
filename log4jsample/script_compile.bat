@echo off
set JAVA_HOME=C:/Java/jdk-17.0.7
set PATH_DELIMITOR=/

rem Assigning to executable
set JAVA_EXECUTABLE=%JAVA_HOME%%PATH_DELIMITOR%bin%PATH_DELIMITOR%java
set JAVAC_EXECUTABLE=%JAVA_HOME%%PATH_DELIMITOR%bin%PATH_DELIMITOR%javac


rem UNIX -   delimitor = :
rem WIN -   delimitor = ;
set DELIMITOR=;

set APP_FOLDER=%PWD%
rem Allocate all required folder and config files
set JAR_FOLDER=%APP_FOLDER%%PATH_DELIMITOR%jar
set LIB_FOLDER=%APP_FOLDER%%PATH_DELIMITOR%lib
set CONFIG_FOLDER=%APP_FOLDER%%PATH_DELIMITOR%data
set LOG_FOLDER=%APP_FOLDER%%PATH_DELIMITOR%log

rem CLASSPATH=%JAR_FOLDER%%PATH_DELIMITOR%run.jar

CLASSPATH=%CLASSPATH%%DELIMITOR%%LIB_FOLDER%%PATH_DELIMITOR%log4j-core-2.16.0.jar


echo app folder: %APP_FOLDER%
echo jar folder: %JAR_FOLDER%
echo lib folder: %LIB_FOLDER%
echo config folder: %CONFIG_FOLDER%
echo log folder: %LOG_FOLDER%

echo %JAVAC_EXECUTABLE%

rem javac -d bin -cp libinfected/log4j-core-2.3.jar:libinfected/log4j-1.2-api-2.3.jar:libinfected/log4j-api-2.3.jar src/com/hilfritz/Main.java
