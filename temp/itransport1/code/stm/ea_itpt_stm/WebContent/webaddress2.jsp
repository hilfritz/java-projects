<%-- 
    Document    : Webaddress.jsp
    Created     : Feb 8, 2012, 10:46:05 AM
    History     : 

    Date           User        Comments
    15/05/2012      HT         Configure the web address to enable 
                                the development and production switching
--%>


<%
    /**************************************************************************
     *                      WEB VAR ADDRESS PAGE
     *  
     * DESCRIPTION: TO INITIALIZE THE DEFINITION OF THE WEB ADDRESSS
     *  
     **************************************************************************/
     
     String getScriptSettings = request.getParameter("isScriptIncluded");

    /* Checking if development platform */
    boolean isPlatformDevelopment = true;

    /* Web Platform Selection */
    boolean isPlatformWindows = true;

    /* Session time out */
    int SESSIONTIMEOUT = 20;

    /********* WEB ADDRESS *********/
    
    /* Web address for overall statistical module application (jsp) files */
    String STATweb      = "http://stm.itransport/j2ee/ISM/";

    /* REPORT DIRECTORIES */   
    String ReportsDir = STATweb + "Reports2/";
        
    String EMASDir = ReportsDir + "EMAS/";
    
    String AdminDir = ReportsDir + "Admin/";
    
    String GlideDir = ReportsDir + "Glide/";
    
    String EMASArterialDir = ReportsDir + "EA/";
    
    String RawDataDir = ReportsDir + "RawData/";
    
    String OtherDir = ReportsDir + "OtherReports/";
       
    String RoadSafetyDir = ReportsDir + "RoadSafety/";       
    
    String TransportPlanningDir = ReportsDir + "TransportPlanning/";
    
    String TrafficManagementDir = ReportsDir + "TrafficManagement/";
    
    /* OTHER DIRECTORIES */      
    String UploadDir = STATweb + "UploadFunction/Upload/";
        
    String RouteEditDir = STATweb + "RouteEditing/Route/";
    
    String AdminFunctionsDir = STATweb + "AdminFunction/Admin/";
            
    String ReportConfigDir = STATweb + "ReportConfiguration/Config/";
       
    /* Login link for the Statistical Module */
    String ISMLoginLink = STATweb + "StatLogon";
       
    /* LogOff link for the Statistical Module */
    String ISMLogOffLink = STATweb + "StatLogoff";
    
    /* Web address for uploading Manual Count data */
    String UpLoadManualWeb  = STATweb + "UploadFunction/Upload/upload/tm/Manual_Count/";  
    
    /* Web address for uploading Auto Count data */
    String UpLoadAutoWeb = STATweb + "UploadFunction/Upload/upload/tm/Auto_Count/";
    
    /* Web address for GIS highlightlinks map */
    //String STMGISweb    = "http://stmmap.itransport/stmgis/";
    String STMGISweb    = "http://stmmap.itransport/servlets-examples/stmgis/";

    /* Web address for servlet (java & classes) files */
    String CLASSweb     = "http://stm.itransport/j2ee/servlet/";

    /* Web addres for View GIS map */
    String GISweb       = "http://stmmap.itransport/website/STMMap/";

    /* Web address for images used in the web application */
    String IMAGEweb     = STATweb + "images/";

    /* Web address for calling discoverer plus */
    String DISCOVERweb  = "http://stm.itransport/discoverer/plus";

    /* Web address for calling REPORTS files (rdf) */  
    String REPORTweb    = "http://stm.itransport/reports/rwservlet";
    
    String REPJSPweb    = "http://stm.itransport/reports/testing/";
    
    /* Web address for downloading data from GIS */
    String DownloadGisWeb = STATweb + "download/tm/gis/";
        
        
    /********* WEB ORACLE AUTHENTICATION *********/
    
    /* Authentication details to generate reports */
    /*String DBuserid = "dbo/dbo%40ithisdb";*/
    String DBuserid = "stmapp/stmapp_password_321_hist%40ithisdb";


    String REPORTdesformat = "delimiteddata";

    String REPORTmimetype  = "application/vnd-excel";

    String Key1 = "dbconn1";    

    String Key2 = "dbconn2";    
    
    String Key3 = "dbconn3";    

    /* Special db userid & passsword */
    String OVDBuserid = "ovdb/admin%40ovdb";


    
    /********* LOCAL ADDRESS *********/
    
        /* Local server files directory */
        String SERVERdir    = "/usr/oracle/bi/j2ee/home/default-web-app/ISM/";

        /* Uploading glide files directory */
        String ServerUpGlideLocalDir = "/usr/oracle/bi/j2ee/home/default-web-app/ISM/UploadFunction/Upload/upload/glide/";
        String ServerUpGlideDir = "/ISM/UploadFunction/Upload/upload/glide/";


        /* uploading tm AUTO COUNT files directory */
        String ServerUpAutoLocalDir = "/usr/oracle/bi/j2ee/home/default-web-app/ISM/UploadFunction/Upload/upload/tm/Auto_Count/";
        String ServerUpAutoDir = "/ISM/UploadFunction/Upload/upload/tm/Auto_Count/";

        // uploading tm MANUAL COUNT files directory
        String ServerUpManualLocalDir = "/usr/oracle/bi/j2ee/home/default-web-app/ISM/UploadFunction/Upload/upload/tm/Manual_Count/";
        String ServerUpManualDir= "/ISM/UploadFunction/Upload/upload/tm/Manual_Count/"; 


        // uploading tm TRAVEL TIME files directory
        String ServerUpTravelLocalDir = "/usr/oracle/bi/j2ee/home/default-web-app/ISM/UploadFunction/Upload/upload/tm/Travel_Time/";
        String ServerUpTravelDir= "/ISM/UploadFunction/Upload/upload/tm/Travel_Time/";

        // uploading gis files directory
        String ServerUpGisLocalDir = "/usr/oracle/bi/j2ee/home/default-web-app/ISM/UploadFunction/Upload/upload/tm/gis/";
        String ServerUpGisDir = "/ISM/UploadFunction/Upload/upload/tm/gis/";

        String ServerDwGisLocalDir = "/usr/oracle/bi/j2ee/home/default-web-app/ISM/download/tm/gis/";

%>
