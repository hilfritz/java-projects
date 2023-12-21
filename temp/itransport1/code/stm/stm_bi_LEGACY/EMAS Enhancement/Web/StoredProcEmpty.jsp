<%@ page import="java.util.Calendar"%>
<%
   String title = request.getParameter("title");
%>
<html>
<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<title><%=title%></title>
<%@ include file="../webaddress.jsp"%>
</head>

<body link="#800080" alink="#800080">

<p><b><font color="#2e4057" size="3" face="Arial"><%=title%></font></b></p>
<ul>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select the month of the report to be generated.</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Click "Submit" button to generate report.</font></li>
</ul>
<p>&nbsp;&nbsp; <font face="Bookman Old Style" size="2" color="#000000"> </font>&nbsp;
<font face="Bookman Old Style" size="2" color="#000000"> </font></p>
<div align="center">
  <center>
  <form name="form" method="POST" action="<%=STATweb%>execute">
  <table border="2" cellpadding="0" cellspacing="0" width="400" height="65">
    <tr>
      <td width="390" height="42" bgcolor="#eff2ff">
	    <b><font face="Bookman Old Style" size="2" color="#000000">Report</font></b></td>
    </tr>
    <tr>
      <td width="390" height="17" bgcolor="#C0C0C0">
        <p align="center"><font face="Arial Black">
 		   <input type="hidden" name="reptType" value="<%=request.getParameter("type")%>">
		   <input type="hidden" name="title" value="<%=title%>">
		   <input type="hidden" name="returnPage" value="sp/rpt_empty.jsp">
		   <input type="submit" value="Submit" tabindex="3" style="font-family: Arial"></font>
      </td>
    </tr>
  </table>
  </form>
  </center>
</div>
<p>&nbsp;&nbsp; </p>
<p>&nbsp;</p>

<p><b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="<%=STATweb%>sp/rpt_storeproc.jsp">Back to Index Report List</a></font></u></b></p>

</body>

</html>
