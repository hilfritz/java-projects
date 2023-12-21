<%-- ************************************************************** --%>
<%--                         dissemEPxml.jsp                        --%>
<%--------------------------------------------------------------------%>
<%-- Process user request for ERP information                       --%>
<%--------------------------------------------------------------------%>
<%-- Author : KokWee                                                --%>
<%-- Version : 5.0.1                                                --%> 
<%-- Created Date : 13/02/2004                                      --%>
<%-- ************************************************************** --%>

<%@page import="java.io.*,java.lang.*,java.util.*, java.sql.*" 
	import="itransport.tim.diss.mysqlbean.*,itransport.tim.diss.mysqlbean.erp.*"
%>

<%!
   ERPRate[] result; 
   Vector erpZoneVect=null; 
   Vector erpTimeRangeVect=null;
   
   ERPZone erpZone; 
   ERPTimeRange erpTimeRange;
   String timeStr1, timeStr2;
 
%>

<?xml version="1.0" encoding="UTF-8"?>

<jsp:useBean id="sqlSvc" class="itransport.tim.diss.mysqlbean.MySqlSvc" />

<ERPInfo>
<%
		  	
	try
        {
	  //Connect to DB
	  sqlSvc.connect();
        
	  // Retrieve data from DB
     	  result = sqlSvc.retrieveERPRate(false);
	         
          if( result.length > 0)
	  {
       	      for(int i=0; i<result.length; i++)
              {   
  	  	timeStr1 = result[i].getEffectiveDate().toString();           
           
%>
<ERPRate>
<VCCType><%=result[i].getVccType()%></VCCType>
<DayType><%=result[i].getDayType()%></DayType>
<EffectiveDate><%=timeStr1.substring(0,10)%></EffectiveDate>
<%
	        erpTimeRangeVect = result[i].getERPTimeRange();
	        
		for(int j=0; j<erpTimeRangeVect.size(); j++)
		{
		   erpTimeRange = (ERPTimeRange)erpTimeRangeVect.elementAt(j);	
		   timeStr1 = erpTimeRange.getStartTime().toString();
		   timeStr2 = erpTimeRange.getEndTime().toString();
%>
<StartTime><%=timeStr1.substring(11,16)%></StartTime>
<EndTime><%=timeStr2.substring(11,16)%></EndTime>
<ZoneData>
<%
		   erpZoneVect = erpTimeRange.getERPZone();
		   
		   for(int k=0; k<erpZoneVect.size(); k++)
		   {
		      erpZone = (ERPZone)erpZoneVect.elementAt(k);	
		   
%>
<ZoneID><%=erpZone.getZoneID()%></ZoneID>
<ChargeAmt><%=erpZone.getChargeAmt()%></ChargeAmt>
<%
		   }
%>
</ZoneData>
<%		  
		}
%>
</ERPRate>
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
</ERPInfo>
