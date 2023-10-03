#!/bin/bash

# Set your JAVA_HOME, M2_HOME (Maven 2 or 3), and MAVEN_HOME (Maven 3) paths
export JAVA_HOME=/Users/fritz/java/jdk-17.0.8.jdk/Contents/Home
export M2_HOME=/Users/fritz/Maven/apache-maven-3.9.4
export MAVEN_HOME=/Users/fritz/Maven/apache-maven-3.9.4

# Append Maven bin directory to the system PATH
export PATH="$M2_HOME/bin:$MAVEN_HOME/bin:$PATH"

# Execute Maven clean install
#mvn clean install
#echo $MAVEN_HOME/bin/mvn clean install
#/Users/fritz/Maven/apache-maven-3.9.4/bin/mvn clean install
$M2_HOME/bin/mvn clean install