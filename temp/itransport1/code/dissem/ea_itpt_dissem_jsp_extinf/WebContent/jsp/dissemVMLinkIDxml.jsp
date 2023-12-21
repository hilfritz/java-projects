<?xml version="1.0" encoding="UTF-8"?>
<%-- ************************************************************** --%>
<%--                         dissemVMxml.jsp                        --%>
<%--------------------------------------------------------------------%>
<%-- Process user request for VMS information                       --%>
<%--------------------------------------------------------------------%>
<%-- Author : KokWee                                                --%>
<%-- Version : 5.0.1                                                --%> 
<%-- Created Date : 09/02/2004                                      --%>
<%-- ************************************************************** --%>

<%@page import="java.io.*,java.lang.*,java.util.*, java.sql.*" 
	import="itransport.tim.diss.mysqlbean.*"
%>

<%!    Vector result; 
   VMSMsg record; 
   Timestamp sDate, eDate;

   // Current time stamp variables
   Calendar currentTime;

   //added bye Wang DongYun on 20080711 for KPE
   String tmpMsg;
   int indx;
  
%>
<jsp:useBean id="sqlSvc" class="itransport.tim.diss.mysqlbean.MySqlSvc" />

<VMSInfo>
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
        
	  // Retrieve data from DB
     	  result = sqlSvc.retrieveVMSMsg(sDate.toString(), eDate.toString());
	         
          if( result.size() > 0 )
	  {
       	      for(int i=0; i<result.size(); i++)
              {
	         record = (VMSMsg)result.elementAt(i);

%>
<VMSmsg>
<Date><%=record.getDate()%></Date>
<EquipmentID><%=record.getEquipID()%></EquipmentID>
<LinkID><%=record.getLinkId()==0 ? "" : record.getLinkId()%></LinkID>
<Attribute><%=record.getAttribute()%></Attribute>
<%
tmpMsg = record.getMsg().trim();
while(tmpMsg.indexOf("<%")!=-1){
  indx=tmpMsg.indexOf("<%");
  tmpMsg = tmpMsg.substring(0,indx)+tmpMsg.substring(indx+4);
}
if ((indx=tmpMsg.indexOf("<-"))!=-1)
{
  tmpMsg = tmpMsg.substring(0,indx)+tmpMsg.substring(indx+2);
}
else if ((indx=tmpMsg.indexOf("<"))!=-1)
{
  tmpMsg = tmpMsg.substring(0,indx)+tmpMsg.substring(indx+1);
}

if ((indx=tmpMsg.indexOf("->"))!=-1)
{
  tmpMsg = tmpMsg.substring(0,indx)+tmpMsg.substring(indx+2);
}
else if ((indx=tmpMsg.indexOf(">"))!=-1)
{
  tmpMsg = tmpMsg.substring(0,indx)+tmpMsg.substring(indx+1);
}
%>
<Message><%=tmpMsg%></Message>
</VMSmsg>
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
</VMSInfo>
