<!-- begin jsp\app\receipts\servreceipts.jsp.  --->
<%--
*********************************************************************************************************
Name: servreceipts.jsp


Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.receipts.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />


<html>

<head>
<title>MAXIMO - Receiving - Service Receipts</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>


<form name="mainForm" method="post" action="servreceipts.jsp?delayedValidation=mainForm">
<psdi:grid id="grid1" colwidths="122,101,310,101,105,120,121" border="true" form="mainForm" left="15" vspacing="-10">
	<psdi:textinput label="PO:"						gridrow="1" gridcol="2"		mbosetid="rec"	mboattribute="ponum"	 			readonly="true" menutype="normal" applink="po" defaultfocus="true" />
	<psdi:textinput title="Description"				gridrow="1" gridcol="3"		mbosetid="rec"	mboattribute="description"			readonly="true"	displaytype="DESCRIPTION" lookup="longdesc" longdescreadonly="true" />
	<psdi:textinput label="PO Status:"				gridrow="1" gridcol="5"		mbosetid="rec"	mboattribute="status"				readonly="true" />
	<psdi:textinput label="Vendor:"					gridrow="2" gridcol="2"		mbosetid="rec"	mboattribute="vendor"				readonly="true" />
	<psdi:textinput title="Description"				gridrow="2" gridcol="3"		mbosetid="rec"	mboattribute="vendor.name"			readonly="true"	displaytype="DESCRIPTION" lookup="longdesc"	longdescreadonly="true" />
	<psdi:textinput label="Ship to Attention:"		gridrow="3" gridcol="2"		mbosetid="rec"	mboattribute="shiptoattn"			readonly="true" />
	<psdi:textinput title="Description"				gridrow="3" gridcol="3"		mbosetid="rec"	mboattribute="shiptoattn.name"		readonly="true"	displaytype="DESCRIPTION" lookup="longdesc"	longdescreadonly="true" />
	<psdi:textinput label="Ordered Date:"			gridrow="2" gridcol="7"		mbosetid="rec"	mboattribute="orderdate"			readonly="true"	displaytype="DATETIME" />
	<psdi:textinput label="Ordered Cost:"			gridrow="2" gridcol="5"		mbosetid="rec"	mboattribute="pretaxtotal"			readonly="true"	displaytype="DATETIME" />
	<psdi:textinput label="Received Cost:"			gridrow="3" gridcol="5"		mbosetid="rec"	mboattribute="receivedtotalcost"	readonly="true"	displaytype="DATETIME" />
	<psdi:textinput label="Receipt Status:"			gridrow="1" gridcol="7"		mbosetid="rec"	mboattribute="receipts"				readonly="true" />
</psdi:grid>

	<psdi:table id="servreceipts_table"
		mbosetid="servreceipts"
		parentmbo="rec"
		relationship="NOCOSTSERVRECTRANS"
		orderby="polinenum"		
		scope="sacontext"
		rowsperpage="12"
		form="mainForm"
		title="Service Receipts"
		tabletype="editable">

		<psdi:tablebody norowmsg="No service receipts found." enablefilter="true">
			<psdi:columndefinition description="Line" 			 	dataattribute="polinenum"/>
			<psdi:columndefinition description="Description" 			dataattribute="description"/>
			<psdi:columndefinition description="Quantity" 			 	dataattribute="qtytoreceive" sortable="false"/>
			<psdi:columndefinition description="Line Cost" 				dataattribute="currencylinecost"/>
			<psdi:columndefinition description="Loaded Cost" 			dataattribute="currencyloadedcost" sortable="false"/>
			<psdi:columndefinition description="Percent" 			 	dataattribute="percentage" sortable="false"/>
			<psdi:columntextinput  description="Work Order" 			mboattribute="refwo" readonly="true" width="80" sortable="false"/>
			<psdi:columndefinition description="Equipment" 			 	dataattribute="eqnum"/>
			<psdi:columndefinition description="Location" 			 	dataattribute="location"/>
			<psdi:columndefinition description="Approved" 			 	dataattribute="approved"/>
		</psdi:tablebody>

		<psdi:grid id="buttongrid1" buttons="2"  buttonwidth="175,80" form="mainForm">
			<psdi:button text="Select Ordered Services" name="selordserv"  action="selordserv"/>
			<psdi:tablebutton text="New Row" buttontype="new"/>
		</psdi:grid>

		 <psdi:tabledetails>
		 	<psdi:grid id="grid3" border="true"  form="mainForm" >

				<psdi:grid id="grid4" border="false" colwidths="110,130,300,110,130,110,80" form="mainForm" height="243">
					<psdi:textinput gridrow="1"  gridcol="2"		label="Line:"				mbosetid="servreceipts" mboattribute="polinenum" defaultfocus="true"	displaytype="DEFAULT" sizeintable="5"/>
					<psdi:textinput gridrow="1"  gridcol="3"		title="Description"		mbosetid="servreceipts" mboattribute="description"  displaytype="DESCRIPTION" lookup="longdesc" sizeintable="29"/>
					<psdi:textinput gridrow="1"  gridcol="6"		label="Standard Service:"	mbosetid="servreceipts" mboattribute="poline.schargecode" displaytype="DEFAULT"  readonly="true"/>
					<psdi:textinput gridrow="2" gridcol="3"			label="Remarks:"			mbosetid="servreceipts" mboattribute="remark" 	displaytype="DESCRIPTION" lookup="longdesc"/>
				</psdi:grid>

				<psdi:grid id="grid5" border="true" colwidths="110,163"  form="mainForm" top="63"  gridpadding="10"  height="200">
					<psdi:textinput gridrow="1"  gridcol="2"	label="Quantity:"			mbosetid="servreceipts" mboattribute="qtytoreceive"			displaytype="DEFAULT" sizeintable="5"/>
					<psdi:textinput gridrow="2" gridcol="2"		label="Line Cost:"			mbosetid="servreceipts" mboattribute="currencylinecost" 	displaytype="DEFAULT"/>
					<psdi:textinput gridrow="4" gridcol="2"		label="Percent:"			mbosetid="servreceipts" mboattribute="percentage" 			displaytype="DEFAULT" sizeintable="5"/>
					<psdi:textinput gridrow="5" gridcol="2"		label="Tax Code:"			mbosetid="servreceipts" mboattribute="tax1code"				displaytype="DEFAULT"/>
					<psdi:textinput gridrow="6" gridcol="2"		label="Tax Amount:"			mbosetid="servreceipts" mboattribute="currencytax1"			displaytype="DEFAULT"/>
					<psdi:textinput gridrow="7"  gridcol="2"	label="Loaded Cost:"		mbosetid="servreceipts" mboattribute="currencyloadedcost" 	displaytype="DEFAULT"/>
				</psdi:grid>

				<psdi:grid id="grid6"  border="true" colwidths="180,140"  form="mainForm"   top="63" left="271" height="200">
					<psdi:textinput gridrow="1" gridcol="2"		label="Quantity Rejected:"	mbosetid="servreceipts" mboattribute="rejectqty" 	displaytype="DEFAULT"/>
					<psdi:textinput gridrow="2"  gridcol="2"	label="Cost Rejected:"		mbosetid="servreceipts" mboattribute="rejectcost"	displaytype="DEFAULT"/>
					<psdi:textinput gridrow="4" gridcol="2"		label="Claim #:"			mbosetid="servreceipts" mboattribute="claimnum" 	displaytype="DEFAULT"/>
					<psdi:textinput gridrow="5"  gridcol="2"	label="Invoice:"			mbosetid="servreceipts" mboattribute="invoicenum"	displaytype="DEFAULT"  menutype="normal" applink="invoice"/>
					<psdi:textinput gridrow="7" gridcol="2"		label="Received By:"		mbosetid="servreceipts" mboattribute="enterby"	displaytype="DEFAULT"/>
					<psdi:textinput gridrow="8"  gridcol="2"	label="Received Date:"		mbosetid="servreceipts" mboattribute="enterdate"	displaytype="DATETIME" lookup="datelookup"/>
				</psdi:grid>

				<psdi:grid id="grid7" border="true" colwidths="175,215"  form="mainForm"  top="63" left="590" height="200">
					<psdi:textinput gridrow="1"  gridcol="2"	label="Work Order:"			mbosetid="servreceipts" mboattribute="wonum" 	displaytype="DEFAULT" lookup="workorder" menutype="normal" applink="wotrack"/>
					<psdi:textinput gridrow="2"  gridcol="2"	label="WO Task ID:"			mbosetid="servreceipts" mboattribute="taskid" 	displaytype="DEFAULT" lookup="wptask" />
					<psdi:textinput gridrow="3" gridcol="2"		label="Location:"			mbosetid="servreceipts" mboattribute="location"	displaytype="DEFAULT"	lookup="locations" menutype="eqloc"	applink="location" sizeintable="8"/>
					<psdi:textinput gridrow="4" gridcol="2"		label="Equipment:"			mbosetid="servreceipts" mboattribute="eqnum" 	displaytype="DEFAULT"	lookup="equipment" menutype="eqloc"	applink="equipmnt"  sizeintable="8"/>
					<psdi:textinput gridrow="5"  gridcol="2"	label="GL Debit Account:"	mbosetid="servreceipts" mboattribute="gldebitacct"	displaytype="GLACCOUNT" lookup="glnavigator"  />
					<psdi:checkbox 	gridrow="6" gridcol="2"		label="Approved?:"			mbosetid="servreceipts" mboattribute="approved"	 />
					<psdi:textinput gridrow="7" gridcol="2"		label="Approved By:"		mbosetid="servreceipts" mboattribute="approveby"		displaytype="DEFAULT"/>
					<psdi:textinput gridrow="8" gridcol="2"		label="Approve Date:"		mbosetid="servreceipts" mboattribute="approvedate" 					displaytype="DEFAULT"/>
				</psdi:grid>

			<psdi:grid id="buttongrid2"  buttons="3" form="mainForm">
				<psdi:tablebutton text="New Row" buttontype="new" default="true"/>
				<psdi:tablebutton text="Done" buttontype="close"/>
				<psdi:tablebutton text="Delete"		buttontype="delete"/>
			</psdi:grid>

		</psdi:grid>

	</psdi:tabledetails>
</psdi:table>

<psdi:grid id="grid21" colwidths="192,141,180,185,130,152" border="true" form="mainForm"	title="Default Table Data"	vspacing="10">
	<psdi:textinput gridrow="1" gridcol="2"		label="Received By:"		mbosetid="servreceipts" mboattribute="enterby"	displaytype="DATETIME"	defaultinput="true"/>
	<psdi:textinput gridrow="1" gridcol="4"		label="Claim #:"			mbosetid="servreceipts" mboattribute="claimnum" 	displaytype="DATETIME"	defaultinput="true"/>
	<psdi:textinput gridrow="2"  gridcol="2"	label="Received Date:"		mbosetid="servreceipts" mboattribute="enterdate"	displaytype="DATETIME" lookup="datelookup"	defaultinput="true"/>
</psdi:grid>
</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\app\receipts\servreceipts.jsp.  --->

