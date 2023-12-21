#! /bin/sh

/usr/java131/bin/java -classpath .:build/mbo.jar:lib/classes12_10203.jar:lib/commons-codec-1.3.jar:log4j-1.2.16.jar:xml.jar -Dlog4j.configuration=file:UMHMAXIMOProcess2Log4j.properties -Dlog4j.debug=true UMHMAXIMOProcess2
