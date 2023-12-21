<%-- ************************************************************** --%>
<%--                         dissemTaxiIM.jsp                       --%>
<%--------------------------------------------------------------------%>
<%-- Process user request for Taxi Images                           --%>
<%--------------------------------------------------------------------%>
<%-- Author : KokWee                                                --%>
<%-- Version : 4.02                                                 --%> 
<%-- Created Date : 12/06/2003                                      --%>
<%-- ************************************************************** --%>
<%@page import="java.io.*,java.lang.*,java.util.*"%>
<%!
		String taxiFileName = "/usr/local/apache-tomcat-6.0.18/webapps/Dissem/images/latestTAXIFileName.txt";
    	BufferedReader taxibr = null;
    	String taxiinLine = null;   
		boolean TAXI_flag = false;
 %>
<html>
<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<title>Dissemination of TAXI image</title>
</head>
<body bgcolor="#C0C0C0">
<ul>
<%    	
	//set time zone
	SimpleTimeZone stz = new SimpleTimeZone(28800000, "SGT");
    	TimeZone.setDefault(stz);
	try
	{    	
			taxibr = new BufferedReader(new FileReader(taxiFileName));
			taxiinLine = null;
		while ((taxiinLine = taxibr.readLine()) != null) 
		{
			TAXI_flag = true;
%>
<li>
<b>
<font color="#FFFFFF"><a href="../images/taxi/<%=taxiinLine%>"><%=taxiinLine%></a></font>
</b>
</li>
<%
	  	}
		taxibr.close();
	}
	catch(Exception e)
	{
		TAXI_flag = false;
	}	  
%>
</ul>
<%
	if (!TAXI_flag)
	{
%>
<p>&nbsp;</p><b>Currently image not ready for retrieval</b><p>&nbsp;
</p>
<%     	
	}
%>
</body>
</html>