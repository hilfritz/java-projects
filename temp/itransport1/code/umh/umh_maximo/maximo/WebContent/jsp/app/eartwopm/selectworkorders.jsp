<!-- begin jsp\app\wotrack\selectworkorders.jsp.   -->
<%--
*********************************************************************************************************
Name: selectworkorders.jsp

This page is used to select multiple workorder records to make them child work orders.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.wotrack.*, psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>

<%@ include file="../../common/system/header.jsp" %>


<psdi:usembosetbean scope="sacontext" id="selectworkorder" parentmbo="rec"  relationship="POTENTIALCHILDREN" classname="psdi.jsp.beans.MboSetBean" actionset="true"/>

<!-- Include handlers here -->
<psdi:handlerequest classname="psdi.jsp.app.wotrack.SelectWorkordersHandler" />

<html>

<head>
<title>MAXIMO - Work Order Tracking - Select Work Orders</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<psdi:dialogtitle title="Select Work Orders" />
<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post" action="selectworkorders.jsp">

<%@ include file="../../common/lookup/searchmultihelp.jsp" %>

	<psdi:table id="workorder_table"
		mbosetid="selectworkorder"
		scope="sacontext"
		rowsperpage="15"
		tabletype="multiselect"
		form="mainForm"
		width="980">

		<psdi:tablebody norowmsg="No work orders found." enablefilter="open" >
			<psdi:columndefinition description="Work Order" 		 				dataattribute="wonum"/>
			<psdi:columndefinition description="Description" 		 			dataattribute="description"/>
			<psdi:columndefinition description="Location" 		 	dataattribute="location"/>
			<psdi:columndefinition description="Equipment" 	dataattribute="eqnum"/>
			<psdi:columndefinition description="status" 		 	dataattribute="status"/>
		</psdi:tablebody>

		<psdi:grid id="grid5" buttons="2" form="mainForm" >
			<psdi:button text="OK"		name="ok" default="true" />
			<psdi:button text="Cancel"	name="cancel" />
		</psdi:grid>
	</psdi:table>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\app\wotrack\selectworkorders.jsp.   -->
