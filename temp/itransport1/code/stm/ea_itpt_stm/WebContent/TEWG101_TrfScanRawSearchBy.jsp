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

   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "ITPT-004", rptType, true))
      return;
%>
<html>
<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>i-Transport - Traffic Scan Raw Data Report</title>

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
<p><b><font color="#6600CC" size="3" face="Arial">Traffic Scan Raw Data Report</font></b></p>
<br>
<ul>
  <li><font face="Bookman Old Style" size="2" color="#000000">Enter road name</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit
    button to confirm.</font></li>
</ul><br>
<div align="center">
<form name="TrfScanSearchBy" method="POST" action="<%=STATweb%>TEWG101_TrfScanRawCfg.jsp<%= paramStr %>" target="main">
     <table border="1" cellpadding="0" cellspacing="0" width="850" style="border-style:1px ridge GRAY">
      <tr>
        <td colspan="3" align="center" bgcolor="#527acc" width="850"><b><font face="Bookman Old Style" size="2"  color="#FFFFFF">Select
          by</font></b></td>
      </tr>
      <tr>
	   
        <td width="80%" bgcolor="#F2F2F2" align="center">
          <font face="Bookman Old Style" size="2" color="#6600CC"><b>Road Name</b></font>
			&nbsp;&nbsp;&nbsp;   
          <input type="text" name="SelLoc" size="80"></td>
        <td width="20%" bgcolor="#e8e8e8" align="center" valign="middle">
          <input type="submit" value="Submit" name="B3">  
		</td>
		
      </tr>
    </table>
</form>
</div>
<br><br><br>
<p><b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="<%=STATweb%>ReportListing.jsp<%= paramStr %>">Back
to i-Transport Report List</a></font></u></b></p>

</body>

</html>

