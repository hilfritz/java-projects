<%-- 
    Document    : StatisticalModule.jsp
    Created     : Feb 8, 2012, 10:46:05 AM
    Author      : Harvy Torres
    Description : After login page, this page handles the 
                  mainframe of the Statistical Module.
    History     : 

    Date           User         Comments
    14.05.2012      HT          Initialization. This will be the main page for the STM.
    15.05.2012      HT          Modify the to refer to one Main Frame Handler (ISMMainFrame.jsp).
    29.06.2012      HT          Re-created the display of page

--%>

<%@ include file="websession.jsp"%>
 
<%
    List adminFuncList = sessionUtil.getAdminFunction();

    boolean hasDiscovererAccess = sessionUtil.checkIsDiscovererUser();

    List reportList = sessionUtil.getFunctionType(FunctionTypeCode.REPORT.getKey());

    List gisMapList = sessionUtil.getFunctionType(FunctionTypeCode.VIEW_GIS_MAP.getKey());

    List uploadDownloadList = sessionUtil.getFunctionType(FunctionTypeCode.UPLOAD_DOWNLOAD.getKey());

    List reportConfigList = sessionUtil.getFunctionType(FunctionTypeCode.REPORT_CONFIG.getKey());

    List routeEditingList = sessionUtil.getFunctionType(FunctionTypeCode.ROUTE_EDITING.getKey());
   
    Map mapEAReport = new HashMap();

    Map mapTMReport = new HashMap();

    Map mapTPReport = new HashMap();

    Map mapRSReport = new HashMap();

    Map mapITPTReport = new HashMap();

    Map mapEMASReport = new HashMap();

    Map mapGLIDEReport = new HashMap();

    Map mapADMINReport = new HashMap();

    Map mapOTHERReport = new HashMap();

    //Object[] allMapObjTitle = {"ITSC - EMAS ARTERIAL", "TRAFFIC MANAGEMENT", "TRANSPORT PLANNING", 
    //                            "ROAD SAFETY", "I-TRANSPORT", "ITSC - EMAS", "ITSC - GLIDE", "ADMIN", "OTHER REPORTS"};
    Object[] allMapObjTitle = {"ITSC - EMAS", "ITSC - EMAS ARTERIAL", "ITSC - GLIDE", "I-TRANSPORT", "TRANSPORT PLANNING", "TRAFFIC MANAGEMENT", "ROAD SAFETY", "ADMIN", "OTHER REPORTS"};

%>

<html>

    <head>
        
        <title>i-Transport Statistical Module</title>

        <%@ include file="webspecifics.jsp"%>

        <link rel="stylesheet" href="css/head.css" type="text/css">

	<script type="text/javascript" src="js/jquery.positionBy.js"></script>
        
	<script type="text/javascript" src="js/jquery.bgiframe.js"></script>
        
	<script type="text/javascript" src="js/jquery.jdMenu.js"></script>
        
        <style type="text/css">
            body{
                overflow: hidden;
            }
            
            ul.jd_menu, 
            ul.jd_menu_vertical {
                position:relative;
                display:block;
                margin: 0px;
                padding: 0px;
                list-style-type: none;
            }
            
            ul.jd_menu ul,
            ul.jd_menu_vertical ul {
                margin:0;
                padding:0;
                list-style-type:none;
                width:auto;
                display: none;
            }
            ul.jd_menu li {
                float: left;
            }
            ul.jd_menu_vertical {
                width: 300px;
            }
            ul.jd_menu_vertical li {
                float: none;
            }

            /* -- Sub-Menus -- */
            ul.jd_menu ul,
            ul.jd_menu_vertical ul {
                position: absolute;
                display: none;
                list-style-type: none;
                margin: 0px;
                padding: 0px;
                z-index: 10000;
            }
            
            ul.jd_menu ul li,
            ul.jd_menu_vertical ul li {
                display:block;
                float: none;
                margin: 0px;
            }

            ul.jd_menu{
                background-color: #fff;
                height: 20px;
            }
            
            ul.jd_menu_vertical,
            ul.jd_menu_vertical ul,
            ul.jd_menu ul {
                background-color: #e6e6e6;
                border: 1px solid #036;
                border-top: 1px solid #036;
                border-left: 1px solid #036;
                height: 20px;
            }
            
            ul.jd_menu_vertical {
                height: auto;
            }
            ul.jd_menu ul {
                height: auto;
            }
            * html ul.jd_menu ul {
                width: 1%;
            }
            ul.jd_menu li {
                font-family: sans-serif;
                font-size: 12px;
                color: #2e4057;

                line-height: 14px;

                margin: 0px;
                padding: 4px 7px 3px 7px;
                height: 13px;

                cursor: pointer;
                white-space: nowrap;
            }
            ul.jd_menu li li {
                width: 320px;
            }
            ul.jd_menu li a {
                color: #2e4057;
                text-decoration: none;
            }

            ul.jd_menu li.jdm_hover,
            ul.jd_menu li.jdm_active {
                background-color:  #fff;
                color: #2e4057;
                padding: 3px 6px 2px 6px;
                
                border: 1px solid #2e4057;
                border-left: 1px solid #2e4057;
                border-top: 1px solid #2e4057;
            }

            #footer{
                position: relative;
                bottom:0;
                width: 100%;
                height: 50px;
                clear: both;
            } 
        </style>
        
        <script language="javascript">   
            idleTime = 0;

	     /*$(window).bind('beforeunload', function(e){
              var e = e || window.event;
              e.preventDefault();
              e.stopImmediatePropagation();
              e.stopPropagation();

              if(e) {
               e.returnValue = "";
               top.document.location = "http://stm.itransport/j2ee/ISM/StatLogoff"; //<%=ISMLogOffLink%>";
              }

 	     });*/

            $(document).ready(function(){
                setInterval("timerIncrement()", 1200000);
                
                $(this).mousemove(function (e){
                   idleTime = 0; 
                });
                
                $(this).keypress(function (e){
                   idleTime = 0; 
                });
                
            })
            
            function timerIncrement(){
                idleTime = idleTime + 1;
                if(idleTime > 19){
                    top.document.location = "http://stm.itransport/j2ee/ISM/displaymessage?err=SE";
                }
            }
            
            window.history.forward();
           
            function noBack(){
                window.history.forward();
            }
            
            $(function() {
                $( "#dialog:ui-dialog" ).dialog( "destroy" );

                $( "#dialog-confirm" ).dialog({
                        autoOpen: false,
                        resizable: false,
                        modal: true,
                        position: ['center', 'middle'],
                        closeOnEsc: true,
                        buttons: {
                                "Yes": function() {
                                        //top.document.location = "http://stm.itransport/j2ee/ISM/displaymessage?err=SE"; //<%=ISMLogOffLink%>";
                                        top.document.location = "http://stm.itransport/j2ee/ISM/StatLogoff"; //<%=ISMLogOffLink%>";
                                        $( this ).dialog( "close" );
                                },
                                "No": function() {
                                        $( this ).dialog( "close" );
                                }
                        }
                });

            });

            function setLogoutWindow(){
                $( "#dialog-confirm" ).dialog( "open", "position", "center");
            }
            
            function openGISWindow(){
                window.open("<%=STATweb%>"+"SetViewGISMap.jsp", 'newwindow', config='height=1024px, width=1280px, toolbar=no, scrollbar=no, resizable=yes, location=no, directories=no, status=no');
            }
        </script>

    </head>
    
    <body onload="noBack();" onpageshow="if (event.persisted) noBack();" link="#ffffff" vlink="#ffffff" alink="#ffffff">
        
        <%
            if (sessionUtil.checkValidSession())
            {
        %>
        

        <div style="width:1280px; height: 30px;">
            
            <ul class="jd_menu" style="vertical-align: bottom;">    
                <li class="accessible"><a href="http://stm.itransport/j2ee/ISM/StatisticalModule.jsp" target="_top"><img width="12px" height="12px" src="images/home.jpg"></a></li>
                <li class="accessible"><a href="http://stm.itransport/j2ee/ISM/StatisticalModule.jsp" class="accessible">Hi, <b><%= sessionUtil.getUser().getRealName() %>! </b><img src="images/down.gif"></a>
                    <ul>
                        <li class="accessible"><a href="<%=STATweb%>changepass" target="main">CHANGE PASSWORD</a></li>
                        <li class="accessible"><a href="javascript:setLogoutWindow()">LOGOUT</a></li>
                        <div id="dialog-confirm" title="Log Out Window" >
                            <span class="ui-icon ui-icon-alert" style="float:left; margin:0 7px 20px 0; overflow: hidden"></span>Do you really want to logout?
                        </div>
                    </ul>
                </li>

                
                <%if (!sessionUtil.checkIsSpecialUser()){
                        if ((gisMapList != null && gisMapList.size() > 0) && hasDiscovererAccess){%>
                            <li class="accessible"><a href="javascript:void(0);" class="accessible">MAP & DISCOVERER <img src="images/down.gif"></a>
                                <ul>
                                    <li class="accessible"><a href="javascript:openGISWindow()" target="_top">GIS MAP</a></li>
                                    <li class="accessible"><a href="<%=DISCOVERweb%>" target="main">DISCOVERER PLUS</a></li>
                                </ul>
                            </li>
                        <%}else if ((gisMapList != null && gisMapList.size() > 0) && !hasDiscovererAccess){%>
                            <li class="accessible"><a href="javascript:void(0);" class="accessible">MAP <img src="images/down.gif"></a>
                                <ul>
                                    <li class="accessible"><a href="javascript:openGISWindow()" target="_top">GIS MAP</a></li>
                                </ul>
                            </li>
                        <%}else if ((gisMapList == null && gisMapList.size() <= 0) && hasDiscovererAccess){%>
                            <li class="accessible"><a href="javascript:void(0);" class="accessible">DISCOVERER <img src="images/down.gif"></a>
                                <ul>
                                    <li class="accessible"><a href="<%=DISCOVERweb%>" target="main">DISCOVERER PLUS</a></li>
                                </ul>
                            </li>
                        <%}
                }else{%>
                    <li class="accessible"><a href="javascript:void(0);" class="accessible">MAP & DISCOVERER <img src="images/down.gif"></a>
                        <ul>
                            <li class="accessible"><a href="javascript:openGISWindow()" target="_top">GIS MAP</a></li>
                            <li class="accessible"><a href="<%=DISCOVERweb%>" target="main">DISCOVERER PLUS</a></li>
                        </ul>
                    </li>
                <%}%>

                <%
                if (!sessionUtil.checkIsSpecialUser()) 
                {
                    if (reportList != null && reportList.size() > 0)
                    {
                    %>
                    <li class="accessible"><a href="javascript:void(0);" class="accessible">REPORTS LISTING <img src="images/down.gif"></a>
                        <% for (Iterator itr = reportList.iterator(); itr.hasNext(); )
                        {
                            StatFunc statFunc = (StatFunc) itr.next();

                            if (statFunc.getFuncSubType() == null){

                            } else {


                                if (!"Y".equalsIgnoreCase(statFunc.getIsMenuDisplayable()))
                                    continue;

                                String getFunctionName = (String)statFunc.getFuncName();

                                if(getFunctionName.equals("EA")){
                                    mapEAReport.put(statFunc.getFuncDetail(), "Reports/EA/" + statFunc.getFuncPath());

                                }else if(getFunctionName.equals("EMAS")){
                                    mapEMASReport.put(statFunc.getFuncDetail(), "Reports/EMAS/" + statFunc.getFuncPath());  

                                }else if(getFunctionName.equals("GLIDE")){
                                    mapGLIDEReport.put(statFunc.getFuncDetail(), "Reports/Glide/" + statFunc.getFuncPath());  

                                }else if(getFunctionName.equals("ITPT")){
                                    mapITPTReport.put(statFunc.getFuncDetail(), "Reports/RawData/" + statFunc.getFuncPath());   

                                }else if(getFunctionName.equals("TM")){
                                    mapTMReport.put(statFunc.getFuncDetail(), "Reports/TrafficManagement/" + statFunc.getFuncPath());    

                                }else if(getFunctionName.equals("TP")){
                                    mapTPReport.put(statFunc.getFuncDetail(), "Reports/TransportPlanning/" + statFunc.getFuncPath());    

                                }else if(getFunctionName.equals("RS")){
                                    mapRSReport.put(statFunc.getFuncDetail(), "Reports/RoadSafety/" + statFunc.getFuncPath());   

                                }else if(getFunctionName.equals("ADMIN")){
                                    mapADMINReport.put(statFunc.getFuncDetail(), "Reports/Admin/" + statFunc.getFuncPath());                                       
                                }else {
                                    mapOTHERReport.put(statFunc.getFuncDetail(), "Reports/EMAS/" + statFunc.getFuncPath());
                                }

                            }
                        }

                            Map mapSortedEAReport = new TreeMap(mapEAReport);

                            Map mapSortedTMReport = new TreeMap(mapTMReport);

                            Map mapSortedTPReport = new TreeMap(mapTPReport);

                            Map mapSortedRSReport = new TreeMap(mapRSReport);

                            Map mapSortedITPTReport = new TreeMap(mapITPTReport);

                            Map mapSortedEMASReport = new TreeMap(mapEMASReport);

                            Map mapSortedGLIDEReport = new TreeMap(mapGLIDEReport);

                            Map mapSortedADMINReport = new TreeMap(mapADMINReport);

                            Map mapSortedOTHERReport = new TreeMap(mapOTHERReport);

                            //Map[] allMapObjects = {mapSortedEAReport, 
                            //                        mapSortedTMReport, 
                            //                        mapSortedTPReport, 
                            //                        mapSortedRSReport, 
                            //                        mapSortedITPTReport, 
                            //                        mapSortedEMASReport, 
                            //                        mapSortedGLIDEReport, 
                            //                        mapSortedADMINReport, 
                            //                        mapSortedOTHERReport};


                            Map[] allMapObjects = {mapSortedEMASReport,
					            mapSortedEAReport, 
                                                    mapSortedGLIDEReport,
                                                    mapSortedITPTReport, 
                                                    mapSortedTPReport, 
                                                    mapSortedTMReport, 
                                                    mapSortedRSReport, 
                                                    mapSortedADMINReport, 
                                                    mapSortedOTHERReport};

                        %> <ul>  <%
                        for(int getObject = 0; getObject < allMapObjects.length; getObject++){

                            if(allMapObjects[getObject].size()>0){

                                Iterator itReport = allMapObjects[getObject].keySet().iterator();;

                                %>
                                <li><a href="javascript:void(0);" class="accessible"><%=allMapObjTitle[getObject]%> &raquo;</a>    
                                            <ul>  
                                <%

                                while(itReport.hasNext()){

                                    String getKey = (String) itReport.next();
                                %>
                                                <li>
                                                    <a href="<%=STATweb%><%= allMapObjects[getObject].get(getKey) %>" target="main">
                                                        <%= getKey %></a>
                                                </li>
                                <%                                 
                                }
                                %>
                                            </ul>
                                <%
                            }
                        }
                        %> 
                        </ul>
                    </li>
                <% } 
                    if (uploadDownloadList != null && uploadDownloadList.size() > 0){%>

                    <li class="accessible"><a href="javascript:void(0);" class="accessible">UPLOAD / DOWNLOAD &raquo;</a>
                        <ul>
                            <%
                            for (Iterator itr = uploadDownloadList.iterator(); itr.hasNext(); )
                            {
                                StatFunc statFunc = (StatFunc) itr.next();


                                if (!"Y".equalsIgnoreCase(statFunc.getIsMenuDisplayable()))
                                    continue;

				    if (statFunc.getFuncDetail().equals("Manual Upload")){%>
                                    <li class="statfunction">
                                        <a href="<%=STATweb%><%= statFunc.getFuncPath() %>" target="main"><%= statFunc.getFuncDetail() %></a>
                                    </li>		
				    <%
				    }else{
                                %>
                                    <li class="statfunction">
                                        <a href="<%=UploadDir%><%= statFunc.getFuncPath() %>" target="main"><%= statFunc.getFuncDetail() %></a>
                                    </li>
                                <%} 
                            }   
                            %>
                        </ul>   
                    </li>

                    <%}
                    if (reportConfigList != null && reportConfigList.size() > 0){%>   
                    <li class="accessible"><a href="javascript:void(0);" class="accessible">REPORT CONFIGURATION &raquo;</a>
                        <ul>
                            <%
                            for (Iterator itr = reportConfigList.iterator(); itr.hasNext(); )
                            {
                                StatFunc statFunc = (StatFunc) itr.next();


                                if (!"Y".equalsIgnoreCase(statFunc.getIsMenuDisplayable()))
                                    continue;
                                %>
                                        <li class="statfunction">
                                            <a href="<%=ReportConfigDir%><%= statFunc.getFuncPath() %>" target="main"><%= statFunc.getFuncDetail() %>
                                            </a>
                                        </li>
                                <% 
                            }   
                            %>
                        </ul>
                    </li>

                <%}
                if ((routeEditingList != null) && (routeEditingList.size() > 0)){
                %>
                    <li class="accessible"><a href="javascript:void(0);" class="accessible">ROUTE EDITING &raquo;</a>
                        <ul>
                            <%
                            for (Iterator itr = routeEditingList.iterator(); itr.hasNext(); )
                            {
                                StatFunc statFunc = (StatFunc) itr.next();


                                if (!"Y".equalsIgnoreCase(statFunc.getIsMenuDisplayable()))
                                    continue;
                                %>
                                    <li class="statfunction">
                                        <a href="<%=RouteEditDir%><%= statFunc.getFuncPath() %>" target="main"><%= statFunc.getFuncDetail() %></a>
                                    </li>
                                <% 
                            }   
                            %>
                        </ul>
                    </li>
                <% } 
                    if ((adminFuncList  != null) && (adminFuncList .size() > 0)){%>
                    <li class="accessible"><a href="javascript:void(0);" class="accessible">ADMIN FUNCTION &raquo;</a>
                        <ul>
                            <%

                            for (Iterator itr = adminFuncList.iterator(); itr.hasNext(); )
                            {
                                StatAdminFunc statAdminFunc = (StatAdminFunc) itr.next();

                                if (!"Y".equalsIgnoreCase(statAdminFunc.getIsMenuDisplayable()))
                                    continue;
                                %>
                                    <li class="statfunction">
                                        <a href="<%=STATweb%><%= statAdminFunc.getFuncPath() %>" target="main"><%= statAdminFunc.getFuncDetail() %></a>
                                    </li>
                                <% 
                            }   
                            %>
                        </ul>
                    </li>
                    <%} 
                }else{
                    %>
                    <li class="accessible"><a href="javascript:void(0);" class="accessible">REPORTS LISTING <img src="images/down.gif"></a>
                        <ul>
                            <li><a href="javascript:void(0);" class="accessible">ITSC - EMAS &raquo;</a>
                                <ul>
                                    <li><a href="<%=EMASDir%>EMAS_IR_Other_Information.jsp" target="main">Expressway ELS - Other Info</a></li>
                                    <li><a href="<%=EMASDir%>EMAS_Towing_Services.jsp" target="main">Expressway Towing Services</a></li>
                                    <li><a href="<%=EMASDir%>EMAS_Operations_Report.jsp" target="main">Expressway Operations Report</a></li>
                                    <li><a href="<%=EMASDir%>EMAS_Tunnel_Operations_Report.jsp" target="main">Tunnel Operations Report</a></li>
                                    <li><a href="<%=EMASDir%>EMAS_Late_Response_Cases.jsp" target="main">Expressway Late Response Cases</a></li>
                                    <li><a href="<%=EMASDir%>EMAS_Summary_Of_Expressway_Report.jsp" target="main">Summary of EMAS Report</a></li>
                                    <li><a href="<%=EMASDir%>EMAS_Status_Change_Log.jsp" target="main">Expressway Status Change Log</a></li>
                                    <li><a href="<%=EMASDir%>EMAS_Overall_Performance_Of_Recovery_Crew.jsp" target="main">Overall Performance of Recovery Crew</a></li>
                                    <li><a href="<%=EMASDir%>EMAS_Number_of_Breakdown_Vehicles.jsp" target="main">No of Breakdown Vehicles (Expressways and Tunnels)</a></li>
                                    <li><a href="<%=EMASDir%>EMAS_Accidents.jsp" target="main">Accident along Expressways</a></li>
                                    <li><a href="<%=EMASDir%>EMAS_All_Accident_and_Breakdown_Details.jsp" target="main">All Accident and Breakdown Details for Expressway</a></li>
                                    <li><a href="<%=EMASDir%>EMAS_Operator_Command_Log.jsp" target="main">Operator Command Log (Expressway and Tunnel)</a></li>
                                    <li><a href="<%=EMASDir%>EMAS_Techncial_Alarm_Configurations.jsp" target="main">Technical Alarm Log & Reading Alarm Log</a></li>
                                    <li><a href="<%=EMASDir%>EMAS_Histories_ELS_Log.jsp" target="main">Histories - ELS Log (Expressway and Tunnel)</a></li>
                                    <li><a href="<%=EMASDir%>EMAS_PMCS_Configuration.jsp" target="main">Tunnel Equipment Measures Curves – PMCS</a></li>
                                    <li><a href="<%=EMASDir%>EMAS_FELS_Configuration.jsp" target="main">Expressway Traffic Measures Curves</a></li>
                                    <li><a href="<%=EMASDir%>EMAS_FELS_Configuration_TT187.jsp" target="main">TT187 Expressway Traffic Measures Curves</a></li>
                                    <li><a href="<%=EMASDir%>EMAS_Traffic_Alert_Log.jsp" target="main">Expressway Traffic Alert Log</a></li>
                                    <li><a href="<%=EMASDir%>EMAS_ExWay_Network_Performance_Analysis.jsp" target="main">Expressway Network Performance Analysis</a></li>
                                    <li><a href="<%=EMASDir%>EMAS_Arterial_Network_Performance_Analysis.jsp" target="main">Arterial Road Network Performance Analysis</a></li>
                                    <li><a href="<%=EMASDir%>EMAS_Volume_Configuration.jsp" target="main">Expressway Volume Calculation by Camera ID</a></li>
                                    <li><a href="<%=EMASDir%>EMAS_Volume_Configuration_TT187.jsp" target="main">TT187 Expressway Volume Calculation by Camera ID</a></li>
                                    <li><a href="<%=EMASDir%>EMAS_LTM_Response_Performance.jsp" target="main">LTM Expressway Response Performance Report</a></li>
                                    <li><a href="<%=EMASDir%>EMAS_LTM_Overall_Response_Performance.jsp" target="main">LTM Overall Expressway Performance Report</a></li>
                                    <li><a href="<%=EMASDir%>EMAS_PMCS_Equipments.jsp" target="main">CTE Tunnel PMCS Equipments</a></li>
                                </ul>
                            </li>

                            <li><a href="javascript:void(0);" class="accessible">ITSC - EMAS ARTERIAL &raquo;</a>
                                <ul>
                                    <li><a href="<%=EMASArterialDir%>EA_ELS_IR_Other_Information.jsp" target="main">ELS - Other Information</a></li>
                                    <li><a href="<%=EMASArterialDir%>EA_Towing_Services.jsp" target="main">Towing Services</a></li>
                                    <li><a href="<%=EMASArterialDir%>EA_Operations_Report.jsp" target="main">Operations Report</a></li>
                                    <li><a href="<%=EMASArterialDir%>EA_Late_Response_Cases.jsp" target="main">Late Response Cases</a></li>
                                    <li><a href="<%=EMASArterialDir%>EA_Overall_Performance_Of_Recovery_Crew.jsp" target="main">Overall Performance of Recovery Crew</a></li>
                                    <li><a href="<%=EMASArterialDir%>EA_Number_of_Breakdown_Vehicles.jsp" target="main">No of Breakdown Vehicles</a></li>
                                    <li><a href="<%=EMASArterialDir%>EA_All_Accident_and_Breakdown_Details.jsp" target="main">All Accident and Breakdown Details</a></li>
                                    <li><a href="<%=EMASArterialDir%>EA_Operator_Command_Log.jsp" target="main">Operator Command Log </a></li>
                                    <li><a href="<%=EMASArterialDir%>EA_Histories_ELS_Log.jsp" target="main">Histories - ELS Log</a></li>
                                    <li><a href="<%=EMASArterialDir%>EA_FELS_Configuration.jsp" target="main">Traffic Measures Curves</a></li>
                                    <li><a href="<%=EMASArterialDir%>EA_Volume_Configuration.jsp" target="main">Volume Calculation by Camera ID</a></li>
                                    <li><a href="<%=EMASArterialDir%>EA_LTM_Response_Performance.jsp" target="main">LTM Response Performance Report</a></li>
                                    <li><a href="<%=EMASArterialDir%>EA_LTM_Overall_Response_Performance.jsp" target="main">LTM Overall Performance Report</a></li>
                                    <li><a href="<%=EMASArterialDir%>EA_PGS_Configuration.jsp" target="main">PGS Report</a></li>

                                </ul>
                            </li>

                            <li><a href="javascript:void(0);" class="accessible">ITSC - GLIDE &raquo;</a>
                                <ul>
                                    <li><a href="<%=GlideDir%>Glide_Inventory.jsp" target="main">GLIDE Inventory</a></li>
                                    <li><a href="<%=GlideDir%>Glide_Fault_Detector.jsp" target="main">Fault Detector</a></li>
                                </ul>
                            </li>

                            <li><a href="javascript:void(0);" class="accessible">I-TRANSPORT &raquo;</a>
                                <ul>
                                    <li><a href="<%=RawDataDir%>TEWG101_EMASrawCfg.jsp" target="main">EMAS Raw Traffic Data Report</a></li>
                                    <li><a href="<%=RawDataDir%>TEWG101_ERPrawCfg.jsp" target="main">ERP Raw Traffic Data Report</a></li>
                                    <li><a href="<%=RawDataDir%>TEWG101_GLIDErawCfg.jsp" target="main">GLIDE Raw Traffic Data Report</a></li>
                                    <li><a href="<%=RawDataDir%>TEWG101_TrfScanRawSearchBy.jsp" target="main">Traffic Scan Raw Traffic Data Report</a></li>
                                    <li><a href="<%=RawDataDir%>TEWG101_EACrawCfg.jsp" target="main">EMAS Arterial Raw Traffic Data Report</a></li>
                                    <li><a href="<%=RawDataDir%>TEWG101_KPErawCfg.jsp" target="main">KPE Raw Traffic Data Report</a></li>
                                    <li><a href="<%=RawDataDir%>TEWG101_MCErawCfg.jsp" target="main">MCE Raw Traffic Data Report</a></li>
                                    <li><a href="<%=RawDataDir%>TEWG101_WSVrawCfg.jsp" target="main">WVT Raw Traffic Data Report</a></li>
                                    <li><a href="<%=RawDataDir%>TEWG101_SGTrawCfg.jsp" target="main">SGT Raw Traffic Data Report</a></li>
                                    <li><a href="<%=RawDataDir%>TEWG101_CTErawCfg.jsp" target="main">CTE Raw Traffic Data Report</a></li>
                                    <li><a href="<%=RawDataDir%>TEWG101_FCTrawCfg.jsp" target="main">FCT Raw Traffic Data Report</a></li>
					 <li><a href="<%=RawDataDir%>TEWG101_TCSCrawCfg.jsp" target="main">TCS Raw Traffic Data Report</a></li>
                                </ul>
                            </li>

                            <li><a href="javascript:void(0);" class="accessible">TRANSPORT PLANNING &raquo;</a>
                                <ul>
                                    <li><a href="<%=TransportPlanningDir%>TP402_TrfCountLinkCfg.jsp" target="main">Traffic Count Information – link (mid-block)</a></li>
                                    <li><a href="<%=TransportPlanningDir%>TP402_TrfCountLinkCfg_TT187.jsp" target="main">TT187 Traffic Count Information – link (mid-block)</a></li>
                                    <li><a href="<%=TransportPlanningDir%>TP404_TravelTimeCfg.jsp" target="main">Travel Time</a></li>
                                    <li><a href="<%=TransportPlanningDir%>TP408_JuncCountSearchBy.jsp" target="main">Junction Count Data</a></li>
                                </ul>
                            </li>

                            <li><a href="javascript:void(0);" class="accessible">TRAFFIC MANAGEMENT &raquo;</a>
                                <ul>
                                    <li><a href="<%=TrafficManagementDir%>TM504_TrfResZoneMain.jsp?&src=init&mpsh=08&mpsm=00&mpeh=11&mpem=00&opsh=14&opsm=00&opeh=17&opem=00&epsh=18&epsm=00&epeh=20&epem=00&name1=&name2=&name3=&name4=&name5=" target="main">Traffic Conditions in the Restricted Zone</a></li>
                                    <li><a href="<%=TrafficManagementDir%>TM505_LOSMajorExpCfg.jsp?&firstload=1" target="main">Level Of Service (LOS) Of Major Expressways</a></li>
                                    <li><a href="<%=TrafficManagementDir%>TM509_ManualCountCfg.jsp" target="main">Manual Count Survey</a></li>
                                    <li><a href="<%=TrafficManagementDir%>TM510_AutoCountCfg.jsp" target="main">Automatic Traffic Data Collection</a></li>
                                    <!--<li><a href="<%=TrafficManagementDir%>TM512_NetInfoJuncSearchBy.jsp" target="main">Network Information – Junction</a></li>-->
                                    <li><a href="<%=TrafficManagementDir%>TM513_FlexConfig.jsp?&ReportSelected=Speed&AreaType=EA" target="main">EMAS Arterial Speed Report</a></li>
                                    <li><a href="<%=TrafficManagementDir%>TM513_FlexConfig.jsp?&ReportSelected=Count&AreaType=EA" target="main">EMAS Arterial Vehicle Count Report</a></li>
                                    <li><a href="<%=TrafficManagementDir%>TM513_FlexConfig.jsp?&ReportSelected=Occupancy&AreaType=EA" target="main">EMAS Arterial Loop Occupancy Report</a></li>
                                    <li><a href="<%=TrafficManagementDir%>TM513_FlexConfig.jsp?&ReportSelected=Headway&AreaType=EA" target="main">EMAS Arterial Headway Report </a></li>
                                    <li><a href="<%=TrafficManagementDir%>TM513_FlexConfig.jsp?&ReportSelected=Speed&AreaType=WVT" target="main">WVT Speed Report</a></li>
                                    <li><a href="<%=TrafficManagementDir%>TM513_FlexConfig.jsp?&ReportSelected=Count&AreaType=WVT" target="main">WVT Vehicle Count Report</a></li>
                                    <li><a href="<%=TrafficManagementDir%>TM513_FlexConfig.jsp?&ReportSelected=Occupancy&AreaType=WVT" target="main">WVT Occupancy Report</a></li>
                                    <!--<li><a href="<%=TrafficManagementDir%>TM513_FlexConfig&ReportSelected=Headway&AreaType=WVT.jsp" target="main">WVT Headway Report</a></li>-->
                                    <li><a href="<%=TrafficManagementDir%>TM513_FlexConfig.jsp?&ReportSelected=Speed&AreaType=SGT" target="main">SGT Speed Report</a></li>
                                    <li><a href="<%=TrafficManagementDir%>TM513_FlexConfig.jsp?&ReportSelected=Count&AreaType=SGT" target="main">SGT Vehicle Count Report</a></li>
                                    <li><a href="<%=TrafficManagementDir%>TM513_FlexConfig.jsp?&ReportSelected=Occupancy&AreaType=SGT" target="main">SGT Occupancy Report</a></li>
                                    <!--<li><a href="<%=TrafficManagementDir%>TM513_FlexConfig&ReportSelected=Headway&AreaType=SGT.jsp" target="main">SGT Headway Report</a></li>-->
                                    <li><a href="<%=TrafficManagementDir%>TM513_FlexConfig.jsp?&ReportSelected=Speed&AreaType=MCE" target="main">MCE Speed Report</a></li>
                                    <li><a href="<%=TrafficManagementDir%>TM513_FlexConfig.jsp?&ReportSelected=Count&AreaType=MCE" target="main">MCE Vehicle Count Report</a></li>
                                    <li><a href="<%=TrafficManagementDir%>TM513_FlexConfig.jsp?&ReportSelected=Occupancy&AreaType=MCE" target="main">MCE Occupancy Report</a></li>
                                    <!--<li><a href="<%=TrafficManagementDir%>TM513_FlexConfig.jsp&ReportSelected=Headway&AreaType=MCE" target="main">MCE Headway Report</a></li>-->
                                </ul>
                            </li>

                            <li><a href="javascript:void(0);" class="accessible">ROAD SAFETY &raquo;</a>
                                <ul>
                                    <li><a href="<%=RoadSafetyDir%>Expressway_Counting_Station.jsp" target="main">Expressway Counting Station Report</a></li>
                                    <li><a href="<%=RoadSafetyDir%>Expressway_Counting_Station_tt187.jsp" target="main">TT187 Expressway Counting Station Report</a></li>
                                    <li><a href="<%=RoadSafetyDir%>Arterial_Road_Counting_Station.jsp" target="main">Arterial Road Counting Station Report</a></li>
                                    <li><a href="<%=RoadSafetyDir%>EA_Counting_Station.jsp" target="main">EMAS Arterial Counting Station Report</a></li>
                                    <li><a href="<%=RoadSafetyDir%>Road_Detector_Report.jsp" target="main">Road Detector Report</a></li>
                                    <li><a href="<%=RoadSafetyDir%>Accident_Record_Report.jsp" target="main">Accident Record on Expressway and Arterial Road</a></li>
                                </ul>
                            </li>

                            <li><a href="javascript:void(0);" class="accessible">ADMIN &raquo;</a>
                                <ul>
                                    <li><a href="<%=AdminDir%>ADM101_InactiveUserSumCfg.jsp" target="main">Inactive User Summary Report</a></li>
                                    <li><a href="<%=AdminDir%>ADM102_FuncAccessSumCfg.jsp" target="main">Function Access Summary Report</a></li>
                                    <li><a href="<%=AdminDir%>ADM100_AuditTrailCfg.jsp" target="main">Audit Trail Report</a></li>
                                </ul>
                            </li>
                        </ul>
                    </li>
                    <li class="accessible"><a href="javascript:void(0);" class="accessible">UPLOAD / DOWNLOAD <img src="images/down.gif"></a>
                        <ul>
                            <li><a href="<%=STATweb%>UploadApplet.jsp" target="main">Manual Upload</a></li>
                            <li><a href="<%=UploadDir%>downloadgis.jsp" target="main">GIS Files Downloading</a></li>
                            <li><a href="<%=UploadDir%>upload/planning/SCMS.MDB" target="main">Download SCMS.MDB</a></li>
                        </ul>
                    </li>
                    <li class="accessible"><a href="javascript:void(0);" class="accessible">REPORT CONFIGURATION <img src="images/down.gif"></a>
                        <ul>
                            <li class="statfunction"><a href="<%=ReportConfigDir%>ConfigList.jsp" target="main">Edit Configuration File</a></li>
                            <li class="statfunction"><a href="<%=ReportConfigDir%>EditPCU.jsp" target="main">Edit PCU</a></li>
                        </ul>
                    </li>
                    <li class="accessible"><a href="javascript:void(0);" class="accessible">ROUTE EDITING <img src="images/down.gif"></a>
                        <ul>
                            <li class="statfunction"><a href="<%=RouteEditDir%>ConfigRoute.jsp" target="main">Edit / New Route</a></li>
                            <li class="statfunction"><a href="<%=RouteEditDir%>RepRouteMapList.jsp" target="main">Report Route Mapping</a></li>
                        </ul>
                    </li>
                    <li class="accessible"><a href="javascript:void(0);" class="accessible">ADMIN FUNCTIONS <img src="images/down.gif"></a>
                        <ul>
                            <!-- Create/Rename/Delete/Assign Functions to groups -->
                            <li class="usrmgmt"><a href="<%=STATweb%>viewgroups" target="main">GROUP MANAGEMENT</a></li>

                            <!-- Create/Lock/Unlock/Delete/Modify user accounts -->
                            <li class="usrmgmt"><a href="<%=STATweb%>viewusers" target="main">USER MANAGEMENT</a></li>

                            <!-- Create/Rename/Delete/Modify Functions -->
                            <li><a href="<%=STATweb%>viewfunctions" target="main">FUNCTIONS MANAGEMENT</a></li>

                            <!-- Create/Rename/Delete/Modify Admin Functions -->
                            <li><a href="<%=STATweb%>viewadminfunctions" target="main">ADMIN FUNCTION MANAGEMENT</a></li>
                            
                            <!-- Grant Oracle Users  -->
                            <li><a href="<%=STATweb%>vieworacleusers" target="main">ORACLE DISCOVERER MANAGEMENT</a></li>

                            <!-- Create/Rename/Delete/Modify Report Type -->
                            <li><a href="<%=STATweb%>viewreporttypes" target="main">REPORT TYPE MANAGEMENT</a></li>

                            <!-- Activate STM related stored procedures -->
                            <li><a href="<%=STATweb%>StoredProcMain.jsp" target="main">STORED PROCEDURE MANAGEMENT</a></li>

                            <!-- -->
                            <li><a href="<%=STATweb%>resetpass" target="main">RESET USER PASSWORD</a></li>
                        </ul>
                    </li>
                <%}%>

            </ul>
            
        </div>

        <div align="center">
            <hr>
            <iframe align="center" width="100%" height="70%" name="main" src="Welcome.jsp" allowTransparency="true" scrolling="auto" frameborder="0">
                <p>This page uses frames, but your browser doesn't support them.</p>
            </iframe>
        </div>
                

        <div id="footer" align="center">
            <hr>
            <table>
                <tr>
                    <td>
                        <img src="images/lta logo.jpg">
                    </td>
                </tr>
            </table>

        </div>   
        <% } %>        
        
        
	<!-- dialog window markup -->
	<div id="sessionTimeout" title="Excuse me <%= sessionUtil.getUser().getRealName() %>. Your session is about to expire!">
		<p>You will be logged off in <span id="dialog-countdown"></span> seconds.</p>
		<p>Do you want to continue your session?</p>
	</div>
	
	<script type="text/javascript">
		// setup the dialog
		$("#sessionTimeout").dialog({
			autoOpen: false,
			modal: true,
			width: 600,
			height: 250,
			closeOnEscape: false,
			draggable: false,
			resizable: false,
			buttons: {
				'Yes, Keep Working': function(){
					$(this).dialog('close');
				},
				'No, Logoff': function(){
					// fire whatever the configured onTimeout callback is.
					// using .call(this) keeps the default behavior of "this" being the warning
					// element (the dialog in this case) inside the callback.
					$.idleTimeout.options.onTimeout.call(this);
				}
			}
		});

		// cache a reference to the countdown element so we don't have to query the DOM for it on each ping.
		var $countdown = $("#dialog-countdown");

		// start the idle timer plugin
		$.idleTimeout('#sessionTimeout', 'div.ui-dialog-buttonpane button:first', {
			idleAfter: 1200,
			pollingInterval: 2,
			keepAliveURL: 'StatisticalModule.jsp',
			serverResponseEquals: 'OK',
			onTimeout: function(){
				top.document.location = "http://stm.itransport/j2ee/ISM/StatLogoff";
			},
			onIdle: function(){
				$(this).dialog("open");
			},
			onCountdown: function(counter){
				$countdown.html(counter); // update the counter
			}
		});

	</script>

    </body>    

</html>


