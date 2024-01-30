@echo off
set MAVEN=C:\Maven\apache-maven-3.9.2\bin\mvn
set JAVA_HOME=C:\Java\jdk-17.0.7
%MAVEN% clean install

echo 'Press any key'
pause
echo 'Closing'