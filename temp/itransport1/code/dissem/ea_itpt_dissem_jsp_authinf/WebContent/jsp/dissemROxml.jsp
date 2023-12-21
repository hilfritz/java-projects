<%-- ************************************************************** --%>
<%--                         dissemROxml.jsp                        --%>
<%--------------------------------------------------------------------%>
<%-- Process user request for road opening information              --%>
<%--------------------------------------------------------------------%>
<%-- Author : KokWee                                                --%>
<%-- Version : 5.0.1                                                --%> 
<%-- Created Date : 09/02/2004                                      --%>
<%--------------------------------------------------------------------%>
<%-- Author : Wang Dong Yun                                         --%>
<%-- Version : v6.1                                                 --%> 
<%-- Modify Date : 02/06/2006   				    --%>
<%-- make the telephohe number lenght changable (MJRF 0036)         --%>
<%-- ************************************************************** --%>

<%@page import="java.io.*,java.lang.*,java.util.*, java.sql.*"
	import="itransport.tim.diss.mysqlbean.*"
%>

<%!
   Vector result; 
   RoadOpening record; 
%>

<?xml version="1.0" encoding="UTF-8"?>

<jsp:useBean id="sqlSvc" class="itransport.tim.diss.mysqlbean.MySqlSvc" />

<RoadInfo>
<%	
        try
        {
           //Connect to DB
  	   sqlSvc.connect();
        	   
           // Retrieve data from DB
	   result = sqlSvc.retrieveRoadOpening("", "");

	   if( result.size() > 0 )
       	   {
       	      for(int i=0; i<result.size(); i++)
              {
	       	record = (RoadOpening)result.elementAt(i);
			String Other = record.getOther();
			int index1 = Other.indexOf("applcnt_tel_nbr");
			index1 = Other.indexOf("=",index1)+1;
			int index2 = Other.indexOf("|",index1);
			String tel_nbr = Other.substring(index1,index2);
			//String tel_nbr = Other.substring(Other.indexOf("applcnt_tel_nbr=")+16,Other.indexOf("applcnt_tel_nbr=")+20);
			
			if (!tel_nbr.equals("null")) {
				//tel_nbr = Other.substring(Other.indexOf("applcnt_tel_nbr=")+16,Other.indexOf("applcnt_tel_nbr=")+24);
				tel_nbr = "For details, please call " + tel_nbr;
  				}
			else { tel_nbr = "-";}
%>
<ROpening>
<RoadID><%=record.getRoadID()%></RoadID>
<Type><%=record.getType()%></Type>
<StartDate><%=record.getStartDate()%></StartDate>
<EndDate><%=record.getEndDate()%></EndDate>
<SvcDept><%=record.getSvcDeptName()%></SvcDept>
<RoadName><%=record.getRoadname()%></RoadName>
<LaneClosure><%=record.getLaneClosure()%></LaneClosure>
<Other><%=tel_nbr%></Other>

</ROpening>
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
</RoadInfo>
