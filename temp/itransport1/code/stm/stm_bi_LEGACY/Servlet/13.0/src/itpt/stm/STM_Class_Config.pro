#################################
#	CONFIGURATION REFERENCE		#
#	 MODIFIED 11-MAY-2012		#
#################################


ORACLE_DRIVER=oracle.jdbc.driver.OracleDriver
ORACLE_URL=jdbc:oracle:thin:@10.180.8.54:1521:itrhis

ORACLE_DBO_USERNAME=dbo
ORACLE_DBO_PASSWORD=dbo

ORACLE_GISUSR_USERNAME=gisdbo
ORACLE_GISUSR_PASSWORD=gisdbo

WEBSESSION_TOUT=1200
WEBSERVER_IPADDRESS=http://stm.itransport/j2ee/ISM/

GLIDE_UPLOAD_SERVER_DIRECTOR=/usr/oracle/bi/j2ee/home/default-web-app/ISM/upload/glide/
MANUALCOUNT_UPLOAD_SERVER_DIRECTOR=/usr/oracle/bi/j2ee/home/default-web-app/ISM/upload/tm/Manual_Count/

ServerUpAutoLocalDir = /usr/oracle/bi/j2ee/home/default-web-app/ISM/upload/tm/Auto_Count/
ServerUpManualLocalDir = /usr/oracle/bi/j2ee/home/default-web-app/ISM/upload/tm/Manual_Count/
ServerUpTravelLocalDir = /usr/oracle/bi/j2ee/home/default-web-app/ISM/upload/tm/Travel_Time/
ServerUpGISLocalDir = /usr/oracle/bi/j2ee/home/default-web-app/ISM/upload/tm/gis/