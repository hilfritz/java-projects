#!/bin/bash
export JAVA_HOME=/Users/fritz/java/jdk-17.0.8.jdk/Contents/Home
export M2_HOME=/Users/fritz/Maven/apache-maven-3.9.4
export MAVEN_HOME=/Users/fritz/Maven/apache-maven-3.9.4
$M2_HOME/bin/mvn clean install
JAR_FILE="target/rbmq-0.0.1-SNAPSHOT.jar"
MAIN_CLASS="com.rtz.rbmq.RbmqApplication"
PROPERTY_FILE="/config/application.properties"
$JAVA_HOME/bin/java -jar "$JAR_FILE" -Dconfig.file="$PROPERTY_FILE" "$MAIN_CLASS"