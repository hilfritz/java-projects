#!/bin/sh

JAVA_HOME="/usr/java131"

"${JAVA_HOME}/bin/java" -Xms128m -Xmx1024m -Xss256k -classpath "lib/httpcore-4.0.1.jar:lib/httpclient-4.0.3.jar:lib/backport-util-concurrent.jar:lib/commons-logging-1.1.1.jar:lib/commons-collections-3.2.jar:lib/commons-configuration-1.5.jar:lib/commons-lang-2.3.jar:lib/jakarta-regexp-1.5.jar:lib/commons-beanutils.jar:lib/commons-codec-1.3.jar:lib/log4j-1.2.15.jar:lib/antlr-2.7.5H3.jar:lib/mbo.jar:UMHProxyServer.jar:." -Dconfig.file=config.properties -Dlog4j.configuration=file:UMHProxyServerLog4j.properties -Dlog4j.debug=true umh.pda.UMHProxyServer 8011
