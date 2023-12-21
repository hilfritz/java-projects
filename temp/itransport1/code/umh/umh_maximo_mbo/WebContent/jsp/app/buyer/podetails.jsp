<!-- begin jsp\app\buyer\podetails.jsp -->

<%--
*************************************************************************************
Name	:	podetails.jsp

This page allows the user to view detailed information about the po, and its
associated polines.  Added changes per the E-Commerce Transaction spec on 12/8/2000. (JMB)

Copyright 2000-2001 MRO Software Inc.
*************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
	import= "psdi.jsp.beans.* , psdi.jsp.common.* , psdi.jsp.util.* , psdi.mbo.* , psdi.app.po.*, psdi.jsp.app.buyer.*, psdi.util.* " %>

<%@ include file="../../common/system/header.jsp" %>
<%@ include file="getbeans.jsp" %>

<psdi:usembosetbean scope="sacontext" id="po" 			parentmbo="req" relationship="PO" 	classname="psdi.jsp.beans.MboSetBean"/>
<psdi:usembosetbean scope="sacontext" id="poline" 		parentmbo="po" relationship="POLINE" 	classname="psdi.jsp.beans.MboSetBean"/>
<psdi:usembosetbean scope="sacontext" id="shipmentline" 	parentmbo="po" relationship="SHIPMENTLINE" classname="psdi.jsp.beans.MboSetBean"/>
<psdi:usembosetbean scope="sacontext" id="vendorstatusline" 	parentmbo="po" relationship="VENDORSTATUS" classname="psdi.jsp.beans.MboSetBean"/>


<psdi:handlerequest classname="psdi.jsp.app.buyer.PODetailsHandler"/>



<html>

<head>
	<!-- import the style sheets -->
	<link rel=stylesheet type="text/css" href="../../css/power.css">

	<title>MAXIMO - Desktop Requisitions -  Purchase Order Details</title>
</head>

<body>

<!-- menu bar includes -->
<psdi:dialogtitle title="Purchase Order Details" />
<%@ include file="../../common/system/menubar.jsp" %>


<form name="mainForm" method="post" action="podetails.jsp">

				<psdi:tabgroup id="podetails" tabcount="2" type="table" param="tabletab" left="15">

					<psdi:tab
						default="true"
						tabid="poinfo"
						text="PO Information"
						href="podetails.jsp?tabletab=poinfo" />

					<psdi:tab
						tabid="ecomstatus"
						text="PO E-commerce Status"
						href="podetails.jsp?tabletab=ecomstatus" />

				</psdi:tabgroup>

<!-- PO Information -->
<psdi:tabbody tabgroup="podetails" tabid="poinfo">

	<psdi:grid id="helpgrid" colwidths="980" left="14" height="100" border="true">

		<table width="97%" align="center">
			<tr>
				<td class="help">
					<IMG border="0" SRC="../../images/icon_details.gif">&nbsp;
					This screen displays information about the PO.
					<hr>
				</td>
			</tr>
			<tr>
				<td class="help">
					The upper section displays the current status of the PO and vendor information.
				</td>
			</tr>
			<tr>
				<td class="help">
					The <b>PO Line Item Details</b> table details all line items and quantities on the PO.
				</td>
			</tr>
		</table>

	</psdi:grid>


	<psdi:grid id="grid1" left="14" border="true">

		<psdi:grid id="grid2" border="true" colwidths="100,100,340,120,300" form="mainForm" gridpadding="10">
			<psdi:textinput label="PO:"	gridrow="1" gridcol="2"	mboattribute="ponum"		mbosetid="po" 	readonly="true"/>
			<psdi:textinput			gridrow="1" gridcol="3"	mboattribute="description"	mbosetid="po" displaytype="description"	readonly="true"/>
			<psdi:textinput label="PO Status:"	gridrow="1" gridcol="5" mboattribute="status" 	mbosetid="po" 	readonly="true"/>
			<psdi:textinput label="Requisition:"	gridrow="2" gridcol="2"	mboattribute="mrnum"		mbosetid="req" 	readonly="true"/>
			<psdi:textinput			gridrow="2" gridcol="3"	mboattribute="description"	mbosetid="req" displaytype="description" 	readonly="true"/>
			<psdi:textinput label="Requisition Status:"	gridrow="2" gridcol="5" mboattribute="status" 	mbosetid="req" 	readonly="true"/>
		</psdi:grid>

		<br>
		<br>

		<psdi:grid id="lines_grid6" colwidths="120,120,120,150,150,100,100,100" form="mainForm" gridpadding="10" border="false">
			<psdi:textinput	label="Ordered Date:"	gridrow="1"	gridcol="2"	mboattribute="orderdate"	mbosetid="po" displaytype="DATETIME"	readonly="true"/>
			<psdi:textinput	label="Date Needed:"	gridrow="2"	gridcol="2"	mboattribute="requireddate"	mbosetid="po" displaytype="DATETIME"	readonly="true"/>
			<psdi:textinput	label="Ship to Location:"	gridrow="3"	gridcol="2"	mboattribute="shipto"		mbosetid="po" 	readonly="true"/>

			<psdi:textinput	label="Vendor:"		gridrow="1"	gridcol="4"	mboattribute="vendor.name"	mbosetid="po" 	readonly="true"/>
			<psdi:textinput	label="Address:"	gridrow="2"	gridcol="4"	mboattribute="vendor.address2"	mbosetid="po" 	readonly="true"/>
			<psdi:textinput				gridrow="3"	gridcol="4"	mboattribute="vendor.address3"	mbosetid="po" 	readonly="true"/>

			<psdi:textinput	label="Vendor Code:"	gridrow="1"	gridcol="6"	mboattribute="vendor"		mbosetid="po" 	readonly="true"/>
			<psdi:textinput	label="Vendor Phone:"	gridrow="2"	gridcol="6"	mboattribute="vendor.phone"	mbosetid="po" 	readonly="true"/>
			<psdi:textinput	label="Transaction Sent?"	gridrow="3"	gridcol="6"	mboattribute="mnetsent"	mbosetid="po"  readonly="true"/>
		</psdi:grid>

		<br>
		<br>

		<psdi:table id="polines"
			mbosetid="poline"
			title="PO Line Item Details"
			rowsperpage="5"
			form="mainForm">

			<psdi:tablebody norowmsg="No PO status history records found.">
				<psdi:columndefinition columntype="data"	description="Line"		dataattribute="polinenum"/>
				<psdi:columndefinition columntype="link"	description="Item"		dataattribute="itemnum" 		href="itemdetail.jsp" 		parameters="itemdetails" 	returnvalues="itemnum" />
				<psdi:columndefinition columntype="data"	description="Description"	dataattribute="description" />
				<psdi:columndefinition columntype="data"	description="Vendor #"		dataattribute="catalogcode" />
				<psdi:columndefinition columntype="data"	description="Quantity"		dataattribute="orderqty" />
				<psdi:columndefinition columntype="data"	description="Unit"		dataattribute="orderunit" />
				<psdi:columndefinition columntype="data"	description="Line Cost"		dataattribute="linecost" />
				<psdi:columndefinition columntype="data"	description="Required Date"	dataattribute="vendeliverydate" />
			</psdi:tablebody>

		</psdi:table>


		<psdi:grid id="buttongrid1" buttons="1" form="mainForm">
			<psdi:button 	text="Cancel" 	name="cancel"	default="true"/>
		</psdi:grid>

	</psdi:grid>

</psdi:tabbody>


<!-- PO ECommerce Status Information -->
<psdi:tabbody  tabgroup="podetails" tabid="ecomstatus">

	<psdi:grid id="helpgrid2" colwidths="980" left="14" height="100" border="true">

		<table width="97%" align="center">
			<tr>
				<td class="help">
					<IMG border="0" SRC="../../images/icon_details.gif">&nbsp;
					This screen shows you e-commerce transaction information sent by the vendor regarding the PO.
					<hr>
				</td>
			</tr>
			<tr>
				<td class="help">
					The <b>Vendor Status Information</b> table displays information the vendor may have sent
					via order status transactions.
				</td>
			</tr>
			<tr>
				<td class="help">
					The <b>Advance Ship Notice Information</b> table displays Shipment Information the vendor may
					have sent regarding the ship date and expected receipt date for items on the PO.
				</td>
			</tr>
		</table>

	</psdi:grid>


	<psdi:grid id="grid3" left="14" border="true">

		<psdi:grid id="grid4" border="true" colwidths="100,100,340,120,300" form="mainForm" gridpadding="10">
			<psdi:textinput label="PO:"	gridrow="1" gridcol="2"	mboattribute="ponum"		mbosetid="po" 	readonly="true"/>
			<psdi:textinput			gridrow="1" gridcol="3"	mboattribute="description"	mbosetid="po" displaytype="description" 	readonly="true"/>
			<psdi:textinput label="PO Status:"	gridrow="1" gridcol="5" mboattribute="status" 	mbosetid="po" 	readonly="true"/>
			<psdi:textinput label="Requisition:"	gridrow="2" gridcol="2"	mboattribute="mrnum"		mbosetid="req" 	readonly="true"/>
			<psdi:textinput			gridrow="2" gridcol="3"	mboattribute="description"	mbosetid="req"  displaytype="description" 	readonly="true"/>
			<psdi:textinput label="Requisition Status:"	gridrow="2" gridcol="5" mboattribute="status" 		mbosetid="req" 	readonly="true"/>
		</psdi:grid>

		<br>
		<br>

		<!-- Vendor Status Information -->
		<psdi:table id="vendorstatuslines"
			mbosetid="vendorstatusline"
			title="Vendor Status Information"
			rowsperpage="10"
			tabletype="dataonly"
			width="960">

			<psdi:tablebody norowmsg="There is no vendor status information for this PO.">
				<psdi:columndefinition columntype="data"	description="Date"		dataattribute="statusdate" />
				<psdi:columndefinition columntype="data"	description="Line"		dataattribute="polinenum" />
				<psdi:columndefinition columntype="data"	description="Description"	dataattribute="description" />
				<psdi:columndefinition columntype="data"	description="Vendor Status"	dataattribute="status" />
			</psdi:tablebody>

		</psdi:table>


		<br>
		<br>

		<!-- Advance Ship Notice -->
		<psdi:table id="shiplines"
			mbosetid="shipmentline"
			title="Advance Ship Notice Information"
			rowsperpage="10"
			tabletype="dataonly"
			width="960">

			<psdi:tablebody norowmsg="There is no advance ship notice information for this PO.">
				<psdi:columndefinition columntype="data"	description="ASN Date"		dataattribute="shipment.enterdate" />
				<psdi:columndefinition columntype="data"	description="Line"		dataattribute="polinenum" />
				<psdi:columndefinition columntype="link"	description="Item"			dataattribute="itemnum" 		href="itemdetail.jsp" 		parameters="itemdetails" 	returnvalues="itemnum" />
				<psdi:columndefinition columntype="data"	description="Description"	dataattribute="itemdescription" />
				<psdi:columndefinition columntype="data"	description="Shipped Qty"	dataattribute="shippedqty" />
				<psdi:columndefinition columntype="data"	description="Packing Slip"	dataattribute="packingslipnum" />
				<psdi:columndefinition columntype="data"	description="Ship Date"		dataattribute="shipment.shipdate" />
				<psdi:columndefinition columntype="data"	description="Expected Receipt Date"	dataattribute="shipment.expreceiptdate" />
			</psdi:tablebody>

		</psdi:table>


		<psdi:grid id="buttongrid2" buttons="1" form="mainForm">
			<psdi:button 	text="Cancel" 	name="cancel"	default="true"/>
		</psdi:grid>

	</psdi:grid>

</psdi:tabbody>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\buyer\podetails.jsp -->
