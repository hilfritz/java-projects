<%@ page import="java.util.Calendar"%>
<html>
<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<title>Generate Late Response Cases For CTE Tunnel data</title>
<LINK REL=StyleSheet HREF="css/stmreport.css" TYPE="text/css">
<script language="javascript">

</script>
</head>

<body link="#800080" alink="#800080">

<p><b><font color="#6600CC" size="3" face="Arial">Generate Late Response Cases For CTE Tunnel data</font></b></p>
<ul>
  <li><span class="text-normal">Click Submit button to confirm.</span></li>
</ul>
<p>&nbsp;&nbsp;&nbsp;</p>
<div align="center">
  <center>
  <form name="form" method="POST" action="<%= request.getContextPath() %>/execute">
  <table border="2" cellpadding="0" cellspacing="0" width="400" height="65">
    <tr>
      <td width="500" height="20" bgcolor="#000000">
        <p align="center"><b><font face="Bookman Old Style" size="2" color="#FFFFFF">Report&nbsp;</font></b>
      </td>
    </tr>
    <tr>
      <td width="390" height="17" bgcolor="#C0C0C0">
        <p align="center"><font face="Arial Black">
 		   <input type="hidden" name="reptType" value="<%=request.getParameter("type")%>">
		   <input type="hidden" name="returnPage" value="sp/late_response_cases_for_cte_tunnel_data.jsp">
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
