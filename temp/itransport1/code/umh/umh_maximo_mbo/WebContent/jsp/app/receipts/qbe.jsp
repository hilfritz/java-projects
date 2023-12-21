<!-- begin jsp\app\receipts\qbe.jsp. -->
<%--
*********************************************************************************************************
Name: qbe.jsp


This page is used to search by example for a purchase order in receipts app.  It is the main page of the receipts search.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>


<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm" method="post" action="search.jsp">

<!-- Search Grid 1 -->
<psdi:grid id="grid1" vspacing="-19" left="17" height="470" border="true" form="mainForm">
	<psdi:grid id="grid2" border="true"  vspacing="-3" form="mainForm">

		<psdi:grid id="grid3" colwidths="110,100,300,100,110,110,128"  form="mainForm" height="295">
			<psdi:textinput label="PO:" gridrow="1" gridcol="2" mbosetid="set"	mboattribute="ponum" query="true" />
			<psdi:textinput title="PO Description"	gridrow="1" gridcol="3" mbosetid="set"	mboattribute="description" 	displaytype="DESCRIPTION"  query="true" />
			<psdi:textinput label="Status:" 		gridrow="1" gridcol="5" mbosetid="set"	mboattribute="status"	query="true" lookup="valuelist" />
			<psdi:textinput label="Type:" 			gridrow="1" gridcol="7" mbosetid="set"	mboattribute="potype"	query="true" lookup="valuelist"/>
			<psdi:textinput label="Company:"		gridrow="2" gridcol="2" mbosetid="set"  mboattribute="vendor"   		lookup="companies" menutype="normal" applink="company"  query="true"/>
			<psdi:textinput title="Vendor Name"		gridrow="2" gridcol="3"	mbosetid="set"  mboattribute="vendor.name"		displaytype="DESCRIPTION"  query="true" />
			<psdi:textinput label="Contact:"		gridrow="2" gridcol="5" mbosetid="set"		mboattribute="contact"		 query="true"/>
			<psdi:textinput label="Modified By:" 	gridrow="2" gridcol="7" mbosetid="set"	mboattribute="changeby"			query="true"/>
			<psdi:textinput label="Ship To:"		gridrow="3" gridcol="2"	mbosetid="set" 	mboattribute="shipto" 		lookup="address"  query="true"/>
			<psdi:textinput title="Ship To Name" 	gridrow="3" gridcol="3"	mbosetid="set"  mboattribute="shipto.description"	displaytype="DESCRIPTION"   query="true" />
			<psdi:textinput label="Customer #:"		gridrow="3" gridcol="5" mbosetid="set"		mboattribute="customernum"	displaytype="DATETIME"   query="true"/>
			<psdi:textinput label="Total Cost:"		gridrow="3" gridcol="7" mbosetid="set" 	mboattribute="totalcost"  query="true"	 />
			<psdi:textinput label="Bill To:"		gridrow="4" gridcol="2" mbosetid="set" 	mboattribute="billto" 	 	lookup="address" query="true"/>
			<psdi:textinput title="Bill To name"	gridrow="4" gridcol="3"	mbosetid="set"  mboattribute="billto.description"	displaytype="DESCRIPTION" query="true" />
			<psdi:textinput label="Buyer:" 			gridrow="4" gridcol="5" mbosetid="set"  mboattribute="purchaseagent" lookup="labor"	query="true" />
			<psdi:textinput label="Priority:" 		gridrow="4" gridcol="7" mbosetid="set"	mboattribute="priority"			query="true" />

			<psdi:grid id="grid4" colwidths="107,170,130,100,100,110,110,108" left="5" top="90" form="mainForm" >
				<psdi:textinput label="Vendor Status:"	gridrow="1" gridcol="2" mbosetid="set"	mboattribute="vendorstatus.status"	query="true"	 />
				<psdi:textinput label="E-Commerce Status:"	gridrow="1" gridcol="4" 		mbosetid="set"	mboattribute="mnetsent"	query="true"	 />
				<psdi:textinput label="Receipts:" 		gridrow="1" gridcol="6" mbosetid="set"	mboattribute="receipts"			query="true" lookup="valuelist" />
				<psdi:textinput label="Packing Slip:"	gridrow="1" gridcol="8"	mbosetid="set"	mboattribute="shipmentline.packingslipnum"	query="true"	 />
			</psdi:grid>
		</psdi:grid>


		<psdi:grid id="grid5" colwidths="110,100,50,135" border="true"   form="mainForm" top="135" height="180" >
			<psdi:label text="From"			 	gridrow="1" gridcol="2"  align="center" style="bold"/>
			<psdi:label text="To"			 	gridrow="1" gridcol="4"  align="center" style="bold"/>
			<psdi:textinput label="Ordered:"	gridrow="2" gridcol="2" mbosetid="set"	mboattribute="orderdate"	prepend=">="	displaytype="DATETIME"  	query="true"	lookup="datelookup" />
			<psdi:textinput label=""			gridrow="2" gridcol="4" mbosetid="set"	mboattribute="orderdate"	prepend="<="	displaytype="DATETIME"  	query="true"	lookup="datelookup" />
			<psdi:textinput label="Required:"	gridrow="3" gridcol="2" mbosetid="set"	mboattribute="requireddate"	prepend=">="	displaytype="DATETIME"  	query="true"	lookup="datelookup" />
			<psdi:textinput label=""			gridrow="3" gridcol="4" mbosetid="set"	mboattribute="requireddate"	prepend="<="	displaytype="DATETIME"  	query="true"	lookup="datelookup" />
			<psdi:textinput label="Follow Up:"	gridrow="4" gridcol="2" mbosetid="set"	mboattribute="followupdate"	prepend=">="	displaytype="DATETIME"  	query="true"	lookup="datelookup" />
			<psdi:textinput label=""			gridrow="4" gridcol="4" mbosetid="set"	mboattribute="statusdate"	prepend="<="	displaytype="DATETIME"  	query="true"	lookup="datelookup" />
			<psdi:textinput label="Vendor:"		gridrow="5" gridcol="2" mbosetid="set"	mboattribute="vendor.name"	prepend=">="	displaytype="DATETIME"  	query="true"	lookup="datelookup" />
			<psdi:textinput label=""			gridrow="5" gridcol="4" mbosetid="set"	mboattribute="changedate"	prepend="<="	displaytype="DATETIME"  	query="true"	lookup="datelookup" />
			<psdi:textinput label="ECOM Status:"gridrow="6" gridcol="2"	mbosetid="set"	mboattribute="ecomstatusdate"	prepend=">="	displaytype="DATETIME"  	query="true"	lookup="datelookup" />
			<psdi:textinput label=""			gridrow="6" gridcol="4"	mbosetid="set"	mboattribute="ecomstatusdate"	prepend="<="	displaytype="DATETIME"  	query="true"	lookup="datelookup" />
			<psdi:textinput label="Original PO:"gridrow="7" gridcol="2" mbosetid="set"	mboattribute="originalponum"	query="true" />
		</psdi:grid>

		<psdi:grid id="grid6" colwidths="140,130,300"    form="mainForm" left="390" title="PO Line Details"  top="135" border="true" height="180">
			<psdi:textinput label="Item:"	gridrow="1" gridcol="2" 			mbosetid="set"	mboattribute="poline.itemnum"		lookup="item"  menutype="item" 	applink="item" query="true" 	secondapplink="inventor"/>
			<psdi:textinput title="Item Description" gridrow="1" gridcol="3"	mbosetid="set"  mboattribute="poline.description"	displaytype="DESCRIPTION" query="true"/>
		</psdi:grid>

		<psdi:grid id="grid7" colwidths="130,150,100,105"    form="mainForm"	 left="400"	  top="195" border="false">
			<psdi:textinput label="Manufacturer:"	gridrow="1" gridcol="2" mbosetid="set"	mboattribute="poline.manufacturer"		lookup="companies" menutype="normal" applink="company"    query="true"   />
			<psdi:textinput label="Model:"		gridrow="1" gridcol="4" mbosetid="set"	mboattribute="poline.modelnum"			query="true" />
			<psdi:textinput label="Category:"		gridrow="2" gridcol="2" mbosetid="set"	mboattribute="poline.category"			query="true"/>
			<psdi:textinput label="Catalog #:"		gridrow="2" gridcol="4" mbosetid="set"	mboattribute="poline.catalogcode"		query="true"/>
			<psdi:textinput label="Storeroom:"		gridrow="3" gridcol="2" mbosetid="set"	mboattribute="poline.storeloc"			lookup="storeroom" menutype="normal" applink="storeroom" 	query="true" />
			<psdi:textinput label="Work Order:"		gridrow="3" gridcol="4" mbosetid="set"	mboattribute="poline.refwo"				lookup="workorder"   menutype="normal" 	applink="wotrack"  query="true" />
			<psdi:textinput label="Equipment:"		gridrow="4" gridcol="2" mbosetid="set"	mboattribute="poline.eqnum"				lookup="equipment" 	menutype="eqloc" 	applink="equipmnt"	query="true" />
			<psdi:textinput label="Location:"		gridrow="4" gridcol="4" mbosetid="set"	mboattribute="poline.location"			lookup="locations" 	menutype="eqloc" 	applink="location"  query="true" />
			<psdi:textinput label="Agreement PO:"	gridrow="5" gridcol="2" mbosetid="set"	mboattribute="poline.agreementponum"	query="true" />
			<psdi:textinput label="Requisition:"	gridrow="5" gridcol="4" mbosetid="set"	mboattribute="poline.mrnum"				query="true" />
		</psdi:grid>

		<psdi:grid id="grid8" buttons="2" vspacing="-10"  form="mainForm">
			<psdi:button text="Find" name="commonqueryfind" default="true"/>
			<psdi:button text="Clear" name="commonqueryclear"/>
		</psdi:grid>

	</psdi:grid>
	<%@ include file="../../common/system/querysave.jsp" %>

</psdi:grid>
</form>

<!-- end jsp\app\receipts\qbe.jsp. -->