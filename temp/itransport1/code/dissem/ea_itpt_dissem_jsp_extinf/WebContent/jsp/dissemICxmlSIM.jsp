<?xml version="1.0" encoding="UTF-8"?>
<%@page import="java.io.*,java.lang.*,java.util.*, java.sql.*"
	import="itransport.tim.diss.mysqlbean.*"
%>
<%!   Vector result; 
   Incident record; 
%>
<jsp:useBean id="sqlSvc" class="itransport.tim.diss.mysqlbean.MySqlSvc" />
<IncidentsInfo>
<%
        try
       	{
           //Connect to DB
  	   sqlSvc.connect();

 	   result = sqlSvc.retrieveSimulatedIncident();
	          
       	  if( result.size() > 0 )
          {
	      for(int i=0; i<result.size(); i++)
              {
                 record = (Incident)result.elementAt(i);
                 if(record.getType()==9) continue;

%>
<Incident>
<Type><%=record.getType()%></Type>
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
