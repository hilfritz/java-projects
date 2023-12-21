<%
    /**************************************************************************
     *                      WEB VAR ADDRESS PAGE
     *  
     * DESCRIPTION: TO VARIABLE INITIALIZE THE DEFINITION OF THE WEB ADDRESSS
     *  
     **************************************************************************/

    /* Session time out */
    int SESSIONTIMEOUT = 20;

    /********* WEB ADDRESS *********/
    
    /* Web address for overall statistical module application (jsp) files */
    String STATweb      = "http://stm.itransport/j2ee/itransport/STM/";

    /* Web Address Per Module */
    String EAReport = STATweb + "EA_Report/";
    String EMASReport = STATweb + "EMAS_Report/";
    String ITPTReport = STATweb + "ITPT_Report/";
    String RoadSafetyReport = STATweb + "RD_SFTY_Report/";
    String TMReport = STATweb + "TM_Report/";
    // String D00002tp = STATweb + "D00002tp/"; <-- To reconfigured
    
    /* Web address for GIS highlightlinks map */
    String STMGISweb    = "http://136.10.1.232/stmgis/";

    /* Web address for servlet (java & classes) files */
    String CLASSweb     = "http://stm.itransport/j2ee/servlet/";

    /* Web addres for View GIS map */
    String GISweb       = "http://ophir-mapsvr/website/STMMap/";

    /* Web address for images used in the web application */
    String IMAGEweb     = "http://stm.itransport/j2ee/itransport/STM/images/";

    /* Web address for calling discoverer plus */
    String DISCOVERweb  = "http://stm.itransport/discoverer/plus";

    /* Web address for calling REPORTS files (rdf) */  
    String REPORTweb    = "http://stm.itransport/reports/rwservlet";
    
    String REPJSPweb    = "http://stm.itransport/reports/";
    
    /* Web address for uploading Manual Count data */
    String UpLoadManualWeb  = "http://stm.itransport/j2ee/itransport/STM/upload/tm/Manual_Count/";  
    
    /* Web address for uploading Auto Count data */
    String UpLoadAutoWeb = "http://stm.itransport/j2ee/itransport/STM/upload/tm/Auto_Count/";
    
    /* Web address for downloading data from GIS */
    String DownloadGisWeb = STATweb + "download/tm/gis/";
        
        
    /********* WEB ORACLE AUTHENTICATION *********/
    
    /* Authentication details to generate reports */
    String DBuserid = "statapp/statapp_05%40ithisdb";
    
    String REPORTdesformat = "delimiteddata";
    
    String REPORTmimetype  = "application/vnd-excel";
    
    String Key1 = "dbconn1";    
    
    String Key2 = "dbconn2";    

    /* Special db userid & passsword */
    String OVDBuserid = "ovdb/admin%40ovdb";

    
    /********* LOCAL ADDRESS *********/
                    
    /* Local server files directory */
    String SERVERdir    = "C:\\oracle\\bi\\j2ee\\itransport\\STM\\";
          
    /* Home Directory */
    String homeDir = "C:\\oracle\\bi\\j2ee\\home\\";
    
    /* Uploading glide files directory */
    String ServerUpGlideLocalDir = homeDir + "default-web-app\\itransport\\STM\\upload\\glide\\";
    String ServerUpGlideDir = "\\itransport\\STM\\upload\\glide\\";

    
    /* uploading tm AUTO COUNT files directory */
    String ServerUpAutoLocalDir = homeDir + "default-web-app\\itransport\\STM\\upload\\tm\\Auto_Count\\";
    String ServerUpAutoDir = "\\itransport\\STM\\upload\\tm\\Auto_Count\\";
    
 
    
    // uploading tm MANUAL COUNT files directory
    String ServerUpManualLocalDir = homeDir+"default-web-app\\itransport\\STM\\upload\\tm\\Manual_Count\\";
    String ServerUpManualDir= "\\itransport\\STM\\upload\\tm\\Manual_Count\\"; 
        

    // uploading tm TRAVEL TIME files directory
    String ServerUpTravelLocalDir = homeDir + "default-web-app\\itransport\\STM\\upload\\tm\\Travel_Time\\";
    String ServerUpTravelDir= "\\itransport\\STM\\upload\\tm\\Travel_Time\\";

    // uploading gis files directory
    String ServerUpGisLocalDir = homeDir + "default-web-app\\itransport\\STM\\upload\\tm\\gis\\";
    String ServerUpGisDir = "\\itransport\\STM\\upload\\tm\\gis\\";

    String ServerDwGisLocalDir = homeDir + "default-web-app\\itransport\\STM\\download\\tm\\gis\\";

%>

<%@ include file="webscripts.jsp"%>