
<%@ include file="../websession.jsp"%>

<%!

    /* Declarations of the variables that will be used throughout the page */
    String strDBQuery = "", strTmpRequest = "";
        
    double dblRoadExitA = 0.00, dblRoadExitB = 0.00;
    
    String strRoadDirectionID = "", strRoadExitAID = "", strRoadExitBID = "";
    
    String strEWAY_NAME = "", strEWAY_CODE = "", strDIR_ID = "";
    
    int isInit = 0;
    
    boolean isTUN = false, isWVT = false, isFCT = false, isKPE = false;
    
    String[] arrSteps = {"Select a Road.", "Select Date.", "Click Submit button to confirm."};
    
    public void activateTunnel(){
        isTUN = true; isWVT = false; isFCT = false; isKPE = false;
    }
    
    public void activateWVT(){
        isTUN = false; isWVT = true; isFCT = false; isKPE = false;
    }

    public void activateFCT(){
        isTUN = false; isWVT = false; isFCT = true; isKPE = false;
    }           
    
    public void activateKPE(){
        isTUN = false; isWVT = false; isFCT = false; isKPE = true;
    }  
    
    public void deactivateAll(){
        isTUN = false; isWVT = false; isFCT = false; isKPE = false;
    }  
    
%>

<%
   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "RS-001", rptType, true))
     return;

    strRoadExitAID = request.getParameter("RoadExitA");
    strRoadExitBID = request.getParameter("RoadExitB");
    strRoadDirectionID = request.getParameter("RoadDirection");
    
    if (strRoadDirectionID == null) strRoadDirectionID="";
    
    if (strRoadExitAID == null) { strRoadExitAID=""; }
    else{ 
        try {
            dblRoadExitA = Double.parseDouble(strRoadExitAID);
        }catch(Exception e){}
    }
    
    if (strRoadExitBID == null) { strRoadExitBID=""; }
    else{ 
        try {
            dblRoadExitB = Double.parseDouble(strRoadExitBID);
        }catch(Exception e){}
    }
        
    if (strRoadDirectionID != ""){
        String[] strTmpSplit = strRoadDirectionID.split("-");
        strEWAY_NAME = strTmpSplit[0].trim();
        strDIR_ID = strTmpSplit[1].trim(); 
        strEWAY_CODE = strTmpSplit[2].trim(); 
        
        if(strEWAY_NAME.toString().equals("TUN")){ activateTunnel(); }
        else if(strEWAY_NAME.toString().equals("CTE TUNNEL")) { activateWVT(); }
        else if(strEWAY_NAME.toString().equals("WVT")) { activateWVT(); }
        else if(strEWAY_NAME.toString().equals("FCT")) { activateFCT(); }
        else if(strEWAY_NAME.toString().equals("KPE")) { activateKPE(); }
        else{deactivateAll();}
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
        <link type="text/css" href="../css/jspPages.css" rel="Stylesheet"/>
        <link rel="stylesheet" href="../css/stmPage.css" type="text/css" />
        <%@ include file="../webaddress.jsp"%>

    </head>

<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean">
</jsp:useBean>


<script language="JavaScript" type="text/javascript">


function validateDate(input){

    var validformat=/^\d{2}\/\d{2}\/\d{4}$/; 

    var dateval = input;

    if (!validformat.test(dateval))
        return false;
    else
    { 
        //Detailed check for valid date ranges
        var dayfield=dateval.split("/")[0];
        var monthfield=dateval.split("/")[1];
        var yearfield=dateval.split("/")[2];
        var dayobj = new Date(yearfield, monthfield-1, dayfield);

        if ((dayobj.getMonth()+1!=monthfield)||(dayobj.getDate()!=dayfield)||(dayobj.getFullYear()!=yearfield)){
            return false;
        }else{
            return true;
        }
    }

    return false;
}    

function validateForm(form){

    var numA = Number(document.CtStnCfgFrm.RoadExitA.value);
    var numB = Number(document.CtStnCfgFrm.RoadExitB.value);

    if (numA > numB){
        alert('Exit A ref point is larger than Exit B.\n');
        return false;
    } 

    if (form.EquipmentID.value == null || form.EquipmentID.value == "")
    {
        alert('Camera Id cannot be null or blank.\n');
        return false;
    }

    if (!validateDate(form.datebox1.value))
    {
        alert('Start date error: Please select a date in dd/mm/yyyy format.\n');
        form.datebox1.focus();
        return false;
    }

    if (!validateDate(form.datebox2.value))
    {
        alert('End date error: Please select a date in dd/mm/yyyy format.\n');
        form.datebox2.focus();
        return false;
    }

    form.submit();
    return true;

}    


function popMsg(Msg){
        alert(Msg);
        top.document.location = "<%=STATweb%>Template.jsp";
}

function popDisable(){
        alert('Please use the date icon to select a date');
}


function reloadForm(SelRoad,datebox1,datebox2,SelExitA,SelExitB){

    document.location = "<%=D00003rs%>RDSEU701_ExWayCfg.jsp<%= paramStr %>&RoadDirection="+SelRoad+"&datebox1="
                        +datebox1+"&datebox2="+datebox2+"&RoadExitA="+SelExitA+"&RoadExitB="+SelExitB;

}

function assignControlsValue(){

    if("<%=strRoadDirectionID%>"==""){
        //document.CtStnCfgFrm.RoadDirection.value=getRoadDir;
    }else{
        document.CtStnCfgFrm.RoadDirection.value = "<%=strRoadDirectionID%>";
    }

    if("<%=strRoadExitAID%>"==""){
        //document.CtStnCfgFrm.RoadExitA.value = getExitRoadA;
    }else{
        document.CtStnCfgFrm.RoadExitA.value = "<%=strRoadExitAID%>";
    }

    if("<%=strRoadExitBID%>"==""){
        //document.CtStnCfgFrm.RoadExitB.value = getExitRoadB;
    }else{
        document.CtStnCfgFrm.RoadExitB.value = "<%=strRoadExitBID%>";
    }

}


</script>

<body>

    <div align="center">
        
        <br>
        <p><b><font color="#000000" size="3" face="Arial">ROAD SAFETY ENG - Expressway Counting Station Report</font></b></p>
        <br>
        <table border="0" cellpadding="0" cellspacing="0" >

        <tr>

            <td align="left">
                <ol>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Select a Road according to Direction.</li></font>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Select a Road Exit A and Exit B.</li></font>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Select an Equipment.</li></font>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Select Date (Maximum of 1 Month Selection)</li></font>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Click Submit button to confirm.</li></font>
                </ol>
            </td>
            
        </tr>
        
        </table>

    </div>

    <br>

    <div align="center">

    <form name="CtStnCfgFrm" method="POST" action="<%=D00003rs%>DispatchRDSEU2.jsp?Sel=1" target="_self">
        
        <table border="1" cellpadding="0" cellspacing="0" width="1024" style="border-style:1px ridge GRAY" id="table1" bgcolor="#F2F2F2">

        <tr>

            <td align="center"><b><font face="Bookman Old Style" size="2" color="#2e4057">Select Road and Direction</font></b>

            <select size="1" id="RoadDirection" name="RoadDirection" onchange="javascript:reloadForm(RoadDirection.value,datebox1.value,datebox2.value,'','');">

        <%

            MYdboBean.setSQLQuery("SELECT ir_dir.dir_id,ir_dir.dir_desc,eway_config.eway_code,eway_config.eway_lab, " + 
                                  "decode(eway_config.eway_lab,'TUN','CTE TUNNEL',eway_config.eway_lab) eway_name FROM IR_DIR, eway_config " +
                                  " where ir_dir.eway_code=eway_config.eway_code order by 5,1");

            try{
                MYdboBean.makeConnection();	// connect

                if(MYdboBean.checkStatement()){	// create stmt

                    if(MYdboBean.RunQuery()){ // exe. query, get rs

                        while(MYdboBean.getNextRec()){	 // while get net rec
                            if(isInit == 0){
                                strRoadDirectionID = MYdboBean.getStrColumn("EWAY_NAME")+"-"+
                                                     MYdboBean.getStrColumn("DIR_ID")+"-"+
                                                     MYdboBean.getStrColumn("EWAY_CODE");
                                strDIR_ID = MYdboBean.getStrColumn("DIR_ID");
                                strEWAY_CODE = MYdboBean.getStrColumn("EWAY_CODE");
                                strEWAY_NAME = MYdboBean.getStrColumn("EWAY_NAME");
                                isInit++;
        %>
                            <option value="<%=MYdboBean.getStrColumn("EWAY_NAME")%>-<%=MYdboBean.getStrColumn("DIR_ID")%>-<%=MYdboBean.getStrColumn("EWAY_CODE")%>" selected="selected" >
                                <%=MYdboBean.getStrColumn("EWAY_NAME")%> - <%=MYdboBean.getStrColumn("DIR_DESC")%>
                            </option>                                        
        <%
                            }else{
        %>
                            <option value="<%=MYdboBean.getStrColumn("EWAY_NAME")%>-<%=MYdboBean.getStrColumn("DIR_ID")%>-<%=MYdboBean.getStrColumn("EWAY_CODE")%>" >
                                <%=MYdboBean.getStrColumn("EWAY_NAME")%> - <%=MYdboBean.getStrColumn("DIR_DESC")%>
                            </option>                                        
        <%
                            }
                        }
                    }
                }
            }catch(Exception e){
                MYdboBean.takeDown();
        %>
                        <script>popMsg('Error 10001: Expressway Road Configuration')</script>
        <%
            }
            MYdboBean.takeDown();

            strRoadDirectionID = request.getParameter("RoadDirection");
            
            if (strRoadDirectionID == null) {
                strRoadDirectionID="";
            }else if (strRoadDirectionID != ""){
                String[] strTmpSplit = strRoadDirectionID.split("-");
                strEWAY_NAME = strTmpSplit[0].trim();
                strDIR_ID = strTmpSplit[1].trim(); 
                strEWAY_CODE = strTmpSplit[2].trim(); 

                if(strEWAY_NAME.toString().equals("TUN")){ activateTunnel(); }
                else if(strEWAY_NAME.toString().equals("WVT")) { activateWVT(); }
                else if(strEWAY_NAME.toString().equals("FCT")) { activateFCT(); }
                else if(strEWAY_NAME.toString().equals("KPE")) { activateKPE(); }
                else{deactivateAll();}
            }
            
            
        %>

            </select>

            </td>
            
        </tr>

        <tr>
                
            <td align="center"><b><font face="Bookman Old Style" size="2" color="#2e4057">From (Exit A)</font></b>&nbsp;
            
            <select size="1" id="RoadExitA" name="RoadExitA" onchange="javascript:reloadForm(RoadDirection.value,datebox1.value,datebox2.value,RoadExitA.value,RoadExitB.value);">
            
            <%

                if (strEWAY_NAME.equals("CTE")){
                    MYdboBean.setSQLQuery("select OBJ_ID,REF_POINT,OBJ_DESC from EWAY_ENT_EXT_DESC WHERE EWAY_NAME='CTE' "
                                        +"and DIR ='"+strDIR_ID+"' and OBJ_ID LIKE '%exi_cte%' order by REF_POINT");
                }else if (strEWAY_NAME.equals("TUN")||strEWAY_NAME.equals("CTE TUNNEL")){
                    MYdboBean.setSQLQuery("select OBJ_ID,REF_POINT,OBJ_DESC from EWAY_ENT_EXT_DESC WHERE EWAY_NAME='CTE' "
                                        +"and DIR ='"+strDIR_ID+"' and OBJ_ID LIKE '%exi_tun%' order by REF_POINT");
                }else{
                    MYdboBean.setSQLQuery("select OBJ_ID,REF_POINT,OBJ_DESC from EWAY_ENT_EXT_DESC WHERE EWAY_NAME='"+strEWAY_NAME+"' "
                                        +"and DIR ='"+strDIR_ID+"' and OBJ_ID LIKE '%exi_%' order by REF_POINT");
                }
            
                try{
                    MYdboBean.makeConnection();												// connect
                    if(MYdboBean.checkStatement()){											// create stmt
                        if(MYdboBean.RunQuery()){											// exe. query, get rs
                            while(MYdboBean.getNextRec()){	// while get net rec	

                                if(isInit == 1){
                                    dblRoadExitA = Double.parseDouble(MYdboBean.getStrColumn("REF_POINT"));
                                    strRoadExitAID = MYdboBean.getStrColumn("REF_POINT");
                                    isInit++;
            %>
                                <option value="<%=MYdboBean.getStrColumn("REF_POINT")%>" selected="selected">
                                    <%=MYdboBean.getStrColumn("REF_POINT")+ " - "+ (MYdboBean.getStrColumn("OBJ_DESC")) 
                                    + " (" +(MYdboBean.getStrColumn("OBJ_ID"))+ ") " %>
                                </option>
            <%
                                }else{
            %>
                                <option value="<%=MYdboBean.getStrColumn("REF_POINT")%>">
                                    <%=MYdboBean.getStrColumn("REF_POINT")+ " - "+ (MYdboBean.getStrColumn("OBJ_DESC")) 
                                    + " (" +(MYdboBean.getStrColumn("OBJ_ID"))+ ") " %>
                                </option>
            <%
                                }
                            }
                        }
                    }
                }catch(Exception e){
                    MYdboBean.takeDown();
                    e.printStackTrace();
            %>
                    <script>popMsg('Error 10002: Exit A Kilometer Marking')</script>
            <%
                }

                MYdboBean.takeDown();
            %> 
            
            </select>

            &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
            
            <b><font face="Bookman Old Style" size="2" color="#2e4057">To (Exit B)</font></b>
            
            <select size="1" id="RoadExitB" name="RoadExitB" onchange="javascript:reloadForm(RoadDirection.value,datebox1.value,datebox2.value,RoadExitA.value,RoadExitB.value);">
            
            <%
            
                if (strEWAY_NAME.equals("CTE")){
                    MYdboBean.setSQLQuery("select OBJ_ID,REF_POINT,OBJ_DESC from EWAY_ENT_EXT_DESC WHERE EWAY_NAME='CTE' "
                                        +"and DIR ='"+strDIR_ID+"' and OBJ_ID LIKE '%exi_cte%' order by REF_POINT");
                }else if (strEWAY_NAME.equals("TUN")||strEWAY_NAME.equals("CTE TUNNEL")){
                    MYdboBean.setSQLQuery("select OBJ_ID,REF_POINT,OBJ_DESC from EWAY_ENT_EXT_DESC WHERE EWAY_NAME='CTE' "
                                        +"and DIR ='"+strDIR_ID+"' and OBJ_ID LIKE '%exi_tun%' order by REF_POINT");
                }else{
                    MYdboBean.setSQLQuery("select OBJ_ID,REF_POINT,OBJ_DESC from EWAY_ENT_EXT_DESC WHERE EWAY_NAME='"+strEWAY_NAME+"' "
                                        +"and DIR ='"+strDIR_ID+"' and OBJ_ID LIKE '%exi_%' order by REF_POINT");
                }
                
                try{
                    MYdboBean.makeConnection();												// connect
                    if(MYdboBean.checkStatement()){											// create stmt
                        if(MYdboBean.RunQuery()){											// exe. query, get rs
                            while(MYdboBean.getNextRec()){	// while get net rec	
                                if(dblRoadExitA < Double.parseDouble(MYdboBean.getStrColumn("REF_POINT"))){
                                    if(isInit == 2){
                                        strRoadExitBID = MYdboBean.getStrColumn("REF_POINT");
                                        dblRoadExitB = Double.parseDouble(MYdboBean.getStrColumn("REF_POINT"));
                                        isInit++;
            %>
                                <option value="<%=MYdboBean.getStrColumn("REF_POINT")%>" selected="selected">
                                    <%=MYdboBean.getStrColumn("REF_POINT")+ " - "+ (MYdboBean.getStrColumn("OBJ_DESC")) 
                                    + " (" +(MYdboBean.getStrColumn("OBJ_ID"))+ ") " %>
                                </option>
            <%
                                    }else{
            %>
                                <option value="<%=MYdboBean.getStrColumn("REF_POINT")%>">
                                    <%=MYdboBean.getStrColumn("REF_POINT")+ " - "+ (MYdboBean.getStrColumn("OBJ_DESC")) 
                                    + " (" +(MYdboBean.getStrColumn("OBJ_ID"))+ ") " %>
                                </option>
            <%
                                    }
                                }
                            }
                        }
                    }
                }catch(Exception e){
                    MYdboBean.takeDown();
            %>
                    <script>popMsg('Error 10003: Exit B Kilometer Marking')</script>
            <%
                }

                MYdboBean.takeDown();

            %> 
            
            </select>
            </td>
        </tr>
   
        <tr>
            <td align="center"><b><font face="Bookman Old Style" size="2" color="#2e4057">Equipment:</font></b> &nbsp;
            <select size="1"  name="EquipmentID" id="EquipmentID">

            <%
            
                strRoadExitAID = request.getParameter("RoadExitA");
                strRoadExitBID = request.getParameter("RoadExitB");

                if (strRoadExitAID == null) { strRoadExitAID=""; }
                else{ 
                    try {
                        dblRoadExitA = Double.parseDouble(strRoadExitAID);
                    }catch(Exception e){}
                }

                if (strRoadExitBID == null) { strRoadExitBID=""; }
                else{ 
                    try {
                        dblRoadExitB = Double.parseDouble(strRoadExitBID);
                    }catch(Exception e){}
                }
        
            
                    if (isFCT){
			strDBQuery="SELECT distinct A.EQUIP_ID,B.LOC_DESC FROM ST_EQUIP_MAPPING A, ";
			strDBQuery=strDBQuery+"(select eqt_id, loc_desc from gis_st_camera where EWAY_CODE='"+strEWAY_CODE+"' AND DIR='"+strDIR_ID; 
			strDBQuery=strDBQuery+"' and upper(eqt_type) = 'DET' ) B  ";
			strDBQuery=strDBQuery+" WHERE A.EQUIP_ID = B.EQT_ID order by A.EQUIP_ID "; 
			}
                    else if (isWVT){
			strDBQuery="SELECT distinct A.EQUIP_ID,B.LOC_DESC FROM ST_EQUIP_MAPPING A, ";
			strDBQuery=strDBQuery+"(select eqt_id, loc_desc from gis_st_camera where EWAY_CODE='"+strEWAY_CODE+"' AND DIR='"+strDIR_ID; 
			strDBQuery=strDBQuery+"' and upper(eqt_type) = 'DET' ) B  ";
			strDBQuery=strDBQuery+" WHERE A.EQUIP_ID = B.EQT_ID order by A.EQUIP_ID ";
			}
                    else if(isKPE){
			strDBQuery="SELECT distinct A.EQUIP_ID,B.LOC_DESC FROM KPE_EQUIP_MAPPING A, ";
			strDBQuery=strDBQuery+"(select eqt_id, loc_desc from GIS_KPE_OPEN_AIDC where EWAY_CODE='"+strEWAY_CODE; 
			strDBQuery=strDBQuery+"' AND DIR='"+strDIR_ID+"' AND (ROUND(DST_METERS/1000,2) BETWEEN "+dblRoadExitA+" AND "+dblRoadExitB;	
			strDBQuery=strDBQuery+") and EQT_TYPE = 'AIDC' ) B WHERE A.EQUIP_ID = B.EQT_ID order by A.EQUIP_ID";
			}
                    else if(isTUN){
			strDBQuery="SELECT A.EQUIP_ID EQUIP_ID,B.LOC_DESC LOC_DESC FROM EMAS_EQUIP_MAPPING A, GIS_FELS_TRAFFIC_ATTR B";
			strDBQuery=strDBQuery+" WHERE A.EQUIP_ID = B.EQT_ID AND B.EWAY_CODE='"+strEWAY_CODE+"' AND B.DIR = '"+strDIR_ID;
			strDBQuery=strDBQuery+"' AND B.EQT_TYPE = 'wcs' order by A.EQUIP_ID"; 
			}
                    else {
			strDBQuery="SELECT A.EQUIP_ID EQUIP_ID,B.LOC_DESC LOC_DESC FROM EMAS_EQUIP_MAPPING A, GIS_FELS_TRAFFIC_ATTR B";
			strDBQuery=strDBQuery+" WHERE A.EQUIP_ID = B.EQT_ID AND B.EWAY_CODE='"+strEWAY_CODE+"' AND B.DIR = '"+strDIR_ID;
			strDBQuery=strDBQuery+"' AND B.EQT_TYPE = 'wcs' "; 
			strDBQuery=strDBQuery+" AND (B.DST_KM BETWEEN "+dblRoadExitA+" AND "+dblRoadExitB+") order by A.EQUIP_ID";			
			}
            
                MYdboBean.setSQLQuery(strDBQuery);

                try{
                        MYdboBean.makeConnection();												// connect
                        if(MYdboBean.checkStatement()){											// create stmt
                                if(MYdboBean.RunQuery()){											// exe. query, get rs
                                        while(MYdboBean.getNextRec()){									// while get net rec
            %>
                                            <option value="<%=MYdboBean.getStrColumn("EQUIP_ID")%>">
                                                <%=MYdboBean.getStrColumn("EQUIP_ID")%> - <%=MYdboBean.getStrColumn("LOC_DESC")%>
                                            </option>
            <%
                                        }
                                }
                        }
                }catch(Exception e){
                        MYdboBean.takeDown();
                        %>
                                <script>popMsg('Error 10004: Equipment Device Query')</script>
                        <%
                }
                
                MYdboBean.takeDown();

                isInit = 0;
            %>
            </select> 

            &nbsp;&nbsp; <b><font face="Bookman Old Style" size="2" color="#2e4057">From</font></b>&nbsp;
            <input type="text" name="datebox1" size="10" id="jDatepicker" maxlength="10" value="dd/mm/yyyy" 
                   onchange="diffStartDate(dateStartInMonths(datebox1.value),datebox1.value,datebox2.value, document.CtStnCfgFrm.datebox1,'a month')">

                &nbsp;&nbsp;&nbsp;&nbsp;

            <b><font face="Bookman Old Style" size="2" color="#2e4057">To</font></b>&nbsp;
            <input type="text" name="datebox2" size="10" id="jDatepicker2" maxlength="10" value="dd/mm/yyyy" 
                   onchange="diffEndDate(dateEndInMonths(datebox1.value),datebox1.value,datebox2.value, document.CtStnCfgFrm.datebox2,'a month')">

            </td>
            
        </tr>

        </table>
    
        <input type="hidden" name="SelRoadType" value="1">
        <input type="hidden" name="GetEwayName" value="<%=strEWAY_NAME%>">
                
    </form>

    </div>

    <p align="center">
        <input type="button" value="Submit" id="jButton" tabindex="3" onClick="return validateForm(document.CtStnCfgFrm);">
    </p>

    <script>assignControlsValue()</script>
    
</body>

</html>
