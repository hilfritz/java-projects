<%@ page language="java" import="java.util.Calendar, 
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
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Planning - Traffic Count Information - Link</title>

<%@ include file="../webaddress.jsp"%>
<script language="javascript">
function popMsg(Msg)
{
	alert(Msg);
	top.document.location = "<%=STATweb%>Template.jsp";
}
</script>
</head>

<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>
<jsp:useBean id="MYdboBean2" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

<!--
<body background="<%=IMAGEweb%>back.jpg" link="#800080" alink="#800080">
-->
<body bgcolor="#ecf0fe" link="#800080" alink="#800080">

<%	/*String deptId = (String) session.getAttribute("deptId"); 
	if(deptId == null){
		response.sendRedirect(STATweb + "CheckNull.jsp");
	}
	else if(deptId.equals("TP")||deptId.equals("STAT"))
	{*/
%>
<p><b><font color="#000000" size="3" face="Arial">PLANNING - Traffic
Count Information - Link (mid-block)</font></b></p>
<br>
            <ul>
            <li><font face="Bookman Old Style" size="2" color="#000000">Select either EMAS or ERP or TM Loop Detector Count or EMAS Arterial</font> 
			<li><font face="Bookman Old Style" size="2" color="#000000">Select road name if available
            <li><font face="Bookman Old Style" size="2" color="#000000">Click
              OK button to populate the equipment list.</font></li>
            </ul>

<br>
 <form name="TrfCountLinkCfgFrm" method="POST" action="<%=D00002tp%>TP402_TrfCountLink.jsp<%= paramStr %>" target="main">
 <center>
<table border="1" width="80%" style="border-style:1px ridge GRAY" cellspacing="0" cellpadding="0">
  <tr>
    <td width="100%" colspan="4" align="center" height="20" bgcolor="#527acc">
	<font face="Bookman Old Style" color="#FFFFFF" size="2"><b>Select</b></font></td>
  </tr>
  <tr>
    <td width="12%" height="60" bgcolor="#F2F2F2">
	<font face="Bookman Old Style" color="#6600CC" size="2">
	<b><input type="radio" value="EMAS" name="R1" checked>EMAS<br>&nbsp;&nbsp;&nbsp;
      <select size="1" name="EwayName">
	  <%	
			String vcode="";
			String vname="";
			MYdboBean.setSQLQuery("SELECT DISTINCT EWAY_LAB, decode(EWAY_LAB,'TUN','CTE TUNNEL',EWAY_LAB) EWAYNAME FROM EWAY_CONFIG order by 2");	// prepare sql
			try
			{
				MYdboBean.makeConnection();			// connect
				if(MYdboBean.checkStatement())
				{						// create stmt
					if(MYdboBean.RunQuery())
					{					// exe. query, get rs
						while(MYdboBean.getNextRec())
						{									// while get net rec
							vname = MYdboBean.getStrColumn("EWAYNAME");
							vcode = MYdboBean.getStrColumn("EWAY_LAB");
						%>									
							<option value="<%=vcode%>"> &nbsp <%=vname%></option>
						<%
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
      </select></b></font> </td>
    <td width="5%" height="60" bgcolor="#F2F2F2">
	<font face="Bookman Old Style" color="#6600CC" size="2">
	<b><input type="radio" value="ERP" name="R1">ERP</b></font><br>&nbsp;</td>
    <td width="48%" height="60" bgcolor="#F2F2F2">
	<font face="Bookman Old Style" color="#6600CC" size="2">
	<b><input type="radio" value="JUNC" name="R1">TM Loop Detector Count</b></font><br>&nbsp;&nbsp;&nbsp;
	<font size="2" color="#6600CC"><b> <select size="1" name="SITEID">
		<%	
			String siteid="", loc="";
			try
			{
				MYdboBean2.makeConnection();												
				MYdboBean2.setSQLQuery("SELECT DISTINCT SITE_ID, LOCATION FROM TM_SURVEY_CLASS");	
				if(MYdboBean2.checkStatement())
				{											
					if(MYdboBean2.RunQuery())
					{											
						while(MYdboBean2.getNextRec())
						{		
							siteid = MYdboBean2.getStrColumn("SITE_ID");
							loc = MYdboBean2.getStrColumn("LOCATION");
						%>									
							<option value="<%=siteid%>|<%=loc%>"><%=loc%> - <%=siteid%></option>
						<%
						}
					}
				}
			}
			catch(Exception e)
			{
				MYdboBean2.takeDown();
				%>
					<script>popMsg('Access database error!!')</script>
				<%
			}
			MYdboBean2.takeDown();	
		%>
        </select></b></font>
	
	</td>
   <td width="20%" height="60" bgcolor="#F2F2F2">
   <font face="Bookman Old Style" color="#6600CC" size="2">
   <b><input type="radio" value="EA" name="R1" >EMAS Arterial<br>&nbsp;&nbsp;&nbsp;
      <select size="1" name="EAName">
	  <%	
			String str2="";int lncnt=0;
			str2 = "select distinct(case when instrb(substr(a.location_description,instrb(location_description,'(',1,1)) ,',',1,1) = 0 ";
			str2 = str2 + "or instrb(a.location_description,'(',1,1) = 0 then substr(a.location_description,1) else  ";
			str2 = str2 + "rtrim(substr(a.location_description,1,instrb(a.location_description,'(',1,1)+";
			str2 = str2 + "(instrb(substr(a.location_description,instrb(a.location_description,'(',1,1)) ,',',1,1)-2)))||')' end) loc  ";
			str2 = str2 + "from eac_equipment a, GIS_EA_FELS_ATTR b where a.eqpt_code = b.eqt_id and b.eqt_type = 'det' order by 1";
			
			MYdboBean.setSQLQuery(str2);	// prepare sql
			
			try
			{
				MYdboBean.makeConnection();			// connect
				if(MYdboBean.checkStatement())
				{						// create stmt
					if(MYdboBean.RunQuery())
					{					// exe. query, get rs
						while(MYdboBean.getNextRec())
						{									// while get net rec
						%>									
							<option><%=MYdboBean.getStrColumn("loc")%></option>
						<%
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
      </select></b></font> </td>
  </tr>
  <tr>
    <td colspan="4" width="100%" height="30" bgcolor="#e8e8e8">
      <p align="center"><font face="Arial Black"><input type="submit" value="&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;OK&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;" tabindex="3" style="font-family: Arial"></font></td>
  </tr>
</table>
</form>
</center>
<p>&nbsp;&nbsp; </p>
<div align="center" style="width: 1145; height: 16">
</div>

<p><b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="<%=STATweb%>ReportListing.jsp<%= paramStr %>">Back
to Planning Report List</a></font></u></b></p>

</body>

</html>

