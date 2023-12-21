<%@ page language="java" import="java.util.Calendar,java.util.*,java.sql.*,java.lang.*,java.text.*,java.io.*,
                                 itransport.stm.constants.basecode.FunctionTypeCode,
                                 itransport.stm.DboBean,
                                 itransport.stm.utils.SessionUtil"%>
<%
   SessionUtil sessionUtil = SessionUtil.getInstance();
   sessionUtil.setHttpResponse(response);
   sessionUtil.setHttpRequest(request);
   if (!sessionUtil.checkValidSession())
     return;

   String rptType = (request.getParameter("rptType") != null) ? request.getParameter("rptType") : "";
   String paramStr = "?rptType="+rptType;

   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "TP-001", rptType, true))
      return;

%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Planning - Traffic Count Information - Link </title>
<script language="JavaScript" src="../DateSelect.js"></script>
<script language="JavaScript" src="../DateCfg.js"></script>

<%@ include file="../webaddress.jsp"%>

<script language="javascript">
function popMsg(Msg)
{
	alert(Msg);
	top.document.location = "<%=STATweb%>Template.html";
}

function popDisable()
{
	alert('Please use the date icon to select a date');
}

function validateDate(input){
	var validformat=/^\d{2}\/\d{2}\/\d{4}$/ 
	var returnval=false;
	var dateval = input;

	if (!validformat.test(dateval))
	   returnval = false;
	else
	{ 
	  //Detailed check for valid date ranges
	  var dayfield=dateval.split("/")[0];
	  var monthfield=dateval.split("/")[1];
	  var yearfield=dateval.split("/")[2];
	  var dayobj = new Date(yearfield, monthfield-1, dayfield)
	  if ((dayobj.getMonth()+1!=monthfield)||(dayobj.getDate()!=dayfield)||(dayobj.getFullYear()!=yearfield))
	     returnval=false;
	   else
	   returnval=true;
	}

	return returnval;
}

function validateForm(form)
{
	if (!validateDate(form.SDATE.value))
	{
		alert("Start date error: Please select a date in dd/mm/yyyy format");
		form.SDATE.focus();
		return false;
	}

	if (!validateDate(form.EDATE.value))
	{
		alert("End date error: Please select a date in dd/mm/yyyy format");
		form.EDATE.focus();
		return false;
	}

	form.submit();

	return true;	
}
</script>

</head>

<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

<!--
<body background="<%=IMAGEweb%>back.jpg" link="#800080" alink="#800080">
-->
<body bgcolor="#ecf0fe" link="#800080" alink="#800080">
<%	
		String sel="", sql="";
		String selEway="", strTitle="";
		String selName="";
		String selSiteId="";String selSiteLoc="";String Ewaydesc="";
		String selDir1="", selDir2="";

		String siteid="", loc="";
		String ostnid="", ostnloc="";
		String eqtid="", locdesc="";

		sel = request.getParameter("R1");
		if(sel.equals("ERP"))
		{
			selName = "OSTNID";
			strTitle = "ERP Gantry";
			sql = "Select DISTINCT a.OSTN_ID, a.OSTN_LOC, b.LINK_ID from ERP_OSTN a, ERP_LINK_MAPPING b where a.OSTN_ID=b.OS_ID order by OSTN_LOC";
		}
		else if(sel.equals("JUNC"))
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
		else if(sel.equals("EMAS"))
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
			else{
			sql = "SELECT DISTINCT a.EQT_ID, a.LOC_DESC FROM GIS_FELS_TRAFFIC_ATTR a, EWAY_CONFIG b, EMAS_EQUIP_MAPPING c where a.EQT_ID=c.EQUIP_ID and a.EQT_TYPE='wcs' and a.EWAY_CODE=b.EWAY_CODE and b.EWAY_LAB='";

			sql = sql.concat(selEway);
			sql = sql.concat("'");
			}
		}
		else if(sel.equals("EA"))
		{
			selName = "EQTID";
			selEway = request.getParameter("EAName");
			strTitle = "Counting Station";
			sql = "SELECT DISTINCT a.EQT_ID, b.LOCATION_DESCRIPTION LOC_DESC FROM GIS_EA_FELS_ATTR a, EAC_EQUIPMENT b where a.EQT_TYPE='det' and a.EQT_ID=b.EQPT_CODE and b.LOCATION_DESCRIPTION LIKE '%";
			sql = sql + ((selEway.trim().length()>0)?selEway.substring(1,selEway.length()-1):"@@@@@@@@@@")+ "%' order by a.eqt_id"; 
		}
		//out.println("Sql: " + sql + "<br>");
%>

<p><b><font color="#000000" size="3" face="Arial">PLANNING - Traffic
Count Information - Link (mid-block)</font></b></p>
<br>
<ul>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select a survey
    site.</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select start and end date
    of the report to be generated.</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select to include
    Weekday, Saturday, or Sunday</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit
    button to confirm.</font></li>
</ul>
<br>
<p><b><font size = "2" face="Arial" color="#FF0000">
<%
	if(sel.equals("ERP"))			out.println("ERP");
	else if(sel.equals("JUNC"))		{out.println("TM Loop Detector Count:  " + selSiteLoc); }
	else if(sel.equals("EMAS"))		{out.println("EMAS:  " + Ewaydesc); }
	else if(sel.equals("EA"))		{out.println("EMAS Arterial:  " + selEway); }
%>
 </font></b></p>
<br>
<div align="center">
  <form name="TrfCountJuncCfgFrm" method="POST" action="DispatchTPL2.jsp?Sel=2" target="_blank">
  <table border="1" cellpadding="0" cellspacing="0" width="75%" style="border-style:1px ridge GRAY">
    <tr>
      <td bgcolor="#F2F2F2" height="30" width="100%">
	  <%
		if(!sel.equals("JUNC"))
		{
	  %>
        <p align="center"><font size="2" face="Bookman Old Style" color="#6600CC">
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
							
							if(sel.equals("ERP"))
							{
								ostnid = rs.getString("OSTN_ID");
								ostnloc = rs.getString("OSTN_LOC");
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
				%>
					<script>popMsg('Access database error!!')</script>
				<%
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
				%>
					<script>popMsg('Access database error for direction!!')</script>
				<%
			}
			MYdboBean.takeDown();
		%>
		 <p align="center"><font color="#6600CC" face="Bookman Old Style" size="2"><b>Direction</b>
		 <input type="radio" value="1" name="Direction" checked><%=selDir1%>&nbsp;&nbsp; 
		 <input type="radio" value="2" name="Direction"><%=selDir2%></font>
		<%
			}
		%>
		</td>
    </tr>

    <tr>
      <td bgcolor="#F2F2F2" width="100%" height="30">
        <p align="center"><font color="#6600CC" face="Bookman Old Style" size="2"><b>Start Date:&nbsp;</b> </font><input type="text"
      name="SDATE" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">
	  <a href="javascript:show_calendar('TrfCountJuncCfgFrm.SDATE');"
      onmouseover="window.status='Date Picker';return true;"
      onmouseout="window.status='';return true;"><img
      src="<%=IMAGEweb%>show-calendar.gif" width="24" height="22" border="0"></a>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;

		<b><font color="#6600CC" face="Bookman Old Style" size="2">End Date: &nbsp;</font></b><input type="text"
      name="EDATE" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">
	  <a href="javascript:show_calendar('TrfCountJuncCfgFrm.EDATE');"
      onmouseover="window.status='Date Picker';return true;"
      onmouseout="window.status='';return true;"><img
      src="<%=IMAGEweb%>show-calendar.gif" width="24" height="22" border="0"></a>

      </td>
    </tr>
    <tr>
      <td bgcolor="#F2F2F2"  width="100%" height="30">
        <p align="center"><font color="#6600CC" face="Bookman Old Style" size="2"><b>Day Includes&nbsp;&nbsp;&nbsp;</b>
        <input type="checkbox" name="SelWeekDay" value="1" checked>Weekday
      <input type="checkbox" name="SelSatDay" value="1">Saturday&nbsp; <input type="checkbox" name="SelSunDay" value="1">Sunday</font>

      </td>
    </tr>
    <tr>
      <td bgcolor="#e8e8e8"  width="100%" height="30">
	  <%
		if(sel.equals("JUNC")){
		    %>
			<input type="hidden" value="" name="OSTNID">
			<input type="hidden" value="" name="EQTID">
			<input type="hidden" value=<%=selSiteId%> name="SITEID">
			<%
		}
		else if(sel.equals("ERP")){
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
	  <p align="center"><input type="button" value="Submit" name="B1" onClick="javascript: return validateForm(TrfCountJuncCfgFrm);"></td>
    </tr>
  </table>
  <input type="hidden" name = "selR1" value="<%=sel%>">
  <input type="hidden" name = "selewaylab" value="<%=selEway%>">
  </form>
</div>
<p>&nbsp;</p>
<div align="center" style="width: 1145; height: 16">
</div>

<p><b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="<%=D00002tp%>TP402_TrfCountLinkCfg.jsp<%= paramStr %>">Back
to previous page</a></font></u></b></p>

</body>

</html>

