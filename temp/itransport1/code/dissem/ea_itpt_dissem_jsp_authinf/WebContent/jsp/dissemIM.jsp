<%-- ************************************************************** --%>
<%--                         dissemIM.jsp                           --%>
<%--------------------------------------------------------------------%>
<%-- Process user request for traffic data information              --%>
<%--------------------------------------------------------------------%>
<%-- Author : KokWee                                                --%>
<%-- Version : 4.02                                                 --%> 
<%-- Created Date : 12/06/2003                                      --%>
<%-- ************************************************************** --%>
<%@page import="java.io.*,java.lang.*,java.util.*"%>
<%!    	
	String emasFileName = "/usr/local/apache-tomcat-8.5.42/webapps/Dissem/images/latestEMASFileName.txt";
    	String kpeFileName = "/usr/local/apache-tomcat-8.5.42/webapps/Dissem/images/latestKPEFileName.txt";
    	BufferedReader ebr = null, kbr = null;
    	String einLine = null, kinLine;   
	boolean EMAS_flag = false;
    	boolean KPE_flag = false; 
%>
<html>
<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<title>Dissemination of EMAS and KPE image</title>
</head>
<body bgcolor="#C0C0C0">
<ul>
<%    	
	//set time zone
	SimpleTimeZone stz = new SimpleTimeZone(28800000, "SGT");
    	TimeZone.setDefault(stz);
	try
	{    	
    		ebr = new BufferedReader(new FileReader(emasFileName));
    		einLine = null;
		while ((einLine = ebr.readLine()) != null) 
		{
			EMAS_flag = true;
%>
<li>
<b>
<font color="#FFFFFF"><a href="../images/emas/<%=einLine%>"><%=einLine%></a></font>
</b>
</li>
<%
	  	}
	  	ebr.close();
	}
	catch(Exception e)
	{
		EMAS_flag = false;
	}	  
%>
</ul>
<ul>
<%   	
	try
	{
		kbr = new BufferedReader(new FileReader(kpeFileName));
    		kinLine = null;
		while ((kinLine = kbr.readLine()) != null) 
		{
			KPE_flag = true;  	
%>
<li>
<b>
<font color="#FFFFFF"><a href="../images/kpe/<%=kinLine%>"><%=kinLine%></a></font>
</b>
</li>
<%
		}
		kbr.close();
	}
	catch(Exception e)
	{
		KPE_flag = false;
	}
%>
</ul>
<%
	if (!EMAS_flag && !KPE_flag)
	{
%>
<p>&nbsp;</p><b>Currently image not ready for retrieval</b><p>&nbsp;
</p>
<%     	
	}
%>
</body>
</html>
