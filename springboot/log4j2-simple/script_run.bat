@echo off
set JAVA=C:\Java\jdk-17.0.7\bin\java.exe
set HOME=%cd%
set LOG4J_CONFIG_FILE=%cd%/src/main/resources/log4j2.properties
rem echo %LOG4J_CONFIG_FILE%


rem %java% -Dlog4j.configurationFile=%LOG4J_CONFIG_FILE% -jar target\log-0.0.1-SNAPSHOT.jar -spring.config.location=file:/config/application.properties
%java% -Dlog4j.configurationFile=config/log4j2.properties -jar target\log-0.0.1-SNAPSHOT.jar -spring.config.location=file:/config/application.properties
%java% -Dlog4j.configurationFile=config/log4j2.xml -jar target\log-0.0.1-SNAPSHOT.jar -spring.config.location=file:/config/application.properties