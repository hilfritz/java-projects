@echo off
setlocal
set JAVA_HOME=C:\Java\jdk-17.0.7
set M2_HOME=C:\Maven\apache-maven-3.6.3
set MAVEN_HOME=C:\Maven\apache-maven-3.6.3
set PATH=%M2_HOME%\bin;%MAVEN_HOME%\bin;%PATH%
set JAR_FILE=target/server-0.0.1-SNAPSHOT.jar
set MAIN_CLASS=com.rtz.server.ServerApplication
set PROPERTY_FILE=config/application.properties
set BROKER_PROPERTY_FILE=config/broker.properties
rem %JAVA_HOME%/bin/java -jar %JAR_FILE% -Dconfig.file=%PROPERTY_FILE% %MAIN_CLASS%
%JAVA_HOME%/bin/java -Dconfig.file=%PROPERTY_FILE% -Dbroker.config.file=%BROKER_PROPERTY_FILE% -jar %JAR_FILE%  %MAIN_CLASS%
endlocal