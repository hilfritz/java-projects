<%-- ************************************************************** --%>
<%--                         dissemVM.jsp                           --%>
<%--------------------------------------------------------------------%>
<%-- Process user request for VMS information                       --%>
<%--------------------------------------------------------------------%>
<%-- Author : KokWee                                                --%>
<%-- Version : 4.02                                                 --%> 
<%-- Created Date : 12/06/2003                                      --%>
<%-- ************************************************************** --%>

<%@page import="java.io.*,java.lang.*,java.util.*,java.sql.*" %>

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

time stamp = <%=tStamp%>



</body>
</html>