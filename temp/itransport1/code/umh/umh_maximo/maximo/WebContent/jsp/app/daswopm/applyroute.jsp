<!-- begin jsp\app\wotrack\applyroute.jsp. -->
<%--
*********************************************************************************************************
Name: applyroute.jsp

Allows user to apply route to a workorder

Copyright 2000 PSDI and MRO.com, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.wotrack.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>

<%@ include file="../../common/system/header.jsp" %>


<!--  Mbosetbean for Routes -->
<psdi:usembosetbean scope="sacontext" id="route" mboname="ROUTES" classname="psdi.jsp.beans.WFMboSetBean" />

<psdi:handlerequest classname="psdi.jsp.app.wotrack.ApplyRouteHandler" />

<html>

<head>
	<title>MAXIMO - Work Order Tracking -  Apply Route</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
<body>

<psdi:dialogtitle title="Apply Route" />

<%@ include file="../../common/system/menubar.jsp" %>

<br>
<%@ include file="../../common/lookup/searchbar.jsp" %>

<form name="mainForm" method="post" action="applyroute.jsp">

<psdi:table id="route_table"
			mbosetid="route"
			scope="sacontext"
			rowsperpage="20"
			tabletype="lookup"
			form="mainForm"
                  vspacing="-10">

			<psdi:tablebody norowmsg="No routes found." enablefilter="open">
				<psdi:columndefinition description="Route" 	dataattribute="route" width="20%"/>
		   		<psdi:columndefinition description="Description" 	dataattribute="description" />
			</psdi:tablebody>
			
		<psdi:grid id="Tblbuttons3" buttons="1" form="mainForm">
	 		<psdi:button text="Cancel" name="cancel" />
		</psdi:grid>

</psdi:table>

</form>
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\wotrack\applyroute.jsp. -->