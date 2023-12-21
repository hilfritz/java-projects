<%-- ************************************************************** --%>
<%--                         dissemICxml.jsp                        --%>
<%--------------------------------------------------------------------%>
<%-- Process user request for incident information                  --%>
<%--------------------------------------------------------------------%>
<%-- Author : KokWee                                                --%>
<%-- Version : 5.0.1                                                --%> 
<%-- Created Date : 09/02/2004                                      --%>
<%-- ************************************************************** --%>

<%@page import="java.io.*,java.lang.*,java.util.*, java.sql.*"
	import="itransport.tim.diss.mysqlbean.*"
%>

<%!   Vector result; 
   Incident record; 
   Timestamp sDate, eDate;

   // Current time stamp variables
   Calendar currentTime;   
%>

<?xml version="1.0" encoding="UTF-8"?>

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
<Type><%=record.getType()%></Type>
<Message><%=record.getMsg()%></Message>
<% if(record.getRoadname().toString().equals("PIE")) { %>
<Roadgroup>1</Roadgroup>
<% } else if(record.getRoadname().toString().equals("CTE")) { %>
<Roadgroup>2</Roadgroup>
<% } else if((record.getRoadname().toString().equals("AYE"))||(record.getRoadname().toString().equals("ECP"))) { %>
<Roadgroup>3</Roadgroup>
<% } else if((record.getRoadname().toString().equals("SLE"))||(record.getRoadname().toString().equals("KJE"))||(record.getRoadname().toString().equals("BKE"))||(record.getRoadname().toString().equals("TPE"))) {%>
<Roadgroup>4</Roadgroup>
<% } else { %>
<Roadgroup>5</Roadgroup>
<% } %>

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
