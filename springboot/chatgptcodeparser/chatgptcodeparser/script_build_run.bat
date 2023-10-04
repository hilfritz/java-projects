@echo off
setlocal

rem Set your JAVA_HOME, M2_HOME (Maven 2 or 3), and MAVEN_HOME (Maven 3) paths
set JAVA_HOME=C:\Java\jdk-17.0.7
set M2_HOME=C:\Maven\apache-maven-3.6.3
set MAVEN_HOME=C:\Maven\apache-maven-3.6.3

rem Append Maven bin directory to the system PATH
set PATH=%M2_HOME%\bin;%MAVEN_HOME%\bin;%PATH%

rem Set the JAR file name and location
set JAR_FILE=target/chatgptcodeparser-0.0.1-SNAPSHOT.jar

rem Set the main class and property file
set MAIN_CLASS=com.rtz.chatgptcodeparser.ChatgptcodeparserApplication
set PROPERTY_FILE=config/application.properties
rem set PROPERTY_FILE=config/receiver-application.properties

rem Run the JAR file with the specified main class and property file
%M2_HOME%/bin/mvn clean install

%JAVA_HOME%/bin/java -jar %JAR_FILE% -Dconfig.file=%PROPERTY_FILE% %MAIN_CLASS%


endlocal