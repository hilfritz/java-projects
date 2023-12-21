<!-- begin jsp\app\rfq\rfqlines.jsp.   -->
<%--
*********************************************************************************************************
Name: rfqlines.jsp

RFQLines Form.
This page is used to provide a list of the rfq lines and details

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.rfq.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>


<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<html>

<head>
<title>MAXIMO - Request for Quotation - RFQ Lines</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<%@ include file="../../common/system/navbar.jsp" %>


<%@ include file="tabbar.jsp" %>

<form name="mainForm" method="post" action="rfqlines.jsp">
	<psdi:grid id="grid1" colwidths="102,120,400,120,238"  border="true" vspacing="-10" left="15" form="mainForm">
		<!-- Row One -->
		<psdi:textinput label="RFQ:"			gridrow="1" gridcol="2"	mbosetid="rec"		mboattribute="rfqnum" />
		<psdi:textinput title="RFQ Description:"	gridrow="1" gridcol="3"	mbosetid="rec"		mboattribute="description"	displaytype="DESCRIPTION"	lookup="longdesc" />
		<psdi:textinput label="Status:"			gridrow="1" gridcol="5"	mbosetid="rec"		mboattribute="status"  />
	</psdi:grid>

<!-- RFQ Lines Table -->
<psdi:table id="rfqlines_table"
	mbosetid="RFQLines"
	mboname="RFQLINE"
	parentmbo="rec"
	relationship="RFQLINE"
	orderby="rfqlinenum"
	tabletype="editable"
	rowsperpage="16"
	title = "RFQ Lines"
	form="mainForm">

	<psdi:tablebody norowmsg="No RFQ lines found." enablefilter="true">
			<psdi:columndefinition description="Line" dataattribute="rfqlinenum" sortable="true"  />
			<psdi:columndefinition description="Item" dataattribute="itemnum" sortable="true"  />
			<psdi:columndefinition description="Description" dataattribute="description" sortable="true" />
			<psdi:columndefinition description="Storeroom" dataattribute="storeloc" sortable="true" />
			<psdi:columndefinition description="Quantity" dataattribute="orderqty" sortable="true"  />
			<psdi:columndefinition description="Order Unit" dataattribute="orderunit" sortable="true"  />
			<psdi:columndefinition description="Conversion" dataattribute="conversion" sortable="true"  />
			<psdi:columndefinition description="Work Order" dataattribute="refwo" sortable="true"  />
	</psdi:tablebody>

<psdi:grid id="Tblbuttons1" buttons="2" buttonwidth="120,80" form="mainForm">
	<psdi:button text="Select Spare Parts" buttonlink="rfqlines.jsp?actions=seleqparts"	name="seleqparts"/>
	<psdi:tablebutton text="New Row" buttontype="new"/>
</psdi:grid>

	<psdi:tabledetails >
		<psdi:grid id="grid2" border="true" gridpadding="10" >

			<psdi:grid id="grid3" border="false" colwidths="110,50,133,120,280,120,147" form="mainForm" gridpadding="10" height="320">
				<psdi:textinput label="Line:"				gridrow="1" gridcol="2" mbosetid="RFQLines"		mboattribute="rfqlinenum"/>
				<psdi:textinput label="Item:"				gridrow="1" gridcol="4" mbosetid="RFQLines"  	mboattribute="itemnum"	lookup="item" menutype="item" applink="item" secondapplink="inventor" defaultfocus="true"/>
				<psdi:textinput title="Item Description:"		gridrow="1" gridcol="5" mbosetid="RFQLines"		mboattribute="description" 		displaytype="DESCRIPTION" lookup="longdesc" />
				<psdi:textinput label="Model:"				gridrow="1" gridcol="7" mbosetid="RFQLines"		mboattribute="modelnum"		/>
			</psdi:grid>

			<psdi:grid id="grid3a" border="false" top="46" left="1" colwidths="110,50,133,120,280,120,146" form="mainForm">
				<psdi:textinput label="Manufacturer:"		gridrow="1" gridcol="4" mbosetid="RFQLines"		mboattribute="manufacturer"		lookup="companies" menutype="normal" applink="company"	/>
				<psdi:checkbox  label="Service?"			gridrow="1" gridcol="7" mbosetid="RFQLines"		mboattribute="service"		/>
				<psdi:textinput label="Category:"			gridrow="2" gridcol="4" mbosetid="RFQLines"		mboattribute="category"	 	/>
				<psdi:textinput label="Standard Service:"	gridrow="2" gridcol="7" mbosetid="RFQLines"		mboattribute="schargecode"	lookup="schargecode"/>
			</psdi:grid>

			<psdi:grid id="grid4" border="true" colwidths="110,110"  form="mainForm"   top="100" height="240">
				<psdi:textinput label="Storeroom:"			gridrow="1" gridcol="2" mbosetid="RFQLines"		mboattribute="storeloc"			lookup="storeroom" menutype="normal" applink="storeroom"	/>
				<psdi:textinput label="Quantity:"			gridrow="2" gridcol="2" mbosetid="RFQLines"		mboattribute="orderqty"	 sizeintable="7"/>
				<psdi:textinput label="Order Unit:"			gridrow="3" gridcol="2" mbosetid="RFQLines"		mboattribute="orderunit"		lookup="orderunit" sizeintable="7"/>
				<psdi:textinput label="Conversion:" 	gridrow="4" gridcol="2" 	mbosetid="RFQLines"		mboattribute="conversion"		/>
			</psdi:grid>

			<psdi:grid id="grid5" border="true" colwidths="125,110"  form="mainForm"  gridpadding="10" top="100" left="219" height="240">
				<psdi:textinput label="Work Order:"		gridrow="1" gridcol="2" mbosetid="RFQLines"		mboattribute="wonum" lookup="workorder" menutype="normal"  applink="wotrack"  />
				<psdi:textinput label="WO Task ID:"		gridrow="2" gridcol="2" mbosetid="RFQLines"		mboattribute="taskid" lookup="wptask"/>
				<psdi:textinput label="Location:"		gridrow="3" gridcol="2" mbosetid="RFQLines"		mboattribute="location" lookup="locations" menutype="eqloc"	applink="location" />
				<psdi:textinput label="Equipment:"		gridrow="4" gridcol="2" mbosetid="RFQLines"		mboattribute="eqnum"	lookup="equipment" menutype="eqloc"	applink="equipmnt"	/>
				<psdi:textinput label="GL Debit  Account:"	gridrow="5" gridcol="2" mbosetid="RFQLines"		mboattribute="gldebitacct"		lookup="glnavigator" />
				<psdi:textinput label="PO:"			gridrow="7" gridcol="2" mbosetid="RFQLines"		mboattribute="ponum"  menutype="normal" applink="po"	/>
				<psdi:textinput label="PO Line:"		gridrow="8" gridcol="2" mbosetid="RFQLines"		mboattribute="polinenum"	/>
				<psdi:textinput label="Requisition:"			gridrow="9" gridcol="2" mbosetid="RFQLines"		mboattribute="mrnum"	/>
				<psdi:textinput label="Requisition Line:"		gridrow="10" gridcol="2" mbosetid="RFQLines"		mboattribute="mrlinenum"	/>
			</psdi:grid>

			<psdi:grid id="grid6" border="true" colwidths="175,40,145,167"  form="mainForm"  gridpadding="10" top="100" left="453" height="75">
				<psdi:checkbox  label="Receipt Required?"	gridrow="1" gridcol="2" mbosetid="RFQLines"		mboattribute="receiptreqd"			/>
				<psdi:checkbox  label="Inspection Required?"	gridrow="1" gridcol="4" mbosetid="RFQLines"		mboattribute="inspectionrequired"		/>
				<psdi:checkbox  label="Issue on Receipt?"	gridrow="2" gridcol="2" mbosetid="RFQLines"		mboattribute="issue"		/>
				<psdi:checkbox  label="Charge to Store?"	gridrow="2" gridcol="4" mbosetid="RFQLines"		mboattribute="chargestore"			/>
			</psdi:grid>

			<psdi:grid id="grid7" border="true" colwidths="120,130,110,167"  form="mainForm"   left="453" top="174" height="166">
				<psdi:textinput label="Entered By:"		gridrow="1" gridcol="2" 	mbosetid="RFQLines"		mboattribute="enterby"	 />
				<psdi:textinput label="Entered Date:"		gridrow="1" gridcol="4" mbosetid="RFQLines"		mboattribute="enterdate" 		displaytype="DATETIME" 	lookup="datelookup"		/>
				<psdi:textinput label="Requested By:"		gridrow="2" gridcol="2" mbosetid="RFQLines"		mboattribute="requestedby"	  />
				<psdi:textinput label="Required Date:"		gridrow="2" gridcol="4" mbosetid="RFQLines"		mboattribute="reqdeliverydate"	displaytype="DATETIME"  lookup="datelookup"		/>
				<psdi:textinput label="Supervisor:"		gridrow="3" gridcol="2" 	mbosetid="RFQLines"		mboattribute="supervisor"	 lookup="labor" 	menutype="normal" 	applink="labor"   />
				<psdi:textinput label="Remarks:"			gridrow="4" gridcol="2" mbosetid="RFQLines"		mboattribute="remark" 			displaytype="DESCRIPTION"  lookup="longdesc"	 />
				<psdi:textinput label="Awarded Vendor:"		gridrow="5" gridcol="2" mbosetid="RFQLines"		mboattribute="vendor"	 />
				<psdi:textinput label="Awarded Date:"		gridrow="6" gridcol="2" mbosetid="RFQLines"		mboattribute="awarddate" 		displaytype="DATETIME" 	/>
			</psdi:grid>

			<psdi:grid id="TblButtons3"  buttons="3" form="mainForm">
				<psdi:tablebutton text="New Row" buttontype="new" default="true"/>
				<psdi:tablebutton text="Done" buttontype="close"/>
				<psdi:tablebutton text="Delete"		buttontype="delete"/>
			</psdi:grid>

		</psdi:grid>

	</psdi:tabledetails>
</psdi:table>
</form>

</body>
</html>
<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\app\rfq\main.jsp.   -->