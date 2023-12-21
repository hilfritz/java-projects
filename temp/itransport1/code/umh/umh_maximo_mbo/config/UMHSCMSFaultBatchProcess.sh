#! /bin/sh

/usr/java131/bin/java -classpath build/mbo.jar:lib/classes12_10203.jar:lib/jakarta-regexp-1.5.jar:log4j-1.2.16.jar:xml.jar -Dlog4j.configuration=file:SCMSFaultBatchProcessLog4j.properties -Dlog4j.debug=true SCMSFaultBatchProcess
