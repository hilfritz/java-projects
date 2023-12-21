<%-- ************************************************************** --%>
<%--                         dissemRTxml.jsp                        --%>
<%--------------------------------------------------------------------%>
<%-- Process user request for Real Time Road Works information      --%>
<%--------------------------------------------------------------------%>
<%-- Author : Phang Tian He                                         --%>
<%-- Version : 6.0.1                                                --%> 
<%-- Created Date : 02/07/2015                                      --%>
<%-- ************************************************************** --%>

<%@page import="java.io.*,java.lang.*,java.util.*, java.sql.*"
	import="itransport.tim.diss.mysqlbean.*"
	import="java.util.Iterator"
	import="java.util.Date"
	import="javax.xml.bind.DatatypeConverter"
	import="java.text.SimpleDateFormat"
%>

<%!
	
	SimpleDateFormat format = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
   	List<PubCCTVData> result; 
	PubCCTVData record; 
	int imagePerRow = 2;
	String imageURL = "";
%>

<jsp:useBean id="sqlSvc" class="itransport.tim.diss.mysqlbean.MySqlSvc" />

<html>
<head>
<title>PUB CCTV Images</title>
<meta http-equiv="refresh" content="20">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
</head>
<body>
<h1 align="center">&nbsp;</h1>
<h1 align="center"><b><font face="Arial" size="7"><u>PUB CCTV Images</u></font></b></h1>
<p align="center">&nbsp;</p>
<div align="center" style="width:90%">
	<table style="width:100% ; border:2px solid black; align:center">
<%
	try
	{
		//Connect to DB
		sqlSvc.connect();
		
		// Retrieve data from DB
		result = sqlSvc.retrievePUBOriginalCCTVInfo("", " ORDER BY DIST DESC");
		
		if( result.size() > 0 )
		{
%>	
		<tr>
			<th style="width:80px ; border:2px solid black" >CCTV ID</th>
			<th style="width:120px ; border:2px solid black" >ERROR (meter)</th>
			<th style="width:200px ; border:2px solid black" >Retrieval Time</th>
			<th style="width:100px ; border:2px solid black" >PUB - X</th>
			<th style="width:100px ; border:2px solid black" >PUB - Y</th>
			<th style="width:80px ; border:2px solid black" >ITPT- X</th>
			<th style="width:80px ; border:2px solid black" >ITPT- Y</th>
			<th style="width:100px ; border:2px solid black" >PUB - Latitude</th>
			<th style="width:100px ; border:2px solid black" >PUB - Longitude</th>
			<th style="width:700px ; border:2px solid black" >Road Name</th>
			<th style="width:80px ; border:2px solid black" >Image</th>
		</tr>
<%
			String currHostURL = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/";
			for(int i=0; i<result.size(); i++)
			{
				if(i%imagePerRow==0)
				{
				}
				record = result.get(i);
				String tempURL = record.getURL_BIG();
				tempURL = tempURL.substring(tempURL.indexOf("/")+1);
				tempURL = tempURL.substring(tempURL.indexOf("/")+1);
				tempURL = tempURL.substring(tempURL.indexOf("/")+1);
				imageURL = currHostURL + tempURL;
%>
		<tr>
			<td style="width:80px ; border:2px solid black" ><%=record.getID()%></td>
			<td style="width:120px ; border:2px solid black " ><font color="red"><%=record.getDIST()%></font></td>
			<td style="width:200px ; border:2px solid black" ><%=format.format(new Date(record.getRETRIEVAL_DATE().getTime()))%></td>
			<td style="width:100px ; border:2px solid black" ><%=record.getPUB_X()%></td>
			<td style="width:100px ; border:2px solid black" ><%=record.getPUB_Y()%></td>
			<td style="width:80px ; border:2px solid black" ><%=record.getITPT_X()%></td>
			<td style="width:80px ; border:2px solid black" ><%=record.getITPT_X()%></td>
			<td style="width:100px ; border:2px solid black" ><%=record.getLAT()%></td>
			<td style="width:100px ; border:2px solid black" ><%=record.getLON()%></td>
			<td style="width:700px ; border:2px solid black" ><%=record.getRD_NAME()%></td>
			<td style="width:80px ; border:2px solid black" ><a href="#"onClick="window.open('<%=imageURL%>','<%=record.getID() + "_Image"%>', 'resizeable,height=500,width=680')">link</a></td>
		</tr>
<%
			}
		}
		else
		{
%>
		<tr>
			<td style="width:100% ; border:2px solid black; text-align:center ; size="5">
				NO IMAGES.
			</td>
		</tr>
<%
		}
	} 
	catch(Exception e)
	{
		e.printStackTrace();
	} 
	finally
	{
		try
		{
			//Disconnect from DB
			sqlSvc.disconnect();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
%>
	</table>
</div>
</body>
</html>