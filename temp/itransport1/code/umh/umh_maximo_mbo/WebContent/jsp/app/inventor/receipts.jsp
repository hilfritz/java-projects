<!-- begin jsp\app\inventor\receipts.jsp.   -->
<%--
*********************************************************************************************************
Name: receipts.jsp

Inventory Receipts tab.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>


<form name="mainForm3" method="post" action="invtrans.jsp?tabletab=receipts">

<psdi:grid id="grid3" colwidths="980" border="true" left="17"	vspacing="-19"	form="mainForm3">
		<psdi:table id="matrectrans"
			mbosetid="MATRECTRANS"
			startrow="0"
			rowsperpage="18"
			form="mainForm3"
			tabletype="editablenodelete"
			width="962"
			vspacing="10">

		<psdi:tablebody norowmsg="No transactions found."	enablefilter="open">
			<psdi:columndefinition description="Type"  				dataattribute="issuetype"/>
			<psdi:columndefinition description="Actual Date" 		dataattribute="actualdate"	width="100"/>
			<psdi:columndefinition description="Quantity" 			dataattribute="quantity"/>
			<psdi:columndefinition description="Loaded Cost"		dataattribute="loadedcost"/>
			<psdi:columndefinition description="From Location"		dataattribute="FROMSTORELOC"/>
			<psdi:columndefinition description="To Location"		dataattribute="tostoreloc"/>
			<psdi:columndefinition description="Invoice"			dataattribute="invoicenum"/>
			<psdi:columndefinition description="Unit Cost"			dataattribute="unitcost"/>
			<psdi:columndefinition description="Line Cost"			dataattribute="linecost"/>
			<psdi:columndefinition description="Actual Cost"		dataattribute="actualcost"/>
			<psdi:columndefinition description="Transaction Date"	dataattribute="transdate"/>
		</psdi:tablebody>

			<psdi:tabledetails>

				<psdi:grid id="grid23" colwidths="162,150,160,130,160,200" form="mainForm3"  border="true">
					<psdi:textinput label="Transaction Type:"		gridrow="1" gridcol="2" title="Transaction Type"	mbosetid="MATRECTRANS"	mboattribute="issuetype"	/>
					<psdi:textinput label="Actual Date:"			gridrow="1" gridcol="4" title="Actual Date"			mbosetid="MATRECTRANS"	mboattribute="actualdate"		displaytype="DATETIME"/>
					<psdi:textinput label="Transaction Date:"		gridrow="1" gridcol="6" title="Transaction Date"	mbosetid="MATRECTRANS"	mboattribute="transdate"		displaytype="DATETIME"/>

					<psdi:textinput label="Quantity:"				gridrow="2" gridcol="2" title="Quantity"			mbosetid="MATRECTRANS"	mboattribute="quantity"			displaytype="DEFAULT" sizeintable="8"/>
					<psdi:textinput label="From Location:"			gridrow="2" gridcol="4" title="From Location"		mbosetid="MATRECTRANS"	mboattribute="FROMSTORELOC"		displaytype="DEFAULT"/>
					<psdi:textinput label="To Location:"			gridrow="2" gridcol="6" title="To Location"			mbosetid="MATRECTRANS"	mboattribute="tostoreloc"		displaytype="DEFAULT"/>

					<psdi:textinput label="Work Order:"				gridrow="3" gridcol="2" title="Work Order"			mbosetid="MATRECTRANS"	mboattribute="wonum"			displaytype="DEFAULT"/>
					<psdi:textinput label="Equipment:"				gridrow="3" gridcol="4" title="Equipment"			mbosetid="MATRECTRANS"	mboattribute="eqnum"			displaytype="DEFAULT"/>
					<psdi:textinput label="PO:"						gridrow="3" gridcol="6" title="PO"					mbosetid="MATRECTRANS"	mboattribute="ponum"			displaytype="DEFAULT"/>

					<psdi:textinput label="Requisition:"			gridrow="4" gridcol="2" title="Loaded Cost"			mbosetid="MATRECTRANS"	mboattribute="MRNUM"			displaytype="DEFAULT"/>
					<psdi:textinput label="Requisition Line:"		gridrow="4" gridcol="4" title="Requisition Line"	mbosetid="MATRECTRANS"	mboattribute="MRLINENUM"		displaytype="DEFAULT"/>
					<psdi:textinput label="Invoice:"				gridrow="4" gridcol="6" title="Invoice"				mbosetid="MATRECTRANS"	mboattribute="invoicenum"		displaytype="DEFAULT"/>

					<psdi:textinput label="Loaded Cost:"			gridrow="5" gridcol="2" title="Loaded Cost"			mbosetid="MATRECTRANS"	mboattribute="loadedcost"		displaytype="DEFAULT"  sizeintable="8"/>
					<psdi:textinput label="Unit Cost:"				gridrow="5" gridcol="4" title="Unit Cost"			mbosetid="MATRECTRANS"	mboattribute="unitcost"			displaytype="DEFAULT"  sizeintable="8"/>
					<psdi:textinput label="Line Cost:"				gridrow="5" gridcol="6" title="Line Cost"			mbosetid="MATRECTRANS"	mboattribute="linecost"			displaytype="DEFAULT"  sizeintable="8"/>

					<psdi:textinput label="Actual Cost:"			gridrow="6" gridcol="2" title="Actual Cost"			mbosetid="MATRECTRANS"	mboattribute="actualcost"		displaytype="DEFAULT"  sizeintable="8"/>
					<psdi:textinput label="GL Debit Account:"  		gridrow="6"	gridcol="4" title="Gl Debit Account"	mbosetid="MATRECTRANS"	mboattribute="gldebitacct"		displaytype="GLACCOUNT"/>
					<psdi:textinput label="GL Credit Account:"  	gridrow="6"	gridcol="6" title="Credit GL Account"	mbosetid="MATRECTRANS"	mboattribute="glcreditacct"	 	displaytype="GLACCOUNT"/>

					<psdi:textinput label="Currency Code:"			gridrow="7" gridcol="2" title="Currency Code"		mbosetid="MATRECTRANS"	mboattribute="currencycode"		displaytype="DEFAULT"/>
					<psdi:textinput label="Currency Line Cost:"		gridrow="7" gridcol="4" title="Currency Line Cost"	mbosetid="MATRECTRANS"	mboattribute="currencylinecost"	displaytype="DEFAULT"/>
					<psdi:textinput label="Currency Unit Cost:"		gridrow="7" gridcol="6" title="Currency Unit Cost"	mbosetid="MATRECTRANS"	mboattribute="CURRENCYUNITCOST"	displaytype="DEFAULT"/>

					<psdi:textinput label="Exchange Rate:"			gridrow="8" gridcol="2" title="Exchange Rate"		mbosetid="MATRECTRANS"	mboattribute="exchangerate"		displaytype="DEFAULT"/>
					<psdi:textinput label="Conversion:"				gridrow="8" gridcol="4" title="Conversion"			mbosetid="MATRECTRANS"	mboattribute="conversion"		displaytype="DEFAULT"/>

					<psdi:textinput label="Manufacturer:"			gridrow="9"gridcol="2" title="Manufacturer"		mbosetid="MATRECTRANS"	mboattribute="Manufacturer"		displaytype="DEFAULT"/>
					<psdi:textinput label="Model:"					gridrow="9"gridcol="4" title="Model"				mbosetid="MATRECTRANS"	mboattribute="MODELNUM"			displaytype="DEFAULT"/>

					<psdi:textinput label="From Lot:"				gridrow="10"gridcol="2" title="From Lot"			mbosetid="MATRECTRANS"	mboattribute="fromlot"			displaytype="DEFAULT"/>
					<psdi:textinput label="To Lot:"					gridrow="10"gridcol="4" title="To Lot"				mbosetid="MATRECTRANS"	mboattribute="tolot"			displaytype="DEFAULT"/>

					<psdi:textinput label="From Bin:"				gridrow="11"gridcol="2" title="From Bin"			mbosetid="MATRECTRANS"	mboattribute="frombin"			displaytype="DEFAULT"/>
					<psdi:textinput label="To Bin:"					gridrow="11"gridcol="4" title="To Bin"				mbosetid="MATRECTRANS"	mboattribute="tobin"			displaytype="DEFAULT"/>

					<psdi:textinput label="Quantity Held:"  		gridrow="12"gridcol="2" title="Quantity Held"		mbosetid="MATRECTRANS"	mboattribute="qtyheld"			displaytype="DEFAULT"/>
					<psdi:textinput label="Quantity Received:"  	gridrow="12"gridcol="4" title="Quantity Received"	mbosetid="MATRECTRANS"	mboattribute="poline.receivedqty"	 	displaytype="DEFAULT"/>

					<psdi:textinput label="Organization ID:"		gridrow="13" gridcol="2" title="Organization ID"		mbosetid="MATRECTRANS"	mboattribute="orgid"			displaytype="DEFAULT"/>
					<psdi:textinput label="Site ID:"				gridrow="13" gridcol="4" title="Site ID"				mbosetid="MATRECTRANS"	mboattribute="siteid"			displaytype="DEFAULT"/>
					<psdi:textinput label="Entered By:"				gridrow="13" gridcol="6" title="Entered By"			mbosetid="MATRECTRANS"	mboattribute="ENTERBY"			displaytype="DEFAULT"/>

				</psdi:grid>

			</psdi:tabledetails>
	</psdi:table>

<psdi:grid id="grid10" buttons="1" form="mainForm">
	<psdi:button text="OK" name="ok" default="true" />
</psdi:grid>

</psdi:grid>

</form>
<!-- end jsp\app\inventor\receipts.jsp.   -->
