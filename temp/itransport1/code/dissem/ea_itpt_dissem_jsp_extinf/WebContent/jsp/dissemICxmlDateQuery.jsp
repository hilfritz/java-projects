<?xml version="1.0" encoding="UTF-8"?>
<%@page import="java.io.*,java.lang.*,java.util.*, java.sql.*"
	import="itransport.tim.diss.mysqlbean.*"
	import="java.text.SimpleDateFormat"
	import="java.util.Date"
%>
<%!   Vector result; 
   Incident record; 
   Date sDate;
   Date eDate;
   Calendar currentTime;
   long rangeStartToCurrent;
   String sDateStr, eDateStr;
   
   /*
   < (less-than): &#60; or &lt;
   > (greater-than): &#62; or  &gt;
   & (ampersand): &#38;
   ' (apostrophe or single quote): &#39;
   " (double-quote): &#34;
   */
   public String encodeXML(String value){
      if (value == null) return value;
	  return value.replaceAll("&", "&#38;").replaceAll("<", "&lt;").replaceAll(">", "&gt;").replaceAll("'", "&#39;").replaceAll("\"", "&#34;");
   }
   
%>
<jsp:useBean id="sqlSvc" class="itransport.tim.diss.mysqlbean.MySqlSvc" />
<IncidentsInfo>
<%
	// Get sDate and eDate from input
	sDateStr = request.getParameter("startDatetime");
	eDateStr = request.getParameter("endDatetime");
	SimpleDateFormat simpleDateFormat = new SimpleDateFormat(
                "yyyy-MM-dd HH:mm:ss.S");
	long sevenDays = 604800000;
				
	if (sDateStr == null) {
		out.println("Please input start time!");
	} else {
		currentTime = Calendar.getInstance();
		try
        {
            sDate = simpleDateFormat.parse(sDateStr);
			if (eDateStr != null && eDateStr.compareToIgnoreCase("") != 0)
				eDate = simpleDateFormat.parse(eDateStr);
			else 
				eDate = currentTime.getTime();
        }
        catch (Exception ex)
        {
            out.println("Date parsing exception " + ex);
        }
		
		// Check if within seven days
		rangeStartToCurrent = currentTime.getTime().getTime() - sDate.getTime();
	
		if (rangeStartToCurrent > sevenDays) {
			out.println("You are only allowed to query data within 7 days" + rangeStartToCurrent);
			currentTime.set(currentTime.DAY_OF_MONTH, currentTime.get(currentTime.DAY_OF_MONTH)-7);
			sDate = currentTime.getTime();
		} 
	}
	
	   try
       	{
  	   sqlSvc.connect();
 	   result = sqlSvc.retrieveIncident_Full(new Timestamp(sDate.getTime()).toString(), new Timestamp(eDate.getTime()).toString());
%>
<Timestamp><%=new Timestamp(eDate.getTime())%></Timestamp>
<NumIncident><%=result.size()%></NumIncident>
<%	          
       	  if( result.size() > 0 )
          {
	      for(int i=0; i<result.size(); i++)
              {
                 record = (Incident)result.elementAt(i);
                 if(record.getType()==9) continue;
                 String congStatus = record.getCongStatus() ? "1" : "0";
%>
<Incident>
<ID><%=record.getIRID()%></ID>
<DisplayID><%=record.getDisplayID()%></DisplayID>
<CauseID><%=record.getCauseID()%></CauseID>
<StartTime><%=record.getStartDate()%></StartTime>
<EndTime><%=record.getEndDate()%></EndTime>
<Type><%=record.getType()%></Type>
<Message><%=record.getMsg()%></Message>
<State><%=record.getVeriState()%></State>
<Important><%=record.getImportant()%></Important>
<Source><%=record.getSource()%></Source>
<OtherSource><%=record.getOtherSource()%></OtherSource>
<CamID><%=encodeXML(record.getCamID())%></CamID>
<VRSDispatchTime><%=record.getDispatchVRS()%></VRSDispatchTime>
<LTMDispatchTime><%=record.getDispatchLTM()%></LTMDispatchTime>
<RoadName><%=record.getRoadname()%></RoadName>
<Direction><%=record.getDir()%></Direction>
<CongtStatus><%=congStatus%></CongtStatus>
<CongtStartTime><%=record.getCongtStartDate()%></CongtStartTime>
<CongtEndTime><%=record.getCongtEndDate()%></CongtEndTime>
<NumVehicle><%=record.getNbOfVeh()%></NumVehicle>
<UpPoint><%=record.getUpPt()%></UpPoint>
<DnPoint><%=record.getDnPt()%></DnPoint>
<UpLinkID><%=record.getUplink()%></UpLinkID>
<DnLinkID><%=record.getDnlink()%></DnLinkID>
<LinkUpNodeDist><%=record.getLinkUpNodeDist()%></LinkUpNodeDist>
<UpNodeID><%=record.getUpNodeID()%></UpNodeID>
<DnNodeID><%=record.getDnNodeID()%></DnNodeID>
<UpNodeDesc><%=record.getUpNodeDesc()%></UpNodeDesc>
<DnNodeDesc><%=record.getDnNodeDesc()%></DnNodeDesc>
<UpNodeSiteID><%=record.getUpNodeSiteID()%></UpNodeSiteID>
<DnNodeSiteID><%=record.getDnNodeSiteID()%></DnNodeSiteID>
<UpNodeDist><%=record.getDistToUpNode()%></UpNodeDist>
<StartXCoor><%=record.getStartXCoor()%></StartXCoor>
<StartYCoor><%=record.getStartYCoor()%></StartYCoor>
<EndXCoor><%=record.getEndXCoor()%></EndXCoor>
<EndYCoor><%=record.getEndYCoor()%></EndYCoor>
<LocType><%=record.getLocType()%></LocType>
<LocCode><%=record.getLocCode()%></LocCode>
<LocDetail><%=record.getLocDetail()%></LocDetail>
<LaneBlockage><%=record.getLaneBlk()%></LaneBlockage>
<QEndPoint><%=record.getQEndPt()%></QEndPoint>
<QEndXCoor><%=record.getQEndXCoor()%></QEndXCoor>
<QEndYCoor><%=record.getQEndYCoor()%></QEndYCoor>
<MaxQLength><%=record.getMaxQLength()%></MaxQLength>
<TunnelX><%=record.getTunnelX()%></TunnelX>
<TunnelY><%=record.getTunnelY()%></TunnelY>
<Comments><%=encodeXML(record.getComments())%></Comments>
<FaxComments><%=record.getFaxComments()%></FaxComments>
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
