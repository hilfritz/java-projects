@echo off
set JAVA=C:\Java\jdk-17.0.7\bin\java.exe
set HOME=%cd%


%java%  -jar target\user-management-0.0.1-SNAPSHOT.jar -spring.config.location=file:/config/application.properties
@pause