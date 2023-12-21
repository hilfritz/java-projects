@echo off
PROMPT ADT-$P$G

set JAVA_HOME=d:\apps\jdk13
set TOMCAT_HOME=D:\apps\jakarta-tomcat-3.2.3
set JSPADMIN_HOME=E:\applications\mgmtconsole

set PATH=c:\;%JAVA_HOME%\bin
set JAVA_CLASSPATH=%JAVA_HOME%\lib\dt.jar;%JAVA_HOME%\lib\tools.jar;%JAVA_HOME%\jre\lib\rt.jar
set JSPADMIN_CLASSPATH=%JSPADMIN_HOME%\WEB-INF;%JSPADMIN_HOME%\WEB-INF\lib\i18n.jar;%JSPADMIN_HOME%\WEB-INF\lib\xerces.jar;%TOMCAT_HOME%\lib\servlet.jar

set CLASSPATH=.;%JSPADMIN_CLASSPATH%;%JAVA_CLASSPATH%;