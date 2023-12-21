<!-- begin jsp\app\rfq\main.jsp.   -->
<%--
*********************************************************************************************************
Name: main.jsp

RFQ's Main Form.
This page is used to provide a list of the details, terems and conditions and ship to and reply to information for an rfq.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.rfq.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<%--  set, rec, query, bookmarks, tempforkey, & prefs beans --%>
<psdi:standardappsets mboname="RFQ"  recordclass="psdi.jsp.beans.WFMboSetBean" actionclass="psdi.jsp.app.rfq.Actions" />

<psdi:actionpopupslist actionslist="STATUS"/>

<!-- Include handlers here -->
<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<html>

<head>
<title>MAXIMO - Request for Quotation - RFQ</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<%@ include file="../../common/system/navbar.jsp" %>


<%@ include file="tabbar.jsp" %>

<form name="mainForm" method="post" action="main.jsp">
<psdi:grid id="grid1" border="true" form="mainForm" left="15" vspacing="-10">

	<!-- Main Request for Quotation Section-->
	<psdi:grid id="grid2" border="false" colwidths="130,100,325,50,100,210,60" form="mainForm" height="400">
		<psdi:textinput label="RFQ:"			gridrow="1" gridcol="2"	mbosetid="rec" mboattribute="rfqnum" />
		<psdi:textinput title="RFQ Description:" gridrow="1" gridcol="3"	mbosetid="rec" mboattribute="description"	displaytype="DESCRIPTION"	lookup="longdesc" />
		<psdi:textinput label="Status:"			gridrow="1" gridcol="5"	mbosetid="rec" mboattribute="status"  />
		<psdi:checkbox  label="In Workflow?"	gridrow="1" gridcol="7"	mbosetid="rec" mboattribute="wfactive" readonly="true"	/>
	</psdi:grid>

	<!--Details Section-->
	<psdi:grid id="grid4" top="43" title="Details" colwidths="130,110,100,145"  border="true" height="130" vspacing="10" form="mainForm" >
		<psdi:textinput label="Requested By:"		gridrow="1" gridcol="2" mbosetid="rec"   	mboattribute="requestedby"   />
		<psdi:textinput label="Buyer:"				gridrow="1" gridcol="4" mbosetid="rec"	 	mboattribute="purchaseagent" lookup="labor"   />
		<psdi:textinput label="Modified By:"		gridrow="2" gridcol="2" mbosetid="rec" 		mboattribute="changeby"   />
		<psdi:textinput label="Priority:"			gridrow="2" gridcol="4" mbosetid="rec" 		mboattribute="priority"  displaytype="PRIORITYOP" />
		<psdi:textinput label="Entered By:"			gridrow="3" gridcol="2" mbosetid="rec" 		mboattribute="enterby"   />
		<psdi:textinput label="Type:"				gridrow="3" gridcol="4" mbosetid="rec" 		mboattribute="rfqtype"   />
	</psdi:grid>

	<!--Dates Section-->
	<psdi:grid id="grid6" title="Dates" left="484" top="43" colwidths="110,140,100,146" border="true" height="130" vspacing="10" form="mainForm" >
		<psdi:textinput label="Required:"		gridrow="1" gridcol="2" mbosetid="rec"  mboattribute="requireddate" displaytype="DATETIME"  lookup="datelookup"  />
		<psdi:textinput label="Reply:"			gridrow="1" gridcol="4" mbosetid="rec" 	mboattribute="replydate"    displaytype="DATETIME"  lookup="datelookup"  />
		<psdi:textinput label="Printed:"		gridrow="2" gridcol="2" mbosetid="rec" 	mboattribute="printdate"    displaytype="DATETIME"  lookup="datelookup"  />
		<psdi:textinput label="Close:"			gridrow="2" gridcol="4" mbosetid="rec" 	mboattribute="closeondate"  displaytype="DATETIME"  lookup="datelookup"  />
		<psdi:textinput label="Status:"			gridrow="3" gridcol="2" mbosetid="rec" 	mboattribute="statusdate"   displaytype="DATETIME"  lookup="datelookup"  />
		<psdi:textinput label="Modified:"		gridrow="4" gridcol="2" mbosetid="rec" 	mboattribute="changedate"   displaytype="DATETIME"  lookup="datelookup"  />
	</psdi:grid>

	<!--Terms and Conditions Section-->
	<psdi:grid id="grid8" title="Terms and Conditions" top="172" colwidths="150,320,200,310" border="true" height="102" vspacing="10" form="mainForm">
		<psdi:textinput label="Freight Terms:"		gridrow="1" gridcol="2" mbosetid="rec"   	mboattribute="freightterms"  displaytype="DESCRIPTION" lookup="longdesc" />
		<psdi:textinput label="Ship Via:"			gridrow="1" gridcol="4" mbosetid="rec"   	mboattribute="shipvia"  lookup="valuelist" displaytype="PHONE"/>
		<psdi:textinput label="Payment Terms:"		gridrow="2" gridcol="2" mbosetid="rec"   	mboattribute="paymentterms"  displaytype="PHONE" />
		<psdi:textinput label="FOB Point:"			gridrow="2" gridcol="4" mbosetid="rec"   	mboattribute="fob"  displaytype="PHONE" />
	</psdi:grid>

	<!--Ship To Section-->
	<psdi:grid id="grid10" top="273" title="Ship To" colwidths="75,100,311"  border="true" height="140" vspacing="10" form="mainForm">
		<psdi:textinput label="Name:"				gridrow="1" gridcol="2" mbosetid="rec"   	mboattribute="shipto"    lookup="address" />
		<psdi:textinput title="Ship To Name:" 		gridrow="1" gridcol="3"	mbosetid="rec" 		mboattribute="shiptoaddress.description"	displaytype="DESCRIPTION" readonly="true" lookup="longdesc" longdescreadonly="true"/>
		<psdi:textinput label="Address:"			gridrow="2" gridcol="2" mbosetid="rec"   	mboattribute="shiptoaddress.address1" 	displaytype="ADDRESS"  readonly="true" />
	</psdi:grid>

	<psdi:grid id="grid10a" left="1" top="350" colwidths="75,210,80,90" vspacing="10" form="mainForm">
		<psdi:textinput title="City:" 				gridrow="1" gridcol="2" mbosetid="rec"   	mboattribute="shiptoaddress.address2"  displaytype="CITY" readonly="true" />
		<psdi:textinput title="State:" 				gridrow="1" gridcol="3" mbosetid="rec"   	mboattribute="shiptoaddress.address3"  displaytype="STATE"  readonly="true"/>
		<psdi:textinput title="Zip:" 				gridrow="1" gridcol="4" mbosetid="rec"   	mboattribute="shiptoaddress.address4"  displaytype="ZIP" readonly="true" />
	</psdi:grid>
	
	<psdi:grid id="grid10b" top="372" left="1" colwidths="75,100,308"  form="mainForm">
		<psdi:textinput label="Attention:"			gridrow="1" gridcol="2" mbosetid="rec"   	mboattribute="shiptoattn" lookup="labor"  />
		<psdi:textinput title="Ship To Attention Name:"	gridrow="1" gridcol="3" mbosetid="rec"  mboattribute="shiptoattn.name"   displaytype="DESCRIPTION" readonly="true" lookup="longdesc" longdescreadonly="true"/>
	</psdi:grid>


		<!--Reply To Section-->
	<psdi:grid id="grid12" top="273" title="Reply To" left="485"  colwidths="85,100,100,210" border="true" height="140" vspacing="10" form="mainForm">
		<psdi:textinput label="Name:"				gridrow="1" gridcol="2" mbosetid="rec"   	mboattribute="replyto"   lookup="address"   />
		<psdi:textinput title="Reply To Name:" 		gridrow="1" gridcol="3"	mbosetid="rec"  	mboattribute="replytoaddress.description"	displaytype="DESCRIPTION" readonly="true"  lookup="longdesc" longdescreadonly="true"/>
		<psdi:textinput label="Address:"			gridrow="2" gridcol="2" mbosetid="rec"   	mboattribute="replytoaddress.address1" 	 displaytype="ADDRESS" readonly="true" />
	</psdi:grid>

	<psdi:grid id="grid12a" left="486" top="350" colwidths="85,210,80,118"  vspacing="10" form="mainForm">
		<psdi:textinput title="City:" 				gridrow="1" gridcol="2" mbosetid="rec"   	mboattribute="replytoaddress.address2"  displaytype="CITY" readonly="true" />
		<psdi:textinput title="State:" 				gridrow="1" gridcol="3" mbosetid="rec"   	mboattribute="replytoaddress.address3"  displaytype="STATE"  readonly="true"/>
		<psdi:textinput title="Zip:" 				gridrow="1" gridcol="4" mbosetid="rec"   	mboattribute="replytoaddress.address4"  displaytype="ZIP"  readonly="true" />
	</psdi:grid>
	
	<psdi:grid id="grid12b" top="372" left="486" colwidths="85,100,308"  form="mainForm">
		<psdi:textinput label="Attention:"			gridrow="1" gridcol="2" mbosetid="rec"   	mboattribute="replytoattn" lookup="labor"  />
		<psdi:textinput title="Reply To Attention Name:"  gridrow="1" gridcol="3" mbosetid="rec"  mboattribute="replytoattn.name"  displaytype="DESCRIPTION" readonly="true"  lookup="longdesc" longdescreadonly="true"/>
	</psdi:grid>

	
</psdi:grid>
</form>

</body>
</html>
<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\app\rfq\main.jsp.   -->