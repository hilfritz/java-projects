<!-- begin jsp\app\inventor\issues.jsp.   -->
<%--
*********************************************************************************************************
Name: issues.jsp

Inventory Receipts tab.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm5" method="post" action="invtrans.jsp?tabletab=adjustments">

	<psdi:grid id="grid5" colwidths="980" border="true" left="17"	vspacing="-19"	form="mainForm5">
		<psdi:table id="matrectrans_table"
			mbosetid="INVTRANS"
			startrow="0"
			rowsperpage="18"
			form="mainForm5"
			tabletype="editablenodelete"
			width="962"
			vspacing="10">

		<psdi:tablebody norowmsg="No transactions found."	enablefilter="open">
			<psdi:columndefinition description="Type"  				dataattribute="TRANSTYPE"/>
			<psdi:columndefinition description="Transaction Date"	dataattribute="transdate"/>
			<psdi:columndefinition description="Quantity" 			dataattribute="quantity"/>
			<psdi:columndefinition description="Bin" 				dataattribute="binnum"/>
			<psdi:columndefinition description="Current Balance" 	dataattribute="curbal"/>
			<psdi:columndefinition description="Physical Count" 	dataattribute="physcnt"/>
			<psdi:columndefinition description="Old Cost" 			dataattribute="oldcost"/>
			<psdi:columndefinition description="New Cost" 			dataattribute="newcost"/>
			<psdi:columndefinition description="Lot" 				dataattribute="lotnum"/>
			<psdi:columndefinition description="Entered By"			dataattribute="ENTERBY"/>
		</psdi:tablebody>

			<psdi:tabledetails>

				<psdi:grid id="grid23" colwidths="162,150,160,130,160,200" form="mainForm4"  border="true">
					<psdi:textinput label="Transaction Type:"		gridrow="1" gridcol="2" title="Transaction Type"	mbosetid="INVTRANS"	mboattribute="transtype"	/>
					<psdi:textinput label="Transaction Date:"		gridrow="1" gridcol="4" title="Transaction Date"	mbosetid="INVTRANS"	mboattribute="transdate"		displaytype="DATETIME"/>
					<psdi:textinput label="Quantity:"				gridrow="1" gridcol="6" title="Quantity"			mbosetid="INVTRANS"	mboattribute="quantity"			displaytype="DEFAULT"/>

					<psdi:textinput label="Current Balance:"		gridrow="2"	gridcol="2" title="Current Balance"		mbosetid="INVTRANS"	mboattribute="curbal"			displaytype="DEFAULT"/>
					<psdi:textinput label="Old Cost:"				gridrow="2"	gridcol="4" title="Old Cost"			mbosetid="INVTRANS"	mboattribute="oldcost"			displaytype="DEFAULT"/>
					<psdi:textinput label="New Cost:"				gridrow="2"	gridcol="6" title="New Cost"			mbosetid="INVTRANS"	mboattribute="newcost"			displaytype="DEFAULT"/>

					<psdi:textinput label="Bin:"					gridrow="3"	gridcol="2" title="Bin"					mbosetid="INVTRANS"	mboattribute="binnum"			displaytype="DEFAULT"/>
					<psdi:textinput label="Lot:"					gridrow="3"	gridcol="4" title="Lot"					mbosetid="INVTRANS"	mboattribute="lotnum"			displaytype="DEFAULT"/>
					<psdi:textinput label="Physical Count:"			gridrow="3"	gridcol="6" title="Physical Count"		mbosetid="INVTRANS"	mboattribute="physcnt"			displaytype="DEFAULT"/>

					<psdi:textinput label="GL Debit Account:"  		gridrow="4"	gridcol="2" title="Gl Debit Account"	mbosetid="INVTRANS"	mboattribute="gldebitacct"		displaytype="GLACCOUNT"/>
					<psdi:textinput label="GL Credit Account:"  	gridrow="4"	gridcol="4" title="Credit GL Account"	mbosetid="INVTRANS"	mboattribute="glcreditacct"	 	displaytype="GLACCOUNT"/>

					<psdi:textinput label="Organization ID:"		gridrow="5" gridcol="2" title="Organization ID"		mbosetid="INVTRANS"	mboattribute="orgid"			displaytype="DEFAULT"/>
					<psdi:textinput label="Site ID:"				gridrow="5" gridcol="4" title="Site ID"				mbosetid="INVTRANS"	mboattribute="siteid"			displaytype="DEFAULT"/>

					<psdi:textinput label="Remarks:"				gridrow="6" gridcol="2" title="Remarks"				mbosetid="INVTRANS"	mboattribute="memo"				displaytype="DESCRIPTION"/>
					<psdi:textinput label="Entered By:"				gridrow="6" gridcol="6" title="Entered By"			mbosetid="INVTRANS"	mboattribute="ENTERBY"			displaytype="DEFAULT"/>
				</psdi:grid>


			</psdi:tabledetails>

	</psdi:table>

	<psdi:grid id="grid7" buttons="1" form="mainForm">
		<psdi:button text="OK" name="ok" default="true" />
	</psdi:grid>
</psdi:grid>

</form>
<!-- end jsp\app\inventor\issues.jsp.   -->
