<!-- begin jsp\common\startcenters\startcenter00.jsp -->

<%--
*********************************************************************************************************
Name: startcenter00.jsp

This page displays the walkup Center.

Copyright 2001 MRO Software, inc.
*********************************************************************************************************
--%>

<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.util.*, psdi.mbo.*, psdi.util.*, psdi.jsp.common.*, psdi.jsp.app.inbox.*, psdi.security.*"%>


<%@ include file="../../common/system/header.jsp" %>


<html>
<head>
<title>MAXIMO Start Center</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">

</head>

<%@ include file="navbar.jsp" %>
<%-- <% SAContext.get(request).putValue( "inboxRowsPerPage", "5" );%> --%>

<psdi:startcenter pagename="startcenter00.jsp" title="Start Center" inbox="My Workflow Assignments"
	background="../../images/startcenters/main_background.gif" bodystyle="background-repeat:no-repeat; backgroundattachment: fixed; background-position:top left;" >

	<% MXSession mxs = (MXSession)session.getValue("MXSession"); %>
	<center>
		<span id="name" class="startcenterwelcome">Welcome, <%=inboxBean.getUserName()%></span>
	</center>

	<psdi:module title="Work Orders" 	image="../../images/startcenters/workorders.gif"	module="WO" 		left="337" />
	<psdi:module title="PM" 			image="../../images/startcenters/pm.gif" 			module="PM" 		left="497" />
	<psdi:module title="Inventory" 		image="../../images/startcenters/inventory.gif" 	module="INVENTOR" 	left="617"/>
	<psdi:module title="Equipment" 		image="../../images/startcenters/equipment.gif" 	module="EQUIPMNT" 	left="767"/>
	<psdi:module title="Purchasing" 	image="../../images/startcenters/purchasing.gif" 	module="PURCHASE" 	left="337" />
	<psdi:module title="Plans" 			image="../../images/startcenters/plans.gif" 		module="PLANS" 		left="497" />
  	<psdi:module title="Resources" 		image="../../images/startcenters/resources.gif" 	module="SUPP" 		left="617"/>
	<psdi:module title="Business&nbsp;Analysis &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&amp;&nbsp;Reporting" 	image="../../images/startcenters/reporting.gif" 	module="REPORTS"	left="767" menucaptions="Reports,KPIs" menulinks="../reports/reportlaunch.jsp,../reports/reportlaunch.jsp?mroApp=KPI"/>

	<!-- Start Inbox Section -->
	<% 	UserInfo userInfo = mxs.getUserInfo();
		if(userInfo.showWFInBox() == true)
		{ %>
			<form name="WorkFlow" method="post" action="startcenter.jsp">
				<div style="position:absolute;top:425;left:30">
					<%@ include file="../../app/inbox/startcenter_inbox_table.jsp" %>
				</div>
			</form>
	<% 	} %>
	<!-- End Inbox Section -->



</psdi:startcenter>


<%@ include file="../../common/system/footer.jsp" %>

</html>



<!-- end jsp\common\startcenters\startcenter00.jsp -->
