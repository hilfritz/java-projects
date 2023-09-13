@echo off

rem C:/Java/jdk1.8.0_121/bin/java target/sqlext-0.0.1-SNAPSHOT.jar com.rtz.sqlext.SqlextApplication /config/application.properties
rem C:/Java/jdk1.8.0_121/bin/java -jar target/sqlext-0.0.1-SNAPSHOT.jar com.rtz.sqlext.SqlextApplication config/application.properties
C:\Java\jdk-17.0.7\bin\java -jar -Dspring.config.name=appconfig -Dspring.config.location=./config/application.properties target/vert-0.0.1-SNAPSHOT.jar com.fritz.vert.VertApplication config/application.properties

rem C:\Java\jdk-17.0.7\bin\java -cp "lib/vertica-jdbc-23.3.0-0.jar;vert-0.0.1-SNAPSHOT.jar" com.fritz.vert.VertApplication config/application.properties
rem C:\Java\jdk-17.0.7\bin\java -cp vert-0.0.1-SNAPSHOT.jar com.fritz.vert.VertApplication config/application.properties