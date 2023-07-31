## unix - path delimitor = /
PATH_DELIMITOR=/
JAVA_HOME=/usr/local/Cellar/openjdk/17.0.2/libexec/openjdk.jdk/Contents/Home
##JAVA_HOME=/Users/fritz/java/jdk-17.0.1
##JAVA_HOME=/Users/fritz/java/jre1.8.0_311
## Assigning to executable
JAVA_EXECUTABLE="$JAVA_HOME""$PATH_DELIMITOR"bin"$PATH_DELIMITOR"java


#UNIX -   delimitor = :
#WIN -   delimitor = ;
DELIMITOR=:

APP_FOLDER=$PWD
## Allocate all required folder and config files
#JAR_FOLDER="$APP_FOLDER""$PATH_DELIMITOR"jar
JAR_FOLDER="$APP_FOLDER"
LIB_FOLDER="$APP_FOLDER""$PATH_DELIMITOR"lib
CONFIG_FOLDER="$APP_FOLDER""$PATH_DELIMITOR"data
LOG_FOLDER="$APP_FOLDER""$PATH_DELIMITOR"log

LOG_FILE_NAME=app.log
LOG_FOLDER=log

APPLICATION_CONFIG="$CONFIG_FOLDER""$PATH_DELIMITOR"app.properties
#LOG4J_CONFIG="$CONFIG_FOLDER""$PATH_DELIMITOR"neaintf.properties
LOG4J_CONFIG="$CONFIG_FOLDER""$PATH_DELIMITOR"log4j2.xml


MAIN_CLASS=com.hilfritz.Main


## Include all the required jar files
CLASSPATH="$JAR_FOLDER""$PATH_DELIMITOR"run.jar

CLASSPATH="$CLASSPATH""$DELIMITOR""$LIB_FOLDER""$PATH_DELIMITOR"log4j-core-2.16.0.jar
CLASSPATH="$CLASSPATH""$DELIMITOR""$LIB_FOLDER""$PATH_DELIMITOR"log4j-api-2.16.0.jar
CLASSPATH="$CLASSPATH""$DELIMITOR""$LIB_FOLDER""$PATH_DELIMITOR"log4j-1.2-api-2.16.0.jar

#echo CLASSPATH is ["CLASSPATH"]
#echo CLASSPATH is $CLASSPATH

## Indentify all the JVM Properties
JVM_PROPERTIES=
#JVM_PROPERTIES="$JVM_PROPERTIES -Dlog4j.configuration=file:///$LOG4J_CONFIG"
JVM_PROPERTIES="$JVM_PROPERTIES -Dlog4j.configurationFile=file:///$LOG4J_CONFIG"
JVM_PROPERTIES="$JVM_PROPERTIES -Dlog4j.file=""$LOG_FOLDER""$PATH_DELIMITOR""$LOG_FILE_NAME"
JVM_PROPERTIES="$JVM_PROPERTIES -Dapp_config=$APPLICATION_CONFIG"







##echo $JAVA_EXECUTABLE
##echo $CLASSPATH
##echo $JVM_PROPERTIES
##echo $MAIN_CLASS


##java -classpath jar/run.jar:lib/log4j-1.2-api-2.16.0.jar:lib/log4j-api-2.16.0.jar:lib/log4j-core-2.16.0.jar com.hilfritz.Main
$JAVA_EXECUTABLE $JVM_PROPERTIES -classpath $CLASSPATH $MAIN_CLASS