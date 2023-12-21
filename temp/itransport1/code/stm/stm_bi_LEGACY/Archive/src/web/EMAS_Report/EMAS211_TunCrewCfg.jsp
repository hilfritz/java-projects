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

   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), null, rptType, true))
     return;
%>
<html>
<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<%@ page language="java" import="java.util.Calendar" %>
<title>EXPRESSWAY - Overall Performance Of Recovery Crew (CTE Tunnel)</title>

<script language="JavaScript" src="DateSelect.js"></script>
<script language="JavaScript" src="DateCfg.js"></script>
<%@ include file="../webaddress.jsp"%>

<script language="javascript">
function popMsg(Msg){
	alert(Msg);
	top.document.location = "<%=EMASReport%>Template.jsp";
}
</script>
</head>

<body background="images/back.jpg" link="#800080" alink="#800080">
<%
	/*String deptId = (String) session.getAttribute("deptId"); 
	if(deptId == null){
		response.sendRedirect(EMASReport + "CheckNull.jsp");
	}
	else if(deptId.equals("EMAS")||deptId.equals("ITSC")||deptId.equals("STAT")){*/
%>
<p><b><font color="#6600CC" size="3" face="Arial">EXPRESSWAY -
Overall Performance Of Recovery Crew (CTE Tunnel)</font></b></p>
<ul>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select the month of report to be generated.</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select report display format.</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit
    button to confirm.</font></li>
</ul>
<p>&nbsp;&nbsp; <font face="Bookman Old Style" size="2" color="#000000"> </font>&nbsp;
<font face="Bookman Old Style" size="2" color="#000000"> </font></p>
<div align="center">
  <center>
  <form name="TowServRepCfgFrm" method="POST" action="<%=EMASReport%>DispatchEML2.jsp?Sel=11" target="_self">
  <table border="1" cellpadding="0" cellspacing="0" width="500" bordercolor="#990000">
    <tr>
      <td width="500" height="20" bgcolor="#000000" align="center">
        <p align="center"><b><font face="Bookman Old Style" size="2" color="#6600CC">&nbsp;</font><font face="Bookman Old Style" size="2" color="#FFFFFF">Report
        Year & Month:</font>
 </b>
      </td>
    </tr>
    <tr>
      <td width="500" height="30" bgcolor="#FFFF00" align="center">
        <p align="center"><font face="Bookman Old Style" size="2" color="#6600CC"><b>&nbsp; <select size="1" name="SelYear">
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

        </select>year <select size="1" name="SelMonth">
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
	<option><%=mon%></optoin>
<%	
		}
	}
%>
        </select>month </b></font>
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
      <td width="500" height="30" bgcolor="#C0C0C0" align="center">
        <p align="center"><font face="Arial Black"><input type="submit" value="Submit" tabindex="3" style="font-family: Arial"></font></td>
    </tr>
  </table>
  </form>
  </center>
</div>
<p>&nbsp;&nbsp; </p>
<p>&nbsp;</p>

<p><b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="<%=EMASReport%>ReportListing.jsp<%= paramStr %>">Back
to EMAS Report List</a></font></u></b></p>

</body>

</html>
