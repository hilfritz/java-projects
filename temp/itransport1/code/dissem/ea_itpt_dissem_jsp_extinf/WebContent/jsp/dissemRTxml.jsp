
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
	import="java.text.SimpleDateFormat"
%>

<%!
	public String replaceXMLSpecialChar(String inputStr)
	{
		return inputStr.replace("&","&amp;").replace(">", "&gt;").replace("<","&lt;").replace("'", "&apos;").replace("\"", "&apos;");
	}
   	Vector result; 
	RoadWorksRealTime record; 
	Iterator<RoadWorksRealTimeCoord> coordIter;
	RoadWorksRealTimeCoord coord;
%>

<?xml version="1.0" encoding="UTF-8"?>

<jsp:useBean id="sqlSvc" class="itransport.tim.diss.mysqlbean.MySqlSvc" />

<RoadInfo>
<%	
	try
	{
		//Connect to DB
		sqlSvc.connect();
        	   
		// Retrieve data from DB
		result = sqlSvc.retrieveRoadWorksRealTime();

		if( result.size() > 0 )
		{
			for(int i=0; i<result.size(); i++)
			{
				record = (RoadWorksRealTime)result.elementAt(i);
				String strStartDate = record.getSdt_time()==0?"":(new SimpleDateFormat("dd/MM/yyyy HH:mm:ss")).format(new Timestamp(record.getSdt_time()));
%>
	<RWork>
		<RoadName><%=replaceXMLSpecialChar(record.getRoad_name())%></RoadName>
		<WorkPermitNo><%=replaceXMLSpecialChar(record.getWpno())%></WorkPermitNo>
		<StartDate><%=replaceXMLSpecialChar(strStartDate)%></StartDate>
		<Direction><%=replaceXMLSpecialChar(record.getDir())%></Direction>
		<SvcDept>
			<%=replaceXMLSpecialChar(record.getSrvcdept())%>
		</SvcDept>
		<SvcSupervisor><%=replaceXMLSpecialChar(record.getSprvsrname())%></SvcSupervisor>
		<SvcSupervisorNo><%=replaceXMLSpecialChar(record.getSprvsrno())%></SvcSupervisorNo>
		<LaneClosure><%=replaceXMLSpecialChar(record.getLd1())%></LaneClosure>
		<Coordinates>
		<%
				coordIter = record.getCoords().iterator();
				while(coordIter.hasNext()){
					coord = coordIter.next();
		%>
			<Coordinate Seq="<%=coord.getSeq()%>">
				<X><%=coord.getXcoord()%></X>
				<Y><%=coord.getYcoord()%></Y>
			</Coordinate>
		<%
				}
		%>
		</Coordinates>
 		<Length><%=String.valueOf(record.getTotalLength())%></Length> 
		<Other><%=replaceXMLSpecialChar(record.getComm())%></Other>
	</RWork>
<%
			}
		}
	}
		catch(Exception e)
	{
		e.printStackTrace();
	}
        
	//Disconnect from DB
	sqlSvc.disconnect();
%>
</RoadInfo>

