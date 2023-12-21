<%-- ************************************************************** --%>
<%--                         dissemICxml_MediaCorp.jsp              --%>
<%--------------------------------------------------------------------%>
<%-- Process user request for incident information                  --%>
<%--------------------------------------------------------------------%>
<%-- Author : Wang Dongyun                                          --%>
<%-- Version : 1.0.0                                                --%> 
<%-- Created Date : 24/09/2008                                      --%>
<%-- ************************************************************** --%>

<%@page import="java.io.*,java.lang.*,java.util.*, java.sql.*"
	import="itransport.tim.diss.mysqlbean.*"
%>

<%!   
	Vector result; 
   	Incident record; 
   	Timestamp sDate, eDate;

   	// Current time stamp variables
   	Calendar currentTime;
   	String startTime=null, endTime=null, strType=null, strMsg=null, strLocType=null;
	String strDir=null, strLandmark=null, congEndTime=null, strComments=null;
   	int intLocType, intLocCode;
	boolean bCongestion=false;
%>

<?xml version="1.0" encoding="UTF-8"?>

<jsp:useBean id="sqlSvc" class="itransport.tim.diss.mysqlbean.MySqlSvc" />

<IncidentsInfo>
<%
	// Get current time for end date
	currentTime = Calendar.getInstance();
	eDate = new Timestamp(currentTime.getTime().getTime());

	// Get 8 hour ago time for start date
	currentTime.set(currentTime.HOUR_OF_DAY, currentTime.get(currentTime.HOUR_OF_DAY)-8);
	sDate = new Timestamp(currentTime.getTime().getTime());

	//System.out.println(sDate.toString()+ "|" +eDate.toString());

	try
      {
           	//Connect to DB
		sqlSvc.connect();

          	// Retrieve data from DB based on predefined method
          	//System.out.println("before retrieve incident");
 	   	result = sqlSvc.retrieveIncident(sDate.toString(), eDate.toString(), true);
	        //System.out.println("size is:"+result.size()); 
	        
		if( result.size() > 0 )
          	{
          		int indx = -1;
	      	for(int i=0; i<result.size(); i++)
              	{
                 		record = (Incident)result.elementAt(i);
                 		if (record.getType()==9)
                 		{
                 			continue;
                 		}
                 		//System.out.println("start Time:"+record.getStartDate());
                 		startTime = record.getStartDate().substring(0,16);
				strMsg = record.getMsg();
				//System.out.println(strMsg);
				//endTime = record.getEndDate();
				//System.out.println("end Time:"+endTime);
				//bCongestion = record.getCongStatus();
				//System.out.println("Congestion status:"+bCongestion);
				//System.out.println("congestion start Time:"+record.getCongtStartDate());
				//congEndTime = record.getCongtEndDate();
				//System.out.println("congestion end time:"+congEndTime);
				
				//Handle FCT and Junction IR
				if(strMsg.indexOf(" on ") != -1) {
					//Non FCT
					strType = strMsg.substring(strMsg.indexOf(" ")+1,strMsg.indexOf(" on "));
				} else if(strMsg.indexOf(" in ") != -1) {
					//FCT
					strType = strMsg.substring(strMsg.indexOf(" ")+1,strMsg.indexOf(" in "));
				} else {
					//Junction IR
					strType = strMsg.substring(strMsg.indexOf(" ")+1,strMsg.indexOf(" at "));
				}
				
				//System.out.println("Type:"+strType);
				intLocType = record.getLocType();
				//System.out.println("Loc Type:"+intLocType);
				intLocCode = record.getLocCode();
				//System.out.println("Loc Code:"+intLocCode);
				strComments = record.getFaxComments();
				if ((strComments==null) || (strComments==""))
				{
					strComments = " ";
				}
				indx = strComments.indexOf("<");
				while (indx!=-1)
				{
					strComments = strComments.substring(0,indx)+strComments.substring(indx+1);
					indx = strComments.indexOf("<");
				}
				indx = strComments.indexOf(">");
				while (indx!=-1)
				{
					strComments = strComments.substring(0,indx)+strComments.substring(indx+1);
					indx = strComments.indexOf(">");
				}
				if (intLocType==2 || intLocType==3) //Include EA loc type=3
				{
					strLocType = "RD";
					strDir = "NA";
				}
				else
				{
					strLocType = "EX";
					int indx1 = strMsg.indexOf("towards ");
					int indx2 = strMsg.indexOf(" near ", indx1+1);
					if (indx2==-1)
					{
						indx2 = strMsg.indexOf(" before ", indx1+1);
					}
					if (indx2==-1)
					{
						indx2 = strMsg.indexOf(" after ", indx1+1);
					}
					if (indx2==-1)
					{
						indx2 = strMsg.indexOf(" between ",indx1+1);
					}
					if (indx2==-1)
					{
						indx2 = strMsg.indexOf(" at ", indx1+1);
					}
					if (indx2==-1)
					{
						indx2 = strMsg.indexOf(")", indx1+1);
					}
					
					//Handle for case where no direction is found
					if(indx1==-1 || indx2==-1) {
						strDir = "NA";
					} else {
						strDir = strMsg.substring(indx1,indx2-1);
					}
				}
%>
<Incident>
<ID><%=record.getIRID()%></ID>
<Time><%=startTime%></Time>
<Situation><%=strType%></Situation>
<VenueType><%=strLocType%></VenueType>
<Venue><%=record.getRoadname()%></Venue>
<Direction><%=strDir%></Direction>
<Message><%=strMsg%></Message>
<Comments><%=strComments%></Comments>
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
