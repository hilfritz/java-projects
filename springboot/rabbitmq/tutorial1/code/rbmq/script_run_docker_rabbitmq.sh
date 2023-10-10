#!/bin/bash

# Specify the directory you want to change to
DOCKER_HOME="/Users/fritz/.docker/bin"

$DOCKER_HOME/bin/docker run -p 15672:15672 -p 5672:5672 --name RTZrabbitmqtut1 rabbitmq:3.12.6-management
