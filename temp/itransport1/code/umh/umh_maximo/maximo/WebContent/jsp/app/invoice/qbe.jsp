<!-- begin jsp\app\invoice\qbe.jsp. -->
<%--
*********************************************************************************************************
Name: find.jsp

This page is used to search by example for an invoice.  It is the main page of the invoice search.
Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>


<form name="mainForm" method="post" action="search.jsp">
<psdi:grid id="grid1" vspacing="-19" height="450" left="17" border="true" form="mainForm">
	<psdi:grid id="grid2" border="true" vspacing="-3" form="mainForm">

		<psdi:grid id="grid3" colwidths="125,90,230,130,120,100,154" form="mainForm"  height="255">
			<psdi:textinput label="Invoice:"			gridrow="1" gridcol="2"	mboattribute="invoicenum"	mbosetid="set"	query="true"/>
			<psdi:textinput title="Title Description" 	gridrow="1" gridcol="3"	mboattribute="description"	mbosetid="set"	query="true"	displaytype="DESCRIPTION"	title="Invoice Description"/>
			<psdi:textinput label="Status:"				gridrow="1" gridcol="5"	mboattribute="status" 		mbosetid="set"	query="true"	lookup="valuelist" />
			<psdi:textinput label="Type:"				gridrow="1" gridcol="7"	mboattribute="documenttype"		mbosetid="set"	query="true"	lookup="valuelist" />
		</psdi:grid>

		<psdi:grid id="grid4"  colwidths="125,105,120,100" form="mainForm" title="Invoice Details" top="42"  vspacing="10" border="true" height="135">

			<psdi:textinput label="Vendor Invoice:"		gridrow="1" gridcol="2"	mboattribute="vendorinvoicenum"	mbosetid="set"	query="true"/>
			<psdi:textinput label="Original Invoice:"	gridrow="1" gridcol="4"	mboattribute="originvoicenum"	mbosetid="set"	query="true"/>
			<psdi:textinput label="Entered By:"			gridrow="2" gridcol="2"	mboattribute="enterby"			mbosetid="set"	query="true"/>

			<psdi:textinput label="History?"			gridrow="2" gridcol="4"	mboattribute="historyflag"	mbosetid="set"	query="true"	displaytype="YORN" />

		</psdi:grid>


		<psdi:grid id="grid6" title="Invoice Line Details" left="441" top="42"  colwidths="123,110,130,156"  height="135" border="true"  vspacing="10" form="mainForm">
			<psdi:textinput label="Item:"				gridrow="1" gridcol="2" 	mbosetid="set" 		mboattribute="invoiceline.itemnum"  lookup="item"  menutype="item" 	applink="item" query="true" secondapplink="inventor"/>
			<psdi:textinput title="Item Description"	gridrow="1" gridcol="3" 	mbosetid="set" 		mboattribute="invoiceline.description"   displaytype="DESCRIPTION"    query="true" />
			<psdi:textinput label="Equipment:"			gridrow="2" gridcol="2" 	mbosetid="set" 		mboattribute="invoicecost.eqnum"	lookup="equipment" 	menutype="eqloc" 	applink="equipmnt"	query="true" />
			<psdi:textinput label="Work Order:"			gridrow="2" gridcol="4" 	mbosetid="set" 		mboattribute="invoicecost.refwo"		lookup="workorder"   menutype="normal" 	applink="wotrack"  query="true" />
			<psdi:textinput label="GL Debit Account:"	gridrow="3" gridcol="2" 	mbosetid="set" 		mboattribute="invoicecost.gldebitacct"		lookup="glnavigator"  query="true" />
			<psdi:textinput label="Location:"			gridrow="3" gridcol="4" 	mbosetid="set" 		mboattribute="invoicecost.location"  lookup="locations" 	menutype="eqloc" 	applink="location"  query="true" />
		</psdi:grid>
		
		<psdi:grid id="grid7" colwidths="110,130,10,120,158" form="mainForm"  top="150" border="true" height="130">
				<psdi:label text="From"			 			gridrow="1" gridcol="2"  align="center" style="bold"/>
				<psdi:label text="To"			 			gridrow="1" gridcol="4"  align="center" style="bold"/>
				<psdi:textinput label="Entered:"			gridrow="2" gridcol="2"			mbosetid="set"	mboattribute="enterdate" 	prepend=">="	query="true"	lookup="datelookup" displaytype="DATETIME" />
				<psdi:textinput label=""					gridrow="2" gridcol="4"			mbosetid="set"	mboattribute="enterdate"	prepend="<="	query="true"	lookup="datelookup" displaytype="DATETIME" />
				<psdi:textinput label="Modified:"			gridrow="3" gridcol="2"			mbosetid="set"	mboattribute="changedate"	prepend=">="	query="true"	lookup="datelookup" displaytype="DATETIME"  />
				<psdi:textinput label=""					gridrow="3" gridcol="4"			mbosetid="set"	mboattribute="changedate"	prepend="<="	query="true"	lookup="datelookup" displaytype="DATETIME"  />
				<psdi:textinput label="Invoiced:"			gridrow="4" gridcol="2"			mbosetid="set"	mboattribute="invoicedate"	prepend=">="	query="true"	lookup="datelookup"	displaytype="DATETIME" />
				<psdi:textinput label=""					gridrow="4" gridcol="4"			mbosetid="set"	mboattribute="invoicedate"	prepend="<="	query="true"	lookup="datelookup"	displaytype="DATETIME" />
				<psdi:textinput label="Paid:"				gridrow="5" gridcol="2"			mbosetid="set"	mboattribute="paiddate"		prepend=">="	query="true"	 lookup="datelookup"	displaytype="DATETIME" />
				<psdi:textinput label=""					gridrow="5" gridcol="4"			mbosetid="set"	mboattribute="paiddate"		prepend="<="	query="true"	 lookup="datelookup"	displaytype="DATETIME" />
		</psdi:grid>		
			
		<psdi:grid id="grid8"  colwidths="130,130" form="mainForm" title="Costs" left="441" top="150" vspacing="10" border="true" height="130">
				<psdi:textinput label="Total Tax:"			gridrow="1" gridcol="2"	mboattribute="totaltax1"		mbosetid="set"	query="true"/>
				<psdi:textinput label="Invoice Total:"		gridrow="2" gridcol="2"	mboattribute="totalcost"		mbosetid="set"	query="true"/>
				<psdi:textinput label="Total Base Cost:"	gridrow="3" gridcol="2"	mboattribute="basetotalcost"	mbosetid="set"	query="true"/>
		</psdi:grid>

		<psdi:grid id="grid5"  left="229" colwidths="105,155" form="mainForm" title="PO Details" top="150"  left="700" vspacing="10"  border="true" height="130">
			<psdi:textinput label="PO:"					gridrow="1" gridcol="2"		mbosetid="set"	query="true"	mboattribute="ponum"		lookup="po"		menutype="normal" applink="po"/>
			<psdi:textinput label="Receipts:"			gridrow="2" gridcol="2"		mbosetid="set"	query="true"	mboattribute="po.receipts"/>
			<psdi:textinput label="PO Total:"			gridrow="3" gridcol="2"		mbosetid="set"	query="true"	mboattribute="po.totalcost"/>
		</psdi:grid>


		<psdi:grid id="grid9" top="15" buttons="2" form="mainForm">
			<psdi:button text="Find" name="commonqueryfind" default="true"/>
			<psdi:button text="Clear" name="commonqueryclear"/>
		</psdi:grid>

		</psdi:grid>
	<%@ include file="../../common/system/querysave.jsp" %>
</psdi:grid>
</form>
<!-- end jsp\app\invoice\qbe.jsp. -->