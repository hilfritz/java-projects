<?xml version="1.0" encoding="UTF-8"?>
<%-- ************************************************************** --%>
<%-- dissemPGS.jsp                                                  --%>
<%--------------------------------------------------------------------%>
<%-- Load PGS send from EA                                          --%>
<%-- ************************************************************** --%>
<%@page import="itransport.tim.diss.mysqlbean.PGS"%>
<%@page import="java.io.*,java.lang.*,java.util.*,java.text.*, java.sql.Timestamp,java.util.concurrent.TimeUnit"%>
<jsp:useBean id="sqlSvc" class="itransport.tim.diss.mysqlbean.MySqlSvc" />
<PGSInfo>
<%
	try {
		String userName = "test";
    	System.out.println("user name:"+userName);
    	
    	//Connect to DB
    	sqlSvc.connect();
    	Vector pgsList = sqlSvc.retrievePGS(userName);
    	
    	if(pgsList.size() > 0) {
    		String timestamp = new SimpleDateFormat("yyyyMMddHHmmss").format(((PGS)pgsList.get(0)).getLastUpdate());
			Timestamp withinThirtyMins = new Timestamp(System.currentTimeMillis() - TimeUnit.MINUTES.toMillis(30));
%>
<Timestamp><%=timestamp%></Timestamp>
<%
			for(int i = 0; i < pgsList.size(); i++) {
    			PGS pgs = (PGS) pgsList.get(i);
                if(((pgs.getLastUpdate()).compareTo(withinThirtyMins)) > 0){ 
                    //Only print if within 30mins timeframe
                    %>
<PGSData>
<Area_ID><%=pgs.getAreaName()%></Area_ID>
<CMS_ID><%=pgs.getCmsId()%></CMS_ID>

<Development><%=pgs.getCpName()%></Development>
<Lots><%=pgs.getAvailability()%></Lots>
</PGSData>
<%
                }
    		}
    	}
    } catch (Exception e) {
    	e.printStackTrace();
    }

    //Disconnect from DB
	sqlSvc.disconnect();
%>
</PGSInfo>
