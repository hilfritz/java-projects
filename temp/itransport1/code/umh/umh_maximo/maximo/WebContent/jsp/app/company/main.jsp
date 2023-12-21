<!-- begin jsp\app\company\main.jsp.   -->
<%--
*********************************************************************************************************
Name: main.jsp

Companies main page.
This page is used to

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.company.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>


<%--  set, rec, query, bookmarks, tempforkey beans --%>
<psdi:standardappsets mboname="COMPANIES" actionclass="psdi.jsp.app.company.Actions"/>

<!-- Include handlers here -->

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<html>

<head>
<title>MAXIMO - Companies - Company</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<!-- Include navbar here -->
<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>

<form name="mainForm" method="post" action="main.jsp">

<psdi:grid id="grid1" colwidths="135,100,95,105,105,90,100,70,80,90" form="mainForm" border="true" left="15" vspacing="-10">
		<psdi:textinput label="Company:"				gridrow="1" gridcol="2"				mbosetid="rec"		mboattribute="company"			displaytype="DEFAULT"	 	/>
		<psdi:textinput title="Company Description"		gridrow="1" gridcol="3"				mbosetid="rec"		mboattribute="name"				displaytype="DESCRIPTION"		lookup="longdesc"	 />
		<psdi:textinput label="Parent:"					gridrow="2" gridcol="2"				mbosetid="rec"		mboattribute="parentcompany"	displaytype="DEFAULT"		lookup="companies"	menutype="hier"		movetoresultset="rec"	movetoattribute="company"/>
		<psdi:textinput title="Parent Description"		gridrow="2" gridcol="3"				mbosetid="rec"		mboattribute="companychildren.name"				displaytype="DESCRIPTION"		lookup="longdesc"	readonly="true"  longdescreadonly="true"/>
		<psdi:checkbox label="Use Parent Remit To?"		gridrow="3" gridcol="2" 			mbosetid="rec"		mboattribute="useparentremitto"/>
		<psdi:textinput label="Customer #:"				gridrow="3" gridcol="4"				mbosetid="rec"		mboattribute="customernum"		displaytype="DEFAULT"/>
		<psdi:textinput label="Company Type:"			gridrow="3" gridcol="6"				mbosetid="rec"		mboattribute="type"				displaytype="DEFAULT"		lookup="valuelist"/>
		<psdi:textinput label="Home Page:"				gridrow="3" gridcol="8"				mbosetid="rec"		mboattribute="homepage"			displaytype="DEFAULT"/>
		<psdi:textinput label="DUNS #:"					gridrow="3" gridcol="10"			mbosetid="rec"		mboattribute="dunsnum"			displaytype="DEFAULT"/>
</psdi:grid>

<psdi:grid id="grid2" colwidths="135,140,165,165,165,200" form="mainForm" border="true" left="15" title="Purchasing Details" vspacing="-10">
		<psdi:textinput label="Currency:"				gridrow="1" gridcol="2"			mbosetid="rec"		mboattribute="currencycode"		displaytype="DEFAULT"		lookup="currency"/>
		<psdi:textinput label="Tax Code:"				gridrow="1" gridcol="4"			mbosetid="rec"		mboattribute="tax1code"			displaytype="DEFAULT"		lookup="taxcode"/>
		<psdi:textinput label="Registration #:"			gridrow="1" gridcol="6"			mbosetid="rec"		mboattribute="registration1"	displaytype="DEFAULT"/>
		<psdi:textinput label="Tax Exempt Code:"		gridrow="2" gridcol="2"			mbosetid="rec"		mboattribute="taxexemptcode"	displaytype="PRIORITYOP"	lookup="valuelist"/>
		<psdi:textinput label="Tax Exempt Number:"		gridrow="2" gridcol="4"			mbosetid="rec"		mboattribute="taxexemptnum"		displaytype="DEFAULT"/>
		<psdi:textinput label="Ship Via:"				gridrow="2" gridcol="6"			mbosetid="rec"		mboattribute="shipvia"			displaytype="DEFAULT"		lookup="valuelist"/>
		<psdi:textinput label="FOB Point:"				gridrow="3" gridcol="2"			mbosetid="rec"		mboattribute="fob"				displaytype="PHONE"/>
		<psdi:checkbox 	label="Disqualified Vendor?"	gridrow="3" gridcol="4"			mbosetid="rec"		mboattribute="disabled"	/>
		<psdi:textinput label="Freight Terms:"			gridrow="4" gridcol="2"			mbosetid="rec"		mboattribute="freightterms"		displaytype="DESCRIPTION"	lookup="longdesc"/>
</psdi:grid>

<psdi:grid id="grid3" colwidths="135,140,165,165,165,200" form="mainForm" border="true" left="15" title="Payment Details" vspacing="-10">
		<psdi:textinput label="Bank Name:"				gridrow="1" gridcol="2"			mbosetid="rec"		mboattribute="bankaccount"		displaytype="PHONE"/>
		<psdi:textinput label="Bank Ref #:"				gridrow="1" gridcol="4"			mbosetid="rec"		mboattribute="banknum"			displaytype="GLACCOUNT"/>
		<psdi:checkbox	label="Pay Tax to Vendor?"		gridrow="1" gridcol="6"			mbosetid="rec"		mboattribute="inclusive1"	/>
		<psdi:textinput label="Pay To:"					gridrow="2" gridcol="2"			mbosetid="rec"		mboattribute="payvendor"		displaytype="PHONE"/>
		<psdi:textinput label="Payment Terms:"			gridrow="2" gridcol="4"			mbosetid="rec"		mboattribute="paymentterms"		displaytype="GLACCOUNT"/>
		<psdi:checkbox 	label="Payment on Receipt?"		gridrow="2" gridcol="6"			mbosetid="rec"		mboattribute="payonreceipt"		/>
		<psdi:textinput label="RBNI:"					gridrow="3" gridcol="2"			mbosetid="rec"		mboattribute="rbniacc"			displaytype="GLACCOUNT"	lookup="glnavigator"/>
		<psdi:textinput label="Suspense:"				gridrow="3" gridcol="4"			mbosetid="rec"		mboattribute="apsuspenseacc"	displaytype="GLACCOUNT"	lookup="glnavigator"/>
		<psdi:textinput label="AP Control:"				gridrow="3" gridcol="6"			mbosetid="rec"		mboattribute="apcontrolacc"		displaytype="GLACCOUNT"	lookup="glnavigator"/>
</psdi:grid>

<psdi:grid id="grid4" colwidths="200,270,300,200" form="mainForm" border="true" left="15" title="E-Commerce Details" vspacing="-10">
		<psdi:checkbox label="E-Commerce Enabled?"							gridrow="1" gridcol="2"			mbosetid="rec"		mboattribute="ecommerceenabled"	/>
		<psdi:checkbox label="Punchout Enabled?"							gridrow="1" gridcol="4"			mbosetid="rec"		mboattribute="punchoutenabled"	/>
		<psdi:textinput label="E-Commerce Supplier ID:"						gridrow="2" gridcol="2"			mbosetid="rec"		mboattribute="mnetcompanyid"			displaytype="DESCRIPTION"/>
		<psdi:textinput label="Catalog Name:"								gridrow="2" gridcol="4"			mbosetid="rec"		mboattribute="catalogname"				displaytype="PHONE"/>
		<psdi:textinput	label="E-Commerce Supplier Location:"				gridrow="3" gridcol="2"			mbosetid="rec"		mboattribute="ecominterface"			displaytype="DESCRIPTION"	/>
		<psdi:checkbox 	label="Auto Approve Receipt on ASN?"				gridrow="3" gridcol="4"			mbosetid="rec"		mboattribute="autoreceiveonasn" />
		<psdi:textinput label="Default Warehouse:"							gridrow="4" gridcol="2"			mbosetid="rec"		mboattribute="defaultwarehouse"			displaytype="DESCRIPTION"/>
		<psdi:checkbox 	label="Vendor Sends Order Status?"					gridrow="5" gridcol="2"			mbosetid="rec"		mboattribute="vendorsendsstatus" />
		<psdi:checkbox 	label="Send Vendor Transaction on PO Cancel?"		gridrow="5" gridcol="4"			mbosetid="rec"		mboattribute="autosendpocancel" />
		<psdi:checkbox 	label="Vendor Sends ASN?"							gridrow="6" gridcol="2"			mbosetid="rec"		mboattribute="vendorsendsasn" />
		<psdi:checkbox 	label="Vendor Sends Invoice?"						gridrow="7" gridcol="2"			mbosetid="rec"		mboattribute="vendorsendsinv" />
		<psdi:checkbox 	label="Auto Approve Invoice?"						gridrow="7" gridcol="4"			mbosetid="rec"		mboattribute="autoapproveinv" />
</psdi:grid>

</form>
</body>
</html>
<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\app\company\main.jsp.   -->