<!-- begin jsp\app\sgtwocm\selresitems.jsp.   -->
<%--
*********************************************************************************************************
Name: selpllabor.jsp

Work Order Trackings Select Reserved Items page.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp" %>
<%@ include file="../../common/system/header.jsp" %>


<psdi:handlerequest classname="psdi.jsp.app.wotrack.SelResItemsHandler" />

<html>

<head>
<title>MAXIMO - Work Order Tracking - Select Reserved Items</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<psdi:dialogtitle title="Select Reserved Items" />

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post" action="selresitems.jsp">

<%@ include file="../../common/lookup/searchmultihelp.jsp" %>

		<psdi:table id="select_table"
			mbosetid="InvReserve"
			scope="sacontext"
			rowsperpage="20"
			tabletype="multiselect"
			form="mainForm">

			<psdi:tablebody norowmsg="No reserved items found." enablefilter="open" >
				<psdi:columndefinition description="Task ID" 		dataattribute="displaytaskid"  />
				<psdi:columndefinition description="Request #" 			dataattribute="requestnum" />
		   		<psdi:columndefinition description="Item" 				dataattribute="itemnum" />
		   		<psdi:columndefinition description="Item Location" 		dataattribute="location" />
				<psdi:columndefinition description="Description" 		dataattribute="item.description" />
		   		<psdi:columndefinition description="Qty To Be Issued"	dataattribute="reservedqty" />
			</psdi:tablebody>
			
			<psdi:grid id="Tblbuttons3" buttons="2" form="mainForm">
				<psdi:button text="OK" name="ok" default="true" />
			 	<psdi:button text="Cancel" name="cancel" />
			</psdi:grid>

		</psdi:table>



</form>
</body>
</html>
<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\app\sgtwocm\selresitems.jsp.   -->