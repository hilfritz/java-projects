<!-- begin jsp\app\buyer\reqlines.jsp. -->
<%--
*********************************************************************************************************
Name: reqlines.jsp

This page is the requisition lines step in the create requisition wizard

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.util.* , psdi.mbo.* , psdi.util.* , psdi.jsp.app.inbox.* "%>

<%@ include file="../../common/system/header.jsp" %>
<%@ include file="getbeans.jsp" %>

<psdi:handlerequest classname="psdi.jsp.app.buyer.RequisitionLinesHandler" />


<psdi:grid id="lines_grid1" border="true" colwidths="980" left="15" vspacing="0" gridpadding="10" >

	<!-- requisition lines table -->
<br>
	<psdi:table id="lines"
		mbosetid="reqLine"
		scope="sacontext"
		tablebeanclass="psdi.jsp.app.buyer.DRTableBean"
		rowsperpage="12"
		tabletype="editable"
		width="960">

		<psdi:tablebody norowmsg="No lines on requisition.">
			<psdi:columndefinition 	description="Line"			dataattribute="mrlinenum" />
			<psdi:columndefinition 	description="Quantity"		dataattribute="qty" />
			<psdi:columndefinition 	description="Date Needed"	dataattribute="requireddate"/>
			<psdi:columndefinition 	description="Item"			dataattribute="itemnum" />
			<psdi:columndefinition 	description="Description"	dataattribute="description" />
			<psdi:columndefinition 	description="Vendor"		dataattribute="vendor" />
			<psdi:columndefinition 	description="Storeroom"		dataattribute="storeloc" />
			<psdi:columndefinition 	description="Line Cost"		dataattribute="linecost" />
			<psdi:columndefinition 	description="Distributed"	dataattribute="isdistributed"/>
		</psdi:tablebody>

		<psdi:grid id="lines_buttongrid1" left="8" buttonwidth="150,125,125,125,80">
			<psdi:button text="Search Catalogs&nbsp;&nbsp;" buttonlink="Javascript: showButtonMenu('ECAT','itemnum','false','reqLine')" image="../../images/txt_btn_blank_menu.gif" name="catalogs"/>
			<psdi:button 		text="Search Reqs" 	name="searchreqs"/>
			<psdi:button 		text="Favorite Items" 	name="favitems"/>
			<psdi:button 		text="Spare Parts" 	name="spareparts"/>
			<psdi:tablebutton 	text="New Row" 		buttontype="new"/>
		</psdi:grid>

		<psdi:tabledetails>
	<psdi:grid id="gridtbldet" border="true" form="mainForm">
	
			<psdi:grid id="lines_grid6" colwidths="120,120,120,150,150,100,100,80" vspacing="-1" form="mainForm" gridpadding="10" >
				<psdi:textinput label="Item:"					gridrow="1" 	gridcol="2"    	mboattribute="itemnum"				mbosetid="reqLine"		lookup="item" 	menutype="item"	 applink="item" 	secondapplink="inventor" defaultfocus="true"/>
				<psdi:textinput title="Item Description:"		gridrow="1" 	gridcol="3"		mboattribute="description"			mbosetid="reqLine"  	displaytype="DESCRIPTION" 	lookup="longdesc" sizeintable="30"/>

				<psdi:textinput label="Quantity:"					gridrow="2" 	gridcol="2" 	mboattribute="qty"					mbosetid="reqLine"  	/>
				<psdi:textinput label="Order Unit:"				gridrow="3" 	gridcol="2" 	mboattribute="orderunit"			mbosetid="reqLine"  	lookup="orderunit" />
				<psdi:textinput label="Unit Cost:"				gridrow="4" 	gridcol="2" 	mboattribute="unitcost"				mbosetid="reqLine"  	/>
				<psdi:textinput label="Line Cost:"				gridrow="5" 	gridcol="2" 	mboattribute="linecost"				mbosetid="reqLine"  	/>
				<psdi:textinput label="Currency Code:"			gridrow="6" 	gridcol="2" 	mboattribute="currencycode"			mbosetid="reqLine"  	lookup="currency" />

				<psdi:textinput label="Date Needed:"			gridrow="2" 	gridcol="4" 	mboattribute="requireddate"			mbosetid="reqLine"  	displaytype="DATETIME"	lookup="datelookup" />
				<psdi:textinput label="Vendor:"					gridrow="3" 	gridcol="4" 	mboattribute="vendor"				mbosetid="reqLine"  	lookup="companies"	menutype="normal"	applink="company"  />
				<psdi:textinput label="Vendor #:"				gridrow="4" 	gridcol="4" 	mboattribute="catalogcode"			mbosetid="reqLine"  	/>
				<psdi:textinput label="Manufacturer:"			gridrow="5" 	gridcol="4" 	mboattribute="manufacturer"			mbosetid="reqLine"  	lookup="companies"		menutype="normal"	applink="company"  />
				<psdi:textinput label="Model:"				gridrow="6" 	gridcol="4" 	mboattribute="modelnum"				mbosetid="reqLine"  	/>

				<psdi:textinput label="Storeroom:"				gridrow="2" 	gridcol="6" 	mboattribute="storeloc"				mbosetid="reqLine"  	lookup="storeroom"	menutype="normal"	applink="storeroom"  />
				<psdi:textinput label="GL Debit Account:"		gridrow="3" 	gridcol="6" 	mboattribute="gldebitacct"		mbosetid="reqLine"  	lookup="glnavigator"	displaytype="GLACCOUNT" />
				<psdi:textinput label="Commodity:"				gridrow="4" 	gridcol="6" 	mboattribute="classificationid"		mbosetid="reqLine"  	lookup="assetclass" />
				<psdi:checkbox 	label="Service?"				gridrow="5" 	gridcol="6" 	mboattribute="service"				mbosetid="reqLine"  	/>
				<psdi:checkbox 	label="Inspection Required?"	gridrow="6" 	gridcol="6" 	mboattribute="inspectionrequired"	mbosetid="reqLine" 		/>
				<psdi:checkbox	label="Distributed?"			gridrow="3" 	gridcol="8" 	mboattribute="isdistributed"		mbosetid="reqLine"		/>
			</psdi:grid>

			<psdi:grid id="lines_grid7" colwidths="960" buttons="6" vspacing="-1" gridpadding="10" buttonwidth="120,120,120,80,80,80">
				<psdi:button 		text="Attach Document" 			name="attachdoc" />
				<psdi:button 		text="Distribute Costs" 		name="distcosts" />
				<psdi:button 		text="Add to Favorites" 		name="addfavitem" />
				<psdi:tablebutton 	text="New Row" 				buttontype="new" />
				<psdi:tablebutton 	text="Done" 				buttontype="close" />
				<psdi:tablebutton 	text="Delete" 				buttontype="delete"/>
			</psdi:grid>
	</psdi:grid>

		</psdi:tabledetails>

	</psdi:table>


	<psdi:grid id="lines_buttongrid2" buttonwidth="125,125,125,80" form="mainForm">
		<psdi:button	text="Previous Step"	name="wizardprev" image="../../images/btn_calendar_previous.gif" />
		<psdi:button	text="Next Step"		name="wizardnext" image="../../images/btn_calendar_next.gif" default="true"/>
		<psdi:button 	text="Save as Draft" 		name="savedraft"/>
		<psdi:button 	text="Cancel" 			name="cancel"/>
	</psdi:grid>

	<input type="hidden" name="validateNewRow" value="true">

</psdi:grid>


<!-- end jsp\app\buyer\reqlines.jsp. -->
