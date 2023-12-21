<!-- begin jsp\app\invissue\transferout.jsp.   -->
<%--
*********************************************************************************************************
Name: transferout.jsp

Invissue Transfer Out Form.  Issue.

Copyright 2000 MRO.com, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.invissue.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* , psdi.jsp.util.Util"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<html>

<head>
<title>MAXIMO - Issues And Transfers - Transfer Out</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>

<form name="mainForm" method="post" action="transferout.jsp?delayedValidation=mainForm">

<psdi:grid id="grid1"  border="true" left="15" vspacing="-10">
	<psdi:grid id="grid3" colwidths="150,100,300"  form="mainForm" >
		<psdi:textinput label="From Storeroom:"	gridrow="1" gridcol="2"	title="Storeroom"					mboattribute="location"					mbosetid="rec"	displaytype="DEFAULT"		 />
		<psdi:textinput 						gridrow="1" gridcol="3"	title="Storeroom Description"		mboattribute="description"				mbosetid="rec"	displaytype="DESCRIPTION"	lookup="longdesc"  longdescreadonly="true"	readonly="true"/>
	</psdi:grid>
</psdi:grid>

<psdi:table id="transferout_table"
	mbosetid="transferout"
	scope="sacontext"
	startrow="0"
	form="mainForm"
	rowsperpage="9"
	tabletype="editable"
	mboname="LOCATIONS"
	parentmbo="rec"
	relationship="MATRECTRANSOUT">

	<psdi:tablebody norowmsg="No records found.">
		<psdi:columndefinition description="Item"  				dataattribute="itemnum" 			/>
		<psdi:columndefinition description="Description"  		dataattribute="item.description" 	/>
		<psdi:columndefinition description="Quantity" 			dataattribute="receiptquantity" 	/>
		<psdi:columndefinition description="Line Cost"	 		dataattribute="linecost" 				/>
		<psdi:columndefinition description="From Bin" 			dataattribute="frombin" 	/>
		<psdi:columndefinition description="From Lot" 			dataattribute="fromlot" 	/>
		<psdi:columndefinition description="To Location" 		dataattribute="tostoreloc"  		/>
		<psdi:columndefinition description="To Site"   			dataattribute="newsite" 				/>
		<psdi:columndefinition description="To Bin"   			dataattribute="tobin" 				/>
		<psdi:columndefinition description="To Lot"		 		dataattribute="tolot" 				/>
		<psdi:columndefinition description="Rotating Equipment" dataattribute="eqnum" 				/>
	</psdi:tablebody>

	<psdi:grid id="Tblbuttons1" buttonwidth="150,150,80" form="mainForm">
		<psdi:button text="Select PO Items" 			name="return"  		buttonlink="transferout.jsp?actions=poord"/>
		<psdi:button text="Select Items for Transfer" 	name="transfer"    	buttonlink="transferout.jsp?actions=transfers"/>
		<psdi:tablebutton text="New Row" buttontype="new"	/>
	</psdi:grid>

	<psdi:tabledetails>
			<psdi:grid id="grid3" colwidths="162,150,140,230,128,170" form="mainForm" border="true"  gridpadding="10">

				<psdi:textinput label="Item:"					gridrow="1" gridcol="2" title="Item"				mbosetid="transferout"		mboattribute="itemnum"																					displaytype="DEFAULT"		 			lookup="item" 							menutype="item" 											applink="item"			 defaultfocus="true"	secondapplink="inventor" sizeintable="5"/>
				<psdi:textinput label="Description:"			gridrow="1" gridcol="4" title="Item Description"	mbosetid="transferout"		mboattribute="item.description"																	displaytype="DESCRIPTION"		lookup="longdesc" 			longdescreadonly="true" 			readonly="true" sizeintable="15"/>

				<psdi:textinput label="Quantity:"				gridrow="2" gridcol="2" title="Quantity"			mbosetid="transferout"		mboattribute="receiptquantity"													displaytype="DEFAULT"		 			 sizeintable="5"/>
				<psdi:textinput label="Issue Unit:"				gridrow="2" gridcol="4" title="Issue Unit"			mbosetid="transferout"		mboattribute="FROMINVENTORY.issueunit"					displaytype="DEFAULT"		 			/>

				<psdi:textinput label="Unit Cost:"  			gridrow="3" gridcol="2" title="Unit Cost"			mbosetid="transferout"		mboattribute="currencyunitcost"												displaytype="DEFAULT"		 			/>
				<psdi:textinput label="Line Cost:"				gridrow="3" gridcol="4" title="Line Cost"			mbosetid="transferout"		mboattribute="linecost"																				displaytype="DEFAULT"		 			/>

				<psdi:textinput label="Rotating Equipment:"		gridrow="4" gridcol="2" title="Rotating Equipment"	mbosetid="transferout"		mboattribute="eqnum"																							displaytype="DEFAULT"						lookup="equipment" 		menutype="eqloc" 					applink="equipmnt"	 />
				<psdi:textinput label="To Location:"			gridrow="4" gridcol="4" title="Location"			mbosetid="transferout"		mboattribute="tostoreloc"																		displaytype="DEFAULT"		 			lookup="storeroom" 							/>
				<psdi:textinput label="To Site:"				gridrow="4" gridcol="6" title="To Site"				mbosetid="transferout"		mboattribute="newsite"																		displaytype="DEFAULT"		 			lookup="site" 							/>

				<psdi:textinput label="From Bin:"			   	gridrow="5" gridcol="2" title="From Bin"	   		mbosetid="transferout"		mboattribute="frombin"																					displaytype="DEFAULT"		 			lookup="binnum" sizeintable="5"/>
				<psdi:textinput label="From Lot:"			 	gridrow="5" gridcol="4" title="From Lot"			mbosetid="transferout"		mboattribute="fromlot"																					displaytype="DEFAULT"		 			lookup="invballot"			 sizeintable="5"/>
				<psdi:textinput label="GL Credit Account:"  	gridrow="5" gridcol="6" title="Credit GL Account"	mbosetid="transferout"		mboattribute="glcreditacct"																displaytype="GLACCOUNT"				lookup="glnavigator" />

				<psdi:textinput label="To Bin:"					gridrow="6" gridcol="2" title="To Bin"				mbosetid="transferout"		mboattribute="tobin"																		displaytype="DEFAULT"		 			lookup="binnum"						 sizeintable="5"/>
				<psdi:textinput label="To Lot:"				 	gridrow="6" gridcol="4" title="To Lot"				mbosetid="transferout"		mboattribute="tolot"																		displaytype="DEFAULT"		 			lookup="invballot"						 sizeintable="5"/>
				<psdi:textinput label="GL Debit Account:"  		gridrow="6" gridcol="6" title="GL Debit Account"	mbosetid="transferout"		mboattribute="gldebitacct"																	displaytype="GLACCOUNT"				lookup="glnavigator" />

				<psdi:textinput label="Manufacturer Lot #:"		gridrow="7" gridcol="2" title="Manufacturer Lot #"	mbosetid="transferout"		mboattribute="invlot.mfglotnum"												displaytype="DEFAULT"		 			readonly="true"			/>
				<psdi:textinput label="PO:"  					gridrow="7" gridcol="4" title="Ponum"				mbosetid="transferout"		mboattribute="ponum"																		displaytype="DEFAULT" 					menutype="normal" 					applink="po"   dynamic="true"		readonly="true"/>
				<psdi:textinput label="PO Line:"  				gridrow="7" gridcol="6" title="Po Line"				mbosetid="transferout"		mboattribute="polinenum"												displaytype="DEFAULT" 					readonly="true"/>

				<psdi:textinput label="Issue To:"  				gridrow="8" gridcol="2" title="Issue To"			mbosetid="transferout"		mboattribute="issueto"																					displaytype="DEFAULT" 					lookup="labor"	applink="labor"	menutype="normal"/>
				<psdi:textinput label="Category:"		 		gridrow="8" gridcol="4" title="Category"			mbosetid="transferout"		mboattribute="frominventory.category"						displaytype="DEFAULT"		 			readonly="true"	/>
				<psdi:checkbox 	label="Outside?"			   	gridrow="8" gridcol="6" title="Outside"				mbosetid="transferout" 		mboattribute="outside"		 										 />

				<psdi:textinput label="Enter By:"   			gridrow="9" gridcol="2" title="Enter By"			mbosetid="transferout"		mboattribute="enterby"																					displaytype="DEFAULT"		 			/>
				<psdi:textinput label="Actual Date:"   			gridrow="9" gridcol="4" title="Actual Date"			mbosetid="transferout"		mboattribute="actualdate"																		displaytype="DATETIME"  			lookup="datelookup"/>
				<psdi:textinput label="Transaction Date:"  		gridrow="9" gridcol="6" title="Transaction Date"	mbosetid="transferout"		mboattribute="transdate"   																displaytype="DATETIME"  			lookup="datelookup" />

				<psdi:textinput label="Manufacturer:"			gridrow="10" gridcol="2" title="Manufacturer"		mbosetid="transferout"		mboattribute="FROMinventory.manufacturer"		displaytype="DEFAULT"						readonly="true"	 	/>
				<psdi:textinput label="Vendor:"					gridrow="10" gridcol="4" title="Vendor"				mbosetid="transferout"		mboattribute="FROMinventory.vendor"								displaytype="DEFAULT"		 			readonly="true"			/>

				<psdi:textinput label="Shelf Life:"	   			gridrow="11" gridcol="2" title="Shelf Life"			mbosetid="transferout"		mboattribute="invlot.shelflife"												displaytype="DEFAULT"		 			readonly="true"		/>
				<psdi:textinput label="Expiration Date:"		gridrow="11" gridcol="4" title="Expiration Date"	mbosetid="transferout"		mboattribute="invlot.useby"												displaytype="DEFAULT"		 			readonly="true"			lookup="datelookup"/>

				<psdi:textinput label="Remark:"  				gridrow="12" gridcol="2" title="Remark"				mbosetid="transferout"		mboattribute="remark"  	 																				displaytype="DESCRIPTION" 	/>

				<psdi:grid id="TblButtons2"	buttons="3" form="mainForm" top="270">
					<psdi:tablebutton text="New Row" 	buttontype="new"	default="true"/>
					<psdi:tablebutton text="Done" 		buttontype="close"/>
					<psdi:tablebutton text="Delete"		buttontype="delete"/>
				</psdi:grid>

			</psdi:grid>
      </psdi:tabledetails>
</psdi:table>
</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!--end jsp\app\invissue\transferout.jsp  -->

