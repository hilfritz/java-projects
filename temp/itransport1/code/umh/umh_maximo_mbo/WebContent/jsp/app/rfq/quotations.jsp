<!-- begin jsp\app\rfq\quotations.jsp.   -->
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

<!--  RFQ LINES bean -->
<psdi:usembosetbean scope="sacontext" id="RFQLines" mboname="RFQLINE" parentmbo="rec" relationship="RFQLINE" classname="psdi.jsp.beans.MboSetBean" />

<!--  RFQ Vendor bean -->
<psdi:usembosetbean scope="sacontext" id="RFQVendor" mboname="RFQVENDOR" parentmbo="rec" relationship="RFQVENDOR" classname="psdi.jsp.beans.MboSetBean" />

<!--  QUOTATION LINES  bean -->
<psdi:usembosetbean scope="sacontext" id="QuotationLine" mboname="QUOTATIONLINE" parentmbo="RFQVendor" relationship="QUOTATIONLINEVENDOR" classname="psdi.jsp.beans.MboSetBean" />

<psdi:usembosetbean scope="sacontext" id="QuotationLineItems" mboname="QUOTATIONLINE" parentmbo="RFQLines" relationship="QUOTATIONITEM" classname="psdi.jsp.beans.MboSetBean" />

<psdi:handlerequest classname="psdi.jsp.app.rfq.QuotationSaveHandler" />
<psdi:handlerequest classname="psdi.jsp.app.rfq.VendorHandler" />

<!-- Include handlers here -->
<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<html>

<head>
<title>MAXIMO - Request for Quotation - Quotations</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>

<form name="mainForm" method="post" action="quotations.jsp">

<psdi:grid id="grid1" colwidths="102,120,400,120,238"  border="true" vspacing="-10" left="15" form="mainForm">
		<!-- Row One -->
		<psdi:textinput label="RFQ:"			gridrow="1" gridcol="2"	mbosetid="rec"		mboattribute="rfqnum"/>
		<psdi:textinput title="RFQ Description:"	gridrow="1" gridcol="3"	mbosetid="rec"		mboattribute="description"		displaytype="DESCRIPTION"	lookup="longdesc" />
		<psdi:textinput label="Status:"			gridrow="1" gridcol="5"	mbosetid="rec" 		mboattribute="status"   />
	</psdi:grid>

		<psdi:tabgroup id="quotations" tabcount="2" type="table" param="tabletab" left="15">

			   <psdi:tab
					default="true"
					tabid="vendorquotations"
					text="Vendor"
					href="quotations.jsp?tabletab=vendorquotations" />

				<psdi:tab
					tabid="itemquotations"
					text="Item"
					href="quotations.jsp?tabletab=itemquotations" />
			</psdi:tabgroup>

<psdi:tabbody tabgroup="quotations" tabid="vendorquotations" include="vendorquotations.jsp" />
<psdi:tabbody tabgroup="quotations" tabid="itemquotations"   include="itemquotations.jsp" />
</form>


</body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\invoice\copypoline.jsp.   -->