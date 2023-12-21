<%-- ************************************************************** --%>
<%--                         dissemFGVMxml.jsp                      --%>
<%--------------------------------------------------------------------%>
<%-- Process user request for Full Graphic VMS information          --%>
<%--------------------------------------------------------------------%>
<%-- Author : WangDa                                                --%>
<%-- Version : 1.0.0                                                --%> 
<%-- Created Date : 20/09/2012                                      --%>
<%-- ************************************************************** --%>

<%@page import="java.io.*,java.lang.*,java.util.*, java.sql.*" 
	import="itransport.tim.diss.mysqlbean.*"
%>

<%!Vector result; 
   FullGraphicVMSMsg record; 
   Timestamp sDate, eDate;

   Calendar currentTime;

   String tmpMsg;
   int indx;
%>

<jsp:useBean id="sqlSvc" class="itransport.tim.diss.mysqlbean.MySqlSvc" />

<%;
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
     	  result = sqlSvc.retrieveFullGraphicVMSMsg(sDate.toString(), eDate.toString());
          if( result.size() > 0 )
	  		{
       	      for(int i=0; i<result.size(); i++)
              {
	         record = (FullGraphicVMSMsg)result.elementAt(i);

%>
	<div style="text-align:center; float:left; border-style:double;" >
		<img src="/Dissem/FullGraphicVMSServlet?equipmentid=<%=record.getEquipID()%>&.jsp"/><br >
		<%=record.getEquipID() %>
	</div>	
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