<!-- begin jsp\app\buyer\shipinfo.jsp. -->
<%--
*********************************************************************************************************
Name: shipinfo.jsp

This page is the shipping information step in the create requisition wizard

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp" %>

<%@ include file="../../common/system/header.jsp" %>
<%@ include file="getbeans.jsp" %>

<head>
	<title>Desktop Requisitions - Create Requisition</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>


<psdi:grid id="ship_grid1" border="true" colwidths="980" left="15" vspacing="0" gridpadding="10">

	<psdi:grid id="ship_grid2" vspacing="10" colwidths="150,100,280,400" height="200" form="mainForm" border="false">
			<psdi:textinput label="Ship to Location:"	gridrow="1" gridcol="2"	mboattribute="shipto"		mbosetid="req" 	lookup="address"	required="true"		displaytype="DESCRIPTION"/>
			<psdi:textinput label="Ship to Address:"	gridrow="2" gridcol="2"	mboattribute="address.address1"	mbosetid="req"	displaytype="DESCRIPTION" readonly="true"/>
			<psdi:textinput 				gridrow="3" gridcol="2"	mboattribute="address.address2"	mbosetid="req"	displaytype="DESCRIPTION" readonly="true"/>
			<psdi:textinput 				gridrow="4" gridcol="2"	mboattribute="address.address3"	mbosetid="req"	displaytype="DESCRIPTION" readonly="true"/>
			<psdi:textinput 				gridrow="5" gridcol="2"	mboattribute="address.address4"	mbosetid="req"	displaytype="DESCRIPTION" readonly="true"/>
			<psdi:textinput label="Delivery Point:"		gridrow="6" gridcol="2"	mboattribute="droppoint" 	mbosetid="req"	/>
	</psdi:grid>


	<psdi:grid id="ship_buttongrid" buttonwidth="125,125,125,80" form="mainForm">
		<psdi:button 	text="Previous Step" 	name="wizardprev" image="../../images/btn_calendar_previous.gif"/>
		<psdi:button 	text="Next Step" 		name="wizardnext" image="../../images/btn_calendar_next.gif"	default="true"/>
		<psdi:button 	text="Save as Draft"		 		name="savedraft"/>
		<psdi:button 	text="Cancel" 			name="cancel"/>
	</psdi:grid>

</psdi:grid>

<!-- end jsp\app\buyer\shipinfo.jsp. -->
