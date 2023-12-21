<!-- begin jsp\app\po\main.jsp.   -->
<%--
*********************************************************************************************************
Name: main.jsp

Purchase Orders Main Form.
This page is used to create a new purchase order , view/edit an existing purchase order.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.po.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<!-- Main App Beans -->
	<%--  set, rec, query, bookmarks, tempforkey, & prefs beans --%>
	<psdi:standardappsets mboname="PO"  recordclass="psdi.jsp.app.po.POBean" actionclass="psdi.jsp.app.po.Actions" />

<psdi:actionpopupslist actionslist="STATUS"/>

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler"/>

<html>
<head>
	<title>MAXIMO - Purchase Orders - PO </title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
<body>

<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>

<form name="mainForm" method="post" action="main.jsp?delayedValidation=mainForm">

	<!--Main PO Section-->
	<!-- Search Grid 1 -->
	<psdi:grid id="grid1" border="true"  height="504" left="15" vspacing="-10">

		<psdi:grid id="grid2" border="true" height="42" colwidths="115,100,300,95,160,130,80" left="0" top="0" form="mainForm" >
			<psdi:textinput label="Purchase Order:" gridrow="1" gridcol="2"	mbosetid="rec"	mboattribute="ponum" />
			<psdi:textinput title="PO Description"  gridrow="1" gridcol="3" mbosetid="rec"	mboattribute="description"	displaytype="DESCRIPTION"	lookup="longdesc" defaultfocus="true" />
			<psdi:textinput label="Status:" 		gridrow="1" gridcol="5" mbosetid="rec"	mboattribute="status"	/>
			<psdi:checkbox  label="In Workflow?"	gridrow="1" gridcol="7"	mbosetid="rec"	mboattribute="wfactive" readonly="true"/>
		</psdi:grid>

		<psdi:grid id="grid3" colwidths="115,115,115,145" title="Details" top="41" border="true" height="130"  form="mainForm">
			<psdi:textinput label="Type:" 			gridrow="1" gridcol="2" mbosetid="rec"		mboattribute="potype"	lookup="valuelist"/>
			<psdi:textinput label="Modified By:" 	gridrow="1" gridcol="4" mbosetid="rec"		mboattribute="changeby" />
			<psdi:textinput label="Buyer Company:" 	gridrow="2" gridcol="2" mbosetid="rec"		mboattribute="buyercompany"	lookup="address" />
			<psdi:textinput label="Buyer:" 			gridrow="2" gridcol="4" mbosetid="rec"		mboattribute="purchaseagent"	lookup="labor"/>
			<psdi:textinput label="Original PO:" 	gridrow="3" gridcol="2" mbosetid="rec"		mboattribute="originalponum"	lookup="po" menutype="hier"	movetoattribute="ponum" />
			<psdi:textinput label="Priority:" 		gridrow="3" gridcol="4" mbosetid="rec"		mboattribute="priority"		displaytype="PRIORITYOP"/>
			<psdi:checkbox label="Private?" 	  gridrow="4" gridcol="2" 	mbosetid="rec"		mboattribute="private" 	/>
			<psdi:textinput label="Receipts:" 		gridrow="4" gridcol="4" mbosetid="rec"		mboattribute="receipts" />
		</psdi:grid>

		<psdi:grid id="grid4" colwidths="100,125,100,166" left="489" title="Dates" top="41" border="true" height="130" form="mainForm" >
			<psdi:textinput label="Ordered:"	gridrow="1" gridcol="2" mbosetid="rec"		mboattribute="orderdate"	displaytype="DATETIME" lookup="datelookup" />
			<psdi:textinput label="Follow Up:"	gridrow="1" gridcol="4" mbosetid="rec"		mboattribute="followupdate"	displaytype="DATETIME" lookup="datelookup" />
			<psdi:textinput label="Required:"	gridrow="2" gridcol="2" mbosetid="rec"		mboattribute="requireddate"	displaytype="DATETIME" lookup="datelookup" />
			<psdi:textinput label="Vendor:"		gridrow="2" gridcol="4" mbosetid="rec"		mboattribute="vendeliverydate" 	displaytype="DATETIME" lookup="datelookup" />
			<psdi:textinput label="Status:"		gridrow="3" gridcol="2" mbosetid="rec"		mboattribute="statusdate"	displaytype="DATETIME" lookup="datelookup" />
			<psdi:textinput label="Start:"		gridrow="3" gridcol="4" mbosetid="rec"		mboattribute="startdate"	displaytype="DATETIME" lookup="datelookup" />
			<psdi:textinput label="Modified:"	gridrow="4" gridcol="2" mbosetid="rec"		mboattribute="changedate"	displaytype="DATETIME" lookup="datelookup" />
			<psdi:textinput label="End:"		gridrow="4" gridcol="4" mbosetid="rec"		mboattribute="enddate"		displaytype="DATETIME" lookup="datelookup" />
		</psdi:grid>

		<!--Vendor and Cost-->
		<psdi:grid id="grid5" top="170" title="Vendor" colwidths="110,125,300,125,40"  border="true"  height="200" form="mainForm">
			<psdi:textinput label="Company:"	gridrow="1" gridcol="2" mbosetid="rec"		mboattribute="vendor"	lookup="companies"	menutype="normal"	applink="company" applinkkey="company" />
			<psdi:textinput title="Vendor Name"	gridrow="1" gridcol="3"	mbosetid="rec"		mboattribute="vendor.name"	size="45"	readonly="true" lookup="longdesc" longdescreadonly="true"/>
			<psdi:checkbox	label="Internal?"	gridrow="1" gridcol="5" mbosetid="rec"		mboattribute="internal"	 />
			<psdi:textinput label="Address:"	gridrow="2" gridcol="2" mbosetid="rec"		mboattribute="vendor.address1" displaytype="ADDRESS"	readonly="true"/>
		</psdi:grid>

		<psdi:grid id="grid6a" top="249"  left="1" colwidths="109,210,80,130,130,70"  form="mainForm">
			<psdi:textinput title="City" 			gridrow="1" gridcol="2" mbosetid="rec"   	mboattribute="vendor.address2"  readonly="true" displaytype="CITY"/>
			<psdi:textinput title="State" 			gridrow="1" gridcol="3" mbosetid="rec"   	mboattribute="vendor.address3"  displaytype="STATE"  readonly="true"/>
			<psdi:textinput title="Zip" 			gridrow="1" gridcol="4" mbosetid="rec"   	mboattribute="vendor.address4"  displaytype="ZIP" readonly="true" />
			<psdi:checkbox	label="Pay Tax to Vendor?"	gridrow="1" gridcol="6" mbosetid="rec"	mboattribute="inclusive1"	 />
		</psdi:grid>

		<psdi:grid id="grid6b" top="272"  left="1" colwidths="109,125,145,150,130,40"  form="mainForm">
			<psdi:textinput label="Freight Terms:"	gridrow="1" gridcol="2" mbosetid="rec"		mboattribute="freightterms"  	displaytype="ADDRESS"	lookup="longdesc" />
			<psdi:textinput label="Phone:"			gridrow="2" gridcol="2" mbosetid="rec"		mboattribute="vendor.phone"  	displaytype="PHONE" 	readonly="true" />
			<psdi:textinput label="Payment Terms:"	gridrow="2" gridcol="4" mbosetid="rec"		mboattribute="paymentterms"		displaytype="PHONE"/>
			<psdi:checkbox	label="Pay on Receipt?"		gridrow="2" gridcol="6" mbosetid="rec"	mboattribute="payonreceipt"	 />
			<psdi:textinput label="Contact:"		gridrow="3" gridcol="2" mbosetid="rec"		mboattribute="contact"			displaytype="PHONE" lookup="compcontact" />
			<psdi:textinput label="Ship Via:"		gridrow="3" gridcol="4" mbosetid="rec"		mboattribute="shipvia"			displaytype="PHONE" lookup="valuelist"/>
			<psdi:textinput label="Customer #:"		gridrow="4" gridcol="2" mbosetid="rec"		mboattribute="customernum"		displaytype="PHONE"	 />
			<psdi:textinput label="FOB Point:"		gridrow="4" gridcol="4" mbosetid="rec"		mboattribute="fob"				displaytype="PHONE"  />
		</psdi:grid>

		<psdi:grid id="grid8" title="Costs" left="699" top="170" colwidths="125,156" border="true"  height="200" form="mainForm">
			<psdi:textinput label="Pretax Total:"		gridrow="1" gridcol="2" mbosetid="rec" 	mboattribute="pretaxtotal"   	 />
			<psdi:textinput label="Total Tax:"			gridrow="2" gridcol="2" mbosetid="rec"  mboattribute="totaltax1"       	 />
			<psdi:textinput label="Total Cost:"			gridrow="3" gridcol="2" mbosetid="rec" 	mboattribute="totalcost"       	 />
			<psdi:textinput label="Currency:"			gridrow="4" gridcol="2" mbosetid="rec" 	mboattribute="currencycode"  	 lookup="currency" />
			<psdi:textinput label="Total Base Cost:"	gridrow="5" gridcol="2" mbosetid="rec" 	mboattribute="totalbasecost"   	/>
		</psdi:grid>

		<!--Ship To Section-->
		<psdi:grid id="grid9" top="369" title="Ship To" colwidths="75,100,312" border="true" height="135"  form="mainForm">
			<psdi:textinput label="Name:"		gridrow="1" gridcol="2" 					mbosetid="rec"  	mboattribute="shipto"   	lookup="address"  />
			<psdi:textinput title="Ship To Description"	gridrow="1" gridcol="3"		mbosetid="rec"		mboattribute="shipto.description"	displaytype="DESCRIPTION" readonly="true" lookup="longdesc" longdescreadonly="true"/>
			<psdi:textinput label="Address:"	gridrow="2" gridcol="2" 					mbosetid="rec" 		mboattribute="shipto.address1" 		displaytype="ADDRESS"	readonly="true" />
		</psdi:grid>
		<psdi:grid id="grid10" top="448" left="1" colwidths="75,210,80,90" form="mainForm">
			<psdi:textinput title="City" 		gridrow="1" gridcol="2" mbosetid="rec"   	mboattribute="shipto.address2"  displaytype="CITY" readonly="true" />
			<psdi:textinput title="State" 		gridrow="1" gridcol="3" mbosetid="rec"   	mboattribute="shipto.address3"  displaytype="STATE"  readonly="true"/>
			<psdi:textinput title="Zip" 		gridrow="1" gridcol="4" mbosetid="rec"   	mboattribute="shipto.address4"   displaytype="ZIP" readonly="true" />
		</psdi:grid>
		<psdi:grid id="grid11" top="471" left="1" colwidths="75,100,312"  form="mainForm">
			<psdi:textinput label="Attention:"	gridrow="1" gridcol="2" mbosetid="rec"  mboattribute="shiptoattn" 	lookup="labor"   />
			<psdi:textinput title="Ship To Attention Name"	gridrow="1" gridcol="3" mbosetid="rec"  mboattribute="shiptoattn.name"  displaytype="DESCRIPTION" readonly="true"  lookup="longdesc" longdescreadonly="true"/>
		</psdi:grid>


		<!--Bill To Section-->
			<psdi:grid id="grid12" top="369" left="486"	title="Bill To" colwidths="85,100,309"  border="true" height="135" form="mainForm">
				<psdi:textinput label="Name:"							gridrow="1" gridcol="2"	mbosetid="rec"	mboattribute="billto"  	lookup="address" />
				<psdi:textinput title=" Bill To Description"	gridrow="1" gridcol="3"	mbosetid="rec"  mboattribute="billto.description" displaytype="DESCRIPTION" readonly="true" lookup="longdesc" longdescreadonly="true"/>
				<psdi:textinput label="Address:"						gridrow="2" gridcol="2" mbosetid="rec" 	mboattribute="billto.address1"  displaytype="ADDRESS"	readonly="true" />
			</psdi:grid>
			<psdi:grid id="grid13" top="448" left="487" colwidths="85,210,80,117"  form="mainForm">
				<psdi:textinput title="City" 		gridrow="1" gridcol="2" mbosetid="rec"   	mboattribute="billto.address2" displaytype="CITY" readonly="true" />
				<psdi:textinput title="State" 		gridrow="1" gridcol="3" mbosetid="rec"   	mboattribute="billto.address3"  displaytype="STATE"  readonly="true"/>
				<psdi:textinput title="Zip" 		gridrow="1" gridcol="4" mbosetid="rec"   	mboattribute="billto.address4"  displaytype="ZIP" readonly="true" />
			</psdi:grid>
			<psdi:grid id="grid14" top="471" left="487" colwidths="85,100,307"  form="mainForm">
				<psdi:textinput label="Attention:"	gridrow="1" gridcol="2" mbosetid="rec"		mboattribute="billtoattn" 		lookup="labor" />
				<psdi:textinput title="Bill To Attention Name"	gridrow="1" gridcol="3" mbosetid="rec"  mboattribute="billtoattn.name"  displaytype="DESCRIPTION" readonly="true"  lookup="longdesc" longdescreadonly="true"/>
			</psdi:grid>

	</psdi:grid>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!--end jsp\app\po\main.jsp  -->

