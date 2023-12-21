<?xml version="1.0" encoding="UTF-8"?>
<%-- ************************************************************** --%>
<%-- dissemTTEaxml.jsp                                              --%>
<%--------------------------------------------------------------------%>
<%-- Process user request for EA Travel Time information            --%>
<%--------------------------------------------------------------------%>
<%-- Author : Kok Kuan                                              --%>
<%-- Version : 1.0.0                                                --%>
<%-- Created Date : 12/10/2010                                      --%>
<%-- ************************************************************** --%>
<%@page import="itransport.tim.diss.mysqlbean.traveltime.EATravelTime"%>
<%@page import="java.io.*,java.lang.*,java.util.*,java.text.*"%>

<jsp:useBean id="sqlSvc" class="itransport.tim.diss.mysqlbean.MySqlSvc" />
<TravelTimeEaInfo>
<%
	try {
		//Connect to DB
    	sqlSvc.connect();
    	
    	Vector ttEaList = sqlSvc.retrieveTravelTimeEA();
    	
    	for(int i = 0; i < ttEaList.size(); i++) {
    		EATravelTime ttEa = (EATravelTime) ttEaList.get(i);
%>
<LinkEaTT>
<OriginEa><%=ttEa.getOrigin()%></OriginEa>
<DestinationEa><%=ttEa.getDestination()%></DestinationEa>
<TravelTimeEa><%=ttEa.getTravelTime()%></TravelTimeEa>
</LinkEaTT>
<%
    	}
    } catch (Exception e) {
    	e.printStackTrace();
    }
    
    //Disconnect from DB
    sqlSvc.disconnect();
%>
</TravelTimeEaInfo>
