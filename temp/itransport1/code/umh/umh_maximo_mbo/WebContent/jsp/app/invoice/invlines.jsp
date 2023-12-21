<!-- begin jsp\app\invoice\invlines.jsp.   -->
<%--
*********************************************************************************************************
Name: mainlines.jsp

This page is the include for the invoice lines tab of the invoice main page.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>
<%@ page buffer="512kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.invoice.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>


<!-- Include handlers here -->
<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<html>

<head>
<title>MAXIMO - Invoices - Invoice Lines</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>

<form name="mainForm" method="post" action="invlines.jsp">
<psdi:grid id="grid1" vspacing="-10" colwidths="102,120,310,100,100,100,148" border="true"  form="mainForm">
	<psdi:textinput label="Invoice:"			gridrow="1" gridcol="2"		mbosetid="rec"		mboattribute="invoicenum"	readonly="true"/>
	<psdi:textinput title="Invoice Description"	gridrow="1" gridcol="3"		mbosetid="rec"		mboattribute="description"	displaytype="DESCRIPTION"	lookup="longdesc" />
	<psdi:textinput label="Status:"				gridrow="1" gridcol="5"		mbosetid="rec" 		mboattribute="status"		/>
	<psdi:textinput label="Pretax Total:"		gridrow="1" gridcol="7"		mbosetid="rec" 		mboattribute="pretaxtotal"	readonly="true"/>
	<psdi:textinput label="Total Cost:"			gridrow="2" gridcol="5"		mbosetid="rec" 		mboattribute="totalcostforui"	readonly="true"/>
	<psdi:textinput label="Line Total:"			gridrow="2" gridcol="7"		mbosetid="rec" 		mboattribute="linetotal"/>
	<psdi:textinput label="Variance:"			gridrow="3" gridcol="7"		mbosetid="rec" 		mboattribute="variance"	/>

</psdi:grid>

<psdi:table id="invoicelines"
	mbosetid="invoiceline"
	parentmbo="rec"
	relationship="INVOICELINE"
	classname="psdi.jsp.app.invoice.InvoiceLineBean"
	orderby="invoicelinenum"
	rowsperpage="20"
	tabletype="editable"
	title="Invoice Lines"
	form="mainForm">

	<psdi:tablebody norowmsg="No invoice lines found."	enablefilter="true">
		<psdi:columndefinition description="Line"			dataattribute="invoicelinenum"/>
		<psdi:columndefinition description="PO"				dataattribute="ponum"/>
		<psdi:columndefinition description="Item"			dataattribute="itemnum"/>
		<psdi:columndefinition description="Description"	dataattribute="description"/>
		<psdi:columndefinition description="Quantity"		dataattribute="qtyforui" sortable="false"/>
		<psdi:columndefinition description="Unit Cost"		dataattribute="unitcost"/>
		<psdi:columndefinition description="Line Cost"		dataattribute="linecostforui" sortable="false"/>
		<psdi:columndefinition description="Tax Code"		dataattribute="tax1code"/>
		<psdi:columndefinition description="Tax"			dataattribute="tax1forui" sortable="false"/>
		<psdi:columndefinition description="Prorated?"		dataattribute="prorated"/>
		<psdi:columndefinition description="Distributed?"	dataattribute="isdistributed" sortable="false"/>
	</psdi:tablebody>

	<psdi:grid id="buttongrid1" buttons="2" form="mainForm" buttonwidth="120,80" >
		<psdi:button 		text="Copy PO Lines" 	name="copypoline"  action="COPYPOLINE"/>
		<psdi:tablebutton 	text="New Row" buttontype="new"/>
	</psdi:grid>

	<psdi:tabledetails>
		<psdi:grid id="3a" border="true" gridpadding="10"  form="mainForm">
			<psdi:grid id="grid2" colwidths="119,110,120,120,170,312" border="false" gridpadding="10" form="mainForm" height="340">
				<psdi:textinput label="Line:"				gridrow="1" gridcol="2" 	mbosetid="invoiceline"		mboattribute="invoicelinenum"	defaultfocus="true" sizeintable="2"/>
				<psdi:textinput label="PO:"					gridrow="1" gridcol="4" 	mboattribute="ponum"		mbosetid="invoiceline" lookup="po" menutype="normal" applink="po" sizeintable="7"/>
				<psdi:textinput label="PO Line:"			gridrow="1" gridcol="6" 	mboattribute="polinenum"	mbosetid="invoiceline" 	/>
				<psdi:checkbox  label="Service?"			gridrow="2" gridcol="4" 	mbosetid="invoiceline"		mboattribute="service"		/>
				<psdi:textinput label="Standard Service:"	gridrow="2" gridcol="6" 	mbosetid="invoiceline"		mboattribute="schargecode"    lookup="schargecode"	/>

			</psdi:grid>
			<psdi:grid id="grid2a" top="65" left="1" colwidths="119,110,180,120,110,110,110,112" border="false" gridpadding="10" form="mainForm">
				<psdi:textinput label="Item:"				gridrow="1" gridcol="2" 		mbosetid="invoiceline"		mboattribute="itemnum"				lookup="item" menutype="item" applink="item"	secondapplink="inventor"/>
				<psdi:textinput title="Item Description"	gridrow="1" gridcol="3" 		mbosetid="invoiceline"  	mboattribute="description"			displaytype="DESCRIPTION" 	lookup="longdesc" sizeintable="30"/>
				<psdi:textinput label="Manufacturer:"		gridrow="1" gridcol="6" 		mbosetid="invoiceline"		mboattribute="poline.manufacturer"  readonly="true" />
				<psdi:textinput label="Model:"			gridrow="1" gridcol="8" 			mbosetid="invoiceline"		mboattribute="poline.modelnum"		readonly="true" 	/>
				<psdi:textinput label="Category:"			gridrow="2" gridcol="6" 		mbosetid="invoiceline"		mboattribute="poline.category"		readonly="true" 	/>
				<psdi:textinput label="Catalog #:"			gridrow="2" gridcol="8" 		mbosetid="invoiceline"		mboattribute="poline.catalogcode"	readonly="true" />
			</psdi:grid>

			<psdi:grid id="grid4" colwidths="120,120" top="125" border="true" form="mainForm" gridpadding="10" height="255">
				<psdi:textinput label="Storeroom:"			gridrow="1" 	gridcol="2" 	mboattribute="poline.storeloc"	mbosetid="invoiceline"  displaytype="DEFAULT" readonly="true" lookup="storeroom"  menutype="normal" applink="storeroom" />
				<psdi:textinput label="Quantity:"			gridrow="2" 	gridcol="2" 	mboattribute="qtyforui"		mbosetid="invoiceline"  displaytype="DEFAULT" sizeintable="8"/>
				<psdi:textinput label="Order Unit:"		gridrow="3" 	gridcol="2" 		mboattribute="invoiceunit"		mbosetid="invoiceline"  displaytype="DEFAULT" lookup="orderunit"/>
				<psdi:textinput label="Conversion:"		gridrow="4" 	gridcol="2" 		mboattribute="conversion"		mbosetid="invoiceline"  displaytype="DEFAULT"/>
				<psdi:textinput label="Unit Cost:"			gridrow="5" 	gridcol="2" 	mboattribute="unitcost"			mbosetid="invoiceline"  displaytype="DEFAULT"/>
				<psdi:textinput label="Line Cost:"			gridrow="6" 	gridcol="2" 	mboattribute="linecostforui"			mbosetid="invoiceline"  displaytype="DEFAULT"/>
				<psdi:textinput label="Tax Code:"			gridrow="7" 	gridcol="2" 	mboattribute="tax1code"			mbosetid="invoiceline"  displaytype="DEFAULT" lookup="taxcode" sizeintable="4"/>
				<psdi:textinput label="Tax Amount:"			gridrow="8" 	gridcol="2" 	mboattribute="tax1forui"				mbosetid="invoiceline"  displaytype="DEFAULT"/>
				<psdi:textinput label="Loaded Cost:"		gridrow="9" 	gridcol="2" 	mboattribute="loadedcostforui"		mbosetid="invoiceline"  displaytype="DEFAULT"/>
				<psdi:textinput label="Prorated Cost:"		gridrow="10"	gridcol="2" 	mboattribute="proratecost"		mbosetid="invoiceline"  displaytype="DEFAULT"/>
			</psdi:grid>

			<psdi:grid id="grid5" top="125" colwidths="130,130" left="239" border="true" form="mainForm" gridpadding="10" height="255">
				<psdi:textinput label="Work Order:"		gridrow="1" 	gridcol="2" 	mboattribute="invoicecost.wonumnonper"		mbosetid="invoiceline"	lookup="workorder"	 menutype="normal" applink="wotrack"/>
				<psdi:textinput label="WO Task ID:"		gridrow="2" 	gridcol="2" 	mboattribute="invoicecost.taskidnonper"		mbosetid="invoiceline"	lookup="wptask"/>
				<psdi:textinput label="Location:"		gridrow="3" 	gridcol="2" 	mboattribute="invoicecost.locationnonper"		mbosetid="invoiceline"	lookup="locations" 	menutype="eqloc" 	applink="location"/>
				<psdi:textinput label="Equipment:"		gridrow="4" 	gridcol="2" 	mboattribute="invoicecost.eqnumnonper"		mbosetid="invoiceline"	lookup="equipment" 	menutype="eqloc" 	applink="equipmnt"/>
				<psdi:textinput label="GL Debit Account:"	gridrow="5" 	gridcol="2" 	mboattribute="invoicecost.gldebitacctnonper"	mbosetid="invoiceline"	lookup="glnavigator"	displaytype="glaccount"/>
			</psdi:grid>

			<psdi:grid id="grid6" top="125"  colwidths="140,100,120,122" left="498" border="true" form="mainForm" gridpadding="10" height="120">
				<psdi:checkbox	label="Receipt Required?"	gridrow="1" 	gridcol="2" 		mboattribute="receiptreqd"		mbosetid="invoiceline"/>
				<psdi:checkbox	label="Prorate Service?"	gridrow="1" 	gridcol="4" 		mboattribute="prorateservice"	mbosetid="invoiceline"/>
				<psdi:checkbox	label="Charge to Store?"	gridrow="2" 	gridcol="2" 		mboattribute="invoicecost.chargestore"	readonly="true"	mbosetid="invoiceline"/>
				<psdi:checkbox	label="Prorated?"			gridrow="2" 	gridcol="4" 		mboattribute="prorated"			mbosetid="invoiceline"/>
				<psdi:checkbox	label="Distributed?"		gridrow="3" gridcol="2" 			mbosetid="invoiceline"		mboattribute="isdistributed"	 />
			</psdi:grid>

			<psdi:grid id="grid7" top="212" colwidths="120,100,120,142" left="498" border="true" form="mainForm" gridpadding="10"  height="155">
				<psdi:textinput label="Agreement PO:"		gridrow="1" 	gridcol="2" 		mboattribute="agreementponum"	mbosetid="invoiceline"/>
				<psdi:textinput label="Agreement Type:"		gridrow="1" 	gridcol="4" 		mboattribute="agreementpotype"	mbosetid="invoiceline"/>
				<psdi:textinput label="Entered By:"		gridrow="2" 	gridcol="2" 			mboattribute="enterby"			mbosetid="invoiceline"/>
				<psdi:textinput label="Enter Date:"		gridrow="2" 	gridcol="4" 		mboattribute="enterdate"		mbosetid="invoiceline"	lookup="datelookup"		displaytype="DATETIME"/>
			</psdi:grid>

			<psdi:grid id="buttonrow2" form="mainForm" buttons="4" buttonwidth="120,80,80,80" >
				<psdi:button 		text="Distribute Costs" name="distcosts"	action="DISTCOSTS"/>
				<psdi:tablebutton 	text="New Row" 		buttontype="new"	default="true"/>
				<psdi:tablebutton 	text="Done" 			buttontype="close"/>
				<psdi:tablebutton text="Delete"		buttontype="delete"/>
			</psdi:grid>
		</psdi:grid>
	</psdi:tabledetails>

</psdi:table>

</form>

</body>
</html>
<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\app\invoice\invlines.jsp.   -->