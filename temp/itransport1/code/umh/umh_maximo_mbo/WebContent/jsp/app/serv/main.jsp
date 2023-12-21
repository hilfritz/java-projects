<!-- begin jsp\app\serv\main.jsp.   -->
<%-- 
*********************************************************************************************************
Name: main.jsp

Service Contracts main page.
This page is used to 

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.serv.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>

<%@ include file="../../common/system/header.jsp" %>

<!-- beans --> 
<psdi:standardappsets mboname="SERVICECONTRACT" actionclass="psdi.jsp.app.serv.Actions"/>

<!-- Include handlers here -->

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<html>

<head>
<title>MAXIMO - Service Contracts - Contract</title>
<link rel=stylesheet type="text/css" href="../../css/power.css"> 
</head>

<body>

<!-- Include navbar here -->
<%@ include file="../../common/system/navbar.jsp" %> 
<%@ include file="tabbar.jsp" %> 

<form name="mainForm" method="post" action="main.jsp"> 

	<psdi:grid id="grid1" colwidths="200,110,670" form="mainForm" border="true" left="15" vspacing="-10">
		<psdi:textinput label="Contract:"					gridrow="1" gridcol="2"		mbosetid="rec"		mboattribute="contract"				displaytype="DEFAULT"	 />	
		<psdi:textinput title="Contract Description"			gridrow="1" gridcol="3"		mbosetid="rec"		mboattribute="description"			displaytype="DESCRIPTION"		lookup="longdesc"/>	
		<psdi:textinput label="Vendor:"					gridrow="2" gridcol="2"		mbosetid="rec"		mboattribute="vendor"				displaytype="DEFAULT"	menutype="normal"	applink="company"	lookup="companies"/>	
		<psdi:textinput title="Vendor Description"			gridrow="2" gridcol="3"		mbosetid="rec"		mboattribute="companies.name"			displaytype="DESCRIPTION" readonly="true"  longdescreadonly="true"		lookup="longdesc"/>	
		<psdi:textinput label="Equipment:"					gridrow="3" gridcol="2"		mbosetid="rec"		mboattribute="eqnum"				displaytype="DEFAULT"	menutype="eqloc"	applink="equipmnt"	lookup="equipment"/>	
		<psdi:textinput title="Equipment Description" 		gridrow="3" gridcol="3"		mbosetid="rec"		mboattribute="equipment.description"	displaytype="DESCRIPTION" readonly="true"  longdescreadonly="true"		lookup="longdesc"/>	
		<psdi:textinput label="Vendor's Reference Number:"	gridrow="4" gridcol="2"		mbosetid="rec"		mboattribute="vendorscontractnum"		displaytype="DEFAULT"/>	
	</psdi:grid>


	<psdi:grid id="contractdetails" colwidths="10,970" form="mainForm" height="260"  border="true" title="Contract Details" titlealign="left" gridpadding="1">
		<psdi:textarea gridid="contractdetails" gridrow="2" gridcol="2" numrows="12" numcols="114" mbosetid="rec"  mboattribute="ldkey_longdescription" />
	</psdi:grid>
	
</form>
</body>
</html>
<%@ include file="../../common/system/footer.jsp" %>		

<!-- end jsp\app\serv\main.jsp.   -->