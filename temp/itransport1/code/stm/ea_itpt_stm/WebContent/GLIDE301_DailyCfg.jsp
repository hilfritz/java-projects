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
%>

<html>
<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>GLIDE - System Daily Fault Records</title>

<script language="JavaScript" src="DateSelect.js"></script>
<script language="JavaScript" src="DateCfg.js"></script>

<%@ include file="webaddress.jsp"%>

<script language="javascript">
function popMsg(Msg){
	alert(Msg);
	top.document.location = "<%=STATweb%>Template.jsp";
}

function popDisable(){
	alert('Please use the date icon to select a date');
	document.location = "<%=STATweb%>GLIDE301_DailyCfg.jsp";
}
</script>
</head>


<body background="images/back.jpg" link="#800080" alink="#800080">
<%	
    /*String deptId = (String) session.getAttribute("deptId"); 
	if(deptId == null){
		response.sendRedirect(STATweb + "CheckNull.jsp");
	}
	else if(deptId.equals("GLIDE")||deptId.equals("ITSC")||deptId.equals("STAT")){*/
%>

<p><b><font color="#6600CC" size="3" face="Arial">GLIDE - System
Daily Faults Records</font></b></p>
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
  <form name="DailyRepCfgFrm" method="POST" action="<%=STATweb%>DispatchGLL2.jsp?Sel=1" target="main">
  <table border="1" cellpadding="0" cellspacing="0" width="500" bordercolor="#990000">
    <tr>
      <td width="500" height="20" bgcolor="#000000">
        <p align="center"><b><font face="Bookman Old Style" size="2" color="#FFFFFF">&nbsp;Report
        Date:</font>
 </b>
      </td>
    </tr>
    <tr>
      <td width="500" height="30" bgcolor="#FFFF00">
        <p align="center"><font face="Bookman Old Style" size="2" color="#6600CC"><b>&nbsp; </b></font>
<input type="text"
      name="datebox1" size="10" value="dd/mm/yyyy" onFocus="javascript:popDisable()";><a href="javascript:show_calendar('DailyRepCfgFrm.datebox1');"
      onmouseover="window.status='Date Picker';return true;"
      onmouseout="window.status='';return true;"><img
      src="images/show-calendar.gif" width="24" height="22" border="0"></a>
        </p>
      </td>
    </tr>
    <tr>
      <td width="500" height="30" bgcolor="#FFFFCC">
        <p align="center"><font color="#6600CC"><b><font face="Bookman Old Style" size="2">&nbsp;Report
        Display Format:&nbsp;</font></b><font face="Bookman Old Style" size="2"><b>&nbsp;<input type="radio" value="PDF" name="DisplayType" checked>PDF&nbsp;&nbsp; <input type="radio" value="HTMLCSS" name="DisplayType">HTML&nbsp;&nbsp; <input type="radio" value="CSV" name="DisplayType">CSV</b></font>

        </font>
        </td>
    </tr>
    <tr>
      <td width="500" height="30" bgcolor="#C0C0C0">
        <p align="center"><font face="Arial Black"><input type="submit" value="Submit" tabindex="3" style="font-family: Arial"></font></td>
    </tr>
  </table>
  </form>
  </center>
</div>
<p>&nbsp;&nbsp; </p>
<p>&nbsp;</p>

<p><b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="<%=STATweb%>ReportListing.jsp<%= paramStr %>">Back
to GLIDE Report List</a></font></u></b></p>

</body>

</html>
