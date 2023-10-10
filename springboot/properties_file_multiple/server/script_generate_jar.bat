@echo off
setlocal

rem Set your JAVA_HOME, M2_HOME (Maven 2 or 3), and MAVEN_HOME (Maven 3) paths
set JAVA_HOME=C:\Java\jdk-17.0.7
set M2_HOME=C:\Maven\apache-maven-3.6.3
set MAVEN_HOME=C:\Maven\apache-maven-3.6.3

rem Append Maven bin directory to the system PATH
set PATH=%M2_HOME%\bin;%MAVEN_HOME%\bin;%PATH%

rem Execute Maven clean install
%M2_HOME%/bin/mvn clean install

endlocal



rem /Users/fritz/java/jdk-17.0.1