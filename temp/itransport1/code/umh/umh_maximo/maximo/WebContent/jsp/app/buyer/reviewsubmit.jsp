<!-- begin jsp\app\buyer\reviewsubmit.jsp. -->
<%--
*********************************************************************************************************
Name: reviewsubmit.jsp

This page is the review/submit step in the create requisition wizard

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.util.* , psdi.mbo.* , psdi.util.* , psdi.jsp.app.inbox.* "%>

<%@ include file="../../common/system/header.jsp" %>
<%@ include file="getbeans.jsp" %>



<psdi:grid id="review_grids" border="true" colwidths="980" left="15" vspacing="0" gridpadding="10"	 form="mainForm">

	<psdi:grid id="review_grid1" colwidths="160,140,654" gridpadding="10" form="mainForm" border="false">

		<psdi:textinput label="Requisition:"		gridrow="1" 	gridcol="2"	mboattribute="mrnum"			mbosetid="req" 	readonly="true" />
		<psdi:textinput 				gridrow="1" 	gridcol="3"	mboattribute="description"		mbosetid="req" 	readonly="true"		displaytype="DESCRIPTION"	lookup="longdesc" />

	</psdi:grid>

	<psdi:grid id="review_grid2" colwidths="160,240,120,140,120,80" height="150" gridpadding="10" form="mainForm" border="false">
		<psdi:textinput label="Date Needed:"		gridrow="1" 	gridcol="2"	mboattribute="requireddate" 		mbosetid="req" 	readonly="true"		displaytype="DATETIME" />
		<psdi:textinput label="Ship To:"	gridrow="2" 	gridcol="2"	mboattribute="shipto"			mbosetid="req" 	readonly="true" />
		<psdi:textinput label="Ship to Address:"	gridrow="3" 	gridcol="2" 	mboattribute="address.address1"	mbosetid="req" 	readonly="true"		displaytype="NAME" />
		<psdi:textinput  				gridrow="4" 	gridcol="2"	mboattribute="address.address2"	mbosetid="req" 	readonly="true"		displaytype="NAME" />
		<psdi:textinput  				gridrow="5" 	gridcol="2"	mboattribute="address.address3"	mbosetid="req" 	readonly="true"		displaytype="NAME" />
		<psdi:textinput 				gridrow="6" 	gridcol="2"	mboattribute="address.address4"	mbosetid="req" 	readonly="true"		displaytype="NAME" />

		<psdi:textinput label="Requested By:"		gridrow="1" 	gridcol="4"	mboattribute="requestedby" 		mbosetid="req" 	readonly="true" />
		<psdi:textinput label="Priority:"		gridrow="2" 	gridcol="4"	mboattribute="priority" 		mbosetid="req" 	readonly="true" />
		<psdi:textinput	label="Work Order:"		gridrow="3" 	gridcol="4"	mboattribute="wonum"			mbosetid="req" 	readonly="true" />
		<psdi:textinput	label="Equipment:"		gridrow="4" 	gridcol="4"	mboattribute="eqnum"			mbosetid="req" 	readonly="true" />
		<psdi:textinput	label="Location:"		gridrow="5" 	gridcol="4"	mboattribute="location"			mbosetid="req" 	readonly="true" />
		<psdi:textinput	label="Delivery Point:"		gridrow="6" 	gridcol="4"	mboattribute="droppoint"		mbosetid="req" 	readonly="true" />

		<psdi:textinput	label="GL Debit Account:"		gridrow="1" 	gridcol="6"	mboattribute="gldebitacct"		mbosetid="req" 	readonly="true" 	displaytype="GLACCOUNT"/>
		<psdi:textinput	label="PCard #:"		gridrow="2" 	gridcol="6"	mboattribute="pcardnum"			mbosetid="req" 	readonly="true" />
		<psdi:textinput	label="PCard Type:"		gridrow="3" 	gridcol="6"	mboattribute="pcardtype"		mbosetid="req" 	readonly="true" />
		<psdi:textinput	label="PCard Exp. Date:"	gridrow="4" 	gridcol="6"	mboattribute="pcardexpdate"		mbosetid="req" 	readonly="true" />
		<psdi:textinput	label="Order Total:"		gridrow="5" 	gridcol="6"	mboattribute="totalcost"		mbosetid="req" 	readonly="true" />
		<psdi:textinput	label="Currency Code:"		gridrow="6" 	gridcol="6"	mboattribute="currencycode"		mbosetid="req" 	readonly="true" />

	</psdi:grid>
<br>
	<!-- requisition lines table -->
	<psdi:table id="lines"
		mbosetid="reqLine"
		scope="sacontext"
		rowsperpage="12"
		tabletype="dataonly"
		width="960">

		<psdi:tablebody norowmsg="No lines on requisition.">
			<psdi:columndefinition columntype="data"	description="Line"			dataattribute="mrlinenum" />
			<psdi:columndefinition columntype="data"	description="Qty"			dataattribute="qty" />
			<psdi:columndefinition columntype="data"	description="Date Needed"	dataattribute="requireddate" />
			<psdi:columndefinition columntype="data"	description="Item"			dataattribute="itemnum" />
			<psdi:columndefinition columntype="data"	description="Description"	dataattribute="description" />
			<psdi:columndefinition columntype="data"	description="Vendor"		dataattribute="vendor" />
			<psdi:columndefinition columntype="data"	description="Storeroom"		dataattribute="storeloc" />
			<psdi:columndefinition columntype="data"	description="Line Cost"		dataattribute="linecost" />
		</psdi:tablebody>

	</psdi:table>

	<psdi:grid id="review_buttongrid" buttonwidth="125,80,125,80" form="mainForm">
		<psdi:button 	text="Previous Step" 	name="wizardprev" image="../../images/btn_calendar_previous.gif"/>
		<psdi:button 	text="Submit" 				name="savereq"	default="true"/>
		<psdi:button 	text="Save as Draft" 		name="savedraft"/>
		<psdi:button 	text="Cancel" 				name="cancel"/>
	</psdi:grid>


</psdi:grid>

<!-- end jsp\app\buyer\reviewsubmit.jsp. -->
