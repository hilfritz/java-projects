@echo off
set MAVEN=C:\Maven\apache-maven-3.9.2\bin\mvn
set JAVA_HOME=C:\Java\jdk-17.0.7

rem DELETE UNNECESSARY LOGS
set "folder_to_delete=logs"
if exist "%folder_to_delete%" (
    echo Deleting folder: %folder_to_delete%
    rmdir /s /q "%folder_to_delete%"
    echo Folder deleted successfully.
) else (
    echo Folder not found: %folder_to_delete%
)

%MAVEN% clean install

timeout 5 > NUL

rem DELETE UNNECESSARY LOGS
set "folder_to_delete=logs"
if exist "%folder_to_delete%" (
    echo Deleting folder: %folder_to_delete%
    rmdir /s /q "%folder_to_delete%"
    echo Folder deleted successfully.
) else (
    echo Folder not found: %folder_to_delete%
)