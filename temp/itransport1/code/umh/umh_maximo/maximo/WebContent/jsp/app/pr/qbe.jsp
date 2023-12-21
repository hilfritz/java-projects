<!-- begin jsp\app\pr\qbe.jsp. -->
<%--
*********************************************************************************************************
Name: find.jsp

This page is used to search by example for a prs.  It is the main page of the pr search.
Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>



<form name="mainForm" method="post" action="search.jsp">

<!-- Search Grid 1 -->
<psdi:grid id="grid1"  vspacing="-19" left="17" border="true"  height="450" form="mainForm">
	<psdi:grid id="grid2"  vspacing="-3" border="true"  form="mainForm">
		<psdi:grid id="grid3"  colwidths="94,110,250,136,150,100,108"    form="mainForm" height="265">
			<psdi:textinput label="PR:"				gridrow="1" gridcol="2"	mbosetid="set"	mboattribute="prnum" query="true" />
			<psdi:textinput title="PR Description:"	gridrow="1" gridcol="3"	mbosetid="set"	mboattribute="description" displaytype="DESCRIPTION" query="true" />
			<psdi:textinput label="Status:"			gridrow="1" gridcol="5"	mbosetid="set"	mboattribute="status"  query="true"  lookup="valuelist"  />
			<psdi:textinput label="Requested By:"	gridrow="1" gridcol="7" mbosetid="set"  mboattribute="requestedby"   	query="true" />
			<psdi:textinput label="Company:"		gridrow="2" gridcol="2" mbosetid="set" 	mboattribute="vendor"    query="true" lookup="companies" menutype="normal" applink="company" />
			<psdi:textinput title="Company Name:"	gridrow="2" gridcol="3" mbosetid="set" 	mboattribute="companies.name"    displaytype="DESCRIPTION" query="true" />
			<psdi:textinput label="Contact:"		gridrow="2" gridcol="5" mbosetid="set"  mboattribute="contact" 			query="true" />
			<psdi:textinput label="Modified By:"	gridrow="2" gridcol="7" mbosetid="set" 	mboattribute="changeby"   		query="true" />
			<psdi:textinput label="Ship To:"		gridrow="3" gridcol="2" mbosetid="set" 	mboattribute="shipto"    query="true" lookup="address"/>
			<psdi:textinput title="Ship To Description:"			gridrow="3" gridcol="3" mbosetid="set" 	mboattribute="prshipto.description"   displaytype="DESCRIPTION" query="true" />
			<psdi:textinput label="Customer #:"		gridrow="3" gridcol="5" mbosetid="set" 	mboattribute="customernum" 			query="true" />
			<psdi:textinput label="Total Cost:"		gridrow="3" gridcol="7" mbosetid="set" 	mboattribute="PRLINE.linecost"	query="true" />
			<psdi:textinput label="Bill To:"		gridrow="4" gridcol="2" mbosetid="set"	mboattribute="billto"   query="true"   lookup="address"/>
			<psdi:textinput title="Bill To Description:" 		gridrow="4" gridcol="3" mbosetid="set" 	mboattribute="prbillto.description"   displaytype="DESCRIPTION"  query="true" />
			<psdi:textinput label="Supervisor:"		gridrow="4" gridcol="5" mbosetid="set" 	mboattribute="supervisor"     	query="true" lookup="labor" 	menutype="normal"	applink="labor"/>
			<psdi:textinput label="Priority:"		gridrow="4" gridcol="7" mbosetid="set" 	mboattribute="priority"     	query="true" displaytype="PRIORITYOP" />
		</psdi:grid>

		<!--Details Section-->
		<psdi:grid id="grid4" top="110" colwidths="90,130,140"  vspacing="10" height="175" border="true" form="mainForm">
			<psdi:label text="From"			 	gridrow="1" gridcol="2"  align="center" style="bold"/>
			<psdi:label text="To"			 	gridrow="1" gridcol="3"  align="center" style="bold"/>
			<psdi:textinput label="Status:"		gridrow="2" gridcol="2" mbosetid="set" 	mboattribute="statusdate"  		query="true" prepend=">="  displaytype="DATETIME" lookup="datelookup" 	/>
			<psdi:textinput title="Status:"		gridrow="2" gridcol="3" mbosetid="set"  mboattribute="statusdate" 	 	query="true"	prepend="<="	 displaytype="DATETIME" lookup="datelookup" />
			<psdi:textinput label="Requested:"	gridrow="3" gridcol="2" mbosetid="set" 	mboattribute="issuedate"  	query="true"	prepend=">="  	displaytype="DATETIME" lookup="datelookup" />
			<psdi:textinput title="Requested:"	gridrow="3" gridcol="3"	mbosetid="set" 	mboattribute="issuedate"   	 query="true" 	prepend="<="	displaytype="DATETIME" lookup="datelookup" />
			<psdi:textinput label="Required:"	gridrow="4" gridcol="2" mbosetid="set" 	mboattribute="requireddate"	  query="true"	prepend=">="  	displaytype="DATETIME" lookup="datelookup" />
			<psdi:textinput title="Required:"	gridrow="4" gridcol="3" mbosetid="set" 	mboattribute="requireddate" 	  query="true"   prepend="<="	displaytype="DATETIME" lookup="datelookup" />
			<psdi:textinput label="Modified:"	gridrow="5" gridcol="2" mbosetid="set" 	mboattribute="changedate"   query="true" prepend=">=" displaytype="DATETIME" lookup="datelookup" />
			<psdi:textinput title="Modified:"	gridrow="5" gridcol="3" mbosetid="set" 	mboattribute="changedate" 	  query="true" prepend="<=" displaytype="DATETIME" lookup="datelookup"  />
			<psdi:textinput label="History?"	gridrow="7" gridcol="2" mbosetid="set" 	mboattribute="historyflag"     	query="true" displaytype="YORN"/>
		</psdi:grid>

	<!--Line Details Section-->
		<psdi:grid id="grid5" title="Line Details" left="353" top="110"  colwidths="108,110,75,90,120,104"   vspacing="10" height="175" border="true" form="mainForm">
			<psdi:textinput label="Item:"				gridrow="1" gridcol="2" mbosetid="set" 	mboattribute="PRLINE.itemnum"  lookup="item"  menutype="item" 	applink="item" query="true" secondapplink="inventor"/>
			<psdi:textinput title="Item Description:"		gridrow="1" gridcol="3" mbosetid="set" 	mboattribute="PRLINE.description"   displaytype="DESCRIPTION"    query="true" />
			<psdi:textinput label="Manufacturer:"		gridrow="2" gridcol="2" mbosetid="set" 	mboattribute="PRLINE.manufacturer" lookup="companies" menutype="normal" applink="company"    query="true"  />
			<psdi:textinput label="Model:"			gridrow="2" gridcol="4" mbosetid="set" 	mboattribute="PRLINE.modelnum"   query="true"  />
			<psdi:textinput label="GL Debit Account:"	gridrow="2" gridcol="6" mbosetid="set" 	mboattribute="PRLINE.gldebitacct"		lookup="glnavigator"  query="true" />
			<psdi:textinput label="Category:"			gridrow="3" gridcol="2" mbosetid="set" 	mboattribute="PRLINE.category"    query="true" />
			<psdi:textinput label="Catalog #:"			gridrow="3" gridcol="4" mbosetid="set" 	mboattribute="PRLINE.catalogcode"   query="true"  />
			<psdi:textinput label="GL Credit Account:"	gridrow="3" gridcol="6" mbosetid="set" 	mboattribute="PRLINE.glcreditacct"		lookup="glnavigator"   query="true" />
			<psdi:textinput label="Storeroom:"			gridrow="4" gridcol="2" mbosetid="set" 	mboattribute="PRLINE.storeloc"	lookup="storeroom" menutype="normal" applink="storeroom" 	query="true" />
			<psdi:textinput label="RFQ:" 				gridrow="4" gridcol="4" mbosetid="set" 	mboattribute="PRLINE.rfqnum"     query="true" />
			<psdi:textinput label="Requisition:" 		gridrow="4" gridcol="6" mbosetid="set" 	mboattribute="PRLINE.mrnum"     query="true" />
			<psdi:textinput label="Work Order:"			gridrow="5" gridcol="2" mbosetid="set" 	mboattribute="PRLINE.refwo"		lookup="workorder"   menutype="normal" 	applink="wotrack"  query="true" />
			<psdi:textinput label="Equipment:"			gridrow="5" gridcol="4" mbosetid="set" 	mboattribute="PRLINE.eqnum"		lookup="equipment" 	menutype="eqloc" 	applink="equipmnt"	query="true" />
			<psdi:textinput label="PO:"			gridrow="5" gridcol="6" mbosetid="set" 	mboattribute="PRLINE.ponum"    query="true" />
			<psdi:textinput label="Agreement PO:"		gridrow="6" gridcol="2" mbosetid="set" 	mboattribute="PRLINE.agreementponum"     query="true" />
			<psdi:textinput label="Location:"			gridrow="6" gridcol="4" mbosetid="set" 	mboattribute="PRLINE.location"  lookup="locations" 	menutype="eqloc" 	applink="location"  query="true" />
		</psdi:grid>

		<psdi:grid id="grid8" buttons="2"  form="mainForm">
			<psdi:button text="Find" name="commonqueryfind" default="true"/>
			<psdi:button text="Clear" name="commonqueryclear"/>
		</psdi:grid>
	</psdi:grid>
	<%@ include file="../../common/system/querysave.jsp" %>

</psdi:grid>
</form>
<!-- end jsp\app\pr\qbe.jsp. -->