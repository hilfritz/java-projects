<?xml version="1.0" encoding="UTF-8"?>
<%-- ************************************************************** --%>
<%--                         dissemTAxml.jsp                        --%>
<%--------------------------------------------------------------------%>
<%-- Process user request for technical Alarm information           --%>
<%--------------------------------------------------------------------%>
<%-- Author  : KokWee                                               --%>
<%-- Version : 5.0.1                                                --%> 
<%-- Created Date : 09/02/2004                                      --%>
<%-- ************************************************************** --%>

<%@page import="java.io.*,java.lang.*,java.util.*, java.sql.*"
	import="itransport.tim.diss.mysqlbean.*"
%>
        
<%!
   Vector result; 
   TechnicalAlarm record; 
   Timestamp sDate, eDate;

   // Get current time stamp
   Calendar currentTime;
   
%>
<jsp:useBean id="sqlSvc" class="itransport.tim.diss.mysqlbean.MySqlSvc" />

<AlarmInfo>

<%
	currentTime = Calendar.getInstance();

	// Get current time for end date
	eDate = new Timestamp(currentTime.getTime().getTime());

	// Get 1 hour ago time for start date
	currentTime.set(currentTime.HOUR_OF_DAY, currentTime.get(currentTime.HOUR_OF_DAY)-1);
	sDate = new Timestamp(currentTime.getTime().getTime());
		  	
        try
       	{

           //Connect to DB
  	   sqlSvc.connect();

          // Modified by KokWee (22/10/2003)
          // Retrieve data from DB base on predefined method
	  result = sqlSvc.retrieveTechnicalAlarm(sDate.toString(), eDate.toString(), true);
	          
       	  if( result.size() > 0)
          {
       	      for(int i=0; i<result.size(); i++)
	      {
                 record = (TechnicalAlarm)result.elementAt(i);
                 
                 // 20080610 (kok wee) - filter TA with node ID = -1
                 if(record.getNodeID()==-1) continue;
				else  if(record.getNodeID()==0) continue;
				else if(record.getMsg("Junction")){
%>
<TAlarm>
<AlarmID><%=record.getAlarmID()%></AlarmID>
<NodeID><%=record.getNodeID()%></NodeID>
<JunctionName><%=record.getJunctionName()%></JunctionName>
<XCoor><%=record.getxCoor()%></XCoor>
<YCoor><%=record.getyCoor()%></YCoor>
<StartDate><%=record.getStartDate()%></StartDate>
<EndDate><%=record.getEndDate()%></EndDate>
<Type><%=record.getType()%></Type>
<Message><%=record.getMsg()%></Message>
</TAlarm>
<%
				}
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
</AlarmInfo>
