<!-- begin jsp\app\rfq\vendors.jsp.   -->
<%--
*********************************************************************************************************
Name: main.jsp

RFQ's Main Form.
This page is used to provide a list of the details, terems and conditions and ship to and reply to information for an rfq.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="512kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.rfq.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<!--  RFQ Vendor bean -->
<psdi:usembosetbean scope="sacontext" id="RFQVendor" mboname="RFQVENDOR" parentmbo="rec" relationship="RFQVENDOR" classname="psdi.jsp.beans.MboSetBean" />


<!-- Include handlers here -->
<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<html>

<head>
<title>MAXIMO - Request for Quotation - Vendors</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>
<form name="mainForm" method="post" action="vendors.jsp">
	<psdi:grid id="grid1" colwidths="102,120,400,120,238"  border="true" vspacing="-10" left="15" form="mainForm">
		<!-- Row One -->
		<psdi:textinput label="RFQ:"			gridrow="1" gridcol="2"	mbosetid="rec"		mboattribute="rfqnum"/>
		<psdi:textinput title="RFQ Description:"	gridrow="1" gridcol="3"	mbosetid="rec"		mboattribute="description"		displaytype="DESCRIPTION"	lookup="longdesc" />
		<psdi:textinput label="Status:"			gridrow="1" gridcol="5"	mbosetid="rec" 		mboattribute="status"   />
	</psdi:grid>

<!-- Vendor Table -->
<psdi:table id="rfqvendor_table"
	mbosetid="RFQVendor"
	tabletype="editable"
	rowsperpage="6"
	form="mainForm"
	title = "RFQ Vendors">

	<psdi:tablebody norowmsg="No vendors found." enablefilter="true">
			<psdi:columndefinition description="Vendor" dataattribute="vendor" sortable="true"  />
			<psdi:columndefinition description="Name" dataattribute="companies.name" sortable="false" />
			<psdi:columndefinition description="Contact" dataattribute="contact" sortable="true" />
			<psdi:columndefinition description="Phone" dataattribute="phone" sortable="true" />
			<psdi:columndefinition description="Fax" dataattribute="faxphone" sortable="true" />
			<psdi:columndefinition description="E-mail" dataattribute="email" sortable="true" />
	</psdi:tablebody>

<psdi:grid id="Tblbuttons1" buttons="1" form="mainForm">
	<psdi:tablebutton text="New Row" buttontype="new"/>
</psdi:grid>

	<psdi:tabledetails>
	<psdi:grid id="grid2a"  border="true" height="125" form="mainForm">
		<psdi:grid id="grid2b" height="125" left="1" form="mainForm" colwidths="977">
			<psdi:grid id="grid3"  colwidths="75,110,85,126,73"  top="10" border="false" form="mainForm" height="145">
				<psdi:textinput label="Vendor:"			gridrow="1" gridcol="2" mbosetid="RFQVendor"		mboattribute="vendor"  lookup="companies" menutype="normal" applink="company"	applinkkey="company" defaultfocus="true" />
				<psdi:textinput title="Vendor Name:"	gridrow="1" gridcol="3" mbosetid="RFQVendor"  		mboattribute="companies.name"	 displaytype="DESCRIPTION"  readonly="true" />
				<psdi:textinput label="Contact:"		gridrow="2" gridcol="2" mbosetid="RFQVendor"		mboattribute="contact"	lookup="compcontact"	/>
				<psdi:textinput label="Customer #:"		gridrow="2" gridcol="4" mbosetid="RFQVendor"		mboattribute="customernum"	 />
				<psdi:textinput label="Phone:"			gridrow="3" gridcol="2" mbosetid="RFQVendor"		mboattribute="phone" displaytype="PHONE" />
				<psdi:textinput label="Fax:"			gridrow="3" gridcol="4" mbosetid="RFQVendor"		mboattribute="faxphone" displaytype="PHONE" />
				<psdi:textinput label="E-mail:"			gridrow="4" gridcol="2" mbosetid="RFQVendor"		mboattribute="email"  displaytype="DESCRIPTION" sizeintable="40"/>
				<psdi:textinput label="Currency:"		gridrow="5" gridcol="2" mbosetid="RFQVendor"		mboattribute="currencycode" lookup="currency"	 />
				<psdi:checkbox  label="Pay Tax to Vendor?" gridrow="5" gridcol="5" mbosetid="RFQVendor"		mboattribute="inclusive1"	/>
			</psdi:grid>
			<psdi:grid id="grid4" left="468" colwidths="110,120,150,130"  top="10"  border="false" form="mainForm"  height="145">
				<psdi:textinput label="Ship Via:"			gridrow="1" gridcol="2" mbosetid="RFQVendor"		mboattribute="shipvia"  lookup="valuelist"/>
				<psdi:textinput label="FOB:"				gridrow="1" gridcol="4" mbosetid="RFQVendor"  		mboattribute="fob"	   />
				<psdi:textinput label="Payment Terms:"		gridrow="2" gridcol="2" mbosetid="RFQVendor"		mboattribute="paymentterms"	 />
				<psdi:textinput label="Freight Terms:"		gridrow="3" gridcol="2" mbosetid="RFQVendor"		mboattribute="freightterms"   displaytype="DESCRIPTION" lookup="longdesc" />
				<psdi:textinput label="Vendor Quote #:"		gridrow="5" gridcol="2" mbosetid="RFQVendor"		mboattribute="vendorquotenum"	/>
				<psdi:textinput label="Date of Vendor's Reply:" gridrow="5" gridcol="4" mbosetid="RFQVendor"		mboattribute="replieddate" displaytype="DATETIME" lookup="datelookup"	/>
			</psdi:grid>
		</psdi:grid>
			<psdi:grid id="TblButtons4" buttons="4" form="mainForm">
						<psdi:button text="Create PO" buttonlink="vendors.jsp?actions=rfqtopo"	name="rfqtopo"/>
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
<!-- end jsp\app\rfq\vendors.jsp.   -->