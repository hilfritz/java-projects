<!-- begin jsp\app\quickrep\applyroute.jsp. -->
<%--
*********************************************************************************************************
Name: applyroute.jsp

Allows user to apply route to a workorder

Copyright 2000-2001 MRO Spftware, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.quickrep.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>

<%@ include file="../../common/system/header.jsp" %>

<!--  Mbosetbean for Routes -->
<psdi:usembosetbean scope="sacontext" id="route" mboname="ROUTES" classname="psdi.jsp.beans.WFMboSetBean" />

<psdi:handlerequest classname="psdi.jsp.app.quickrep.ApplyRouteHandler" />


<html>

<head>
	<title>MAXIMO - Quick Reporting -  Apply Route</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
<body>

<psdi:dialogtitle title="Apply Route" />

<%@ include file="../../common/system/menubar.jsp" %>

<br>
<%@ include file="../../common/lookup/searchbar.jsp" %>

<form name="mainForm" method="post" action="applyroute.jsp">

<psdi:grid id="grid1" border="true" left="15" vspacing="-10">

<psdi:table id="route_table"
			mbosetid="route"
			scope="sacontext"
			rowsperpage="13"
			title="Routes"
			tabletype="lookup"
			form="mainForm">

			<psdi:tablebody norowmsg="No routes found." enablefilter="open">
				<psdi:columndefinition description="Route" 	dataattribute="route" />
		   		<psdi:columndefinition description="Description" 	dataattribute="description" />
			</psdi:tablebody>


		</psdi:table>

	<psdi:grid id="Tblbuttons3" buttons="1" form="mainForm">
	 	<psdi:button text="Cancel" name="cancel" />
	</psdi:grid>

</psdi:grid>


</form>
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\quickrep\applyroute.jsp. -->