<%@ page import="java.util.Calendar"%>
<html>
<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<title>Overall Performance of Recovery Crew (Open Expressways)</title>
<script language="javascript">

</script>
</head>

<body link="#800080" alink="#800080">

<p><b><font color="#6600CC" size="3" face="Arial">Overall Performance of Recovery Crew (Open Expressways)</font></b></p>
<ul>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select the month of the report to be generated.</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit button to confirm.</font></li>
</ul>
<p>&nbsp;&nbsp; <font face="Bookman Old Style" size="2" color="#000000"> </font>&nbsp;
<font face="Bookman Old Style" size="2" color="#000000"> </font></p>
<div align="center">
  <center>
  <form name="form" method="POST" action="<%= request.getContextPath() %>/execute">
  <table border="2" cellpadding="0" cellspacing="0" width="400" height="65">
    <tr>
      <td width="390" height="42" bgcolor="#eff2ff">
	    <b><font face="Bookman Old Style" size="2" color="#000000">Report
        Month</font></b>&nbsp; <select size="1" name="selYear">
		<% 
		   Calendar calendar = Calendar.getInstance();
		   int year = new Integer(calendar.get(Calendar.YEAR)).intValue();
		   for(int i = year; i > 1999; i--) {
		%>
        <option value="<%= i %>"><%= i %></option>
		<% } %>
        &nbsp;
        </select>year<select size="1" name="selMonth">
		<% 
		    for(int i = 1; i < 13; i++) {
				String s = (i < 10) ? "0"+i : Integer.toString(i);
		%>
        <option value="<%= s %>"><%= s %></option>
        <% } %>
        &nbsp;
        </select>month</td>
    </tr>
    <tr>
      <td width="390" height="17" bgcolor="#C0C0C0">
        <p align="center"><font face="Arial Black">
 		   <input type="hidden" name="reptType" value="<%=request.getParameter("type")%>">
		   <input type="hidden" name="returnPage" value="sp/overall_performance_of_recovery_crew(oe).jsp">
		   <input type="submit" value="Submit" tabindex="3" style="font-family: Arial"></font>
      </td>
    </tr>
  </table>
  </form>
  </center>
</div>
<p>&nbsp;&nbsp; </p>
<p>&nbsp;</p>

<p><b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="<%= request.getContextPath() %>/sp/rpt_storeproc.jsp">Back to Index Report List</a></font></u></b></p>

</body>

</html>
