<!-- begin jsp\app\inventor\issues.jsp.   -->
<%--
*********************************************************************************************************
Name: issues.jsp

Inventory Receipts tab.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm4" method="post" action="invtrans.jsp?tabletab=issues">
	<psdi:grid id="grid4" colwidths="980" border="true" left="17"	vspacing="-19"	form="mainForm4">
		<psdi:table id="matusetrans_table"
			mbosetid="MATUSETRANS"
			startrow="0"
			rowsperpage="18"
			form="mainForm4"
			tabletype="editablenodelete"
			width="962"
			vspacing="10">

		<psdi:tablebody norowmsg="No transactions found."	enablefilter="open">
			<psdi:columndefinition description="Type"  			dataattribute="issuetype"/>
			<psdi:columndefinition description="Actual Date" 	dataattribute="actualdate"/>
			<psdi:columndefinition description="Quantity" 		dataattribute="quantity"/>
			<psdi:columndefinition description="Line Cost"		dataattribute="linecost"/>
			<psdi:columndefinition description="Work Order"		dataattribute="refwo"/>
			<psdi:columndefinition description="Location"		dataattribute="location"/>
			<psdi:columndefinition description="Equipment"		dataattribute="eqnum"/>
			<psdi:columndefinition description="Unit Cost"		dataattribute="unitcost"/>
			<psdi:columndefinition description="Actual Cost"	dataattribute="actualcost"/>
			<psdi:columndefinition description="Entered By"			dataattribute="ENTERBY"/>
			<psdi:columndefinition description="Transaction Date"	dataattribute="transdate"/>
		</psdi:tablebody>
			<psdi:tabledetails>

				<psdi:grid id="grid23" colwidths="162,150,160,130,160,200" form="mainForm4"  border="true">
					<psdi:textinput label="Transaction Type:"		gridrow="1" gridcol="2" title="Transaction Type"	mbosetid="MATUSETRANS"	mboattribute="issuetype"	/>
					<psdi:textinput label="Actual Date:"			gridrow="1" gridcol="4" title="Actual Date"			mbosetid="MATUSETRANS"	mboattribute="actualdate"		displaytype="DATETIME"/>
					<psdi:textinput label="Transaction Date:"		gridrow="1" gridcol="6" title="Transaction Date"	mbosetid="MATUSETRANS"	mboattribute="transdate"		displaytype="DATETIME"/>

					<psdi:textinput label="Quantity:"				gridrow="2" gridcol="2" title="Quantity"			mbosetid="MATUSETRANS"	mboattribute="quantity"			displaytype="DEFAULT"/>
					<psdi:textinput label="From Location:"			gridrow="2" gridcol="4" title="From Location"		mbosetid="MATUSETRANS"	mboattribute="storeloc"		displaytype="DEFAULT"/>
					<psdi:textinput label="Issue To:"				gridrow="2" gridcol="6" title="Issue To"			mbosetid="MATUSETRANS"	mboattribute="issueto"		displaytype="DEFAULT"/>

					<psdi:textinput label="Work Order:"				gridrow="3" gridcol="2" title="Work Order"			mbosetid="MATUSETRANS"	mboattribute="refwo"			displaytype="DEFAULT"/>
					<psdi:textinput label="Equipment:"				gridrow="3" gridcol="4" title="Equipment"			mbosetid="MATUSETRANS"	mboattribute="eqnum"			displaytype="DEFAULT"/>
					<psdi:textinput label="PO:"						gridrow="3" gridcol="6" title="PO"					mbosetid="MATUSETRANS"	mboattribute="ponum"				displaytype="DEFAULT"/>

					<psdi:textinput label="Requisition:"			gridrow="4" gridcol="2" title="Loaded Cost"			mbosetid="MATUSETRANS"	mboattribute="MRNUM"			displaytype="DEFAULT"/>
					<psdi:textinput label="Requisition Line:"		gridrow="4" gridcol="4" title="Requisition Line"	mbosetid="MATUSETRANS"	mboattribute="MRLINENUM"		displaytype="DEFAULT"/>

					<psdi:textinput label="Unit Cost:"				gridrow="5" gridcol="4" title="Unit Cost"			mbosetid="MATUSETRANS"	mboattribute="unitcost"			displaytype="DEFAULT"/>
					<psdi:textinput label="Line Cost:"				gridrow="5" gridcol="6" title="Line Cost"			mbosetid="MATUSETRANS"	mboattribute="linecost"			displaytype="DEFAULT"/>
					<psdi:textinput label="Actual Cost:"			gridrow="5" gridcol="2" title="Actual Cost"			mbosetid="MATUSETRANS"	mboattribute="actualcost"		displaytype="DEFAULT"/>
					<psdi:textinput label="GL Debit Account:"  		gridrow="6"	gridcol="4" title="Gl Debit Account"	mbosetid="MATUSETRANS"	mboattribute="gldebitacct"		displaytype="GLACCOUNT"/>
					<psdi:textinput label="GL Credit Account:"  	gridrow="6"	gridcol="6" title="Credit GL Account"	mbosetid="MATUSETRANS"	mboattribute="glcreditacct"	 	displaytype="GLACCOUNT"/>

					<psdi:textinput label="Currency Code:"			gridrow="6" gridcol="2" title="Currency Code"		mbosetid="MATUSETRANS"	mboattribute="currencycode"		displaytype="DEFAULT"/>
					<psdi:textinput label="Currency Line Cost:"		gridrow="7" gridcol="4" title="Currency Line Cost"	mbosetid="MATUSETRANS"	mboattribute="currencylinecost"	displaytype="DEFAULT"/>
					<psdi:textinput label="Currency Unit Cost:"		gridrow="7" gridcol="6" title="Currency Unit Cost"	mbosetid="MATUSETRANS"	mboattribute="CURRENCYUNITCOST"	displaytype="DEFAULT"/>

					<psdi:textinput label="Exchange Rate:"			gridrow="7" gridcol="2" title="Exchange Rate"		mbosetid="MATUSETRANS"	mboattribute="exchangerate"		displaytype="DEFAULT"/>
					<psdi:textinput label="Conversion:"				gridrow="8" gridcol="4" title="Conversion"			mbosetid="MATUSETRANS"	mboattribute="conversion"		displaytype="DEFAULT"/>

					<psdi:textinput label="From Lot:"				gridrow="8"gridcol="2" title="From Lot"				mbosetid="MATUSETRANS"	mboattribute="lotnum"			displaytype="DEFAULT"/>
					<psdi:textinput label="From Bin:"				gridrow="9"gridcol="2" title="From Bin"				mbosetid="MATUSETRANS"	mboattribute="binnum"			displaytype="DEFAULT"/>

					<psdi:textinput label="Site ID:"				gridrow="9" gridcol="4" title="Site ID"				mbosetid="MATUSETRANS"	mboattribute="siteid"			displaytype="DEFAULT"/>
					<psdi:textinput label="Entered By:"				gridrow="9" gridcol="6" title="Entered By"			mbosetid="MATUSETRANS"	mboattribute="ENTERBY"			displaytype="DEFAULT"/>
					<psdi:textinput label="Current Balance:"  		gridrow="10"gridcol="2" title="Quantity Held"		mbosetid="MATUSETRANS"	mboattribute="curbal"			displaytype="DEFAULT"/>
					<psdi:textinput label="Organization ID:"		gridrow="10" gridcol="4" title="Organization ID"	mbosetid="MATUSETRANS"	mboattribute="orgid"			displaytype="DEFAULT"/>
				</psdi:grid>


			</psdi:tabledetails>

	</psdi:table>

	<psdi:grid id="grid8" buttons="1" form="mainForm4">
		<psdi:button text="OK" name="ok" default="true" />
	</psdi:grid>

</psdi:grid>

</form>
<!-- end jsp\app\inventor\issues.jsp.   -->
