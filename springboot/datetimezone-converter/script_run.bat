@echo off
set APP_NAME=datetime-converter
rem set JAVA_HOME=C:\Java\jdk-17.0.7\bin\java.exe
set JAVA_HOME=C:\Java\jdk-11.0.18\bin\java.exe
rem set JAVA_HOME=C:\Java\jdk1.8.0_121\bin\java.exe
set HOME=%cd%
rem set LOG4J_CONFIG_FILE=%HOME%\config\log4j2.properties
set LOG4J_CONFIG_FILE=%HOME%/config/log4j2.xml
set APP_CONFIG_FILE=%HOME%\config\application.properties
set APP_JAR_FILE=%HOME%\target\%APP_NAME%-0.0.1-SNAPSHOT.jar
rem echo %LOG4J_CONFIG_FILE%

rem set MAVEN=C:\Maven\apache-maven-3.0.2\bin\mvn



echo JAVA = %JAVA_HOME%
echo APP_NAME = %APP_NAME%
echo HOME = %HOME%
echo LOG4J_CONFIG_FILE = %LOG4J_CONFIG_FILE%
echo APP_CONFIG_FILE = %APP_CONFIG_FILE%
echo APP_JAR_FILE = %APP_JAR_FILE%


rem %JAVA_HOME% -Dlog4j.configurationFile=%LOG4J_CONFIG_FILE% -jar target\log-0.0.1-SNAPSHOT.jar -spring.config.location=file:/config/application.properties
rem %JAVA_HOME% -Dlog4j.configurationFile=%LOG4J_CONFIG_FILE% -jar %APP_JAR_FILE% -spring.config.location=file:\\%APP_CONFIG_FILE%
rem USING JAVA 11
%JAVA_HOME% -Dlog4j2.configurationFile=%LOG4J_CONFIG_FILE% -jar %APP_JAR_FILE% -spring.config.location=%APP_CONFIG_FILE%
rem USING JAVA 17 -
rem %JAVA_HOME% --add-opens java.base/java.lang=ALL-UNNAMED --add-opens java.base/java.lang.reflect=ALL-UNNAMED -Dlog4j2.configurationFile=%LOG4J_CONFIG_FILE% -jar %APP_JAR_FILE% -spring.config.location=%APP_CONFIG_FILE%

