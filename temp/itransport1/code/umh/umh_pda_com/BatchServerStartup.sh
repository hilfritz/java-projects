#!/bin/sh

JAVA_HOME="/usr/java131"

"${JAVA_HOME}/bin/java" -Xms256m -Xmx1024m -Xmine1m -Xminf0.5 -Xmaxf0.8 -verbose:gc -classpath "lib/httpcore-4.0.1.jar:lib/httpclient-4.0.3.jar:lib/backport-util-concurrent.jar:lib/hibernate3.jar:lib/classes12.jar:lib/dom4j-1.6.1.jar:lib/commons-logging-1.1.1.jar:lib/commons-collections-3.2.jar:lib/commons-configuration-1.5.jar:lib/commons-lang-2.3.jar:lib/jakarta-regexp-1.5.jar:lib/jta.jar:lib/sax.jar:lib/crimson.jar:lib/ehcache-1.1.jar:lib/cglib-2.1.jar:lib/asm.jar:lib/json-lib-2.3-jdk13.jar:lib/ezmorph-1.0.6.jar:lib/commons-beanutils.jar:lib/commons-codec-1.3.jar:lib/jakarta-oro-2.0.8.jar:lib/uuid-2.1.5.jar:lib/log4j-1.2.15.jar:lib/antlr-2.7.5H3.jar:lib/mbo.jar:lib/c3p0-0.8.5.2.jar:UMHServer.jar:." -Dconfig.file=config.properties -Dlog4j.configuration=file:BatchServerLog4j.properties -Dlog4j.debug=true -Dorg.xml.sax.driver=org.apache.crimson.parser.XMLReaderImpl umh.pda.UMHBatchServer 8005
