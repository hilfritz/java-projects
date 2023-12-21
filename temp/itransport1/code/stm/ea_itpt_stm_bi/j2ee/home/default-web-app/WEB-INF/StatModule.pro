#Oracle database connection
#Oracle tns name for operational database
#ORACLE_OPE_TNS_NAME=ITTESTDB

ORACLE_DRIVER=oracle.jdbc.driver.OracleDriver
#ORACLE_URL=jdbc:oracle:thin:@136.10.1.142:1521:ithisdb2
#ORACLE_URL=jdbc:oracle:thin:@10.180.8.54:1521:itrhis
#ORACLE_GIS_URL=jdbc:oracle:thin:@10.180.8.54:1521:itrdev
ORACLE_URL=jdbc:oracle:thin:@10.66.1.190:1521:devhis
ORACLE_GIS_URL=jdbc:oracle:thin:@10.66.1.190:1521:opedev
#ORACLE_URL=jdbc:oracle:oci8:@ithisdb
#ORACLE_URL=jdbc:oracle:thin:@ithisdb
#ORACLE_DBO_USERNAME=dbo
#ORACLE_DBO_PASSWORD=jurong
ORACLE_DBO_USERNAME=dbo
ORACLE_DBO_PASSWORD=dbo
ORACLE_GISUSR_USERNAME=gisdbo
ORACLE_GISUSR_PASSWORD=gisdbo
#WEBSERVER_IPADDRESS=http://10.180.8.141/j2ee/itransport/
WEBSERVER_IPADDRESS=http://stm.itransport/j2ee/itransport/
WEBSESSION_TOUT=1200
GLIDE_UPLOAD_SERVER_DIRECTOR=/usr/oracle/bi/j2ee/home/default-web-app/itransport/upload/glide/
MANUALCOUNT_UPLOAD_SERVER_DIRECTOR=/usr/oracle/bi/j2ee/home/default-web-app/itransport/upload/tm/Manual_Count/

#Added by Liu Dong Shan on 31-Aug-04
#ServerUpAutoLocalDir = /usr/oracle/bi/j2ee/home/default-web-app/itransport/upload/tm/Auto_Count/
#ServerUpManualLocalDir = /usr/oracle/bi/j2ee/home/default-web-app/itransport/upload/tm/Manual_Count/
#ServerUpTravelLocalDir = /usr/oracle/bi/j2ee/home/default-web-app/itransport/upload/tm/Travel_Time/
#ServerUpGISLocalDir = /usr/oracle/bi/j2ee/home/default-web-app/itransport/upload/tm/gis/

ServerUpAutoLocalDir = C:\\oracle\\bi\\j2ee\\home\\default-web-app\\itransport\\upload\\tm\\Auto_Count\\
ServerUpManualLocalDir = C:\\oracle\\bi\\j2ee\\home\\default-web-app\\itransport\\upload\\tm\\Manual_Count\\
ServerUpTravelLocalDir = C:\\oracle\\bi\\j2ee\\home\\default-web-app\\itransport\\upload\tm\\Travel_Time\\
ServerUpGISLocalDir = C:\\oracle\\bi\j2ee\\home\\default-web-app\\itransport\\upload\\tm\\gis\\

