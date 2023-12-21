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
   	String startTime=null, strType=null, strMsg=null, strLoc=null, strDispatchTime=null;
	int intLocType, intLocCode;
	float fDownPoint;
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
 	   	result = sqlSvc.retrieveDispatchLTMIncident(sDate.toString(), eDate.toString(), true);
	        //System.out.println("size is:"+result.size()); 
	        
		if( result.size() > 0 )
          	{
          		//System.out.println("record size:"+result.size());
	      		for(int i=0; i<result.size(); i++)
              		{
                 		record = (Incident)result.elementAt(i);
                 		strDispatchTime = record.getDispatchLTM();
                 		//if (record.getType()==9)
                 		//{
                 		//	continue;
                 		//}
				strMsg = record.getMsg();
				//System.out.println(strMsg);
				
				int strTypeEndIndex = strMsg.indexOf(" on ");
				if(strTypeEndIndex == -1) {
					strTypeEndIndex = strMsg.indexOf(" at ");
				}
				if(strTypeEndIndex == -1) {
					strTypeEndIndex = strMsg.indexOf(" in ");
				}
				
				strType = strMsg.substring(strMsg.indexOf(" ")+1, strTypeEndIndex);
				
				//System.out.println(strType);
				startTime = record.getStartDate().substring(0,16);
				//System.out.println(startTime);
				intLocType = record.getLocType();
				//System.out.println(intLocType);
				intLocCode = record.getLocCode();
				//System.out.println(intLocCode);
				fDownPoint = record.getDnPt();
				//System.out.println(fDownPoint);
				strDispatchTime = strDispatchTime.substring(0,16);
				
				if (intLocType==2 || intLocType==3)
				{
					if (intLocType==2 && intLocCode==1)
					{
						int indx1 = strMsg.indexOf(" on ");
			                        if (indx1==-1)
			                        {
		   	                           indx1 = strMsg.indexOf(" in ");
		    	                        }
						int indx2 = strMsg.indexOf(" at ",indx1+1);
						strLoc = strMsg.substring(indx1+4, indx2);
						indx1 = strMsg.indexOf(" Junction",indx2+1);
						strLoc = strLoc+strMsg.substring(indx2,indx1)+" Junc";
					}
					else if(intLocType==3 && intLocCode==3) {
						//Junction IR
						int indx1 = strMsg.indexOf(" at ") + 4;
						int indx2 = strMsg.indexOf(" Junction");
						strLoc = strMsg.substring(indx1,indx2)+" Junc";
					}
					else if(intLocType==3 && (intLocCode==4 || intLocCode==5)) {		//EAC slip road
                    	int indx1 = strMsg.indexOf(" on ");
			if (indx1==-1)
			{
		   	   indx1 = strMsg.indexOf(" in ");
		    	}
                        int indx2 = strMsg.indexOf(" at ",indx1+1);
                        if (indx2 == -1){
                        	indx2 = strMsg.indexOf(" near ", indx1+1);
                        }
                        strLoc = strMsg.substring(indx1+4, indx2);
                        indx1 = strMsg.indexOf(" Junction",indx2+1);
                        strLoc = strLoc+strMsg.substring(indx2,indx1)+" Junc";
					}
                    else
                    {
                            int indx1 = strMsg.indexOf(" on ");
			    if (indx1==-1)
			    {
				indx1 = strMsg.indexOf(" in ");
		    	    }
                            int indx2 = strMsg.indexOf(" with congestion till",indx1+4);
                            if (indx2 == -1){
                            	indx2 = strMsg.indexOf(".", indx1+4);
                            }
                            strLoc = strMsg.substring(indx1+4,indx2);
                    }
				}
				else
				{
					
					int indx1 = strMsg.indexOf(" on ");
					if (indx1==-1)
					{
						indx1 = strMsg.indexOf(" in ");
					}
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
					strLoc = strMsg.substring(indx1+4,indx2)+" at ";
					if (intLocCode==0)
					{
						strLoc = strLoc+record.getDnPt()+"KM";
					}
					else
					{
						indx1 = strMsg.indexOf("Exit", indx2+1);
						if (indx1!=-1)
						{
							strLoc = strLoc+strMsg.substring(indx2+4,indx1)+ "Exit";
						}
						else
						{
							indx1 = strMsg.indexOf("Entrance", indx2+1);
							strLoc = strLoc+strMsg.substring(indx2+4,indx1)+" Entrance";
						}
					}
				}
				int indx1 = strMsg.indexOf("Avoid");
				if (indx1!=-1)
				{
					int indx2 = strMsg.indexOf(".",indx1+1);
					strLoc = strLoc+" on"+strMsg.substring(indx1+5,indx2);
				}
%>
<Incident>
<ID><%=record.getIRID()%></ID>
<Type><%=strType%></Type>
<Time><%=startTime%></Time>
<Location><%=strLoc%></Location>
<NotifyTime><%=strDispatchTime%></NotifyTime>
</Incident>
<%
			}
		}
		//Disconnect from DB
		sqlSvc.disconnect();
	}
	catch(Exception e)
	{
		e.printStackTrace();
	}
%>
</IncidentsInfo>
