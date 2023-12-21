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
	// LYZ: Get 6 hours ago instead of 1
	currentTime.set(currentTime.HOUR_OF_DAY,
			currentTime.get(currentTime.HOUR_OF_DAY) - 6);
	sDate = new Timestamp(currentTime.getTime().getTime());

	try {
		//Connect to DB
		sqlSvc.connect();

		Vector<String> equipTypeVector = sqlSvc.getFGVMSEquipmentTypeBasedOnSystem("EMAS");
		Vector<String> ewayNamesVector = sqlSvc.getEwayNames("EMAS");
		// Generate Menu
		for (int i = 0; i < ewayNamesVector.size(); i++) {
%>
<a href="#<%=ewayNamesVector.elementAt(i)%>"><%=ewayNamesVector.elementAt(i)%></a>
<%
		}
%>
<hr/>
<%
		
		for (int i = 0; i < ewayNamesVector.size(); i++) {
%>
<a id="<%=ewayNamesVector.elementAt(i)%>"></a><h1 style="font-family: Arial"><%=ewayNamesVector.elementAt(i)%></h1>
<br>
<%
			for (int j = 0; j < equipTypeVector.size(); j++) {
				// Retrieve data from DB
				String equipType = (String) equipTypeVector.get(j);
				// Exclude some equipment types
				if(equipType.equals("TID") || equipType.equals("TMD") || equipType.equals("TED") || equipType.equals("TTD") || equipType.equals("TSD")) {
					continue;
				}
%>

<H2 style="font-family: Arial"><%=equipType%></H2>
<br>

<%
				result = sqlSvc.retrieveFullGraphicVMSMsg(sDate.toString(),
					eDate.toString(), equipType, "EMAS", ewayNamesVector.elementAt(i));
				if (result.size() > 0) {
					// Sort
					// TODO
					List resultList = Collections.list(result.elements());
					Collections.sort(resultList, new Comparator() {
						@Override
						public int compare(Object o1, Object o2) {
							return ((FullGraphicVMSMsg) o1).getEquipID().compareTo(((FullGraphicVMSMsg) o2).getEquipID());
						}
					});
					for (int k = 0; k < resultList.size(); k++) {
						record = (FullGraphicVMSMsg) resultList.get(k);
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