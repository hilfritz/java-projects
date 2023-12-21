<%-- ************************************************************** --%>
<%--                  dissemTDSpdBandxml.jsp                        --%>
<%--------------------------------------------------------------------%>
<%-- Process user request for traffic speed band information        --%>
<%--------------------------------------------------------------------%>
<%-- ************************************************************** --%>

<%@page import="java.io.*,java.lang.*,java.util.*, java.sql.*"
	import="itransport.tim.diss.mysqlbean.*"
%>

<%!
   int counter;
   Vector result; 
   ArrayList resultSet;					//WangDa added for SpeedBand Configuration
   TrafficData record; 
   TrafficSpeedBandConfig bandConfig;	//WangDa added for SpeedBand Configuration
   //Timestamp sDate, eDate;

   // Get current time stamp
   Calendar currentTime;
   
%>

<?xml version="1.0" encoding="UTF-8"?>

<jsp:useBean id="sqlSvc" class="itransport.tim.diss.mysqlbean.MySqlSvc" />

<TrafficInfo>
<%
	// Reset counter value
	counter = 0;
	
    //Connect to DB
  	sqlSvc.connect();
    
    /*---------------WangDa added for SpeedBand Configuration--------------*/
  	try
   	{
	  //Retrieve the latest Traffic BandConfiguration
	  resultSet = sqlSvc.getTrafficSpeedBandConfigs("ORIG_BANDS");  // TS modified to specify Speed Config Group
          
   	  if( resultSet.size() > 0 )
      {
      	for(int i=counter=0; i< resultSet.size(); i++)
      	{
      		bandConfig = (TrafficSpeedBandConfig)resultSet.get(resultSet.size()-1-i);
%>
<SpeedBandInfo>
	<Band><%=bandConfig.getBand()%></Band>
	<MinimumSpeed><%=bandConfig.getSpeedLowerBound()%></MinimumSpeed>
<%	if (bandConfig.getSpeedUpperBound() == 0){ %>
	<MaximumSpeed><%=""%></MaximumSpeed>
<% 	}else{ %>
	<MaximumSpeed><%=bandConfig.getSpeedUpperBound()%></MaximumSpeed>
<%	} %>
</SpeedBandInfo>
<%
		}
	  }
	}
	catch(Exception e)
	{
	   e.printStackTrace();
	}
	
	
  	try
       	{
  	  //Retrieve the latest EA and Non EA Traffic Data
	  //result = sqlSvc.retrieveTrafficData(sDate.toString(), eDate.toString());
  	  result = sqlSvc.retrieveTrafficData("ORIG_BANDS");
	          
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
			
			if((record.getSpeed()<0 && record.getVolume()==99999) ||
		   	   (record.getSpeed()==999 && record.getVolume()<0))
			{ 
			   counter++;
			   continue;
			}
			
			if(record.getSpeed()==999)
			{ 
			   counter++;
			   continue;
			}

			if(record.getBand() == -1) {
				counter++;
				continue;
			}
%>
<TData>
<LinkID><%=record.getLinkID()%></LinkID>
<SpeedBand><%=record.getBand()%></SpeedBand>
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
