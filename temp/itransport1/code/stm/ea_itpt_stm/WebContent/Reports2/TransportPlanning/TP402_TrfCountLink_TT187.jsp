<%-- 
    Document    : TP402_TrfCountLink.jsp
    Created     : Feb 8, 2012, 10:46:05 AM

    History     : 

    Date           User        Comments
    31.05.2012      HT         Modified 
--%>

<%@ include file="../../websession.jsp"%>

<html>
    
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <title>Planning - Traffic Count Information - Link </title>
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
    </head>
    
    <%@ include file="../../webspecifics2.jsp"%>
    
    <script language="javascript">
        function validateForm(form,button)
        {
            var splitDt1 = null;
            var getSetDate = null;
            var getNewDate = new Date();
            
            if (form.SelWeekDay.checked == false && 
                    form.SelSatDay.checked == false &&
                    form.SelSunDay.checked == false){
                alert("Select days to be included!");
                return false
            }
            
            if (form.SDATE.value == "" || form.SDATE.value == "dd/mm/yyyy")
            {
                    alert("Start date error: Please select a date in dd/mm/yyyy format");
                    form.SDATE.focus();
                    return false;
            }

            if (form.EDATE.value == "" || form.EDATE.value == "dd/mm/yyyy")
            {
                    alert("End date error: Please select a date in dd/mm/yyyy format");
                    form.EDATE.focus();
                    return false;
            }
	     disableButtonForDownload(button);
            splitDt1 = form.SDATE.value.split("/");

            getSetDate = new Date(splitDt1[2], (splitDt1[1]-1), splitDt1[0]);

            document.TrfCountJuncCfgFrm.SetKey.value = setKeyDB(getNewDate, getSetDate);

            form.submit();

            return true;	
        }
    </script>
    
    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

    <body>
        
        <%	
            String getSel="", sql="";
            String selEway="", strTitle="";
            String selName="";
            String selSiteId="";String selSiteLoc="";String Ewaydesc="";
            String selDir1="", selDir2="";

            getSel = request.getParameter("R1");

            if(getSel.equals("ERP"))
            {
                    selName = "OSTNID";
                    strTitle = "ERP Gantry";
                    sql = "Select DISTINCT a.OSTN_ID, a.OSTN_LOC, b.LINK_ID from ERP_OSTN a, ERP_LINK_MAPPING b where a.OSTN_ID=b.OS_ID order by OSTN_LOC";
            }
            else if(getSel.equals("JUNC"))
            {
                    selSiteLoc = request.getParameter("SITEID");
                    if (selSiteLoc==null){selSiteId="";}
                    else {
                    int Index1 = selSiteLoc.indexOf("|");			
                    selSiteId=selSiteLoc.substring(0,Index1).trim();
                    selSiteLoc=selSiteLoc.substring(Index1+1, selSiteLoc.length()).trim();
                    selSiteLoc=selSiteLoc.concat(" - ");
                    selSiteLoc=selSiteLoc.concat(selSiteId);
                    }

                    selName = "SITEID";
                    strTitle = "Survey Site";
                    sql = "SELECT DIR1, DIR2 FROM TP42_COUNT_SITES where SITE_ID=trim('";
                    sql = sql.concat(selSiteId);
                    sql = sql.concat("')");
            }
            else if(getSel.equals("EMAS"))
            {
                    selName = "EQTID";
                    selEway = request.getParameter("EwayName");
                    if(selEway.equals("TUN")){Ewaydesc="CTE TUNNEL";} else {Ewaydesc=selEway;}
                    strTitle = "Counting Station";
                    if(selEway.equals("WVT")||selEway.equals("FCT"))
                    {
                    sql="SELECT DISTINCT A.EQUIP_ID EQT_ID,B.LOC_DESC FROM ST_EQUIP_MAPPING A, ";
                    sql=sql+"(select eqt_id, eway_code,loc_desc from gis_st_camera ) B, EWAY_CONFIG D ";
                    sql=sql+" WHERE A.EQUIP_ID = B.EQT_ID AND B.EWAY_CODE = D.EWAY_CODE AND D.EWAY_LAB='"+selEway;
                    sql=sql+"' order by A.EQUIP_ID ";		
                    }
                    else if(selEway.equals("KPE"))
                    {
                    sql="SELECT DISTINCT A.EQUIP_ID EQT_ID,B.LOC_DESC FROM KPE_EQUIP_MAPPING A, ";
                    sql=sql+"(select eqt_id, eway_code,loc_desc from gis_kpe_open_aidc ) B, EWAY_CONFIG D ";
                    sql=sql+" WHERE A.EQUIP_ID = B.EQT_ID AND B.EWAY_CODE = D.EWAY_CODE AND D.EWAY_LAB='"+selEway;
                    sql=sql+"' order by A.EQUIP_ID ";				
                    }
                    else if(selEway.equals("MCE"))
                    {
                    sql="SELECT DISTINCT A.EQUIP_ID EQT_ID,B.LOC_DESC FROM MCE_EQUIP_MAPPING A, ";
                    sql=sql+"(select eqt_id, eway_code,loc_desc from gis_kpe_open_aidc ) B, EWAY_CONFIG D ";
                    sql=sql+" WHERE A.EQUIP_ID = B.EQT_ID AND B.EWAY_CODE = D.EWAY_CODE AND D.EWAY_LAB='"+selEway;
                    sql=sql+"' order by A.EQUIP_ID ";				
                    }
                    else{

			if(selEway.equals("CTE TUNNEL")){ selEway = "TUN"; }
			
                    sql = "SELECT * FROM ((SELECT DISTINCT a.EQT_ID, a.LOC_DESC FROM GIS_FELS_TRAFFIC_ATTR a, EWAY_CONFIG b, EMAS_EQUIP_MAP c where a.EQT_ID=c.EQUIP_ID and a.EQT_TYPE='wcs' and a.EWAY_CODE=b.EWAY_CODE and b.EWAY_LAB='";
                    sql = sql.concat(selEway);
                    sql = sql.concat("') UNION ALL (SELECT EQT_ID, LOC_DESC FROM GIS_FELS_TRAFFIC_ATTR WHERE EQT_ID LIKE 'dadtt_716035')) order by EQT_ID asc");
                    }
            }
            else if(getSel.equals("EA"))
            {
                    selName = "EQTID";
                    selEway = request.getParameter("EAName");
                    strTitle = "Counting Station";
                    sql = "SELECT DISTINCT a.EQT_ID, b.LOCATION_DESCRIPTION LOC_DESC FROM GIS_EA_FELS_ATTR a, EAC_EQUIPMENT b where a.EQT_TYPE='det' and a.EQT_ID=b.EQPT_CODE and b.LOCATION_DESCRIPTION LIKE '%";
                    sql = sql + ((selEway.trim().length()>0)?selEway.substring(1,selEway.length()-1):"@@@@@@@@@@")+ "%' order by a.eqt_id"; 
            }
        %>
        
        <div align="center">

            <div align="center" style="width: 1024px;">

            <br><p><b><font color="#000000" size="3" face="Arial">TT187 PLANNING - Traffic Count Information - Link (mid-block)</font></b></p>
            <br>
            
            <table>
                <tr>
                    <td align="left">
                        <ol>
                            <font face="Bookman Old Style" size="2" color="#000000"><li>Select a survey site.</li></font>
                            <font face="Bookman Old Style" size="2" color="#000000"><li>Select start and end date of the report to be generated.</li></font>
                            <font face="Bookman Old Style" size="2" color="#000000"><li>Select to include Weekday, Saturday, or Sunday</li></font>
                            <font face="Bookman Old Style" size="2" color="#000000"><li>Click "Submit" button to generate report.</li></font>
                        </ol>
                    </td>
                </tr>
            </table>

            <br>
            <p><b><font size = "2" face="Arial" color="#2e4057">
            <%
                    if(getSel.equals("ERP"))			out.println("ERP");
                    else if(getSel.equals("JUNC"))		{out.println("TM Loop Detector Count:  " + selSiteLoc); }
                    else if(getSel.equals("EMAS"))		{out.println("EMAS:  " + Ewaydesc); }
                    else if(getSel.equals("EA"))		{out.println("EMAS Arterial:  " + selEway); }
            %>
            </font></b></p>
            <br>
            
            <form name="TrfCountJuncCfgFrm" method="POST" action="<%=TransportPlanningDir%>RepGenTransportPlan.jsp?Sel=2" target="_self">
                <table border="1" cellpadding="0" cellspacing="0" width="75%" style="border-style:1px ridge #2e4057">
                    <tr>
                    <td height="30" width="100%">
                        <%
                                if(!getSel.equals("JUNC"))
                                {
                        %>
                        <p align="center"><font size="2" face="Bookman Old Style" color="#2e4057">
                                <b><%=strTitle%>&nbsp;<select size="1" name="<%=selName%>">
                                <%	

                                        try
                                        {
                                                MYdboBean.makeConnection();												
                                                MYdboBean.setSQLQuery(sql);	
                                                if(MYdboBean.checkStatement()){											
                                                        if(MYdboBean.RunQuery()){	
                                                                ResultSet rs = MYdboBean.getResultSet(); 
                                                                while(MYdboBean.getNextRec()){

                                                                        if(getSel.equals("ERP"))
                                                                        {
                                                                                %>									
                                                                                <option value="<%=rs.getString("OSTN_ID")%>"><%=rs.getString("OSTN_LOC")%></option>
                                                                                <%
                                                                        }
                                                                        else
                                                                        {
                                                                                %>
                                                                                <option value="<%=rs.getString("EQT_ID")%>"><%=rs.getString("EQT_ID")%>-<%=rs.getString("LOC_DESC")%></option>
                                                                                <%
                                                                        }
                                                                }
                                                        }
                                                }
                                        }
                                        catch(Exception e)
                                        {
                                            MYdboBean.takeDown();
                                            e.printStackTrace();
                                        }

                                        MYdboBean.takeDown();	
                                %>
                        </select></b></font>
                                <%
                                }
                                else
                                {
                                        MYdboBean.setSQLQuery(sql);
                                        try
                                        {
                                                MYdboBean.makeConnection();												

                                                if(MYdboBean.checkStatement())
                                                {											
                                                        if(MYdboBean.RunQuery())
                                                        {	
                                                                ResultSet rs1 = MYdboBean.getResultSet(); 
                                                                while(MYdboBean.getNextRec())
                                                                {
                                                                        selDir1 = MYdboBean.getStrColumn("DIR1");
                                                                        selDir2 = MYdboBean.getStrColumn("DIR2");
                                                                }						
                                                        }
                                                }
                                        }
                                        catch(Exception e)
                                        {
                                            MYdboBean.takeDown();
                                            e.printStackTrace();
                                        }
                                        MYdboBean.takeDown();
                                %>
                                <p align="center"><font color="#2e4057" face="Bookman Old Style" size="2"><b>Direction</b>
                                <input type="radio" value="1" name="Direction" checked><%=selDir1%>&nbsp;&nbsp; 
                                <input type="radio" value="2" name="Direction"><%=selDir2%></font>
                                <%
                                        }
                                %>
                                </td>
                    </tr>

                    <tr>
                    <td width="100%" height="30">
                        <p align="center"><font color="#2e4057" face="Bookman Old Style" size="2"><b>Start Date:&nbsp;</b> </font><input type="text"
                    name="SDATE" size="10" id="jDatepicker" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">
                        &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;

                                <b><font color="#2e4057" face="Bookman Old Style" size="2">End Date: &nbsp;</font></b><input type="text"
                    name="EDATE" size="10" id="jDatepicker2" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">

                    </td>
                    </tr>
                    <tr>
                    <td  width="100%" height="30">
                        <p align="center"><font color="#2e4057" face="Bookman Old Style" size="2"><b>Day Includes&nbsp;&nbsp;&nbsp;</b>
                        <input type="checkbox" name="SelWeekDay" value="1" checked>Weekday
                    <input type="checkbox" name="SelSatDay" value="1">Saturday&nbsp; <input type="checkbox" name="SelSunDay" value="1">Sunday</font>

                    </td>
                    </tr>
                        <%
                                if(getSel.equals("JUNC")){
                                    %>
                                        <input type="hidden" value="" name="OSTNID">
                                        <input type="hidden" value="" name="EQTID">
                                        <input type="hidden" value=<%=selSiteId%> name="SITEID">
                                        <%
                                }
                                else if(getSel.equals("ERP")){
                                        %>
                                        <input type="hidden" value="" name="SITEID">
                                        <input type="hidden" value="" name="EQTID">
                                        <input type="hidden" value="0" name="Direction">
                                        <%
                                }
                                else{
                                        %>
                                        <input type="hidden" value="" name="OSTNID">
                                        <input type="hidden" value="" name="SITEID">
                                        <input type="hidden" value="0" name="Direction">
                                        <%
                                }
                        %>
                </table>
	     <input type="hidden" name="token" value="">
            <input type="hidden" name = "selR1" value="<%=getSel%>">
            <input type="hidden" name = "selewaylab" value="<%=selEway%>">
            <input type="hidden" name="SetKey" value="">

            <p align="center">
                <input type="button" value="Submit" id="jButton" tabindex="3" name="B1" onClick="javascript: return validateForm(TrfCountJuncCfgFrm,this.id);">
                <input type="button" value="Return" id="jButton2" tabindex="3" name="B1" onClick="javascript:history.back()">
            </p>
    
            </form>
            
        </div>
            
        </div>

    </body>

</html>

