<%-- ************************************************************** --%>
<%--                         dissemVM.jsp                           --%>
<%--------------------------------------------------------------------%>
<%-- Process user request for VMS information                       --%>
<%--------------------------------------------------------------------%>
<%-- Author : KokWee                                                --%>
<%-- Version : 4.02                                                 --%> 
<%-- Created Date : 12/06/2003                                      --%>
<%-- ************************************************************** --%>

<%@page errorPage="errorpage.jsp" import="java.io.*,java.lang.*,java.util.*,java.sql.*" %>

<%!
   // Current time stamp variables
   Calendar currentTime;
   Timestamp tStamp;
   
%>

<%
	// Get current time of the system
   	currentTime = Calendar.getInstance();
	tStamp = new Timestamp(currentTime.getTime().getTime());

%>
<html>
<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<title>Dissemination of Transport Information</title>
</head>

<body>

<form method="POST" action="j_security_check">
  <table border="0" cellspacing="5">
    <tr>
       <th align="right"><font class="f">Username:</font></th>
       <td align="left"><input type="text" value="" name="j_username"></td>
    </tr>
    <tr>
       <th align="right"><font class="f">Password:</font></th>
       <td align="left"><input type="password" name="j_password"></td>
    </tr>
    <tr>
       <td align="left"><input type="submit" value="LOGIN""></td>
       <td align="left"><input type="reset"></td>
    </tr>
   
  </table>
</form>
</body>
</html>
