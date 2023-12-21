<?xml version="1.0" encoding="UTF-8"?>
<%-- ************************************************************** --%>
<%--                         dissemTDxml.jsp                        --%>
<%--------------------------------------------------------------------%>
<%-- Process user request for traffic data information              --%>
<%--------------------------------------------------------------------%>
<%-- Author : KokWee                                                --%>
<%-- Version : 5.0.1                                                --%> 
<%-- Created Date : 09/02/2004                                      --%>
<%-- ************************************************************** --%>

<%@page import="java.io.*,java.lang.*,java.util.*, java.sql.*"
	import="itransport.tim.diss.mysqlbean.*"
%>

<%!
   int counter;
   Vector result; 
   TrafficData record; 
   //Timestamp sDate, eDate;

   // Get current time stamp
   Calendar currentTime;
   
%>
<jsp:useBean id="sqlSvc" class="itransport.tim.diss.mysqlbean.MySqlSvc" />

<TrafficInfo>
<%
	// Reset counter value
	counter = 0;
	
	// Get current time for end date
	//currentTime = Calendar.getInstance();
	//eDate = new Timestamp(currentTime.getTime().getTime());
	
	// Get 5 minute ago time for start date
	//currentTime.set(currentTime.MINUTE, currentTime.get(currentTime.MINUTE)-5);
	//sDate = new Timestamp(currentTime.getTime().getTime());
	//ADDED BY DY 20050217
	//Change to 1 min as EA Traffic Data frequency is 1 min
	//sDate = new Timestamp(currentTime.getTime().getTime()-1*60*1000);

	
        //Connect to DB
  	sqlSvc.connect();
	  	
  	try
       	{
  	  //Retrieve the latest EA and Non EA Traffic Data
	  //result = sqlSvc.retrieveTrafficData(sDate.toString(), eDate.toString());
  	  result = sqlSvc.retrieveTrafficData();
	          
       	  if( result.size() > 0 )
          {
          	for(int i=counter=0; i< result.size(); i++)
          	{
          		record = (TrafficData)result.elementAt(i);
          
          
			// Add by KokWee (12/02/2004)
			// Do not display estimated and invalid data
		   	if( (record.getSpeed()<0 && record.getVolume()<0) ||
		   	    (record.getSpeed()==999 && record.getVolume()==99999))
			{ 
			   counter++;
			   continue;
			}
		   	if( (record.getSpeed()<0 && record.getVolume()==99999) ||
		   	    (record.getSpeed()==999 && record.getVolume()<0))
			{ 
			   counter++;
			   continue;
			}
%>
<TData>
<Date><%=record.getDate()%></Date>
<LinkID><%=record.getLinkID()%></LinkID>
<%
			if(record.getSpeed()>0 && record.getSpeed()!=999)
			{
%>
<Speed><%=record.getSpeed()%></Speed>
<%
			}
			else
			{
%>
<Speed></Speed>		
<%
			}
			
			if(record.getVolume()>0 && record.getVolume()!=99999)
			{
%>
<Volume><%=record.getVolume()%></Volume>
<%
			}
			else
			{
%>
<Volume></Volume>
<%
			}
%>
</TData>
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
</TrafficInfo>
