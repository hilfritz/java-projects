<?xml version="1.0" encoding="UTF-8"?>
<%@page import="java.io.*,java.lang.*,java.util.*, java.sql.*"
	import="itransport.tim.diss.mysqlbean.*"
%>
<%!   Vector result; 
   Incident record; 
   Timestamp sDate, eDate;

   // Current time stamp variables
   Calendar currentTime;   
%>
<jsp:useBean id="sqlSvc" class="itransport.tim.diss.mysqlbean.MySqlSvc" />
<IncidentsInfo>
<%
	// Get current time for end date
	currentTime = Calendar.getInstance();
	eDate = new Timestamp(currentTime.getTime().getTime());

	// Get 2 hour ago time for start date
	currentTime.set(currentTime.HOUR_OF_DAY, currentTime.get(currentTime.HOUR_OF_DAY)-8);
	sDate = new Timestamp(currentTime.getTime().getTime());

System.out.println(sDate.toString()+ "|" +eDate.toString());

        try
       	{
           //Connect to DB
  	   sqlSvc.connect();

          // Modified by KokWee (22/10/2003)
          // Retrieve data from DB based on predefined method
 	   result = sqlSvc.retrieveIncident(sDate.toString(), eDate.toString(), true);
	          
       	  if( result.size() > 0 )
          {
	      for(int i=0; i<result.size(); i++)
              {
                 record = (Incident)result.elementAt(i);
                 if(record.getType()==9) continue;
                 if(record.getMsg().contains("to be over")) continue;
                 if(record.getMsg().contains("to be clear")) continue;

%>
<Incident>
<StartXCoor><%=record.getStartXCoor()%></StartXCoor>
<StartYCoor><%=record.getStartYCoor()%></StartYCoor>
<DLinkID><%=record.getDnlink()%></DLinkID>

<% if(record.getCongStatus() == true) {%>
<EndXCoor><%=record.getQEndXCoor()%></EndXCoor>
<EndYCoor><%=record.getQEndYCoor()%></EndYCoor>
<%} else { %>
<EndXCoor><%=record.getEndXCoor()%></EndXCoor>
<EndYCoor><%=record.getEndYCoor()%></EndYCoor>
<%}%>
<ULinkID><%=record.getUplink()%></ULinkID>
<Type><%=record.getType()%></Type>
<RoadName><%=record.getRoadname()%></RoadName>
<Message><%=record.getMsg()%></Message>
</Incident>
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
</IncidentsInfo>
