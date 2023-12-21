<%-- 
<%-- 
    Document    : Expressway_Counting_Station.jsp
    Created     : Feb 8, 2012, 10:46:05 AM
    History     : 

    Date           User        Comments
    23.05.2012      HT         Modified. Added for DB TIDM Switching
    29.05.2012      HT         Change the DB Table from ST_EQUIP_MAPPING to TM_ST_EQUIP_CONFIG 
                                for the Woodsville Detector Cam
        05.06.2014		HT		   Changes to include TT87
--%>

<%@ include file="../../websession.jsp"%>

<%!

    /* Declarations of the variables that will be used throughout the page */
    String strDBQuery = "", strTmpRequest = "";

    String orderAQuery = "", orderBQuery = "";

    double dblRoadExitA = 0.00, dblRoadExitB = 0.00;

    String strRoadDirectionID = "", strRoadExitAID = "", strRoadExitBID = "";

    String strEWAY_NAME = "", strEWAY_CODE = "", strDIR_ID = "";

    int isInit = 0;

    boolean isTUN = false, isWVT = false, isFCT = false, isKPE = false, isMCE = false;

    public void activateTunnel() {
        isTUN = true;
        isWVT = false;
        isFCT = false;
        isKPE = false;
    }

    public void activateWVT() {
        isTUN = false;
        isWVT = true;
        isFCT = false;
        isKPE = false;
    }

    public void activateFCT() {
        isTUN = false;
        isWVT = false;
        isFCT = true;
        isKPE = false;
    }

    public void activateKPE() {
        isTUN = false;
        isWVT = false;
        isFCT = false;
        isKPE = true;
        isMCE = false;
    }

    public void activateMCE() {
        isTUN = false;
        isWVT = false;
        isFCT = false;
        isKPE = false;
        isMCE = true;
    }

    public void deactivateAll() {
        isTUN = false;
        isWVT = false;
        isFCT = false;
        isKPE = false;
        isMCE = false;
    }

%>

<%    strRoadExitAID = request.getParameter("RoadExitA");
    strRoadExitBID = request.getParameter("RoadExitB");
    strRoadDirectionID = request.getParameter("RoadDirection");

    if (strRoadDirectionID == null) {
        strRoadDirectionID = "";
    }

    if (strRoadExitAID == null) {
        strRoadExitAID = "";
    } else {
        try {
            dblRoadExitA = Double.parseDouble(strRoadExitAID);
        } catch (Exception e) {
        }
    }

    if (strRoadExitBID == null) {
        strRoadExitBID = "";
    } else {
        try {
            dblRoadExitB = Double.parseDouble(strRoadExitBID);
        } catch (Exception e) {
        }
    }

    if (strRoadDirectionID != "") {
        String[] strTmpSplit = strRoadDirectionID.split("-");
        strEWAY_NAME = strTmpSplit[0].trim();
        strDIR_ID = strTmpSplit[1].trim();
        strEWAY_CODE = strTmpSplit[2].trim();

        if (strEWAY_NAME.toString().equals("TUN")) {
            activateTunnel();
        } else if (strEWAY_NAME.toString().equals("CTE TUNNEL")) {
            activateWVT();
        } else if (strEWAY_NAME.toString().equals("WVT")) {
            activateWVT();
        } else if (strEWAY_NAME.toString().equals("FCT")) {
            activateFCT();
        } else if (strEWAY_NAME.toString().equals("KPE")) {
            activateKPE();
        } else if (strEWAY_NAME.toString().equals("MCE")) {
            activateMCE();
        } else {
            deactivateAll();
        }
    }

%>

<html>

    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 5.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <meta charset="utf-8">
        <title>Road Safety Eng - Expressway Configuration</title>
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
    </head>

    <%@ include file="../../webspecifics.jsp"%>

    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>


        <script language="JavaScript" type="text/javascript">
            function validateForm(form) {

                var splitDt1 = null;
                var getSetDate = null;
                var getNewDate = new Date();
                var numA = Number(document.CtStnCfgFrm.RoadExitA.value);
                var numB = Number(document.CtStnCfgFrm.RoadExitB.value);
                var getDir = Number(document.CtStnCfgFrm.GetEwayDir.value);

                if (getDir == 1)
                {
                    if (numA > numB) {
                        alert('Exit A ref point is larger than Exit B.\n');
                        return false;
                    }
                } else if (getDir == 2) {
                    if (numB > numA) {
                        alert('Exit A ref point is lesser than Exit B.\n');
                        return false;
                    }
                }

                if (form.EquipmentID.value == null || form.EquipmentID.value == "")
                {
                    alert('Camera Id cannot be null or blank.\n');
                    return false;
                }

                if (form.datebox1.value == "" || form.datebox1.value == "dd/mm/yyyy")
                {
                    alert('Start date error: Please select a date in dd/mm/yyyy format.\n');
                    form.datebox1.focus();
                    return false;
                }

                if (form.datebox2.value == "" || form.datebox2.value == "dd/mm/yyyy")
                {
                    alert('End date error: Please select a date in dd/mm/yyyy format.\n');
                    form.datebox2.focus();
                    return false;
                }

                splitDt1 = form.datebox1.value.split("/");

                getSetDate = new Date(splitDt1[2], (splitDt1[1] - 1), splitDt1[0]);

                document.CtStnCfgFrm.SetKey.value = setKeyDB(getNewDate, getSetDate);


                form.submit();

                return true;

            }

            function reloadForm(SelRoad, datebox1, datebox2, SelExitA, SelExitB) {
                document.location = "<%=RoadSafetyDir%>Expressway_Counting_Station_tt187.jsp<%= paramStr%>&RoadDirection=" + SelRoad + "&datebox1="
                        + datebox1 + "&datebox2=" + datebox2 + "&RoadExitA=" + SelExitA + "&RoadExitB=" + SelExitB;
            }

            function assignControlsValue() {

                if ("<%=strRoadDirectionID%>" != "") {
                    document.CtStnCfgFrm.RoadDirection.value = "<%=strRoadDirectionID%>";
                }

                if ("<%=strRoadExitAID%>" != "") {
                    document.CtStnCfgFrm.RoadExitA.value = "<%=strRoadExitAID%>";
                }

                if ("<%=strRoadExitBID%>" != "") {
                    document.CtStnCfgFrm.RoadExitB.value = "<%=strRoadExitBID%>";
                }

                updateSelection();
            }

            function updateSelection() {

                var selEqt = document.CtStnCfgFrm.EquipmentID.value;

                if (selEqt.indexOf("dadtt") == -1) {
                    document.CtStnCfgFrm.SelIntervalType[1].checked = true;
                    //document.CtStnCfgFrm.SelIntervalType[0].style.display = "none";				
                    document.CtStnCfgFrm.SelIntervalType[0].disabled = true;

                    document.CtStnCfgFrm.SelLane[0].checked = true;
                    //document.CtStnCfgFrm.SelLane[1].style.display = "none";								
                    document.CtStnCfgFrm.SelLane[1].disabled = true;
                } else {
                    document.CtStnCfgFrm.SelIntervalType[1].checked = true;
                    //document.CtStnCfgFrm.SelIntervalType[0].style.display = "inline";				
                    document.CtStnCfgFrm.SelIntervalType[0].disabled = true;

                    document.CtStnCfgFrm.SelLane[0].checked = true;
                    //document.CtStnCfgFrm.SelLane[1].style.display = "inline";	
                    document.CtStnCfgFrm.SelLane[1].disabled = false;
                }

            }

            function updateLaneByLane() {
                document.CtStnCfgFrm.SelIntervalType[0].disabled = false;
            }

            function updateAllLane() {
                document.CtStnCfgFrm.SelIntervalType[0].disabled = true;
                document.CtStnCfgFrm.SelIntervalType[1].checked = true;
            }
    </script>

    <body>

        <div align="center">

            <div align="center" style="width: 1024px;">

                <br>
                <p><b><font color="#000000" size="3" face="Arial">ROAD SAFETY ENG - TT187 Expressway Counting Station Report</font></b></p>
                <br>
                <table border="0" cellpadding="0" cellspacing="0" >

                    <tr>

                        <td align="left">
                            <ol>
                                <font face="Bookman Old Style" size="2" color="#000000"><li>Select a Road according to Direction.</li></font>
                                <font face="Bookman Old Style" size="2" color="#000000"><li>Select a Road Exit A and Exit B.</li></font>
                                <font face="Bookman Old Style" size="2" color="#000000"><li>Select an Equipment.</li></font>
                                <font face="Bookman Old Style" size="2" color="#000000"><li>Select Date (Maximum of 1 Month Selection)</li></font>
                                <font face="Bookman Old Style" size="2" color="#000000"><li>Click "Submit" button to generate report.</li></font>
                            </ol>
                        </td>

                    </tr>

                </table>

                <form name="CtStnCfgFrm" method="POST" action="<%=RoadSafetyDir%>RepGenRoadSafety.jsp?Sel=5" target="_self">

                    <table border="1" cellpadding="0" cellspacing="0" width="1024" style="border-style:1px ridge GRAY" id="table1">

                        <tr>

                            <td align="center"><b><font face="Bookman Old Style" size="2" color="#2e4057">Select Road and Direction</font></b>

                                <select size="1" id="RoadDirection" name="RoadDirection" onchange="javascript:reloadForm(RoadDirection.value, datebox1.value, datebox2.value, '', '');">
                                    <%

                                        MYdboBean.setSQLQuery("SELECT ir_dir.dir_id,ir_dir.dir_desc,eway_config.eway_code,eway_config.eway_lab, "
                                                + "decode(eway_config.eway_lab,'TUN','CTE TUNNEL',eway_config.eway_lab) eway_name FROM IR_DIR, eway_config "
                                                + " where ir_dir.eway_code=eway_config.eway_code order by 5,1");

                                        try {
                                            MYdboBean.makeConnection();	// connect

                                            if (MYdboBean.checkStatement()) {	// create stmt

                                                if (MYdboBean.RunQuery()) { // exe. query, get rs

                                                    while (MYdboBean.getNextRec()) {	 // while get net rec
                                                        if (isInit == 0) {
                                                            strRoadDirectionID = MYdboBean.getStrColumn("EWAY_NAME") + "-"
                                                                    + MYdboBean.getStrColumn("DIR_ID") + "-"
                                                                    + MYdboBean.getStrColumn("EWAY_CODE");
                                                            strDIR_ID = MYdboBean.getStrColumn("DIR_ID");
                                                            strEWAY_CODE = MYdboBean.getStrColumn("EWAY_CODE");
                                                            strEWAY_NAME = MYdboBean.getStrColumn("EWAY_NAME");
                                                            isInit++;
                                    %>
                                    <option value="<%=MYdboBean.getStrColumn("EWAY_NAME")%>-<%=MYdboBean.getStrColumn("DIR_ID")%>-<%=MYdboBean.getStrColumn("EWAY_CODE")%>" selected="selected" >
                                        <%=MYdboBean.getStrColumn("EWAY_NAME")%> - <%=MYdboBean.getStrColumn("DIR_DESC")%>
                                    </option>                                        
                                    <%
                                    } else {
                                    %>
                                    <option value="<%=MYdboBean.getStrColumn("EWAY_NAME")%>-<%=MYdboBean.getStrColumn("DIR_ID")%>-<%=MYdboBean.getStrColumn("EWAY_CODE")%>" >
                                        <%=MYdboBean.getStrColumn("EWAY_NAME")%> - <%=MYdboBean.getStrColumn("DIR_DESC")%>
                                    </option>                                        
                                    <%
                                                        }
                                                    }
                                                }
                                            }
                                        } catch (Exception e) {
                                            MYdboBean.takeDown();
                                            e.printStackTrace();
                                        }

                                        MYdboBean.takeDown();

                                        strRoadDirectionID = request.getParameter("RoadDirection");

                                        if (strRoadDirectionID == null) {
                                            strRoadDirectionID = "";
                                        } else if (strRoadDirectionID != "") {
                                            String[] strTmpSplit = strRoadDirectionID.split("-");
                                            strEWAY_NAME = strTmpSplit[0].trim();
                                            strDIR_ID = strTmpSplit[1].trim();
                                            strEWAY_CODE = strTmpSplit[2].trim();

                                            if (strEWAY_NAME.toString().equals("TUN")) {
                                                activateTunnel();
                                            } else if (strEWAY_NAME.toString().equals("WVT")) {
                                                activateWVT();
                                            } else if (strEWAY_NAME.toString().equals("FCT")) {
                                                activateFCT();
                                            } else if (strEWAY_NAME.toString().equals("KPE")) {
                                                activateKPE();
                                            } else if (strEWAY_NAME.toString().equals("MCE")) {
                                                activateMCE();
                                            } else {
                                                deactivateAll();
                                            }
                                        }

                                        if (strDIR_ID.equals("1")) {
                                            orderAQuery = " ASC";
                                            orderBQuery = " ASC";
                                        } else if (strDIR_ID.equals("2")) {
                                            orderAQuery = " DESC";
                                            orderBQuery = " ASC";
                                        }

                                    %>
                                </select>

                            </td>

                        </tr>

                        <tr>

                            <td align="center"><b><font face="Bookman Old Style" size="2" color="#2e4057">From (Exit A)</font></b>&nbsp; 

                                <select size="1" id="RoadExitA" name="RoadExitA" onchange="javascript:reloadForm(RoadDirection.value, datebox1.value, datebox2.value, RoadExitA.value, RoadExitB.value);">

                                    <%                        if (strDIR_ID.equals("1")) {
                                            if (strEWAY_NAME.equals("CTE")) {
                                                MYdboBean.setSQLQuery("SELECT OBJ_ID,REF_POINT,NVL(OBJ_DESC,' ') AS OBJ_DESC FROM (SELECT OBJ_ID,REF_POINT,OBJ_DESC FROM EWAY_ENT_EXT_DESC WHERE EWAY_NAME='CTE' "
                                                        + "and DIR ='" + strDIR_ID + "' and OBJ_ID LIKE '%exi_cte%' UNION ALL SELECT 'Start Km' AS OBJ_ID, STARTPT AS REF_POINT, '' AS OBJ_DESC FROM EWAY_ROAD_CONFIG_TT187 WHERE ROADNAME='CTE') order by REF_POINT" + orderAQuery);
                                            } else if (strEWAY_NAME.equals("TUN") || strEWAY_NAME.equals("CTE TUNNEL")) {
                                                MYdboBean.setSQLQuery("SELECT OBJ_ID,REF_POINT,NVL(OBJ_DESC,' ') AS OBJ_DESC FROM (select OBJ_ID,REF_POINT,OBJ_DESC from EWAY_ENT_EXT_DESC WHERE EWAY_NAME='CTE' "
                                                        + "and DIR ='" + strDIR_ID + "' and OBJ_ID LIKE '%exi_tun%' UNION ALL SELECT 'Start Km' AS OBJ_ID, STARTPT AS REF_POINT, '' AS OBJ_DESC FROM EWAY_ROAD_CONFIG_TT187 WHERE ROADNAME='TUN') order by REF_POINT" + orderAQuery);
                                            } else {
                                                MYdboBean.setSQLQuery("SELECT OBJ_ID,REF_POINT,NVL(OBJ_DESC,' ') AS OBJ_DESC FROM (select OBJ_ID,REF_POINT,OBJ_DESC from EWAY_ENT_EXT_DESC WHERE EWAY_NAME='" + strEWAY_NAME + "' "
                                                        + "and DIR ='" + strDIR_ID + "' and OBJ_ID LIKE '%exi_%' UNION ALL SELECT 'Start Km' AS OBJ_ID, STARTPT AS REF_POINT, '' AS OBJ_DESC FROM EWAY_ROAD_CONFIG_TT187 WHERE ROADNAME='" + strEWAY_NAME + "') order by REF_POINT" + orderAQuery);
                                            }
                                        } else if (strDIR_ID.equals("2")) {
                                            if (strEWAY_NAME.equals("CTE")) {
                                                MYdboBean.setSQLQuery("SELECT OBJ_ID,REF_POINT,NVL(OBJ_DESC,' ') AS OBJ_DESC FROM (select OBJ_ID,REF_POINT,OBJ_DESC from EWAY_ENT_EXT_DESC WHERE EWAY_NAME='CTE' "
                                                        + "and DIR ='" + strDIR_ID + "' and OBJ_ID LIKE '%exi_cte%' UNION ALL SELECT 'End Km' AS OBJ_ID, ENDPT AS REF_POINT, '' AS OBJ_DESC FROM EWAY_ROAD_CONFIG_TT187 WHERE ROADNAME='CTE') order by REF_POINT" + orderAQuery);
                                            } else if (strEWAY_NAME.equals("TUN") || strEWAY_NAME.equals("CTE TUNNEL")) {
                                                MYdboBean.setSQLQuery("SELECT OBJ_ID,REF_POINT,NVL(OBJ_DESC,' ') AS OBJ_DESC FROM (select OBJ_ID,REF_POINT,OBJ_DESC from EWAY_ENT_EXT_DESC WHERE EWAY_NAME='CTE' "
                                                        + "and DIR ='" + strDIR_ID + "' and OBJ_ID LIKE '%exi_tun%' UNION ALL SELECT 'End Km' AS OBJ_ID, ENDPT AS REF_POINT, '' AS OBJ_DESC FROM EWAY_ROAD_CONFIG_TT187 WHERE ROADNAME='TUN') order by REF_POINT" + orderAQuery);
                                            } else {
                                                MYdboBean.setSQLQuery("SELECT OBJ_ID,REF_POINT,NVL(OBJ_DESC,' ') AS OBJ_DESC FROM (select OBJ_ID,REF_POINT,OBJ_DESC from EWAY_ENT_EXT_DESC WHERE EWAY_NAME='" + strEWAY_NAME + "' "
                                                        + "and DIR ='" + strDIR_ID + "' and OBJ_ID LIKE '%exi_%' UNION ALL SELECT 'End Km' AS OBJ_ID, ENDPT AS REF_POINT, '' AS OBJ_DESC FROM EWAY_ROAD_CONFIG_TT187 WHERE ROADNAME='" + strEWAY_NAME + "') order by REF_POINT" + orderAQuery);
                                            }
                                        }

                                        try {
                                            MYdboBean.makeConnection();												// connect
                                            if (MYdboBean.checkStatement()) {											// create stmt
                                                if (MYdboBean.RunQuery()) {											// exe. query, get rs
                                                    while (MYdboBean.getNextRec()) {	// while get net rec	

                                                        if (isInit == 1) {
                                                            dblRoadExitA = Double.parseDouble(MYdboBean.getStrColumn("REF_POINT"));
                                                            strRoadExitAID = MYdboBean.getStrColumn("REF_POINT");
                                                            isInit++;
                                    %>
                                    <option value="<%=MYdboBean.getStrColumn("REF_POINT")%>" selected="selected">
                                        <%=MYdboBean.getStrColumn("REF_POINT") + " - " + (MYdboBean.getStrColumn("OBJ_DESC"))
                                                                                                        + " (" + (MYdboBean.getStrColumn("OBJ_ID")) + ") "%>
                                    </option>
                                    <%
                                    } else {
                                    %>
                                    <option value="<%=MYdboBean.getStrColumn("REF_POINT")%>">
                                        <%=MYdboBean.getStrColumn("REF_POINT") + " - " + (MYdboBean.getStrColumn("OBJ_DESC"))
                                                                                                        + " (" + (MYdboBean.getStrColumn("OBJ_ID")) + ") "%>
                                    </option>
                                    <%
                                                        }
                                                    }
                                                }
                                            }
                                        } catch (Exception e) {
                                            MYdboBean.takeDown();
                                            e.printStackTrace();
                                        }

                                        MYdboBean.takeDown();
                                    %> 

                                </select>

                                &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;

                                <b><font face="Bookman Old Style" size="2" color="#2e4057">To (Exit B)</font></b>

                                <select size="1" id="RoadExitB" name="RoadExitB" onchange="javascript:reloadForm(RoadDirection.value, datebox1.value, datebox2.value, RoadExitA.value, RoadExitB.value);">

                                    <%
                                        if (strDIR_ID.equals("1")) {
                                            if (strEWAY_NAME.equals("CTE")) {
                                                MYdboBean.setSQLQuery("SELECT OBJ_ID,REF_POINT,NVL(OBJ_DESC,' ') AS OBJ_DESC FROM (select OBJ_ID,REF_POINT,OBJ_DESC from EWAY_ENT_EXT_DESC WHERE EWAY_NAME='CTE' "
                                                        + "and DIR ='" + strDIR_ID + "' and OBJ_ID LIKE '%exi_cte%' UNION ALL SELECT 'End Km' AS OBJ_ID, ENDPT AS REF_POINT, '' AS OBJ_DESC FROM EWAY_ROAD_CONFIG_TT187 WHERE ROADNAME='CTE') order by REF_POINT" + orderBQuery);
                                            } else if (strEWAY_NAME.equals("TUN") || strEWAY_NAME.equals("CTE TUNNEL")) {
                                                MYdboBean.setSQLQuery("SELECT OBJ_ID,REF_POINT,NVL(OBJ_DESC,' ') AS OBJ_DESC FROM (select OBJ_ID,REF_POINT,OBJ_DESC from EWAY_ENT_EXT_DESC WHERE EWAY_NAME='CTE' "
                                                        + "and DIR ='" + strDIR_ID + "' and OBJ_ID LIKE '%exi_tun%' UNION ALL SELECT 'End Km' AS OBJ_ID, ENDPT AS REF_POINT, '' AS OBJ_DESC FROM EWAY_ROAD_CONFIG_TT187 WHERE ROADNAME='TUN') order by REF_POINT" + orderBQuery);
                                            } else {
                                                MYdboBean.setSQLQuery("SELECT OBJ_ID,REF_POINT,NVL(OBJ_DESC,' ') AS OBJ_DESC FROM (select OBJ_ID,REF_POINT,OBJ_DESC from EWAY_ENT_EXT_DESC WHERE EWAY_NAME='" + strEWAY_NAME + "' "
                                                        + "and DIR ='" + strDIR_ID + "' and OBJ_ID LIKE '%exi_%' UNION ALL SELECT 'End Km' AS OBJ_ID, ENDPT AS REF_POINT, '' AS OBJ_DESC FROM EWAY_ROAD_CONFIG_TT187 WHERE ROADNAME='" + strEWAY_NAME + "') order by REF_POINT" + orderBQuery);
                                            }
                                        } else if (strDIR_ID.equals("2")) {
                                            if (strEWAY_NAME.equals("CTE")) {
                                                MYdboBean.setSQLQuery("SELECT OBJ_ID,REF_POINT,NVL(OBJ_DESC,' ') AS OBJ_DESC FROM (SELECT OBJ_ID,REF_POINT,OBJ_DESC FROM EWAY_ENT_EXT_DESC WHERE EWAY_NAME='CTE' "
                                                        + "and DIR ='" + strDIR_ID + "' and OBJ_ID LIKE '%exi_cte%' UNION ALL SELECT 'Start Km' AS OBJ_ID, STARTPT AS REF_POINT, '' AS OBJ_DESC FROM EWAY_ROAD_CONFIG_TT187 WHERE ROADNAME='CTE') order by REF_POINT" + orderBQuery);
                                            } else if (strEWAY_NAME.equals("TUN") || strEWAY_NAME.equals("CTE TUNNEL")) {
                                                MYdboBean.setSQLQuery("SELECT OBJ_ID,REF_POINT,NVL(OBJ_DESC,' ') AS OBJ_DESC FROM (select OBJ_ID,REF_POINT,OBJ_DESC from EWAY_ENT_EXT_DESC WHERE EWAY_NAME='CTE' "
                                                        + "and DIR ='" + strDIR_ID + "' and OBJ_ID LIKE '%exi_tun%' UNION ALL SELECT 'Start Km' AS OBJ_ID, STARTPT AS REF_POINT, '' AS OBJ_DESC FROM EWAY_ROAD_CONFIG_TT187 WHERE ROADNAME='TUN') order by REF_POINT" + orderBQuery);
                                            } else {
                                                MYdboBean.setSQLQuery("SELECT OBJ_ID,REF_POINT,NVL(OBJ_DESC,' ') AS OBJ_DESC FROM (select OBJ_ID,REF_POINT,OBJ_DESC from EWAY_ENT_EXT_DESC WHERE EWAY_NAME='" + strEWAY_NAME + "' "
                                                        + "and DIR ='" + strDIR_ID + "' and OBJ_ID LIKE '%exi_%' UNION ALL SELECT 'Start Km' AS OBJ_ID, STARTPT AS REF_POINT, '' AS OBJ_DESC FROM EWAY_ROAD_CONFIG_TT187 WHERE ROADNAME='" + strEWAY_NAME + "') order by REF_POINT" + orderBQuery);
                                            }
                                        }

                                        try {
                                            MYdboBean.makeConnection();												// connect
                                            if (MYdboBean.checkStatement()) {											// create stmt
                                                if (MYdboBean.RunQuery()) {											// exe. query, get rs
                                                    while (MYdboBean.getNextRec()) {	// while get net rec	
                                                        //if(dblRoadExitA < Double.parseDouble(MYdboBean.getStrColumn("REF_POINT"))){
                                                        if (isInit == 2) {
                                                            strRoadExitBID = MYdboBean.getStrColumn("REF_POINT");
                                                            dblRoadExitB = Double.parseDouble(MYdboBean.getStrColumn("REF_POINT"));
                                                            isInit++;
                                    %>
                                    <option value="<%=MYdboBean.getStrColumn("REF_POINT")%>" selected="selected">
                                        <%=MYdboBean.getStrColumn("REF_POINT") + " - " + (MYdboBean.getStrColumn("OBJ_DESC"))
                                                    + " (" + (MYdboBean.getStrColumn("OBJ_ID")) + ") "%>
                                    </option>
                                    <%
                                    } else {
                                    %>
                                    <option value="<%=MYdboBean.getStrColumn("REF_POINT")%>">
                                        <%=MYdboBean.getStrColumn("REF_POINT") + " - " + (MYdboBean.getStrColumn("OBJ_DESC"))
                                                    + " (" + (MYdboBean.getStrColumn("OBJ_ID")) + ") "%>
                                    </option>
                                    <%
                                                        }
                                                        //}
                                                    }
                                                }
                                            }
                                        } catch (Exception e) {
                                            MYdboBean.takeDown();
                                            e.printStackTrace();
                                        }

                                        MYdboBean.takeDown();

                                    %> 

                                </select>
                            </td>
                        </tr>

                        <tr>
                            <td align="center"><b><font face="Bookman Old Style" size="2" color="#2e4057">Equipment:</font></b> &nbsp;
                                <select size="1"  name="EquipmentID" id="EquipmentID" onchange="javascript:updateSelection()">

                                    <%                        strRoadExitAID = request.getParameter("RoadExitA");
                                        strRoadExitBID = request.getParameter("RoadExitB");

                                        if (strRoadExitAID == null) {
                                            strRoadExitAID = "";
                                        } else {
                                            try {
                                                dblRoadExitA = Double.parseDouble(strRoadExitAID);
                                            } catch (Exception e) {
                                            }
                                        }

                                        if (strRoadExitBID == null) {
                                            strRoadExitBID = "";
                                        } else {
                                            try {
                                                dblRoadExitB = Double.parseDouble(strRoadExitBID);
                                            } catch (Exception e) {
                                            }
                                        }

                                        if (isFCT) {
                                            strDBQuery = "SELECT distinct A.EQUIP_ID,B.LOC_DESC FROM ST_EQUIP_MAPPING A, ";
                                            strDBQuery = strDBQuery + "(select eqt_id, loc_desc from gis_st_camera where EWAY_CODE='" + strEWAY_CODE + "' AND DIR='" + strDIR_ID;
                                            strDBQuery = strDBQuery + "' and upper(eqt_type) = 'DET' ) B  ";
                                            strDBQuery = strDBQuery + " WHERE A.EQUIP_ID = B.EQT_ID order by A.EQUIP_ID ";
                                        } else if (isWVT) {
                                            strDBQuery = "SELECT distinct A.EQUIP_ID,B.LOC_DESC FROM TM_ST_EQUIP_CONFIG A, ";
                                            strDBQuery = strDBQuery + "(select eqt_id, loc_desc from gis_st_camera where EWAY_CODE='" + strEWAY_CODE;
                                            strDBQuery = strDBQuery + "' and upper(eqt_type) = 'DET' ) B  ";
                                            strDBQuery = strDBQuery + " WHERE A.EQUIP_ID = B.EQT_ID" + " AND A.DIR='" + strDIR_ID + "' order by A.EQUIP_ID ";
                                        } else if (isKPE) {
                                            strDBQuery = "SELECT distinct A.EQUIP_ID,B.LOC_DESC FROM V_KPE_MCE_EQUIP_MAPPING A, ";
                                            strDBQuery = strDBQuery + "(select eqt_id, loc_desc from GIS_KPE_OPEN_AIDC where EWAY_CODE='" + strEWAY_CODE;
                                            if (strDIR_ID.equals("1")) {
                                                strDBQuery = strDBQuery + "' AND DIR='" + strDIR_ID + "' AND (ROUND(DST_METERS/1000,2) BETWEEN " + dblRoadExitA + " AND " + dblRoadExitB;
                                            } else {
                                                strDBQuery = strDBQuery + "' AND DIR='" + strDIR_ID + "' AND (ROUND(DST_METERS/1000,2) BETWEEN " + dblRoadExitB + " AND " + dblRoadExitA;
                                            }
                                            strDBQuery = strDBQuery + ") and EQT_TYPE = 'AIDC' ) B WHERE A.EQUIP_ID = B.EQT_ID order by A.EQUIP_ID";
                                        } else if (isMCE) {
                                            strDBQuery = "SELECT distinct A.EQUIP_ID,B.LOC_DESC FROM V_KPE_MCE_EQUIP_MAPPING A, ";
                                            strDBQuery = strDBQuery + "(select eqt_id, loc_desc from GIS_KPE_OPEN_AIDC where EWAY_CODE='" + strEWAY_CODE;
                                            if (strDIR_ID.equals("1")) {
                                                strDBQuery = strDBQuery + "' AND DIR='" + strDIR_ID + "' AND (ROUND(DST_METERS/1000,2) BETWEEN " + dblRoadExitA + " AND " + dblRoadExitB;
                                            } else {
                                                strDBQuery = strDBQuery + "' AND DIR='" + strDIR_ID + "' AND (ROUND(DST_METERS/1000,2) BETWEEN " + dblRoadExitB + " AND " + dblRoadExitA;
                                            }
                                            strDBQuery = strDBQuery + ") and EQT_TYPE = 'MIDC' ) B WHERE A.EQUIP_ID = B.EQT_ID order by A.EQUIP_ID";
                                        } else if (isTUN) {
                                            strDBQuery = "SELECT A.EQUIP_ID EQUIP_ID,B.LOC_DESC LOC_DESC FROM EMAS_EQUIP_MAPPING A, GIS_FELS_TRAFFIC_ATTR B";
                                            strDBQuery = strDBQuery + " WHERE A.EQUIP_ID = B.EQT_ID AND B.EWAY_CODE='" + strEWAY_CODE + "' AND B.DIR = '" + strDIR_ID;
                                            if (strDIR_ID.equals("1")) {
                                                strDBQuery = strDBQuery + "' AND B.EQT_TYPE = 'wcs' AND (B.DST_KM BETWEEN " + dblRoadExitA + " AND " + dblRoadExitB + ") order by A.EQUIP_ID";
                                            } else {
                                                strDBQuery = strDBQuery + "' AND B.EQT_TYPE = 'wcs' AND (B.DST_KM BETWEEN " + dblRoadExitB + " AND " + dblRoadExitA + ") order by A.EQUIP_ID";
                                            }
                                        } else {
                                            strDBQuery = "SELECT A.EQUIP_ID EQUIP_ID,B.LOC_DESC LOC_DESC FROM EMAS_EQUIP_MAP A, GIS_FELS_TRAFFIC_ATTR B";
                                            strDBQuery = strDBQuery + " WHERE A.EQUIP_ID = B.EQT_ID AND B.EWAY_CODE='" + strEWAY_CODE + "' AND B.DIR = '" + strDIR_ID;
                                            strDBQuery = strDBQuery + "' AND (B.EQT_TYPE = 'wcs' or B.EQT_TYPE = 'dtt')";
                                            if (strDIR_ID.equals("1")) {
                                                strDBQuery = strDBQuery + " AND (B.DST_KM BETWEEN " + dblRoadExitA + " AND " + dblRoadExitB + ") order by A.EQUIP_ID";
                                            } else {
                                                strDBQuery = strDBQuery + " AND (B.DST_KM BETWEEN " + dblRoadExitB + " AND " + dblRoadExitA + ") order by A.EQUIP_ID";
                                            }
                                        }

                                        MYdboBean.setSQLQuery(strDBQuery);

                                        try {
                                            MYdboBean.makeConnection();												// connect
                                            if (MYdboBean.checkStatement()) {											// create stmt
                                                if (MYdboBean.RunQuery()) {											// exe. query, get rs
                                                    while (MYdboBean.getNextRec()) {									// while get net rec
%>
                                    <option value="<%=MYdboBean.getStrColumn("EQUIP_ID")%>">
                                        <%=MYdboBean.getStrColumn("EQUIP_ID")%> - <%=MYdboBean.getStrColumn("LOC_DESC")%>
                                    </option>
                                    <%
                                                    }
                                                }
                                            }
                                        } catch (Exception e) {
                                            MYdboBean.takeDown();
                                            e.printStackTrace();
                                        }

                                        MYdboBean.takeDown();

                                        isInit = 0;
                                    %>
                                </select> 

                                &nbsp;&nbsp; <b><font face="Bookman Old Style" size="2" color="#2e4057">From</font></b>&nbsp;
                                <input type="text" name="datebox1" size="10" id="from" maxlength="10" value="dd/mm/yyyy" readonly="readonly">

                                &nbsp;&nbsp;&nbsp;&nbsp;

                                <b><font face="Bookman Old Style" size="2" color="#2e4057">To</font></b>&nbsp;
                                <input type="text" name="datebox2" size="10" id="to" maxlength="10" value="dd/mm/yyyy" readonly="readonly">

                            </td>
                        </tr>
                        <tr>
                            <td width="50%" height="30" align="center" colspan="1">
                                <font face="Bookman Old Style" size="2" color="#2e4057"><b>Measure Type</b>&nbsp;
                                <input type="radio" value="1" name="SelIntervalType" >1 mins&nbsp;
                                <input type="radio" value="2" name="SelIntervalType" checked>5 mins&nbsp;</font>
                                </font>
                            </td>
                        </tr>
                        <tr>
                            <td width="29%" height="30" align="center">
                                <font face="Bookman Old Style" size="2" color="#2e4057"><b>Lanes</b>
                                <input type="radio" value="ALL" name="SelLane" checked onclick="updateAllLane()">All &nbsp; 
                                <input type="radio" value="ONE" name="SelLane" onclick="updateLaneByLane()">Lane by lane</font>
                            </td>
                        </tr>
                    </table>

                    <input type="hidden" name="SelRoadType" value="1">
                    <input type="hidden" name="GetEwayName" value="<%=strEWAY_NAME%>">
                    <input type="hidden" name="GetEwayDir" value="<%=strDIR_ID%>">				
                    <input type="hidden" name="SetKey" value="">
                    <input type="hidden" name="stmRequestor" value="<%=sessionUtil.getUser().getRealName()%>">
                    <input type="hidden" name="OrderSetA" value="<%=orderAQuery%>">
                    <input type="hidden" name="OrderSetB" value="<%=orderBQuery%>">

                    <p align="center">
                        <input type="button" value="Submit" id="jButton" tabindex="3" onClick="return validateForm(document.CtStnCfgFrm);">
                    </p>

                    <script>assignControlsValue()</script>

            </div>

        </div>

    </body>

</html>
