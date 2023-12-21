<%@ page language="java" import="java.util.Calendar, 
                                 java.sql.*,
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
<title>Traffic Management - ERP Reduction Report </title>
<script language="JavaScript" src="../DateSelect.js"></script>
<script language="JavaScript" src="../DateCfg.js"></script>

<%@ include file="../webaddress.jsp"%>

<script language="javascript">
function popMsg(Msg)
{
	alert(Msg);
	top.document.location = "<%=STATweb%>Template.jsp";
}

function popDisable()
{
	alert('Please use the date icon to select a date');
	document.location = "<%=STATweb%>TP402_TrfCountLinkCfg.jsp";
}

</script>
</head>

<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

<body background="../images/back.jpg">
<%	/*String deptId = (String) session.getAttribute("deptId"); 
	if(deptId == null)
	{
		response.sendRedirect(STATweb + "CheckNull.jsp");
	}
	else if(deptId.equals("TP")||deptId.equals("STAT"))
	{*/

		String sel="", sql="";
		String selEway="", strTitle="";
		String selName="";
		String selSiteId="";
		String selDir1="", selDir2="";

		String siteid="", loc="";
		String ostnid="", ostnloc="";
		String eqtid="", locdesc="";

		sel = request.getParameter("R1");
		if(sel.equals("ERP"))
		{
			selName = "OSTNID";
			strTitle = "ERP Gantry";
			sql = "Select DISTINCT OSTN_ID, OSTN_LOC, LINK_ID from ERP_OSTN a, ERP_LINK_MAPPING b where a.OSTN_ID=b.OS_ID order by OSTN_LOC";
		}
		else if(sel.equals("JUNC"))
		{
			selSiteId = request.getParameter("SITEID");
			selName = "SITEID";
			strTitle = "Survey Site";
			sql = "SELECT DIR1, DIR2 FROM TP42_COUNT_SITES where SITE_ID=trim('";
			sql = sql.concat(selSiteId);
			sql = sql.concat("')");
		}
		else
		{
			selName = "EQTID";
			selEway = request.getParameter("EwayName");
			strTitle = "Counting Station";
			sql = "SELECT DISTINCT EQT_ID, LINK_ID, LOC_DESC FROM GIS_FELS_TRAFFIC_ATTR a, IR_DIR b, EMAS_EQUIP_MAPPING c where a.EQT_ID=c.EQUIP_ID and a.EQT_TYPE='wcs' and a.EWAY_CODE=b.EWAY_CODE and b.EWAY_NAME='";

			sql = sql.concat(selEway);
			sql = sql.concat("'");
		}
		//out.println("Sql: " + sql + "<br>");
%>

<p><b><font color="#6600CC" size="3" face="Arial">PLANNING - Traffic
Count Information - Link (mid-block)</font></b></p>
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

<div align="center">
  <form name="TrfCountJuncCfgFrm" method="POST" action="DispatchTPL2.jsp?Sel=2" target="_blank">
  <table border="1" cellpadding="0" cellspacing="0" width="500" bordercolor="#990000">
    <tr>
      <td bgcolor="#66FFFF" colspan="2">
	  <%
		if(!sel.equals("JUNC"))
		{
	  %>
        <p align="center"><font size="2" color="#6600CC"><b><%=strTitle%><select size="1" name="<%=selName%>">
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
		 <p align="center"><font color="#6600CC"><b><font face="Bookman Old Style" size="2">Direction<input type="radio" value="1" name="Direction" checked><%=selDir1%>&nbsp;&nbsp; <input type="radio" value="2" name="Direction"><%=selDir2%></b></font>
		<%
			}
		%>
		</td>
    </tr>
  <center>
    <tr>
      <td bgcolor="#99FFCC">
        <p align="center"><font color="#6600CC"><b><font size="2">Start Date: </font><input type="text"
      name="SDATE" size="10" value="dd/mm/yyyy" onFocus="javascript:popDisable()" ;><a href="javascript:show_calendar('TrfCountJuncCfgFrm.SDATE');"
      onmouseover="window.status='Date Picker';return true;"
      onmouseout="window.status='';return true;"><img
      src="../images/show-calendar.gif" width="24" height="22" border="0"></a>&nbsp;</b></font>

      </td>
      <td bgcolor="#99FFCC">
        <p align="center"><font color="#6600CC"><b><font color="#6600CC" size="2">End Date: </font><input type="text"
      name="EDATE" size="10" value="dd/mm/yyyy" onFocus="javascript:popDisable()" ;><a href="javascript:show_calendar('TrfCountJuncCfgFrm.EDATE');"
      onmouseover="window.status='Date Picker';return true;"
      onmouseout="window.status='';return true;"><img
      src="../images/show-calendar.gif" width="24" height="22" border="0"></a></b></font>

      </td>
    </tr>
    <tr>
      <td bgcolor="#99FF99" colspan="2">
        <p align="center"><b><font color="#6600CC">Day Includes&nbsp;&nbsp;&nbsp;
        <input type="checkbox" name="SelWeekDay" value="1" checked>Weekday
      <input type="checkbox" name="SelSatDay" value="1">Saturday&nbsp; <input type="checkbox" name="SelSunDay" value="1">Sunday</font></b>

      </td>
    </tr>
    <tr>
      <td bgcolor="#C0C0C0" colspan="2">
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
	  <p align="center"><input type="submit" value="Submit" name="B1"></td>
    </tr>
  </table>
  </form>
  </center>
</div>

<div align="center">
  <center>
  </center>
</div>

<p><b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="TP402_TrfCountLinkCfg.jsp">Back
to previous page</a></font></u></b></p>
</body>

</html>

