<%-- ************************************************************** --%>
<%--                         dissemTTxml.jsp                        --%>
<%--------------------------------------------------------------------%>
<%-- Process user request for travel time information               --%>
<%--------------------------------------------------------------------%>
<%-- Author : KokWee                                                --%>
<%-- Version : 5.1.1                                                --%> 
<%-- Created Date : 09/02/2004                                      --%>
<%-- ************************************************************** --%>

<%@page import="java.io.*,java.lang.*,java.util.*, java.sql.*"
	import="itransport.tim.diss.mysqlbean.*, itransport.tim.diss.mysqlbean.traveltime.*"
%>
        
<%!
   Vector segTTDataVect = null;

   EwayTravelTime[] result; 
   EwaySegTravelTime segTT = null;

%>

<?xml version="1.0" encoding="UTF-8"?>

<jsp:useBean id="sqlSvc" class="itransport.tim.diss.mysqlbean.MySqlSvc" />

<TravelTimeInfo>
<%
        try
       	{
           //Connect to DB
  	   sqlSvc.connect();

           // Retrieve data from DB
	  result = sqlSvc.retrieveTravelTime();
	          
       	  if( result.length > 0)
          {
              // For all the expressway
       	      for(int i=0; i<result.length; i++)
	      {
                 segTTDataVect = result[i].getEwayTravelTime();
%>
<EwayTT>
<Name><%=result[i].getExpressName()%></Name>
<Dir><%=result[i].getDir()%></Dir>
<FarEndPt><%=result[i].getFarEndPoint()%></FarEndPt>
<%
                 // for all segment travel time
                 for(int j=0; j<segTTDataVect.size(); j++)
                 {
		    segTT         = (EwaySegTravelTime)segTTDataVect.elementAt(j);
%>
<SegTT>
<StartPt><%=segTT.getStartPt()%></StartPt>
<EndPt><%=segTT.getEndPt()%></EndPt>
<TravelTime><%=segTT.getDBSegTT()%></TravelTime>
</SegTT>
<%
		 }
%>
</EwayTT>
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
</TravelTimeInfo>
