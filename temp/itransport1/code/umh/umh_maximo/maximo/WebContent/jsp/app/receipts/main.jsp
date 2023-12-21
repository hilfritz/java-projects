<!-- begin jsp\app\receipts\main.jsp.  --->
<%--
*********************************************************************************************************
Name: main.jsp

This page is the Material Receipts for a particular purchase order.

Copyright 2000 MRO.com, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.receipts.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<!--  Result set bean -->
	<%--  set, rec, query, bookmarks, tempforkey beans --%>
	<psdi:standardappsets mboname="PO" actionclass="psdi.jsp.app.receipts.Actions"/>


	<!--  Matrectrans bean -->
		<psdi:usembosetbean scope="sacontext" id="matreceipts" 	parentmbo="rec"   relationship="PARENTMATRECTRANS"  	classname="psdi.jsp.beans.MboSetBean" 	orderby="polinenum"/>



<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<html>

<head>
<title>MAXIMO - Receiving - Material Receipts</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>

<form name="mainForm" method="post" action="main.jsp?delayedValidation=mainForm">

<psdi:grid id="grid1" colwidths="122,101,310,101,105,120,121" border="true" form="mainForm"left="15" vspacing="-10">
	<psdi:textinput label="PO:"						gridrow="1" gridcol="2"		mbosetid="rec"	mboattribute="ponum"				readonly="true" menutype="normal" applink="po" defaultfocus="true" />
	<psdi:textinput title="Description"				gridrow="1" gridcol="3"		mbosetid="rec"	mboattribute="description"			readonly="true"	displaytype="DESCRIPTION" lookup="longdesc"	longdescreadonly="true" />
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

<psdi:table id="matreceiptstable"
	mbosetid="matreceipts"
	rowsperpage="12"
	form="mainForm"
	title="Material Receipts"
	tabletype="editable">

	<psdi:tablebody norowmsg="No material receipts found." enablefilter="true">
		<psdi:columndefinition description="Line" 			 	dataattribute="polinenum"/>
		<psdi:columndefinition description="Item" 			 		dataattribute="itemnum"/>
		<psdi:columndefinition description="Description" 			dataattribute="description"/>
		<psdi:columndefinition description="Quantity" 			 	dataattribute="receiptquantity" sortable="false" />
		<psdi:columndefinition description="Order Unit" 		 	dataattribute="receivedunit"/>
		<psdi:columndefinition description="Conversion"		 	 	dataattribute="conversion"/>
		<psdi:columndefinition description="GL Debit Account" 		dataattribute="gldebitacct"/>
		<psdi:columndefinition description="Received Date" 		 	dataattribute="actualdate"/>
		<psdi:columndefinition description="Received By" 		 	dataattribute="enterby"/>
		<psdi:columndefinition description="Status" 		 		dataattribute="status"/>
	</psdi:tablebody>

	<psdi:grid id="buttongrid1" buttons="3" buttonwidth="175,175,80" form="mainForm" >
			<psdi:button text="Select Items for Return" name="itemreturn" action="itemreturn"/>
			<psdi:button text="Select Ordered Items" name="selorditem" action="selorditem"/>
		 	<psdi:tablebutton text="New Row" buttontype="new"/>
	</psdi:grid>

	<psdi:tabledetails>
		<psdi:grid id="grid2" border="true" form="mainForm"  gridpadding="10" >

			<psdi:grid id="grid3" border="false" colwidths="110,80,110,110,300,120,110,28" form="mainForm" height="332" >
				<psdi:textinput label="Line:"				gridrow="1" gridcol="2" mbosetid="matreceipts"	mboattribute="polinenum"	defaultfocus="true" sizeintable="5"/>
				<psdi:textinput label="Item:"				gridrow="1" gridcol="4" mbosetid="matreceipts"	mboattribute="itemnum"		lookup="item" menutype="item" applink="item"	secondapplink="inventor" sizeintable="9"/>
				<psdi:textinput  title="Item Description"	gridrow="1" gridcol="5" mbosetid="matreceipts"  mboattribute="description"	displaytype="DESCRIPTION" 	lookup="longdesc" sizeintable="29"/>
				<psdi:textinput label="Model:"				gridrow="1" gridcol="7" mbosetid="matreceipts"	mboattribute="modelnum"	 	/>
				<psdi:textinput label="Manufacturer:"		gridrow="2" gridcol="4" mbosetid="matreceipts"	mboattribute="manufacturer" lookup="companies" menutype="normal" applink="company"	/>
				<psdi:textinput label="Category:"			gridrow="3" gridcol="4" mbosetid="matreceipts"	mboattribute="category"	 	/>
				<psdi:textinput	label="Remarks:" 			gridrow="4" gridcol="4"	mbosetid="matreceipts"  mboattribute="remark"  displaytype="DESCRIPTION" lookup="longdesc" />
			</psdi:grid>

			<psdi:grid id="grid4" border="true" top="110" colwidths="110,170"  form="mainForm"  gridpadding="10" height="241">
				<psdi:textinput gridrow="1"  gridcol="2"	label="Quantity:"			mbosetid="matreceipts" mboattribute="receiptquantity" sizeintable="5"/>
				<psdi:textinput gridrow="2"  gridcol="2"	label="Order Unit:"			mbosetid="matreceipts" mboattribute="receivedunit" lookup="orderunit"    sizeintable="7"/>
				<psdi:textinput gridrow="3"  gridcol="2"	label="Conversion:"			mbosetid="matreceipts" mboattribute="conversion"  sizeintable="11"/>
				<psdi:textinput gridrow="5"  gridcol="2"	label="Packing Slip:"		mbosetid="matreceipts" mboattribute="packingslipnum"/>
				<psdi:textinput gridrow="6"  gridcol="2"	label="Invoice:"			mbosetid="matreceipts" mboattribute="invoicenum"   menutype="normal" applink="invoice"/>
				<psdi:textinput gridrow="8" gridcol="2"		label="Requested By:"		mbosetid="matreceipts" mboattribute="requestedby" displaytype="DATETIME"/>
				<psdi:textinput gridrow="9" gridcol="2"		label="Received By:"		mbosetid="matreceipts" mboattribute="enterby"  displaytype="DATETIME" sizeintable="12"/>
				<psdi:textinput gridrow="10" gridcol="2"	label="Received Date:"		mbosetid="matreceipts" mboattribute="actualdate"	lookup="datelookup" displaytype="DATETIME" sizeintable="11"/>
			</psdi:grid>


			<psdi:grid id="grid5" border="true" colwidths="180,140"  form="mainForm"   top="110" left="279" height="241">
				<psdi:textinput gridrow="1" gridcol="2"		label="Quantity Rejected:"	mbosetid="matreceipts" mboattribute="rejectqty"/>
				<psdi:textinput gridrow="2" gridcol="2"		label="Reject Code:"		mbosetid="matreceipts" mboattribute="rejectcode"/>
				<psdi:textinput gridrow="4" gridcol="2"		label="To Lot:"				mbosetid="matreceipts" mboattribute="tolot"/>
				<psdi:textinput gridrow="5" gridcol="2"		label="Manufacturer Lot:"	mbosetid="matreceipts" mboattribute="mfglotnum"/>
				<psdi:textinput gridrow="6" gridcol="2"		label="Shelf Life (Days):"	mbosetid="matreceipts" mboattribute="shelflife"/>
				<psdi:textinput gridrow="7" gridcol="2"		label="Expiration Date:"	mbosetid="matreceipts" mboattribute="useby" lookup="datelookup" />
				<psdi:textinput label="Receipt Status:"		gridrow="8" gridcol="2" 	mbosetid="matreceipts"	mboattribute="status" sizeintable="5"/>
				<psdi:textinput label="Status Changed By:"	gridrow="9" gridcol="2" 	mbosetid="matreceipts"	mboattribute="statuschangeby"    	/>
			</psdi:grid>

			<psdi:grid id="grid6" border="true" colwidths="175,207"  form="mainForm"  top="110" left="598" height="241">
				<psdi:textinput gridrow="1"  gridcol="2"	label="Storeroom:"		mbosetid="matreceipts" mboattribute="tostoreloc"  lookup="storeroom" menutype="normal" applink="storeroom" />
				<psdi:textinput gridrow="2"  gridcol="2"	label="Bin:"			mbosetid="matreceipts" mboattribute="tobin" lookup="binnum"/>
				<psdi:textinput gridrow="3" gridcol="2"		label="Work Order:"		mbosetid="matreceipts" mboattribute="wonum" lookup="workorder" menutype="normal"  applink="wotrack" />
				<psdi:textinput gridrow="4" gridcol="2"		label="WO Task ID:"		mbosetid="matreceipts" mboattribute="taskid" lookup="wptask"/>
				<psdi:textinput gridrow="5" gridcol="2"		label="Location:"		mbosetid="matreceipts" mboattribute="location" lookup="locations" 	menutype="eqloc" 	applink="location" />
				<psdi:textinput gridrow="6" gridcol="2"		label="Equipment:"		mbosetid="matreceipts" mboattribute="eqnum"  lookup="equipment" menutype="eqloc"	applink="equipmnt" />
				<psdi:textinput gridrow="7" gridcol="2"		label="GL Debit Account:"	mbosetid="matreceipts" mboattribute="gldebitacct" displaytype="GLACCOUNT"  lookup="glnavigator"  sizeintable="14"/>
				<psdi:checkbox  label="Issue On Receipt?"	gridrow="8" gridcol="2"		mbosetid="matreceipts"	mboattribute="issue" 	value="issue"/>
				<psdi:textinput gridrow="9"  gridcol="2"	label="Issue To:"		mbosetid="matreceipts" mboattribute="issueto" displaytype="DEFAULT" 	/>
			</psdi:grid>

		<psdi:grid id="buttongrid2"   buttons="3" form="mainForm">
			<psdi:tablebutton text="New Row" buttontype="new" default="true"/>
			<psdi:tablebutton text="Done" buttontype="close"/>
			<psdi:tablebutton text="Delete"		buttontype="delete"/>
		</psdi:grid>

		</psdi:grid>
	</psdi:tabledetails>

</psdi:table>

<psdi:grid id="grid7" colwidths="120,130,130,180,130,290" border="true" form="mainForm" 	title="Default Table Data"	vspacing="10">
	<psdi:textinput gridrow="1" gridcol="2"		label="Received By:"	mbosetid="matreceipts" mboattribute="enterby"  	displaytype="DATETIME"	defaultinput="true"/>
	<psdi:textinput gridrow="1"  gridcol="4"	label="Bin:"			mbosetid="matreceipts" mboattribute="tobin" 	displaytype="DATETIME"	defaultinput="true"/>
	<psdi:textinput gridrow="1" gridcol="6"		label="To Lot:"			mbosetid="matreceipts" mboattribute="tolot" 	displaytype="DATETIME"	defaultinput="true"/>
	<psdi:textinput gridrow="2" gridcol="2"		label="Received Date:"	mbosetid="matreceipts" mboattribute="actualdate"	lookup="datelookup" displaytype="DATETIME"	defaultinput="true"/>
	<psdi:textinput gridrow="2"  gridcol="4"	label="Packing Slip:"	mbosetid="matreceipts" mboattribute="packingslipnum"	displaytype="DATETIME"	defaultinput="true"/>
</psdi:grid>

</form>
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\app\receipts\main.jsp -->