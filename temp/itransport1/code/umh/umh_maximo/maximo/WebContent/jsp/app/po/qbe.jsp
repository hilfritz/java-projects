<!-- begin jsp\app\po\qbe.jsp. -->
<%--
*********************************************************************************************************
Name: qbe.jsp


This page is used to search by example for a purchase order .  It is the main page of the purchase orders search.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<br>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.mbo.* "%>

<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm" method="post" action="search.jsp">
<% 
	MboSetBean resultSetBean = (MboSetBean)saContext.getValue("set");
	MboSetRemote resultSet = resultSetBean.getMboSet();
	resultSet.setFlag(MboConstants.READONLY, true);

%>

<!-- Search Grid 1 -->
<psdi:grid id="grid1" vspacing="-19"  left="17" border="true" height="470" form="mainForm">

	<psdi:grid id="grid2" border="true" form="mainForm"vspacing="-3">

		<psdi:grid id="grid3"   colwidths="110,110,200,200,130,100,100"    form="mainForm"  height="290">
			<psdi:textinput label="Purchase Order:" gridrow="1" gridcol="2" mbosetid="set"			mboattribute="ponum" query="true" />
			<psdi:textinput	title="PO Description"	gridrow="1" gridcol="3" mbosetid="set"			mboattribute="description"	displaytype="DESCRIPTION"  query="true" />
			<psdi:textinput label="Status:" 		gridrow="1" gridcol="5" mbosetid="set"			mboattribute="status"  query="true" lookup="valuelist" />
			<psdi:textinput label="Contact:"		gridrow="1" gridcol="7" mbosetid="set"			mboattribute="contact"			query="true"/>
			<psdi:textinput label="Company:"		gridrow="2" gridcol="2" mbosetid="set"			mboattribute="vendor"   lookup="companies" menutype="normal" applink="company"  query="true"/>
			<psdi:textinput title="Vendor Name"		gridrow="2" gridcol="3"	mbosetid="set"			mboattribute="vendor.name"  displaytype="DESCRIPTION"   query="true" />
			<psdi:textinput label="Type:" 			gridrow="2" gridcol="5"		mbosetid="set"	mboattribute="potype"  query="true" lookup="valuelist"/>
			<psdi:textinput label="Customer #:"		gridrow="2" gridcol="7" mbosetid="set"			mboattribute="customernum"			query="true"/>
			<psdi:textinput label="Ship To:"		gridrow="3" gridcol="2" mbosetid="set"			mboattribute="shipto"  lookup="address"  query="true"/>
			<psdi:textinput title="Ship To Name"	gridrow="3" gridcol="3"	mbosetid="set"			mboattribute="shipto.description" 	 displaytype="DESCRIPTION"      query="true" />
			<psdi:textinput label="Priority:" 		gridrow="3" gridcol="5" 	mbosetid="set"	mboattribute="priority"			query="true" />
			<psdi:textinput label="History?"		gridrow="3" gridcol="7"		mbosetid="set"  mboattribute="historyflag"	query="true" displaytype="YORN" />

			<psdi:textinput label="Bill To:"		gridrow="4" gridcol="2" mbosetid="set"			mboattribute="billto"  lookup="address"  query="true"/>
			<psdi:textinput title="Bill To Name"	gridrow="4" gridcol="3"	mbosetid="set"			mboattribute="billto.description" 	  displaytype="DESCRIPTION"    query="true" />
			<psdi:textinput label="Original PO:" 	gridrow="4" gridcol="5" 	mbosetid="set"	mboattribute="originalponum"   	query="true"  />
			<psdi:textinput label="Total Cost:"		gridrow="4" gridcol="7" 	mbosetid="set" 	mboattribute="totalcost"  		query="true" />
		</psdi:grid>
	<!--PO DETAILS-->
			<psdi:grid id="grid4" top="110" colwidths="110,100,100,136"  border="true" height="84" form="mainForm">
				<psdi:textinput label="Modified By:" 	gridrow="1" gridcol="2" 	mbosetid="set"	mboattribute="changeby" 	query="true" />
				<psdi:textinput label="Private?" 	 	gridrow="1" gridcol="4" 	mbosetid="set"	mboattribute="private" 		query="true"	displaytype="PRIORITYOP"/>
				<psdi:textinput label="Buyer:" 			gridrow="2" gridcol="2" 	mbosetid="set"	mboattribute="purchaseagent"   lookup="labor"	query="true" />
				<psdi:textinput label="Receipts:" 		gridrow="2" gridcol="4" 	mbosetid="set"	mboattribute="receipts" 		query="true" lookup="valuelist" />
			</psdi:grid>

	<!--PO LINE DETAILS-->
			<psdi:grid id="grid5" top="110" colwidths="110,105,300" left="445" title="Line Details" border="true"  height="200"  form="mainForm" >
				<psdi:textinput label="Item:"					gridrow="1" gridcol="2" mbosetid="set"	mboattribute="poline.itemnum"		lookup="item" menutype="item" applink="item" query="true"	secondapplink="inventor"/>
				<psdi:textinput title="Item Description"		gridrow="1" gridcol="3"	mbosetid="set"  mboattribute="poline.description"	displaytype="DESCRIPTION"   query="true" />
			</psdi:grid>

			<psdi:grid id="grid6" colwidths="110,110,143,150"  left="446" top="170" form="mainForm">
				<psdi:textinput label="Manufacturer:"	gridrow="1" gridcol="2" mbosetid="set"	mboattribute="poline.manufacturer"	lookup="companies"  menutype="normal" applink="company" query="true" />
				<psdi:textinput label="Model:"		gridrow="1" gridcol="4" mbosetid="set"	mboattribute="poline.modelnum"		query="true" />
				<psdi:textinput label="Category:"		gridrow="2" gridcol="2" mbosetid="set"	mboattribute="poline.category"	lookup="valuelist"	query="true"/>
				<psdi:textinput label="Catalog #:"		gridrow="2" gridcol="4" mbosetid="set"	mboattribute="poline.catalogcode"	query="true"/>
				<psdi:textinput label="Storeroom:"		gridrow="3" gridcol="2" mbosetid="set"	mboattribute="poline.storeloc"		lookup="storeroom"  menutype="normal" applink="storeroom" query="true"/>
				<psdi:textinput label="Equipment:"		gridrow="3" gridcol="4" mbosetid="set"	mboattribute="poline.eqnum"			lookup="equipment"  menutype="eqloc" applink="equipmnt" query="true"/>
				<psdi:textinput label="Work Order:"		gridrow="4" gridcol="2" mbosetid="set"	mboattribute="poline.refwo"			lookup="workorder"  menutype="normal" applink="wotrack" query="true"/>
				<psdi:textinput label="Agreement PO:"	gridrow="4" gridcol="4" mbosetid="set"	mboattribute="poline.agreementponum"	query="true" />
				<psdi:textinput label="Location:"		gridrow="5" gridcol="2" mbosetid="set"	mboattribute="poline.location"		lookup="locations"  menutype="eqloc" applink="location" query="true"/>
				<psdi:textinput label="GL Debit Account:"	gridrow="5" gridcol="4" mbosetid="set"	mboattribute="poline.gldebitacct"	displaytype="GLACCOUNT"  lookup="glnavigator" query="true"/>
				<psdi:textinput label="Requisition:"		gridrow="6" gridcol="2" mbosetid="set"	mboattribute="poline.mrnum"			query="true" />
				<psdi:textinput label="GL Credit Account:"	gridrow="6" gridcol="4" mbosetid="set"	mboattribute="poline.glcreditacct"	displaytype="GLACCOUNT"  lookup="glnavigator" query="true"/>
			</psdi:grid>
	<!--DATES-->
			<psdi:grid id="grid7" top="170" colwidths="110,130,10,120,76" 	border="true" height="140"  form="mainForm" >
				<psdi:label text="From"			 	gridrow="1" gridcol="2"  align="center" style="bold"/>
				<psdi:label text="To"			 	gridrow="1" gridcol="4"  align="center" style="bold"/>

				<psdi:textinput label="Status:"		gridrow="2" gridcol="2" mbosetid="set"	mboattribute="statusdate"	prepend=">="	displaytype="DATETIME"  	query="true"	lookup="datelookup" />
				<psdi:textinput label="" title="Status:"		gridrow="2" gridcol="4" mbosetid="set"	mboattribute="statusdate"	prepend="<="	displaytype="DATETIME"  	query="true"	lookup="datelookup" />
				<psdi:textinput label="Modified:"	gridrow="3" gridcol="2" mbosetid="set"	mboattribute="changedate"	prepend=">="	displaytype="DATETIME"  	query="true"	lookup="datelookup" />
				<psdi:textinput label="" title="Modified:"	gridrow="3" gridcol="4" mbosetid="set"	mboattribute="changedate"	prepend="<="	displaytype="DATETIME"  	query="true"	lookup="datelookup" />
				<psdi:textinput label="Start:"		gridrow="4" gridcol="2" mbosetid="set"	mboattribute="startdate"	prepend=">="	displaytype="DATETIME"  	query="true"	lookup="datelookup" />
				<psdi:textinput label="" title="Start:"			gridrow="4" gridcol="4" mbosetid="set"	mboattribute="startdate"	prepend="<="	displaytype="DATETIME"  	query="true"	lookup="datelookup" />
				<psdi:textinput label="End:"		gridrow="5" gridcol="2" mbosetid="set"	mboattribute="enddate"		prepend=">="	displaytype="DATETIME"  	query="true"	lookup="datelookup" />
				<psdi:textinput label="" title="End:"		gridrow="5" gridcol="4" mbosetid="set"	mboattribute="enddate"		prepend="<="	displaytype="DATETIME"  	query="true"	lookup="datelookup" />
			</psdi:grid>

			<psdi:grid id="grid9" buttons="2" form="mainForm">
				<psdi:button text="Find" name="commonqueryfind" default="true"/>
				<psdi:button text="Clear" name="commonqueryclear"/>
			</psdi:grid>
	</psdi:grid>
	<%@ include file="../../common/system/querysave.jsp" %>

</psdi:grid>
</form>
<!-- end jsp\app\po\qbe.jsp. -->