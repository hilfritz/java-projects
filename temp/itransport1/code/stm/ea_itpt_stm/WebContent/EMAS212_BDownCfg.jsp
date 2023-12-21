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

   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "EMAS-009", rptType, true))
     return;
%>
<html>
<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>EXPRESSWAY - Number of Breakdown Vehicles</title>

<script language="JavaScript" src="DateSelect.js"></script>
<script language="JavaScript" src="DateCfg.js"></script>
<%@ include file="webaddress.jsp"%>


<script language="javascript">
function popMsg(Msg){
	alert(Msg);
	top.document.location = "<%=STATweb%>Template.html";
}
</script>
</head>

<!--
<body background="images/back.jpg" link="#800080" alink="#800080">
-->
<body bgcolor="#ecf0fe" link="#800080" alink="#800080">

<p><b><font color="#000000" size="3" face="Arial">EXPRESSWAY -
Number of Breakdown Vehicles</font></b></p>
<br>
<ul>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select the month of report to be generated.</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select towing type either Assist or Move-off or All.</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select report format display.</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit
    button to confirm.</font></li>
</ul>
<br>
<div align="center">
  <center>
  <form name="TowServRepCfgFrm" method="POST" action="<%=STATweb%>DispatchEML2.jsp?Sel=12" target="main">
  <table border="1" cellpadding="0" cellspacing="0" width="75%" style="border-style:1px ridge GRAY">
  <!--
    <tr>
      <td width="50%" height="20" bgcolor="#527acc">
        <p align="center">
		<b><font face="Bookman Old Style" size="2" color="#FFFFFF">&nbsp;Report Year & Month&nbsp;</font></b>
		</p>
      </td>
      <td width="50%" height="20" bgcolor="#527acc">
        <p align="center">
		<b><font face="Bookman Old Style" size="2" color="#FFFFFF">&nbsp;Types&nbsp;</font></b>
		</p>
      </td>
    </tr>
-->	
    <tr>
      <td width="50%" height="30" bgcolor="#F2F2F2">
        <p align="center">
		<font face="Bookman Old Style" size="2" color="#6600CC"><b> <select size="1" name="SelYear">
<%
	Calendar cal = Calendar.getInstance();
	int currYear = cal.get(Calendar.YEAR);
	int currMon = cal.get(Calendar.MONTH)+1;
	int year = 0;
	String mon = null;
	for (int i=4;i>=0;i--)
	{
		year = currYear - i;
		if (year==currYear)
		{ 
%>         
          <option selected><%=year%></option>
<%
		}
		else
		{
%>
          <option><%=year%></option>
<%
		}
	}
%>

        </select>&nbsp;year&nbsp;<select size="1" name="SelMonth">
<%
	for (int i=1;i<=12;i++)
	{
		if (i>=10)
			mon = ""+i;
		else
			mon = "0"+i;
		if (i==currMon)
		{
%>
	<option selected><%=mon%></option>
<%	
		}
		else
		{
%>
	<option><%=mon%></option>
<%
		}
	}
%>
        </select>&nbsp;month&nbsp;</b></font>
        </p>
      </td>
	  
      <td width="50%" height="30" align="center" bgcolor="#F2F2F2">
        <p align="center"><font face="Bookman Old Style" size="2" color="#6600CC"><b>Types</b>&nbsp;
		<select size="1" name="SelType">
			<option value="1">Assist</option>     
			<option value="3">Move-off</option>
			<option value="13">All</option>    
		</select>
		</p>
      </td>
    </tr>
	
    <tr>
      <td width="100%" colspan="2" height="30" bgcolor="#F2F2F2">
        <p align="center">
		<font color="#6600CC" face="Bookman Old Style" size="2"><b>&nbsp;Report Display Format:&nbsp;</b>&nbsp;
		<input type="radio" value="PDF" name="DisplayType" checked>PDF&nbsp;&nbsp; 
		<input type="radio" value="HTMLCSS" name="DisplayType">HTML&nbsp;&nbsp; 
		<input type="radio" value="CSV" name="DisplayType">CSV</font>
      </td>
    </tr>
    <tr>
      <td width="100%" colspan="2" height="30" bgcolor="#e8e8e8">
        <p align="center"><font face="Arial Black"><input type="submit" value="Submit" tabindex="3" style="font-family: Arial">
	  </td>
    </tr>
  </table>
  </form>
  </center>
</div>
<p>&nbsp;</p>
<div align="center" style="width: 1145; height: 16">
</div>

<p><b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="<%=STATweb%>ReportListing.jsp<%= paramStr %>">Back
to EMAS Report List</a></font></u></b></p>

</body>

</html>
