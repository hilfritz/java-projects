<!-- begin jsp\app\company\addresses.jsp.   -->
<%--
*********************************************************************************************************
Name: addresses.jsp

Companies addresses page.
This page is used to

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.company.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<!-- Include handlers here -->

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<html>

<head>
<title>MAXIMO - Companies - Addresses</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<!-- Include navbar here -->
<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>

<form name="mainForm" method="post" action="addresses.jsp">

<psdi:grid id="grid1" colwidths="125,100,745" form="mainForm" border="true" left="15" vspacing="-10">
		<psdi:textinput label="Company:"			gridrow="1" gridcol="2"		mbosetid="rec"		mboattribute="company"			displaytype="DEFAULT"	 />
		<psdi:textinput title="Company Description"	gridrow="1" gridcol="3"		mbosetid="rec"		mboattribute="name"				displaytype="DESCRIPTION"		lookup="longdesc"/>
</psdi:grid>

<psdi:grid id="grid2" colwidths="200,300,165,305" form="mainForm" border="true" left="15" title="General Information" vspacing="-10">
		<psdi:textinput label="Customer Contact:"		gridrow="1" gridcol="2"			mbosetid="rec"		mboattribute="contact"			displaytype="DESCRIPTION"	lookup="compcontact"/>
		<psdi:textinput label="Street:"					gridrow="2" gridcol="2"			mbosetid="rec"		mboattribute="address1"			displaytype="DESCRIPTION"/>
		<psdi:textinput label="City:"					gridrow="3" gridcol="2"			mbosetid="rec"		mboattribute="address2"			displaytype="DESCRIPTION"/>
		<psdi:textinput label="State/Province:"			gridrow="4" gridcol="2"			mbosetid="rec"		mboattribute="address3"			displaytype="PHONE"/>
		<psdi:textinput label="Zip/Mail Code:"			gridrow="4" gridcol="4"			mbosetid="rec"		mboattribute="address4"			displaytype="PHONE"/>
		<psdi:textinput label="Company Phone:"			gridrow="5" gridcol="2"			mbosetid="rec"		mboattribute="phone"			displaytype="PHONE"/>
		<psdi:textinput label="Company Fax:"			gridrow="5" gridcol="4"			mbosetid="rec"		mboattribute="fax"				displaytype="PHONE"/>
</psdi:grid>

<psdi:grid id="grid3" colwidths="200,300,165,305" form="mainForm" border="true" left="15" title="Remit To Information" vspacing="-10">
		<psdi:textinput label="Contact:"				gridrow="1" gridcol="2"		mbosetid="rec"		mboattribute="remitcontact"		displaytype="DESCRIPTION"	lookup="compcontact"/>
		<psdi:textinput label="Street:"					gridrow="2" gridcol="2"		mbosetid="rec"		mboattribute="remitaddress1"	displaytype="DESCRIPTION"/>
		<psdi:textinput label="City:"					gridrow="3" gridcol="2"		mbosetid="rec"		mboattribute="remitaddress2"	displaytype="DESCRIPTION"/>
		<psdi:textinput label="State/Province:"			gridrow="4" gridcol="2"		mbosetid="rec"		mboattribute="remitaddress3"	displaytype="PHONE"/>
		<psdi:textinput label="Zip/Mail Code:"			gridrow="4" gridcol="4"		mbosetid="rec"		mboattribute="remitaddress4"	displaytype="PHONE"/>
</psdi:grid>

</form>
</body>
</html>
<%@ include file="../../common/system/footer.jsp" %>


<!-- end jsp\app\company\addresses.jsp.   -->