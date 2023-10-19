rem docker run -p 15672:15672 -p 5672:5672 --name app_queue rabbitmq:3.12.6-management
@echo off
docker ps -a | findstr /c:"app_queue" >nul

rem CHECK IF CONTAINER ALREADY EXIST
if errorlevel 1 (
    rem CREATE CONTAINER AND RUN
    docker run -d -p 15672:15672 -p 5672:5672 --name app_queue rabbitmq:3.12.6-management
) else (
    rem RUN EXISTING CONTAINE
    echo "app_queue" container already exists, starting container ...
    docker start app_queue
)

