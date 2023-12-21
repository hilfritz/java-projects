<!-- begin jsp\common\startcenters\startcenter80.jsp -->

<%--
*********************************************************************************************************
Name: startcenter80.jsp

This page displays the KPI Start Center.

Copyright 2001 MRO Software, inc.
*********************************************************************************************************
--%>

<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.util.*, psdi.mbo.*, psdi.util.*, psdi.jsp.common.*, psdi.jsp.app.inbox.*, psdi.security.*,
		 java.rmi.*, java.rmi.server.*, psdi.server.*, psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<html>
<head>
<title>MAXIMO Start Center</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">

</head>

<%@ include file="navbar.jsp" %>
<%-- <% SAContext.get(request).putValue( "inboxRowsPerPage", "5" );%> --%>


<psdi:startcenter pagename="startcenter80.jsp" title="Start Center" inbox="My Assignments"	kpi="My KPIs"
	background="../../images/startcenters/main_background.gif" bodystyle="background-repeat:no-repeat; backgroundattachment: fixed; background-position:top left;" >

	<% MXSession mxs = (MXSession)session.getValue("MXSession"); %>
	<center>
		<span id="name" class="startcenterwelcome">Welcome, <%=inboxBean.getUserName()%> </span>
	</center>

	<psdi:module title="Work Orders" 	image="../../images/startcenters/workorders.gif"	module="WO" 		left="337" />
	<psdi:module title="PM" 			image="../../images/startcenters/pm.gif" 			module="PM" 		left="497" />
	<psdi:module title="Inventory" 		image="../../images/startcenters/inventory.gif" 	module="INVENTOR" 	left="617"/>
	<psdi:module title="Equipment" 		image="../../images/startcenters/equipment.gif" 	module="EQUIPMNT" 	left="767"/>
	<psdi:module title="Purchasing" 	image="../../images/startcenters/purchasing.gif" 	module="PURCHASE" 	left="337" />
	<psdi:module title="Plans" 			image="../../images/startcenters/plans.gif" 		module="PLANS" 		left="497" />
  	<psdi:module title="Resources" 		image="../../images/startcenters/resources.gif" 	module="SUPP" 		left="617"/>
	<psdi:module title="Business&nbsp;Analysis &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&amp;&nbsp;Reporting" 		image="../../images/startcenters/reporting.gif" 	module="REPORTS"	left="767" menucaptions="Reports,KPIs" menulinks="../reports/reportlaunch.jsp,../reports/reportlaunch.jsp?mroApp=KPI"/>


	<!-- START KPI BENCHMARK RESULTS -->
	<psdi:kpi title="PM Workorders Overdue"	subtitle="{kpivalue}% PM Workorders Overdue"			top="410"	left="10"	type ="info"	kpiname="PMOVERDUE_KPI"		kpilink="../reports/reportlaunch.jsp?mroRepName=pmoverdue_kpi_l1&mroApp=KPI"/>
	<psdi:kpi title="Workorders Overdue"	subtitle="{kpivalue}% Workorders Overdue"			top="450"	left="10"	type ="info"	kpiname="WOBACKLOG_KPI"		kpilink="../reports/reportlaunch.jsp?mroRepName=wobacklog_kpi_l1&mroApp=KPI"/>
	<psdi:kpi title="EM Response to Std"	subtitle="{kpivalue}% Response Time to EM"			top="490"	left="10"	type ="info"	kpiname="EMRESPONSE_KPI" 	kpilink="../reports/reportlaunch.jsp?mroRepName=emresponse_kpi_l1&mroApp=KPI"/>
	<psdi:kpi title="Reactive Workorders"	subtitle="{kpivalue}% Reactive Workorders"			top="530"	left="10"	type ="info" 	kpiname="WORKTYPE_KPI" 		kpilink="../reports/reportlaunch.jsp?mroRepName=worktype_kpi_l1&mroApp=KPI"/>
	<!-- END KPI BENCHMARK RESULTS -->

	<!-- Start Inbox Section -->
	<% 	UserInfo userInfo = mxs.getUserInfo();
		if(userInfo.showWFInBox() == true)
		{ %>
			<form name="WorkFlow" method="post" action="startcenter.jsp">
				<div style="position:absolute;top:415;left:230">
					<%@ include file="../../app/inbox/kpi_startcenter_inbox_table.jsp" %>
				</div>
			</form>
	<% 	} %>
	<!-- End Inbox Section -->

</psdi:startcenter>


<%@ include file="../../common/system/footer.jsp" %>

</html>


<!-- end jsp\common\startcenters\startcenter80.jsp -->
