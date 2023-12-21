<%-- ************************************************************** --%>
<%--                         dissemTDxml.jsp                        --%>
<%--------------------------------------------------------------------%>
<%-- Process user request for traffic data information              --%>
<%--------------------------------------------------------------------%>
<%-- Author : KokWee                                                --%>
<%-- Version : 4.02                                                 --%> 
<%-- Created Date : 09/02/2004                                      --%>
<%-- ************************************************************** --%>

<%@page import="java.io.*,java.lang.*,java.util.*, java.sql.*"
	import="generic.*"
        session="true" %>

<%!
   int counter;
   int linkID, speed, vol;

   ResultSet result; 
   Timestamp sDate, eDate, tDate;

   // Get current time stamp
   Calendar currentTime;
   
%>

<?xml version="1.0" encoding="UTF-8"?>

<jsp:useBean id="sqlSvc" class="generic.MySqlAccess" />

<TrafficInfo>
<%
	// Reset counter value
	counter = 0;
	linkID = 0;
	speed = 0;
	vol = 0;
	
	// Get current time for end date
	currentTime = Calendar.getInstance();
	eDate = new Timestamp(currentTime.getTime().getTime());
	
	// Get 5 minute ago time for start date
	currentTime.set(currentTime.MINUTE, currentTime.get(currentTime.MINUTE)-8);
	sDate = new Timestamp(currentTime.getTime().getTime());
	
        //Connect to DB
  	sqlSvc.connect();
	  	
  	try
       	{
	  result = sqlSvc.executeQuery("SELECT * FROM HIST_LINK_DATA WHERE DATE_TIME>=\'" 
						+sDate.toString()+ "\' AND DATE_TIME<=\'" 
						+eDate.toString()+ "\' ORDER BY DATE_TIME DESC");
	          
            while (result.next())
          	{
          		tDate = result.getTimestamp("DATE_TIME");
          		linkID = result.getInt("LINK_ID");
          		speed = result.getInt("SPEED");
          		vol = result.getInt("VOL");
          
          
			// Add by KokWee (12/02/2004)
			// Do not display estimated and invalid data
		   	if( (speed<0 && vol<0) ||
		   	    (speed==999 && vol==99999))
			{ 
			   counter++;
			   continue;
			}
		   	if( (speed<0 && vol==99999) ||
		   	    (speed==999 && vol<0))
			{ 
			   counter++;
			   continue;
			}
%>
<TData>
<Date><%=tDate%></Date>
<LinkID><%=linkID%></LinkID>
<%
			if(speed>0 && speed!=999)
			{
%>
<Speed><%=speed%></Speed>
<%
			}
			else
			{
%>
<Speed></Speed>		
<%
			}
			
			if(vol>0 && vol!=99999)
			{
%>
<Volume><%=vol%></Volume>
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
    catch(Exception e)
	{
	   e.printStackTrace();
    }
        
    //Disconnect from DB
	sqlSvc.disconnect();
%>
</TrafficInfo>
