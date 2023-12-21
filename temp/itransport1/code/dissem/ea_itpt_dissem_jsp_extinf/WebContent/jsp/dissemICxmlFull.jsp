<?xml version="1.0" encoding="UTF-8"?>
<%@ page import="java.io.*,java.lang.*,java.util.*, java.sql.*"
	import="itransport.tim.diss.mysqlbean.*" %>
<%@ page contentType="application/xml" %>
<%!
Vector result;
Incident record;
Timestamp sDate, eDate;
Calendar currentTime;

/*
< (less-than): &#60; or &lt;
> (greater-than): &#62; or  &gt;
& (ampersand): &#38;
' (apostrophe or single quote): &#39;
" (double-quote): &#34;
*/
public String encodeXML(Object value){
	if (value == null)
		return "";
	return value.toString().replaceAll("&", "&#38;")
				.replaceAll("<", "&lt;")
				.replaceAll(">", "&gt;")
				.replaceAll("'", "&#39;")
				.replaceAll("\"", "&#34;");
}
%>
<jsp:useBean id="sqlSvc" class="itransport.tim.diss.mysqlbean.MySqlSvc" />
<IncidentsInfo>
<%
// Get current time for end date
currentTime = Calendar.getInstance();

//return LIVE IR (no end time) + Over IR End time from last 5 mins - 20180917
// return LIVE IR (no end time) + Over IR End time from last 30 mins - 20191009
currentTime.add(Calendar.MINUTE, -30);
sDate = new Timestamp(currentTime.getTimeInMillis());
eDate = null;

//System.out.println(sDate.toString() + "|" + eDate.toString());
System.out.println(sDate.toString()+ "|null");

try {
	//Connect to DB
	sqlSvc.connect();

	// Modified by KokWee (22/10/2003)
	// Retrieve data from DB based on predefined method
	//return LIVE IR (no end time) + Over IR End time from last 10 mins - 20180917
	//result = sqlSvc.retrieveIncident(sDate.toString(), eDate.toString(), true);
	String addCongestionCondition = new Timestamp(sDate.getTime()).toString() + "') OR (CongtStatus=True AND CongtEndTime='" + new Timestamp(sDate.getTime()).toString();	
	result = sqlSvc.retrieveIncident_Full(addCongestionCondition, null);
	int resultSize = result.size();
%>
<Timestamp><%=sDate%></Timestamp>
<%
	int count = 0;
	for(int i = 0; i < resultSize; ++i) {
		record = (Incident) result.elementAt(i);
		if(record.getType() == 9)
			continue;
		++count;
	}
%>
<NumIncident><%=count%></NumIncident>
<%
	for(int i = 0; i < resultSize; i++) {
		record = (Incident) result.elementAt(i);
		if(record.getType() == 9)
			continue;
		String congStatus = record.getCongStatus() ? "1" : "0";
%>
<Incident>
<ID><%=encodeXML(record.getIRID())%></ID>
<DisplayID><%=encodeXML(record.getDisplayID())%></DisplayID>
<CauseID><%=encodeXML(record.getCauseID())%></CauseID>
<StartTime><%=encodeXML(record.getStartDate())%></StartTime>
<EndTime><%=encodeXML(record.getEndDate())%></EndTime>
<Type><%=encodeXML(record.getType())%></Type>
<Message><%=encodeXML(record.getMsg())%></Message>
<State><%=encodeXML(record.getVeriState())%></State>
<Important><%=encodeXML(record.getImportant())%></Important>
<Source><%=encodeXML(record.getSource())%></Source>
<OtherSource><%=encodeXML(record.getOtherSource())%></OtherSource>
<CamID><%=encodeXML(record.getCamID())%></CamID>
<VRSDispatchTime><%=encodeXML(record.getDispatchVRS())%></VRSDispatchTime>
<LTMDispatchTime><%=encodeXML(record.getDispatchLTM())%></LTMDispatchTime>
<RoadName><%=encodeXML(record.getRoadname())%></RoadName>
<Direction><%=encodeXML(record.getDir())%></Direction>
<CongtStatus><%=encodeXML(congStatus)%></CongtStatus>
<CongtStartTime><%=encodeXML(record.getCongtStartDate())%></CongtStartTime>
<CongtEndTime><%=encodeXML(record.getCongtEndDate())%></CongtEndTime>
<NumVehicle><%=encodeXML(record.getNbOfVeh())%></NumVehicle>
<UpPoint><%=encodeXML(record.getUpPt())%></UpPoint>
<DnPoint><%=encodeXML(record.getDnPt())%></DnPoint>
<UpLinkID><%=encodeXML(record.getUplink())%></UpLinkID>
<DnLinkID><%=encodeXML(record.getDnlink())%></DnLinkID>
<LinkUpNodeDist><%=encodeXML(record.getLinkUpNodeDist())%></LinkUpNodeDist>
<UpNodeID><%=encodeXML(record.getUpNodeID())%></UpNodeID>
<DnNodeID><%=encodeXML(record.getDnNodeID())%></DnNodeID>
<UpNodeDesc><%=encodeXML(record.getUpNodeDesc())%></UpNodeDesc>
<DnNodeDesc><%=encodeXML(record.getDnNodeDesc())%></DnNodeDesc>
<UpNodeSiteID><%=encodeXML(record.getUpNodeSiteID())%></UpNodeSiteID>
<DnNodeSiteID><%=encodeXML(record.getDnNodeSiteID())%></DnNodeSiteID>
<UpNodeDist><%=encodeXML(record.getDistToUpNode())%></UpNodeDist>
<StartXCoor><%=encodeXML(record.getStartXCoor())%></StartXCoor>
<StartYCoor><%=encodeXML(record.getStartYCoor())%></StartYCoor>
<EndXCoor><%=encodeXML(record.getEndXCoor())%></EndXCoor>
<EndYCoor><%=encodeXML(record.getEndYCoor())%></EndYCoor>
<LocType><%=encodeXML(record.getLocType())%></LocType>
<LocCode><%=encodeXML(record.getLocCode())%></LocCode>
<LocDetail><%=encodeXML(record.getLocDetail())%></LocDetail>
<LaneBlockage><%=encodeXML(record.getLaneBlk())%></LaneBlockage>
<QEndPoint><%=encodeXML(record.getQEndPt())%></QEndPoint>
<QEndXCoor><%=encodeXML(record.getQEndXCoor())%></QEndXCoor>
<QEndYCoor><%=encodeXML(record.getQEndYCoor())%></QEndYCoor>
<MaxQLength><%=encodeXML(record.getMaxQLength())%></MaxQLength>
<TunnelX><%=encodeXML(record.getTunnelX())%></TunnelX>
<TunnelY><%=encodeXML(record.getTunnelY())%></TunnelY>
<Comments><%=encodeXML(record.getComments())%></Comments>
<FaxComments><%=encodeXML(record.getFaxComments())%></FaxComments>
</Incident>
<%
	} //for
}
catch(Exception e) {
	e.printStackTrace();
}

//Disconnect from DB
sqlSvc.disconnect();
%>
</IncidentsInfo>
