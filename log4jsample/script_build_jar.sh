##jar -cf jar/run.jar -C bin . #-C indicates the compiled files














PATH_DELIMITOR=/
#UNIX -   delimitor = :
#WIN -   delimitor = ;
DELIMITOR=:

JAVA_HOME=/usr/local/Cellar/openjdk/17.0.2/libexec/openjdk.jdk/Contents/Home
JAVA_EXECUTABLE="$JAVA_HOME""$PATH_DELIMITOR"bin"$PATH_DELIMITOR"java
JAR_EXECUTABLE="$JAVA_HOME""$PATH_DELIMITOR"bin"$PATH_DELIMITOR"jar

JAR_NAME=run.jar
APP_FOLDER=$PWD
BIN_FOLDER="$APP_FOLDER""$PATH_DELIMITOR"bin

$JAR_EXECUTABLE -cf $JAR_NAME  -C $BIN_FOLDER .