<!-- begin jsp\app\buyer\reviewsubmitfav.jsp. -->
<%--
*********************************************************************************************************
Name: reviewsubmitfav.jsp

This page is the review/submit step in the edit template requisition wizard

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.util.* , psdi.mbo.* , psdi.util.* , psdi.jsp.app.inbox.* "%>

<%@ include file="../../common/system/header.jsp" %>
<%@ include file="getbeans.jsp" %>


<psdi:grid id="review_grids" border="true" colwidths="980" left="15" vspacing="0" gridpadding="10"	 form="mainForm">

	<psdi:grid id="review_grid1" colwidths="160,140,670" gridpadding="10" form="mainForm" border="false">

		<psdi:textinput label="Requisition:"		gridrow="1" 	gridcol="2"	mboattribute="mrnum"			mbosetid="req" 	readonly="true" />
		<psdi:textinput 				gridrow="1" 	gridcol="3"	mboattribute="description"		mbosetid="req" 	readonly="true"		displaytype="DESCRIPTION"	lookup="longdesc" />

	</psdi:grid>

	<psdi:grid id="review_grid2" colwidths="160,240,120,140,120,140" height="130" gridpadding="10" form="mainForm" border="false">
		<psdi:textinput label="Ship to Company:"	gridrow="1" 	gridcol="2"	mboattribute="shipto"			mbosetid="req" 	readonly="true" />
		<psdi:textinput label="Ship to Address:"	gridrow="2" 	gridcol="2" 	mboattribute="companies.address1"	mbosetid="req" 	readonly="true"		displaytype="NAME" />
		<psdi:textinput  				gridrow="3" 	gridcol="2"	mboattribute="companies.address2"	mbosetid="req" 	readonly="true"		displaytype="NAME" />
		<psdi:textinput  				gridrow="4" 	gridcol="2"	mboattribute="companies.address3"	mbosetid="req" 	readonly="true"		displaytype="NAME" />
		<psdi:textinput 				gridrow="5" 	gridcol="2"	mboattribute="companies.address4"	mbosetid="req" 	readonly="true"		displaytype="NAME" />

		<psdi:textinput label="Priority:"		gridrow="1" 	gridcol="4"	mboattribute="priority" 		mbosetid="req" 	readonly="true" />
		<psdi:textinput	label="Work Order:"		gridrow="2" 	gridcol="4"	mboattribute="wonum"			mbosetid="req" 	readonly="true" />
		<psdi:textinput	label="Equipment:"		gridrow="3" 	gridcol="4"	mboattribute="eqnum"			mbosetid="req" 	readonly="true" />
		<psdi:textinput	label="Location:"		gridrow="4" 	gridcol="4"	mboattribute="location"			mbosetid="req" 	readonly="true" />
		<psdi:textinput	label="Delivery Point:"		gridrow="5" 	gridcol="4"	mboattribute="droppoint"		mbosetid="req" 	readonly="true" />

		<psdi:textinput	label="GL Account:"		gridrow="1" 	gridcol="6"	mboattribute="gldebitacct"		mbosetid="req" 	readonly="true" 	displaytype="GLACCOUNT"/>
		<psdi:textinput	label="Order Total:"		gridrow="2" 	gridcol="6"	mboattribute="totalcost"		mbosetid="req" 	readonly="true" />
		<psdi:textinput	label="Currency Code:"		gridrow="3" 	gridcol="6"	mboattribute="currencycode"		mbosetid="req" 	readonly="true" />

	</psdi:grid>

		<br>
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

	<psdi:grid id="buttongrid1" buttons="2" form="mainForm">
		<psdi:button 	text="Save" 				name="savefav"	default="true"/>
		<psdi:button 	text="Cancel" 				name="cancel"/>
	</psdi:grid>


</psdi:grid>

<!-- end jsp\app\buyer\reviewsubmitfav.jsp. -->
