<!-- begin jsp\common\startcenters\startcenter04.jsp -->

<%--
*********************************************************************************************************
Name: startcenter04.jsp

This page displays the Materials Management Center.

Copyright 2041 MRO Software, inc.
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

<psdi:startcenter pagename="startcenter04.jsp" title="Materials Management" inbox="My Workflow Assignments"
	background="../../images/startcenters/mat_background.gif" bodystyle="background-repeat:no-repeat; backgroundattachment: fixed; background-position:top left;" >

	<% MXSession mxs = (MXSession)session.getValue("MXSession"); %>
	<center>
		<span id="name" class="startcenterwelcome">Welcome, <%=inboxBean.getUserName()%></span>
	</center>

	<psdi:module title="Inventory" 		image="../../images/startcenters/inventory.gif" 	module="INVENTOR" />
	<psdi:module title="Resources" 		image="../../images/startcenters/resources.gif" 	module="SUPP" 	  />
	<psdi:module title="Equipment" 		image="../../images/startcenters/purchasing.gif" 	module="EQUIPMNT" />
	<psdi:module title="Business&nbsp;Analysis &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&amp;&nbsp;Reporting" 		image="../../images/startcenters/reporting.gif" 	module="REPORTS"	position="5" menucaptions="Reports,KPIs" menulinks="../reports/reportlaunch.jsp,../reports/reportlaunch.jsp?mroApp=KPI"/>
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



<!-- end jsp\common\startcenters\startcenter04.jsp -->
