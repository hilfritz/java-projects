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
set CLASSPATH=%LIB_FOLDER%%PATH_DELIMITOR%log4j-core-2.17.1.jar
set CLASSPATH=%CLASSPATH%%DELIMITOR%%LIB_FOLDER%%PATH_DELIMITOR%log4j-1.2-api-2.17.1.jar
set CLASSPATH=%CLASSPATH%%DELIMITOR%%LIB_FOLDER%%PATH_DELIMITOR%log4j-api-2.17.1.jar
set CLASSPATH=%CLASSPATH%%DELIMITOR%%JAR_PATH%

set APPLICATION_CONFIG=%CONFIG_FOLDER%%PATH_DELIMITOR%app.properties
set LOG4J_CONFIG=%CONFIG_FOLDER%%PATH_DELIMITOR%log4j2.xml
set LOG_FILE_NAME=app.log

set JVM_PROPERTIES=
rem #JVM_PROPERTIES="$JVM_PROPERTIES -Dlog4j.configuration=file:///$LOG4J_CONFIG"
rem set JVM_PROPERTIES=%JVM_PROPERTIES% -Dlog4j.configurationFile=file:///%LOG4J_CONFIG%
set JVM_PROPERTIES=%JVM_PROPERTIES% -Dlog4j.configurationFile=file:%PATH_DELIMITOR%%PATH_DELIMITOR%%PATH_DELIMITOR%%LOG4J_CONFIG%
set JVM_PROPERTIES=%JVM_PROPERTIES% -Dlog4j.file=%LOG_FOLDER%%PATH_DELIMITOR%%LOG_FILE_NAME%
set JVM_PROPERTIES=%JVM_PROPERTIES% -Dapp_config=%APPLICATION_CONFIG%

set MAIN_CLASS=com.hilfritz.Main



echo [prop] app folder: %APP_FOLDER%
echo [prop] jar folder: %JAR_FOLDER%
echo [prop] lib folder: %LIB_FOLDER%
echo [prop] config folder: %CONFIG_FOLDER%
echo [prop] log folder: %LOG_FOLDER%
echo [prop] jar: %JAR_EXECUTABLE%
echo [prop] classpath: %CLASSPATH%
echo [prop] jar path: %JAR_PATH%
echo [prop] jvm properties : %JVM_PROPERTIES%
echo [prop] log4j config : %LOG4J_CONFIG%

echo Running application...
rem java -classpath jar/run.jar:lib/log4j-1.2-api-2.16.0.jar:lib/log4j-api-2.16.0.jar:lib/log4j-core-2.16.0.jar com.hilfritz.Main
rem $JAVA_EXECUTABLE $JVM_PROPERTIES -classpath $CLASSPATH $MAIN_CLASS

rem echo %JAVA_EXECUTABLE% %JVM_PROPERTIES% -classpath %CLASSPATH% %MAIN_CLASS%
echo ''
%JAVA_EXECUTABLE% %JVM_PROPERTIES% -classpath %CLASSPATH% %MAIN_CLASS%