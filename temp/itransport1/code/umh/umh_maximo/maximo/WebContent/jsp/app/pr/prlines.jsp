<!-- begin jsp\app\pr\main.jsp.   -->
<%--
*********************************************************************************************************
Name: main.jsp

PRs Main Form.
This page is used to provide a list of the details, terems and conditions and ship to and reply to information for an PR.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.pr.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<html>

<head>
<title>MAXIMO - Purchase Requisitions - PR Lines</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<%@ include file="../../common/system/navbar.jsp" %>


<%@ include file="tabbar.jsp" %>

<form name="mainForm" method="post" action="prlines.jsp">

	<psdi:grid id="grid1" colwidths="102,100,320,80,120,100,158" form="mainForm" border="true"   left="15" vspacing="-10">
		<!-- Row One -->
		<psdi:textinput label="PR:"			gridrow="1" gridcol="2"		mbosetid="rec"	mboattribute="prnum" />
		<psdi:textinput title="PR Description:"	gridrow="1" gridcol="3"	mbosetid="rec"	mboattribute="description"	displaytype="DESCRIPTION"	lookup="longdesc" />
		<psdi:textinput label="Status:"			gridrow="1" gridcol="5"	mbosetid="rec"	mboattribute="status"    />
		<psdi:textinput label="Total Cost:"	gridrow="1" gridcol="7"		mbosetid="rec" 	mboattribute="totalcost"	readonly="true"  />
	</psdi:grid>

<!-- PR Lines Table -->
<psdi:table id="prlines_table"
	mbosetid="PRLines"
	mboname="PRLINE"
	parentmbo="rec"
	relationship="PRLINE"
	orderby="prlinenum"
	tabletype="editable"
	rowsperpage="6"
	form="mainForm"
	title = "PR Lines">

	<psdi:tablebody norowmsg="No PR lines found." enablefilter="true" >
			<psdi:columndefinition description="Line" dataattribute="prlinenum" sortable="true"  />
			<psdi:columndefinition description="Item" dataattribute="itemnum" sortable="true" />
			<psdi:columndefinition description="Description" dataattribute="description" sortable="true" />
			<psdi:columndefinition description="Quantity" dataattribute="orderqty" sortable="true"  />
			<psdi:columndefinition description="Order Unit" dataattribute="orderunit" sortable="true"  />
			<psdi:columndefinition description="Conversion" dataattribute="conversion" sortable="true"  />
			<psdi:columndefinition description="Unit Cost" dataattribute="unitcost" sortable="true"  />
			<psdi:columndefinition description="Line Cost" 		dataattribute="linecost" />
			<psdi:columndefinition description="Tax Code" 		dataattribute="tax1code"/>
			<psdi:columndefinition description="Tax" 			dataattribute="tax1"/>
			<psdi:columndefinition description="Distributed?"				dataattribute="isdistributed"/>
	</psdi:tablebody>

<psdi:grid id="Tblbuttons1" buttons="3" buttonwidth="120,120,80" form="mainForm" >
	<psdi:button text="Select Spare Parts" buttonlink="prlines.jsp?actions=seleqparts"	name="seleqparts"/>
	<psdi:button text="Vendor Items" buttonlink="prlines.jsp?actions=vendorlist"	name="vendorlist"/>
	<psdi:tablebutton text="New Row" buttontype="new"/>
</psdi:grid>

	<psdi:tabledetails>
		<psdi:grid id="3" border="true" form="mainForm">

			<psdi:grid id="grid4a" border="false" colwidths="100,50,133,120,280,130,100,47" form="mainForm" gridpadding="10" height="346">
				<psdi:textinput label="Line:"				gridrow="1" gridcol="2" mbosetid="PRLines"	mboattribute="prlinenum"	 sizeintable="5"/>
				<psdi:textinput label="Item:"				gridrow="1" gridcol="4" mbosetid="PRLines"	mboattribute="itemnum"		lookup="item" menutype="item" applink="item"	secondapplink="inventor" sizeintable="6" defaultfocus="true"/>
				<psdi:textinput  title="Item Description:"	gridrow="1" gridcol="5" mbosetid="PRLines"	mboattribute="description"	displaytype="DESCRIPTION" 	lookup="longdesc"  sizeintable="28"/>
				<psdi:textinput label="Model:"				gridrow="1" gridcol="7" mbosetid="PRLines"	mboattribute="modelnum"	 	/>
			</psdi:grid>

			<psdi:grid id="grid4b" border="false" top="46" left="1" colwidths="100,50,133,100,110,160,160,147" form="mainForm">
				<psdi:textinput label="Manufacturer:"		gridrow="1" gridcol="4" mbosetid="PRLines"	mboattribute="manufacturer" lookup="companies" menutype="normal" applink="company"	/>
				<psdi:checkbox  label="Service?"			gridrow="1" gridcol="8" mbosetid="PRLines"	mboattribute="service"		/>
				<psdi:textinput label="Category:"			gridrow="2" gridcol="4" mbosetid="PRLines"	mboattribute="category"	 	/>
				<psdi:textinput label="Catalog #:"			gridrow="2" gridcol="6" mbosetid="PRLines"	mboattribute="catalogcode"	/>
				<psdi:textinput label="Standard Service:"	gridrow="2" gridcol="8" mbosetid="PRLines"	mboattribute="schargecode"    lookup="schargecode"	/>
			</psdi:grid>

			<psdi:grid id="grid5" border="true" colwidths="100,120"  form="mainForm"   height="297" top="92">
				<psdi:textinput label="Storeroom:"		gridrow="1" gridcol="2" mbosetid="PRLines"		mboattribute="storeloc"	lookup="storeroom"  menutype="normal" applink="storeroom" />
				<psdi:textinput label="Quantity:"		gridrow="2" gridcol="2" mbosetid="PRLines"		mboattribute="orderqty"	 sizeintable="8"/>
				<psdi:textinput label="Order Unit:"		gridrow="3" gridcol="2" mbosetid="PRLines"		mboattribute="orderunit"	lookup="orderunit"    sizeintable="7"/>
				<psdi:textinput label="Conversion:"		gridrow="4" gridcol="2" mbosetid="PRLines"		mboattribute="conversion"	/>
				<psdi:textinput label="Unit Cost:"		gridrow="5" gridcol="2" mbosetid="PRLines"		mboattribute="unitcost"	 />
				<psdi:textinput label="Line Cost:"		gridrow="6" gridcol="2" mbosetid="PRLines"		mboattribute="linecost"	 />
				<psdi:textinput label="Tax Code:"		gridrow="7" gridcol="2" mbosetid="PRLines"		mboattribute="tax1code"	 lookup="taxcode" sizeintable="6"/>
				<psdi:textinput label="Tax Amount:"		gridrow="8" gridcol="2" mbosetid="PRLines"		mboattribute="tax1"	 sizeintable="4"/>
				<psdi:textinput label="Loaded Cost:"	gridrow="9" gridcol="2" mbosetid="PRLines"		mboattribute="loadedcost"	 />
			</psdi:grid>

			<psdi:grid id="grid6" border="true" colwidths="135,110"  form="mainForm"  gridpadding="10" top="92" left="219" height="125">
				<psdi:textinput label="Work Order:"		gridrow="1" gridcol="2" mbosetid="PRLines"		mboattribute="wonum"		lookup="workorder" menutype="normal"  applink="wotrack"  />
				<psdi:textinput label="WO Task ID:"		gridrow="2" gridcol="2" mbosetid="PRLines"		mboattribute="taskid"		lookup="wptask" />
				<psdi:textinput label="Location:"		gridrow="3" gridcol="2" mbosetid="PRLines"		mboattribute="location"		lookup="locations" menutype="eqloc"	applink="location"/>
				<psdi:textinput label="Equipment:"		gridrow="4" gridcol="2" mbosetid="PRLines"		mboattribute="eqnum"		lookup="equipment" menutype="eqloc"	applink="equipmnt"  />
				<psdi:textinput label="GL Debit Account:"	gridrow="5" gridcol="2" mbosetid="PRLines"	mboattribute="gldebitacct"	displaytype="GLACCOUNT"  lookup="glnavigator"   />
			</psdi:grid>

			<psdi:grid id="grid7" border="true" colwidths="135,40,140,40,100,62"  form="mainForm"  gridpadding="10" top="92" left="463" height="125">
				<psdi:checkbox	label="Receipt Required?"		gridrow="1" gridcol="2" mbosetid="PRLines"	mboattribute="receiptreqd"	 />
				<psdi:checkbox	label="Inspection Required?"	gridrow="1" gridcol="4" mbosetid="PRLines"	mboattribute="inspectionrequired" 	 />
				<psdi:checkbox	label="Distributed?"			gridrow="1" gridcol="6" mbosetid="PRLines"	mboattribute="isdistributed"/>
				<psdi:checkbox	label="Issue on Receipt?"		gridrow="2" gridcol="2" mbosetid="PRLines"	mboattribute="issue"	 />
				<psdi:checkbox	label="Charge To Store?"		gridrow="2" gridcol="4" mbosetid="PRLines"	mboattribute="chargestore"	 />
				<psdi:checkbox  label="Copy to RFQ?"			gridrow="2" gridcol="6" mbosetid="PRLines"	mboattribute="converttorfq"		/>
			</psdi:grid>

			<psdi:grid id="grid8" border="true" colwidths="135,110" form="mainForm"  left="219" top="216"	 height="173">
				<psdi:textinput label="Requisition Number:"	gridrow="1" gridcol="2" mbosetid="PRLines"		mboattribute="mrnum"  />
				<psdi:textinput label="Requisition Line:"	gridrow="2" gridcol="2" mbosetid="PRLines"		mboattribute="mrlinenum"	  />
				<psdi:textinput label="PO Number:"			gridrow="3" gridcol="2" mbosetid="PRLines"		mboattribute="ponum"	 menutype="normal" applink="po" />
				<psdi:textinput label="PO Line:"			gridrow="4" gridcol="2" mbosetid="PRLines"		mboattribute="polinenum"	  />
				<psdi:textinput label="RFQ:"				gridrow="5" gridcol="2" mbosetid="PRLines"		mboattribute="rfqnum"	menutype="normal" applink="rfq"  />
				<psdi:textinput label="RFQ Line:"			gridrow="6" gridcol="2" mbosetid="PRLines"		mboattribute="rfqlinenum"	  />
			</psdi:grid>

			<psdi:grid id="grid9" border="true" colwidths="110,130,120,157"  form="mainForm"   left="463" top="216" height="173">
				<psdi:textinput label="Agreement PO:"	gridrow="1" gridcol="2" mbosetid="PRLines"		mboattribute="agreementponum" />
				<psdi:textinput label="Agreement Type:"	gridrow="1" gridcol="4" mbosetid="PRLines"		mboattribute="agreementpotype" />
				<psdi:textinput label="Entered By:"		gridrow="2" gridcol="2" mbosetid="PRLines"		mboattribute="enterby"	  />
				<psdi:textinput label="Entered Date:"	gridrow="2" gridcol="4" mbosetid="PRLines"		mboattribute="enterdate"	displaytype="DATETIME" lookup="datelookup"   />
				<psdi:textinput label="Requested By:"	gridrow="3" gridcol="2" mbosetid="PRLines"		mboattribute="requestedby" />
				<psdi:textinput label="Required Date:"	gridrow="3" gridcol="4" mbosetid="PRLines"		mboattribute="reqdeliverydate" 	displaytype="DATETIME" lookup="datelookup"   />
				<psdi:textinput label="Vendor Date:"	gridrow="4" gridcol="4" mbosetid="PRLines"		mboattribute="vendeliverydate" 	displaytype="DATETIME" lookup="datelookup"   />
				<psdi:textinput label="Remarks:"		gridrow="5" gridcol="2" mbosetid="PRLines"		mboattribute="remark" displaytype="ADDRESS" lookup="longdesc"  />
			</psdi:grid>


			<psdi:grid id="TblButtons4"  buttons="5" buttonwidth="120,120,80,80,80" form="mainForm"  >
				<psdi:button text="View Agreements"  buttonlink="prlines.jsp?actions=viewagreements"	name="viewagreements"/>
				<psdi:button text="Distribute Costs" buttonlink="prlines.jsp?actions=distcosts"	name="distcosts"/>
				<psdi:tablebutton text="New Row" buttontype="new" default="true"/>
				<psdi:tablebutton text="Done" buttontype="close"/>
				<psdi:tablebutton text="Delete" buttontype="delete"/>
			</psdi:grid>

		</psdi:grid>

	</psdi:tabledetails>
</psdi:table>

</form>

<form name="DefaultForm" method="post" action="prlines.jsp">
<psdi:grid id="grid10" title="Default Table Data" colwidths="110,200,130,180,130,130,100" form="DefaultForm"  border="true" left="15" vspacing="-10">
			<psdi:textinput label="Work Order:"		gridrow="1" gridcol="2" mbosetid="PRLines"		mboattribute="wonum"		lookup="workorder" menutype="normal"  applink="wotrack"  defaultinput="true"/>
			<psdi:textinput label="Location:"		gridrow="1" gridcol="4" mbosetid="PRLines"		mboattribute="location"		lookup="locations" menutype="eqloc"	applink="location" defaultinput="true"/>
			<psdi:textinput label="Equipment:"		gridrow="1" gridcol="6" mbosetid="PRLines"		mboattribute="eqnum"		lookup="equipment" menutype="eqloc"	applink="equipmnt"  defaultinput="true"/>

			<psdi:textinput label="Storeroom:"		gridrow="2" gridcol="2" mbosetid="PRLines"		mboattribute="storeloc"	lookup="storeroom"  menutype="normal" applink="storeroom" defaultinput="true"/>
			<psdi:textinput label="Requested By:"	gridrow="2" gridcol="4" mbosetid="PRLines"		mboattribute="requestedby"  defaultinput="true"/>
			<psdi:textinput label="GL Debit Account:"	gridrow="2" gridcol="6" mbosetid="PRLines"		mboattribute="gldebitacct"	displaytype="GLACCOUNT"  lookup="glnavigator"    defaultinput="true"/>
</psdi:grid>
</form>


</body>
</html>
<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\app\rfq\main.jsp.   -->