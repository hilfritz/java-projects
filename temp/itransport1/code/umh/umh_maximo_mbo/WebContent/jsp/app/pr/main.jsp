<!-- begin jsp\app\pr\main.jsp.   -->
<%--
*********************************************************************************************************
Name: main.jsp

PR  Main Form.
This page is used to provide a list of the details, terms and conditions and ship to and reply to information for an pr.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.pr.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:standardappsets mboname="PR"  recordclass="psdi.jsp.beans.WFMboSetBean" actionclass="psdi.jsp.app.pr.Actions" />

<psdi:actionpopupslist actionslist="STATUS"/>

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<html>

<head>
<title>MAXIMO - Purchase Requisitions - PR</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<%@ include file="../../common/system/navbar.jsp" %>


<%@ include file="tabbar.jsp" %>

<form name="mainForm" method="post" action="main.jsp">
<psdi:grid id="grid1" border="true" height="473" form="mainForm" left="15" vspacing="-10">
	<!-- Main Purchase Requisitions Section-->
		<psdi:grid id="grid2"  colwidths="110,110,325,60,153,142,80"  left="0"  form="mainForm">
				<psdi:textinput label="PR:"				gridrow="1" gridcol="2"	mbosetid="rec" 	mboattribute="prnum" />
				<psdi:textinput title="PR Description:" 	gridrow="1" gridcol="3"	mbosetid="rec" 	mboattribute="description"	displaytype="DESCRIPTION"	lookup="longdesc" />
				<psdi:textinput label="Status:"			gridrow="1" gridcol="5"	mbosetid="rec" 	mboattribute="status"   />
				<psdi:checkbox  label="In Workflow?"	gridrow="1" gridcol="7"	mbosetid="rec"	mboattribute="wfactive" readonly="true"/>
		</psdi:grid>

	<!--Details Section-->
		<psdi:grid id="grid4" top="44" title="Details" colwidths="110,110,110,146" border="true"  vspacing="10"  form="mainForm" >
			<psdi:textinput label="Priority:"			gridrow="1" gridcol="2" 	mbosetid="rec" 	mboattribute="priority"  displaytype="PRIORITYOP"    />
			<psdi:textinput label="Requested By:"		gridrow="1" gridcol="4" 	mbosetid="rec" 	mboattribute="requestedby" />
			<psdi:textinput label="Supervisor:"			gridrow="2" gridcol="2" 	mbosetid="rec" 	mboattribute="supervisor"   lookup="labor" 			menutype="normal"	applink="labor"/>
			<psdi:textinput label="Modified By:"		gridrow="2" gridcol="4" 	mbosetid="rec" 	mboattribute="changeby"   />
		</psdi:grid>

		<!--Dates Section-->
		<psdi:grid id="grid6" title="Dates" left="470" top="44" colwidths="115,130,100,167" border="true" vspacing="10" form="mainForm">
			<psdi:textinput label="Status:"			gridrow="1" gridcol="2" mbosetid="rec" 	mboattribute="statusdate"   displaytype="DATETIME"  lookup="datelookup"  />
			<psdi:textinput label="Required:"		gridrow="1" gridcol="4" mbosetid="rec"  mboattribute="requireddate" displaytype="DATETIME"  lookup="datelookup"  />
			<psdi:textinput label="Requested:"		gridrow="2" gridcol="2" mbosetid="rec" 	mboattribute="issuedate"    displaytype="DATETIME"  lookup="datelookup"  />
			<psdi:textinput label="Modified:"		gridrow="2" gridcol="4" mbosetid="rec" 	mboattribute="changedate"   displaytype="DATETIME"  lookup="datelookup"  />
		</psdi:grid>

	<!--Vendor-->
		<psdi:grid id="grid8" top="141" title="Vendor" border="true" colwidths="109,125,125,170,130,43" form="mainForm" height="200" >
			<psdi:textinput label="Company:"		gridrow="1" gridcol="2" mbosetid="rec"		mboattribute="vendor"   lookup="companies" menutype="normal" applink="company"  applinkkey="company" />
			<psdi:textinput title="Company Name:"	gridrow="1" gridcol="3"	mbosetid="rec" 		mboattribute="COMPANIES.name"	size="45" readonly="true" lookup="longdesc" longdescreadonly="true"/>
			<psdi:checkbox label="Internal?"		gridrow="1" gridcol="6" mbosetid="rec"		mboattribute="internal"   />
		</psdi:grid>
		
		<psdi:grid id="grid10a" top="200"  left="1" colwidths="109,210,80,130,130,70"  form="mainForm">
			<psdi:textinput label="Address:"		gridrow="1" gridcol="2" mbosetid="rec" 		mboattribute="companies.address1"	displaytype="ADDRESS" readonly="true"/>
			<psdi:textinput title="City:" 			gridrow="2" gridcol="2" mbosetid="rec"   	mboattribute="companies.address2"  displaytype="city" readonly="true" />
			<psdi:textinput title="State:" 			gridrow="2" gridcol="3" mbosetid="rec"   	mboattribute="companies.address3"  displaytype="STATE"  readonly="true"/>
			<psdi:textinput title="Zip:" 			gridrow="2" gridcol="4" mbosetid="rec"   	mboattribute="companies.address4"   displaytype="ZIP" readonly="true" />
			<psdi:checkbox	label="Pay Tax to Vendor?"	gridrow="2" gridcol="6" mbosetid="rec"	mboattribute="inclusive1"	 />
			
		</psdi:grid>
		<psdi:grid id="grid10b" top="245"  left="1" colwidths="109,125,145,150,130,40"  form="mainForm" >
			<psdi:textinput label="Freight Terms:"		gridrow="1" gridcol="2" mbosetid="rec" 		mboattribute="freightterms"	displaytype="ADDRESS"  lookup="longdesc" />
			<psdi:textinput label="Phone:"				gridrow="2" gridcol="2" mbosetid="rec" 		mboattribute="companies.phone"	displaytype="PHONE" readonly="true"/>
			<psdi:textinput label="Payment Terms:"		gridrow="2" gridcol="4" mbosetid="rec" 		mboattribute="paymentterms"		displaytype="PHONE"  />
			<psdi:checkbox	label="Pay on Receipt?"		gridrow="2" gridcol="6" mbosetid="rec"	mboattribute="payonreceipt"	 />			
			<psdi:textinput label="Contact:"			gridrow="3" gridcol="2" mbosetid="rec"   	mboattribute="contact" 		lookup="compcontact"  displaytype="PHONE" />
			<psdi:textinput label="Ship Via:"			gridrow="3" gridcol="4" mbosetid="rec"   	mboattribute="shipvia" 		lookup="valuelist" displaytype="PHONE"  />
			<psdi:textinput label="Customer #:"			gridrow="4" gridcol="2" mbosetid="rec" 		mboattribute="customernum" 	displaytype="PHONE" 	/>
			<psdi:textinput label="FOB Point:"			gridrow="4" gridcol="4" mbosetid="rec" 		mboattribute="fob" 	displaytype="PHONE" 	 />
		</psdi:grid>

		<psdi:grid id="grid16" title="Costs" left="701" top="141" border="true" height="200" colwidths="125,156" vspacing="10" form="mainForm">
			<psdi:textinput label="Pretax Total:"			gridrow="1" gridcol="2" mbosetid="rec" 	mboattribute="pretaxtotal"   />
			<psdi:textinput label="Total Tax:"				gridrow="2" gridcol="2" mbosetid="rec"  mboattribute="totaltax1"  />
			<psdi:textinput label="Total Cost:"				gridrow="3" gridcol="2" mbosetid="rec" 	mboattribute="totalcost"    />
			<psdi:textinput label="Currency:"				gridrow="4" gridcol="2" mbosetid="rec" 	mboattribute="currencycode"   lookup="currency" />
			<psdi:textinput label="Total Base Cost:"		gridrow="5" gridcol="2" mbosetid="rec" 	mboattribute="totalbasecost"   />
		</psdi:grid>


	<!--Ship To Section-->
	<psdi:grid id="grid12" top="340" title="Ship To" colwidths="594" border="true"  colwidths="75,100,312" height="133" form="mainForm" >
		<!-- Row One -->
		<psdi:textinput label="Name:"				gridrow="1" gridcol="2" mbosetid="rec"   	mboattribute="shipto"   lookup="address"/>
		<psdi:textinput title="Ship to Name:"		gridrow="1" gridcol="3" mbosetid="rec"   	mboattribute="prshipto.description"    displaytype="DESCRIPTION" readonly="true" lookup="longdesc" longdescreadonly="true" />
		<psdi:textinput label="Address:"			gridrow="2" gridcol="2" mbosetid="rec"   	mboattribute="prshipto.address1" displaytype="ADDRESS"  readonly="true" />
	</psdi:grid>
	<psdi:grid id="grid12a" top="419" left="1" colwidths="75,210,80,90"  form="mainForm">
		<psdi:textinput title="City:" 				gridrow="1" gridcol="2" mbosetid="rec"   	mboattribute="prshipto.address2"  displaytype="CITY"  readonly="true" />
		<psdi:textinput title="State:" 				gridrow="1" gridcol="3" mbosetid="rec"   	mboattribute="prshipto.address3"  displaytype="STATE"  readonly="true"/>
		<psdi:textinput title="Zip:" 				gridrow="1" gridcol="4" mbosetid="rec"   	mboattribute="prshipto.address4"  displaytype="ZIP" readonly="true" />
	</psdi:grid>
	<psdi:grid id="grid12b" top="442" left="1" colwidths="75,100,308"  form="mainForm">
		<psdi:textinput label="Attention:"			gridrow="1" gridcol="2" mbosetid="rec"   	mboattribute="shiptoattn" lookup="labor"  />
		<psdi:textinput title="Ship To Attention Name:"	gridrow="1" gridcol="3" mbosetid="rec"  mboattribute="shiptoattn.name"   displaytype="DESCRIPTION" readonly="true" lookup="longdesc" longdescreadonly="true"/>
	</psdi:grid>

	<!--Reply To Section-->
	<psdi:grid id="grid14" top="340"  colwidths="85,100,100,211"   title="Bill To" left="486"  border="true" height="133"  form="mainForm">
		<psdi:textinput label="Name:"				gridrow="1" gridcol="2" mbosetid="rec"   	mboattribute="billto"   lookup="address" />
		<psdi:textinput title="Bill To Name:" 		gridrow="1" gridcol="3" mbosetid="rec"   	mboattribute="prbillto.description"   displaytype="DESCRIPTION" readonly="true" lookup="longdesc" longdescreadonly="true"/>
		<psdi:textinput label="Address:"			gridrow="2" gridcol="2" mbosetid="rec"   	mboattribute="prbillto.address1" displaytype="ADDRESS"  readonly="true" />
	</psdi:grid>
	<psdi:grid id="grid14a" top="419" left="487" colwidths="85,210,80,117"  form="mainForm">
		<psdi:textinput title="City:" 				gridrow="1" gridcol="2" mbosetid="rec"   	mboattribute="prbillto.address2" readonly="true" displaytype="CITY"/>
		<psdi:textinput title="State:" 				gridrow="1" gridcol="3" mbosetid="rec"   	mboattribute="prbillto.address3"  displaytype="STATE"  readonly="true"/>
		<psdi:textinput title="Zip:" 				gridrow="1" gridcol="4" mbosetid="rec"   	mboattribute="prbillto.address4"  displaytype="ZIP"  readonly="true" />
	</psdi:grid>
	<psdi:grid id="grid14b" top="442" left="487" colwidths="85,100,307"  form="mainForm">
		<psdi:textinput label="Attention:"			gridrow="1" gridcol="2" mbosetid="rec"   	mboattribute="billtoattn" lookup="labor"  />
		<psdi:textinput title="Reply To Attention Name:"  gridrow="1" gridcol="3" mbosetid="rec"  mboattribute="billtoattn.name"  displaytype="DESCRIPTION" readonly="true"  lookup="longdesc" longdescreadonly="true"/>
	</psdi:grid>


</psdi:grid>

</form>
</body>
</html>
<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\app\rfq\main.jsp.   -->