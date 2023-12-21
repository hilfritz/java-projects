<!-- begin jsp\app\po\invlines.jsp   -->
<%--
*********************************************************************************************************
Name: selrfqline.jsp

Select RFQ Lines  Form.
This page is used to provide a list of rfq lines for a vendor.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.po.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>

<%@ include file="../../common/system/header.jsp" %>


<psdi:handlerequest classname="psdi.jsp.app.po.ViewInvLinesHandler" />

<html>
<head>
<title>MAXIMO - Purchase Orders - View Invoice Lines</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<psdi:dialogtitle title="View Invoice Lines" />

<%@ include file="../../common/system/menubar.jsp" %>
<br>

<psdi:helpgrid id="help" cssclass="helpgrid">
	<table width="100%" align="center">
		<tr>    
			<td width="3%" valign="top">
			<IMG border="0" SRC="../../images/icon_details.gif">
			</td>
			<td class="help">
			<li>To refine your search, enter filter criteria for the column(s) and press <b>Enter</b>
			 or click <IMG border="0" SRC="../../images/qf_find.gif">.</li>
			</td>
		</tr>
	</table>			
</psdi:helpgrid>
<form name="mainForm" method="post" action="invlines.jsp">
<psdi:table id="invoicelines"
	mbosetid="invoiceline"
	mboname="INVOICE"
	parentmbo="rec"
	relationship="INVOICELINE"
	classname="psdi.jsp.app.invoice.InvoiceLineBean"
	actionset="true"
	rowsperpage="20"
	tabletype="list"
	form="mainForm">

	<psdi:tablebody norowmsg="No invoice lines found." enablefilter="open">
            <psdi:columntextinput description="PO Line" mboattribute="polinenum" displaytype="DEFAULT" readonly="true"/>
            <psdi:columntextinput description="Invoice" mboattribute="invoicenum" displaytype="DEFAULT" applinkkey="invoicenum" readonly="true" sortable="true"/>
            <psdi:columntextinput description="Invoice Line" mboattribute="invoicelinenum" displaytype="DEFAULT" readonly="true"/>
            <psdi:columntextinput description="Type" mboattribute="invoice.documenttype" displaytype="DEFAULT" readonly="true" sortable="false" showfilterfield="true"/>
            <psdi:columntextinput description="Vendor" mboattribute="vendor" displaytype="DEFAULT" readonly="true"/>
            <psdi:columntextinput description="Quantity" mboattribute="qtyforui" displaytype="DEFAULT" readonly="true" sortable="false"/>
            <psdi:columntextinput description="Order Unit" mboattribute="invoiceunit" displaytype="DEFAULT" readonly="true"/>
            <psdi:columntextinput description="Conversion" mboattribute="conversion" displaytype="DEFAULT" readonly="true"/>
            <psdi:columntextinput description="Unit Cost" mboattribute="unitcost" displaytype="DEFAULT" readonly="true"/>
            <psdi:columntextinput description="Line Cost" mboattribute="linecostforui" displaytype="DEFAULT" readonly="true" sortable="false" />
	</psdi:tablebody>
      <psdi:grid id="buttongrid1" buttons="1" form="mainForm">
            <psdi:button text="OK"	name="cancel" default="true" />
	</psdi:grid>
</psdi:table>
</form>
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\app\po\invlines.jsp   -->