<%-- ************************************************************** --%>
<%--                    dissemFGVMxml_EMAS.jsp                      --%>
<%--------------------------------------------------------------------%>
<%-- 		   Full Graphic VMS information for EMAS VMS            --%>
<%--------------------------------------------------------------------%>
<%-- Author : WangDa(Steria Asia Pte Ltd)                           --%>
<%-- Version : 1.0.0                                                --%>
<%-- Created Date : 13/02/2013                                      --%>
<%-- ************************************************************** --%>

<%@page import="java.io.*,java.lang.*,java.util.*,java.sql.*"
	import="itransport.tim.diss.mysqlbean.*"%>

<style>
	h1 {
		text-decoration: underline;
	}
</style>

<%!Vector result;
	FullGraphicVMSMsg record;
	Timestamp sDate, eDate;

	Calendar currentTime;

	String tmpMsg;
	int indx;%>

<jsp:useBean id="sqlSvc" class="itransport.tim.diss.mysqlbean.MySqlSvc" />

<%
	;
	currentTime = Calendar.getInstance();

	// Get current time for end date
	eDate = new Timestamp(currentTime.getTime().getTime());

	// Get 1 hour ago time for start date
	currentTime.set(currentTime.HOUR_OF_DAY,
			currentTime.get(currentTime.HOUR_OF_DAY) - 1);
	sDate = new Timestamp(currentTime.getTime().getTime());

	try {
		//Connect to DB
		sqlSvc.connect();

		Vector<String> equipTypeVector = sqlSvc.getFGVMSEquipmentTypeBasedOnSystem("EMAS");
		Vector<String> ewayNamesVector = sqlSvc.getEwayNames("EMAS");
		for (int i = 0; i < ewayNamesVector.size(); i++) {
%>
<h1 style="font-family: Arial"><%=ewayNamesVector.elementAt(i)%></h1>
<br>
<%
			for (int j = 0; j < equipTypeVector.size(); j++) {
				// Retrieve data from DB
				String equipType = (String) equipTypeVector.get(j);
%>

<H2 style="font-family: Arial"><%=equipType%></H2>
<br>

<%
	result = sqlSvc.retrieveFullGraphicVMSMsg(sDate.toString(),
					eDate.toString(), equipType, "EMAS", ewayNamesVector.elementAt(i));
			if (result.size() > 0) {
				for (int k = 0; k < result.size(); k++) {
					record = (FullGraphicVMSMsg) result.elementAt(k);
%>
<div
	style="text-align: center; float: left; border-style: double; margin-bottom: 25px; margin-right: 10px">
	<img
		src="/Dissem/FullGraphicVMSServlet?equipmentid=<%=record.getEquipID()%>&.jsp" /><br>
	<%=record.getEquipID()%>
</div>
<%
	}
			}
%>
<hr noshade style = "clear:both; margin:auto">
<%
			}
		}
	} catch (Exception e) {
		e.printStackTrace();
	}

	//Disconnect from DB
	sqlSvc.disconnect();
%>