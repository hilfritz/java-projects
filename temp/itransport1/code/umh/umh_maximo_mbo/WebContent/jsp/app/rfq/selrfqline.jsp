<!-- begin jsp\app\rfq\selrfqline.jsp   -->
<%--
*********************************************************************************************************
Name: selrfqline.jsp

Select RFQ Lines  Form.
This page is used to provide a list of rfq lines for a vendor.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="512kb" autoFlush="true" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.rfq.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>


<psdi:usembosetbean scope="sacontext" id="SelRFQLines" mboname="RFQLINE" classname="psdi.jsp.app.rfq.RFQLineBean"  actionset="true"/>

<psdi:handlerequest classname="psdi.jsp.app.rfq.SelRFQLineHandler" />


<html>
<head>
<title>MAXIMO - Request for Quotation - Select RFQ Lines</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<psdi:dialogtitle title="Select RFQ Lines" />

<%@ include file="../../common/system/menubar.jsp" %>
<br>
<%@ include file="../../common/lookup/searchselectallhelp.jsp" %>


<form name="mainForm" method="post" action="selrfqline.jsp">

<psdi:table id="selrfqlines_table"
	mbosetid="SelRFQLines"
	tabletype="multiselect"
	rowsperpage="200"
	form="mainForm">

	<psdi:grid id="buttongrid1" buttons="2" form="mainForm" >
		<psdi:button text="OK" 				name="addrfqlines" />
		<psdi:button text="Cancel"			name="cancel" />
	</psdi:grid>

	<psdi:tablebody norowmsg="No RFQ lines found." enablefilter="open" pageselectall="true">
			<psdi:columndefinition description="Line" dataattribute="rfqlinenum" sortable="true"  />
			<psdi:columndefinition description="Item" dataattribute="itemnum" sortable="true" />
			<psdi:columndefinition description="Description" dataattribute="description" sortable="true" />
			<psdi:columndefinition description="Storeroom" dataattribute="storeloc" sortable="true" />
			<psdi:columndefinition description="Quantity" dataattribute="orderqty" sortable="true"  />
			<psdi:columndefinition description="Order Unit" dataattribute="orderunit" sortable="true"  />
			<psdi:columndefinition description="Conversion" dataattribute="conversion" sortable="true"  />
			<psdi:columndefinition description="Location" dataattribute="location" sortable="true"  />
			<psdi:columndefinition description="GL Debit Account" dataattribute="gldebitacct" sortable="true"  />
			<psdi:columndefinition description="Required Date" dataattribute="reqdeliverydate" sortable="true"  />
	</psdi:tablebody>

	<psdi:grid id="grid2" buttons="2" form="mainForm" >
		<psdi:button text="OK" name="addrfqlines" default="true"/>
		<psdi:button text="Cancel" name="cancel" />
	</psdi:grid>

</psdi:table>
</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\app\rfq\selectrfqline.jsp   -->