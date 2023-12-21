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

   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "ADM-001", rptType, true))
     return;
%>
<html>
<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Inactive User Summary Report</title>

<script language="JavaScript" src="DateSelect.js"></script>
<script language="JavaScript" src="DateCfg.js"></script>
<%@ include file="webaddress.jsp"%>
<script language="javascript">
function popMsg(Msg){
	alert(Msg);
	top.document.location = "<%=STATweb%>Template.jsp";
}
</script>
</head>

<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

<!--
<body background="images/back.jpg" link="#800080" alink="#800080">
-->
<body bgcolor="#ecf0fe" link="#800080" alink="#800080">

<p><b><font color="#000000" size="3" face="Arial">Inactive User Summary Report</font></b></p>
<table bgcolor="#ecf0fe"  width="100%" ><tr><td width="100%"><br>
<ul>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select inactive months and days</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit
    button to confirm.</font>
    <p><br>
  </li>
</ul>
<br>
<div align="center">
  <center>
  <form name="InactiveUserCfgFrm" method="POST" action="<%=STATweb%>DispatchADM2.jsp?Sel=1" target="main">
  <table border="1" cellpadding="0" cellspacing="0"  width="900" style="border-style:1px ridge GRAY">
	<tr>
      <td width="100%" height="30" align="center" bgcolor="#F2F2F2">
        <font face="Bookman Old Style" size="2" color="#6600CC"><b>Inactive time threshold: &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
		</b></font>
		<select size="1" name="monthtime">
          <%
          	int i;
          	String hr="", mi="";
          	
          	for(i=0; i<=12; i++){
          	%>
          		<option><%=i%></option>
          	<%	
          	}
          %>		</select>
        <font face="Bookman Old Style" size="2" color="#6600CC">&nbsp;months </font>
		&nbsp;&nbsp;
		<select size="1" name="daytime">
          <%
          	for(i=0; i<31; i++){
          	%>
          		<option><%=i%></option>
          	<%	
          	}
          %>
        </select>
		<font face="Bookman Old Style" size="2" color="#6600CC">&nbsp;days </font>
      </td>
	</tr>
  <tr>
      <td width="100%" colspan="3" height="30" align="center" bgcolor="#F2F2F2">
        <font color="#6600CC" face="Bookman Old Style" size="2">&nbsp;<b>Report
        Display Format:&nbsp;</b>&nbsp;
		<input type="radio" value="PDF" name="DisplayType" checked>PDF&nbsp;&nbsp; 
		<input type="radio" value="HTMLCSS" name="DisplayType">HTML&nbsp;&nbsp; 
		<input type="radio" value="CSV" name="DisplayType">CSV</font>
       </td>
    </tr>
    <tr>
      <td width="100%" height="30"  bgcolor="#e8e8e8">
        <p align="center"><input type="submit" value="Submit" tabindex="3" style="font-family: Arial"></p></td>
    </tr>
  </table>
  </form>
  </center>
</div>
<p>&nbsp;</p>
<div align="center" style="width: 1145; height: 16">
</div>

<p><b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="<%=STATweb%>ReportListing.jsp<%= paramStr %>">Back
to Admin Report List</a></font></u></b></p>
<br><br><br><br><br></td></tr></table>
</body>

</html>
