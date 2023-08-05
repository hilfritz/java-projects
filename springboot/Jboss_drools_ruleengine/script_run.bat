@echo off
rem C:\Java\jdk-17.0.7\bin\java.exe -jar target\ruleengine-0.0.1-SNAPSHOT.jar


set JAVA=C:\Java\jdk-17.0.7\bin\java.exe
set HOME=%cd%
%java% -Dlog4j.configurationFile=config/log4j2.xml -jar target\ruleengine-0.0.1-SNAPSHOT.jar -spring.config.location=file:/config/application.properties
@pause