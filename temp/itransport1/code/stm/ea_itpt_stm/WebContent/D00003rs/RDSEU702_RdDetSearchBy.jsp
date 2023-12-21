<%@ page language="java" import="java.util.Calendar, java.sql.*,itransport.stm.*,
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

   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "RS-004", rptType, true))
     return;
%>

<html>
<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 5.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Road Safety Eng - Road Detector Report</title>
<%@ include file="../webaddress.jsp"%>
<script language="JavaScript" src="../DateSelect.js"></script>
<script language="JavaScript" src="../DateCfg.js"></script>
<script language="javascript">
function popMsg(Msg){
	alert(Msg);
	top.document.location = "<%=STATweb%>Template.html";
}

function popDisable(){
	alert('Please use the date icon to select a date');
}
</script>
</head>

<!--
<body background="images/back.jpg" link="#800080" alink="#800080">
-->
<body bgcolor="#ecf0fe" link="#800080" alink="#800080">

<p><b><font color="#000000" size="3" face="Arial">ROAD SAFETY ENG - Road Detector Report</font></b></p>
<br>
<ul>
  <li><font face="Bookman Old Style" size="2" color="#000000">Enter junction name and click submit for selection by junction name</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Click View for selection from entire list of junctions
    button to confirm.</font></li>
</ul>
<br>
<center>
     <table border="1" cellpadding="0" cellspacing="0" width="900" style="border-style:1px ridge GRAY">
      <tr>
        <td colspan="2"  height="20" align="center" bgcolor="#527acc" width="100%"><b>
		<font face="Bookman Old Style" size="2" color="#FFFFFF">Select
          by</font></b></td>
      </tr>
      <tr>
	  <form name="RdDetSearchFrm1" method="POST" action="<%=D00003rs%>RDSEU702_RdDetCfg.jsp<%= paramStr %>&SearchBy=Name" target="main">
        <td width="90%" bgcolor="#F2F2F2" align="center"  height="30"><b>
		<font face="Bookman Old Style" size="2" color="#6600CC">Junction name</font></b> 
		&nbsp;
        <input type="text" name="junctiontxt" size="100" value="" ></td>
        <td width="10%" bgcolor="#e5e5e5" align="center" valign="middle"  height="30">
		<input type="submit" value="submit" name="B1"></td>
	</form>
      </tr>
      <tr>
        <td colspan="2" align="center" bgcolor="#527acc" width="100%"  height="20"><b><font color="#FFFFFF">View 
          entire list</font></b></td>
      </tr>
      <tr>
	  <form name="RdDetSearchFrm2" method="POST" action="<%=D00003rs%>RDSEU702_RdDetCfg.jsp<%= paramStr %>&SearchBy=All" target="main">
		<td colspan="2" width="100%" bgcolor="#F2F2F2" align="center" valign="middle"  height="30">
		<input type="submit" value="&nbsp;&nbsp;View&nbsp;&nbsp;" name="B2"></td>
	</form>
      </tr>
    </table>
</center>

<p>&nbsp;</p>
<div align="center" style="width: 1145; height: 16">
</div>

<p><b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="<%=STATweb%>ReportListing.jsp<%= paramStr %>">Back
to Road Safety Eng Report List</a></font></u></b></p>

</body>

</html>

