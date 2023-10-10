#!/bin/bash
export JAVA_HOME=/Users/fritz/java/jdk-17.0.8.jdk/Contents/Home
JAR_FILE="target/server-0.0.1-SNAPSHOT.jar"
MAIN_CLASS="om.rtz.server.ServerApplication"
PROPERTY_FILE="config/application.properties"
BROKER_PROPERTY_FILE="config/broker.properties"

$JAVA_HOME/bin/java -Dconfig.file="$PROPERTY_FILE" -DBROKER.config.file="$BROKER_PROPERTY_FILE" -jar "$JAR_FILE"  "$MAIN_CLASS"