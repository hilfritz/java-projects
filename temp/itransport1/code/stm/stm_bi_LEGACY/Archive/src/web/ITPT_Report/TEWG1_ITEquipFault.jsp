<%@ page language="java" import="java.util.Calendar, 
                                 itransport.stm.constants.basecode.FunctionTypeCode,
                                 itransport.stm.DboBean,
								 itransport.stm.constants.basecode.AccessLevelCode,
                                 itransport.stm.utils.SessionUtil"%>
<%
   SessionUtil sessionUtil = SessionUtil.getInstance();
   sessionUtil.setHttpResponse(response);
   sessionUtil.setHttpRequest(request);
   if (!sessionUtil.checkValidSession())
     return;

   String rptType = (request.getParameter("rptType") != null) ? request.getParameter("rptType") : "";
   String paramStr = "?rptType="+rptType;

   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), null, rptType, true))
      return;
%>
<html>
<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>EXPRESSWAY - Maintenance Report For EMAS Equipment and Connection</title>

<script language="JavaScript" src="DateSelect.js"></script>
<script language="JavaScript" src="DateCfg.js"></script>
<%@ include file="../webaddress.jsp"%>

<script language="javascript">
function popMsg(Msg){
	alert(Msg);
	top.document.location = "<%=ITPTReport%>Template.jsp";
}
function popDisable(){
	alert('Please use the date icon to select a date');
	document.location = "<%=ITPTReport%>TEWG1_ITEquipFault.jsp";
}
</script>
</head>

<body background="images/back.jpg" link="#800080" alink="#800080">

<%
	/*String deptId = (String) session.getAttribute("deptId"); 
	if(deptId == null){
		response.sendRedirect(ITPTReport + "CheckNull.jsp");
	}
	else if(deptId.equals("TEWG")||deptId.equals("ITSC")||deptId.equals("STAT")){*/
%>

<p><b><font color="#6600CC" size="3" face="Arial">i-transport - <span style="font-size:11.0pt;mso-bidi-font-size:
10.0pt;font-family:Arial;mso-fareast-font-family:SimSun;mso-bidi-font-family:
&quot;Times New Roman&quot;;mso-ansi-language:EN-US;mso-fareast-language:EN-US;
mso-bidi-language:AR-SA">Maintenance Report For i-transport equipments</span></font></b></p>
<ul>
    <li><font face="Bookman Old Style" size="2" color="#000000">Select a date by
    clicking on the icon.</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit
    button to confirm.</font></li>
</ul>
<p>&nbsp;&nbsp; <font face="Bookman Old Style" size="2" color="#000000"> </font>&nbsp;
<font face="Bookman Old Style" size="2" color="#000000"> </font></p>
<div align="center">
  <center>
  <form name="ITEquipFaultCfgFrm" method="POST" action="<%=ITPTReport%>DispatchTEL2.jsp?Sel=A" target="_blank">
  <table border="1" cellpadding="0" cellspacing="0" width="100%" bordercolor="#990000">
    <tr>
      <td width="100%" height="20" bgcolor="#000000" align="center">
        <b><font face="Bookman Old Style" size="2" color="#FFFFFF">Report
        Date:</font>
 </b>
      </td>
    </tr>
    <tr>
      <td width="100%" height="30" bgcolor="#FFFF00" align="center">
        <font face="Bookman Old Style" size="2" color="#6600CC"><b>&nbsp; </b></font>
<input type="text"
      name="datebox1" size="10" value="dd/mm/yyyy" onFocus="javascript:popDisable()";><a href="javascript:show_calendar('ITEquipFaultCfgFrm.datebox1');"
      onmouseover="window.status='Date Picker';return true;"
      onmouseout="window.status='';return true;"><img
      src="images/show-calendar.gif" width="24" height="22" border="0"></a>
      </td>
    </tr>
    
    <tr>
      <td width="100%" height="30" bgcolor="#C0C0C0" colspan="3">
        <p align="center"><font face="Arial Black"><input type="submit" value="Submit" tabindex="3" style="font-family: Arial">
      </font>
        </td>
    </tr>
  </table>
  </form>
  </center>
</div>
<p>&nbsp;&nbsp; </p>
<p>&nbsp;</p>

<p><b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="<%=ITPTReport%><%=ITPTReport%>ReportListing.jsp<%= paramStr %>">Back
to i-transport Report List</a></font></u></b></p>

</body>

</html>

