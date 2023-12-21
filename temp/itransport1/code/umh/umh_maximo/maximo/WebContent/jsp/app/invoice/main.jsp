<!-- begin jsp\app\invoice\main.jsp.   -->
<%--
*********************************************************************************************************
Name: main.jsp

Invoices Main Form.


Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.invoice.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<%--  set, rec, query, bookmarks, tempforkey, & prefs beans --%>
<psdi:standardappsets mboname="INVOICE"  recordclass="psdi.jsp.beans.WFMboSetBean" actionclass="psdi.jsp.app.invoice.Actions"/>


<psdi:actionpopupslist actionslist="STATUS"/>

<psdi:usembosetbean id="invoiceline" parentmbo="rec" relationship="INVOICELINE" classname="psdi.jsp.app.invoice.InvoiceLineBean" orderby="invoicelinenum"/>


<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<html>

<head>
<title>MAXIMO - Invoices - Invoice</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>
<form name="mainForm" method="post" action="main.jsp">

<psdi:grid id="grid3" border="true" height="45" left="15" vspacing="-10" colwidths="140,100,302,100,130,100,108" form="mainForm">
		<psdi:textinput label="Invoice:"		gridrow="1" gridcol="2"	mboattribute="invoicenum"	mbosetid="rec" />
		<psdi:textinput title="description"		gridrow="1" gridcol="3"	mboattribute="description"	mbosetid="rec"		displaytype="DESCRIPTION"	lookup="longdesc" 	title="Invoice Description"/>
		<psdi:textinput label="Status:"			gridrow="1" gridcol="5"	mboattribute="status" 		mbosetid="rec"/>
		<psdi:checkbox  label="In Workflow?"	gridrow="1" gridcol="7"	mboattribute="wfactive" 	mbosetid="rec" readonly="true"/>
</psdi:grid>

<psdi:grid id="grid5" title="Invoice Details" left="15" top="132" colwidths="140,191" border="true" height="180"  form="mainForm">
		<psdi:textinput label="Type:"				gridrow="1" gridcol="2"	mboattribute="documenttype"		lookup="valuelist" mbosetid="rec"   />
		<psdi:textinput label="Original Invoice:"	gridrow="2" gridcol="2"	mboattribute="originvoicenum"	mbosetid="rec"/>
		<psdi:textinput label="Modified By:"		gridrow="3" gridcol="2"	mboattribute="changeby"			mbosetid="rec"/>
		<psdi:textinput label="Entered By:"			gridrow="4" gridcol="2"	mboattribute="enterby"			mbosetid="rec"/>
		<psdi:textinput label="Vendor Invoice:"		gridrow="5" gridcol="2"	mboattribute="vendorinvoicenum"	mbosetid="rec"/>
		<psdi:textinput label="Approval #:"			gridrow="6" gridcol="2"	mboattribute="approvalnum"		mbosetid="rec"/>
</psdi:grid>

<psdi:grid id="grid7" title="PO Details" top="132" left="345" border="true" height="180"  colwidths="175,156" form="mainForm">
		<psdi:textinput label="PO:"					gridrow="1" gridcol="2"		mbosetid="rec"	mboattribute="ponum"		lookup="po"		menutype="normal" applink="po"/>
		<psdi:textinput label="Buyer:"				gridrow="2" gridcol="2"		mbosetid="rec"	mboattribute="po.purchaseagent" readonly="true"	/>
		<psdi:textinput label="Receipts:"			gridrow="3" gridcol="2"		mbosetid="rec"	mboattribute="po.receipts"     readonly="true" />
		<psdi:textinput label="PO Total:"			gridrow="4" gridcol="2"		mbosetid="rec"	mboattribute="po.totalcost"    readonly="true"/>
		<psdi:textinput label="Uninvoiced Total:"	gridrow="5" gridcol="2"		mbosetid="rec"	mboattribute="uninvoicedtotal" readonly="true"/>
</psdi:grid>

<psdi:grid id="grid9"  title="Dates" top="132" left="675"  border="true" height="180"  colwidths="140,180" form="mainForm">
		<psdi:textinput label="Entered:"			gridrow="1" gridcol="2"	mboattribute="enterdate"		mbosetid="rec"		lookup="datelookup" displaytype="DATETIME" />
		<psdi:textinput label="Modified:"			gridrow="2" gridcol="2"	mboattribute="changedate"		mbosetid="rec"		lookup="datelookup" displaytype="DATETIME"  />
		<psdi:textinput label="Invoiced:"			gridrow="3" gridcol="2"	mboattribute="invoicedate"		mbosetid="rec"		lookup="datelookup"	displaytype="DATETIME" />
		<psdi:textinput label="Paid:"				gridrow="4" gridcol="2"	mboattribute="paiddate"			mbosetid="rec"	 	lookup="datelookup"	displaytype="DATETIME" />
</psdi:grid>


<psdi:grid id="grid10" colwidths="140,100,421" form="mainForm" title="Remit To" top="311" left="15" border="true" height="180" >
	<psdi:textinput label="Company:"			gridrow="1" gridcol="2"	mboattribute="vendor"			mbosetid="rec"		lookup="companies"		menutype="normal" applink="company"/>
	<psdi:textinput title="Company Description"	gridrow="1" gridcol="3"	mboattribute="coname"			mbosetid="rec"		mboattribute="companyname"	lookup="longdesc"	readonly="true"	displaytype="DESCRIPTION" longdescreadonly="true"	/>
</psdi:grid>

<psdi:grid id="grid14" colwidths="139,125,146,218" top="368" left="17" form="mainForm">
		<psdi:textinput label="Address:"			gridrow="1" gridcol="2"	mboattribute="remitaddress"		mbosetid="rec"		readonly="true"		displaytype="ADDRESS"	mboattribute="remitaddress1"/>
		<psdi:textinput label="Contact:"			gridrow="2" gridcol="2"	mboattribute="contact"			mbosetid="rec"		displaytype="PHONE" lookup="compcontact"/>
		<psdi:textinput label="Payment Terms:"		gridrow="2" gridcol="4"	mboattribute="paymentterms"		mbosetid="rec" displaytype="PHONE"/>
		<psdi:textinput label="Check Code:"			gridrow="3" gridcol="2"	mboattribute="checkcode"		mbosetid="rec"	displaytype="PHONE"	lookup="valuelist"/>
		<psdi:textinput label="Check Number:"		gridrow="3" gridcol="4"	mboattribute="checknum"			mbosetid="rec" displaytype="PHONE"/>
		<psdi:textinput label="Bank Name:"			gridrow="4" gridcol="2"	mboattribute="bankaccount"		mbosetid="rec" displaytype="PHONE"/>
		<psdi:textinput label="Bank Ref #:"			gridrow="4" gridcol="4"	mboattribute="banknum"			mbosetid="rec" displaytype="PHONE"/>
		<psdi:textinput label="Phone:"				gridrow="5" gridcol="2"	mboattribute="phone"			mbosetid="rec"		readonly="true"		displaytype="PHONE"	mboattribute="phone"/>
		<psdi:checkbox	label="Pay Tax to Vendor:"	gridrow="5" gridcol="4"	mboattribute="inclusive1"		mbosetid="rec" />
</psdi:grid>


<psdi:grid id="grid13" left="675"colwidths="168,152"  title="Costs" top="311" border="true" height="180" form="mainForm">
		<psdi:textinput label="Pretax Total:"		gridrow="1" gridcol="2"	mboattribute="pretaxtotalforui"		mbosetid="rec"/>
		<psdi:textinput label="Total Tax:"			gridrow="2" gridcol="2"	mboattribute="totaltax1forui"		mbosetid="rec"/>
		<psdi:textinput label="Invoice Total:"		gridrow="3" gridcol="2"	mboattribute="totalcostforui"		mbosetid="rec"/>
		<psdi:textinput label="Currency:"			gridrow="4" gridcol="2"	mboattribute="currencycode"		mbosetid="rec"		lookup="currency" />
		<psdi:textinput label="Total Base Cost:"	gridrow="5" gridcol="2"	mboattribute="basetotalcostforui"	mbosetid="rec"/>
</psdi:grid>

</form>


</body>
</html>
<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\app\invoice\main.jsp.   -->