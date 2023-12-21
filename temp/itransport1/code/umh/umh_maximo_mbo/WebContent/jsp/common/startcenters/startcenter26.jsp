<!-- begin jsp\common\startcenters\startcenter26.jsp -->

<%--
*********************************************************************************************************
Name: startcenter26.jsp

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


<psdi:startcenter pagename="startcenter09.jsp" title="EMAS Arterial Start Center" inbox="My Assignments"
	background="../../images/startcenters/main_background_emas.gif" bodystyle="background-repeat:no-repeat;backgroundattachment: fixed; background-position:top left;" >

	<% MXSession mxs = (MXSession)session.getValue("MXSession"); %>
	<center>
		<span id="name" class="startcenterwelcome">Welcome, <%=inboxBean.getUserName()%> </span>
	</center>
	
	<psdi:module title="Work Orders" 	image="../../images/startcenters/workorders.gif"	module="FCWO" 		left="337" />
	<psdi:module title="PM" 			image="../../images/startcenters/pm.gif" 			module="FCPM" 		left="497" />
	
	
	<psdi:module title="Equipment" 		image="../../images/startcenters/equipment.gif" 	module="FCEQPT" 	left="641"/>
	

	
  	<psdi:module title="Resources" 		image="../../images/startcenters/resources.gif" 	module="FCSUPP" top="250"		left="337"/>
  	
  	
  	
	<psdi:module title="Business&nbsp;Analysis &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&amp;&nbsp;Reporting" 	top="250" left="497"
		image="../../images/startcenters/reporting.gif" 	module="REPORTS"
			 menucaptions="Reports" menulinks="../reports/reportlaunch.jsp"/>
			 

        <!-- MOTION menu --> 
        <psdi:module title="MOTION" 	top="250" left="671"
		image="../../images/startcenters/reporting.gif" 	module="MOTION"
			 menucaptions="MOTION" menulinks="motionLaunch.jsp"/>
			 
	<!-- Start Inbox Section -->
	<% 	UserInfo userInfo = mxs.getUserInfo();
		if(userInfo.showWFInBox() == true)
		{ %>
			<form name="WorkFlow" method="post" action="startcenter.jsp">
				<div style="position:absolute;top:415;left:0">
					<%@ include file="../../app/inbox/emasart_startcenter_inbox_table.jsp" %>
				</div>
			</form>
	<% 	} %>
	<!-- End Inbox Section -->

</psdi:startcenter>


<%@ include file="../../common/system/footer.jsp" %>

</html>


<!-- end jsp\common\startcenters\startcenter09.jsp -->
