#!/bin/bash

# Set your JAVA_HOME, M2_HOME (Maven 2 or 3), and MAVEN_HOME (Maven 3) paths
export JAVA_HOME=/Users/fritz/java/jdk-17.0.8.jdk/Contents/Home
# Set the JAR file name and location
JAR_FILE="target/rbmq-0.0.1-SNAPSHOT.jar"

# Set the main class and property file
MAIN_CLASS="com.rtz.rbmq.RbmqApplication"
PROPERTY_FILE="/config/application.properties"
# PROPERTY_FILE="config/receiver-application.properties"

# Run the JAR file with the specified main class and property file
$JAVA_HOME/bin/java -jar "$JAR_FILE" -Dconfig.file="$PROPERTY_FILE" "$MAIN_CLASS"