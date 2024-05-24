@echo off
set MAVEN=C:\Maven\apache-maven-3.0.2\bin\mvn
rem set MAVEN=C:\Maven\apache-maven-3.9.2\bin\mvn
rem set JAVA_HOME=C:\Java\jdk-17.0.7
rem set JAVA_HOME=C:\Java\jdk-11.0.18
set JAVA_HOME=C:\Java\jdk1.8.0_121

rem DELETE UNNECESSARY LOGS
set "folder_to_delete=logs"
if exist "%folder_to_delete%" (
    echo Deleting folder: %folder_to_delete%
    rem rmdir /s /q "%folder_to_delete%"
    echo Folder deleted successfully.
) else (
    echo Folder not found: %folder_to_delete%

)
echo Proceeding . . .
mkdir %folder_to_delete%
if exist "%folder_to_delete%" (
    echo Folder created successfully.
)


%MAVEN% clean install

timeout 5 > NUL