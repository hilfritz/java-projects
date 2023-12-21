<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Edit Comment Configuration</title>
</head>
<%@ include file="webspecifics.jsp"%>
<%@ page import="java.sql.*,javax.sql.*,javax.naming.*" %>
<script language="javascript">
function popMsg(Msg){
	alert(Msg);
	top.document.location = "<%=STATweb%>Template.html";
}
</script>
<body bgcolor="#FFFFCC" link="#800080" alink="#800080">
<%
	String deptId = (String) session.getAttribute("deptId"); 
	if(deptId == null){
		response.sendRedirect(STATweb + "CheckNull.jsp");
	}
	else if(deptId.equals("EMAS")||deptId.equals("ITSC")||deptId.equals("STAT")){
%>
<ul>
  <font face="Bookman Old Style" size="2" color="#000000"><li>Select the month
    of the report to be edited.</li></font>
  <font face="Bookman Old Style" size="2" color="#000000"><li>Click Submit
    button to confirm.</li></font>
</ul>
<p>&nbsp;&nbsp; <font face="Bookman Old Style" size="2" color="#000000"> </font>&nbsp;
<font face="Bookman Old Style" size="2" color="#000000"> </font></p>
<div align="center">
  <center>
  <form name="EditCommentCfgFrm" method="POST" action="<%=STATweb%>EditComments.jsp">
   <table border="1" cellpadding="0" cellspacing="0" width="300" bordercolor="#990000">
    <tr>
      <td width="300" height="20" bgcolor="#000000">
        <p align="center"><b><font face="Bookman Old Style" size="2" color="#FFFFFF">Report
        Month</font></b>
      </td>
    </tr>
    <tr>
      <td width="300" height="30" bgcolor="#FFFF00">
        <p align="center"><b><font color="#2e4057" face="Bookman Old Style" size="2"><select size="1" name="SelYear">
        <option>2003</option>
        <option>2004</option>
        <option>2005</option>
        <option>2006</option>
        <option>2007</option>
        &nbsp;
        </select>year <select size="1" name="SelMonth">
        <option>01</option>
        <option>02</option>
        <option>03</option>
        <option>04</option>
        <option>05</option>
        <option>06</option>
        <option>07</option>
        <option>08</option>
        <option>09</option>
        <option>10</option>
        <option>11</option>
        <option>12</option>
        &nbsp;
        </select>month</font></b>
      </td>
    </tr>
    <tr>
      <td width="420" height="30" bgcolor="#C0C0C0">
        <p align="center"><font face="Arial Black"><input type="submit" value="Submit" tabindex="3" style="font-family: Arial"></font></td>
    </tr>
  </table>
  </form>
  </center>
</div>
<p>&nbsp;&nbsp; </p>

<%
	}
	else{
%>
	<script>popMsg('Request denied!!')</script>
<%
	}
%>
</body>

</html>
