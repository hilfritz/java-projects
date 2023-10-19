#!/bin/bash

# Specify the directory you want to change to
#DOCKER_HOME="/Users/fritz/.docker/bin"
DOCKER_HOME="/Applications/Docker.app/Contents/Resources/bin/"
$DOCKER_HOME/docker run -p 15672:15672 -p 5672:5672 --name app_queue rabbitmq:3.12.6-management


