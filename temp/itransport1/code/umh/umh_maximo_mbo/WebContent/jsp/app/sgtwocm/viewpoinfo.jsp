<!-- begin jsp\app\sgtwocm\viewpoinfo.jsp. -->
<%--
*********************************************************************************************************
Name: viewpoinfo.jsp
Author: Michele Nachshen

Correct comment needed here.

Copyright 2000 PSDI and MRO.com, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.wotrack.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>

<%@ include file="../../common/system/header.jsp" %>


<%--  View Received Services bean --%>
<psdi:usembosetbean scope="sacontext" id="RecServices" mboname="SERVRECTRANS" parentmbo="rec" relationship="SERVICES" classname="psdi.jsp.beans.MboSetBean" actionset="true"/>

<%--  View PO Information bean --%>
<psdi:usembosetbean scope="sacontext" id="POInfo" mboname="POLINE" parentmbo="rec" relationship="POLINE" classname="psdi.jsp.beans.MboSetBean" actionset="true"/>

<!-- Include handlers here -->
<psdi:handlerequest classname="psdi.jsp.app.wotrack.ViewPOInfoHandler" />

<html>

<head>
	<title>MAXIMO - Work Order Tracking -  View PO Information</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<psdi:dialogtitle title="View PO Information" />

<%@ include file="../../common/system/menubar.jsp" %>

<br>

<psdi:helpgrid id="help" cssclass="helpgrid">
	<table width="100%" align="center">
		<tr>
			<td width="3%" valign="top">
			<IMG border="0" SRC="../../images/icon_details.gif">
			</td>
			<td class="help" >
			<li>The first table displays all of the items currently on Purchase Orders for the current Work Order.</li>
			<li>The second table displays all of the Services that have been received for the current Work Order.</li>
			</td>
		</tr>
	</table>
</psdi:helpgrid>

<form name="mainForm" method="post" action="viewpoinfo.jsp">
<psdi:grid id="grid1" left="15" border="true" height="200" vspacing="-10">

<psdi:table id="poinfo_table"
		mbosetid="POInfo"
		scope="sacontext"
		startrow="0"
		rowsperpage="6"
		tabletype="dataonly"
		form="mainForm"
		title="Ordered Items">

		<psdi:tablebody norowmsg="No ordered items found." enablefilter="open" >
			<psdi:columndefinition description="Item"		 	dataattribute="itemnum"/>
			<psdi:columndefinition description="Description"	dataattribute="item.description" sortable="false" showfilterfield="true"/>
			<psdi:columndefinition description="Qty Ordered"	dataattribute="orderqty"/>
			<psdi:columndefinition description="Qty Received"	dataattribute="receivedqty"/>
			<psdi:columndefinition description="Required Date"	dataattribute="po.requireddate" sortable="false" showfilterfield="true"/>
			<psdi:columndefinition description="Vendor Date"	dataattribute="po.vendeliverydate" sortable="false" showfilterfield="true"/>
			<psdi:columndefinition description="PO"				dataattribute="po.ponum" sortable="false" showfilterfield="true"/>
			<psdi:columndefinition description="Vendor"			dataattribute="po.vendor" sortable="false" showfilterfield="true"/>
			<psdi:columndefinition description="PO Status"		dataattribute="po.status" sortable="false" showfilterfield="true"/>
		</psdi:tablebody>

</psdi:table>

		<psdi:grid id="grid2po" colwidths="120,840" form="mainForm" left="8"	border="true"  gridpadding="1">
			<psdi:label	text="PO Total Cost:" gridrow="1" gridcol="1" />
			<psdi:label style="promptleft" gridrow="1" gridcol="2" adjtop="1" text="<%= \"\" + (MXFormat.doubleToString(ViewPOInfoHandler.getPOTotal(pageContext),2)) %>" adjtop="0" />
		</psdi:grid>

</form>
<form name="mainForm2" method="post" action="viewpoinfo.jsp">

<psdi:table id="recser_table"
		mbosetid="RecServices"
		scope="sacontext"
		startrow="0"
		rowsperpage="6"
		tabletype="dataonly"
		form="mainForm2"
		title="Received Services">

		<psdi:tablebody norowmsg="No received services found." enablefilter="open" >
			<psdi:columndefinition description="Description"		 	dataattribute="description"/>
			<psdi:columndefinition description="Quantity"				dataattribute="quantity"/>
			<psdi:columndefinition description="Unit Cost"				dataattribute="unitcost"/>
			<psdi:columndefinition description="Line Cost"				dataattribute="linecost"/>
			<psdi:columndefinition description="PO"						dataattribute="ponum"/>
			<psdi:columndefinition description="PO Line"				dataattribute="polinenum"/>
			<psdi:columndefinition description="Claim #"				dataattribute="claimnum"/>
			<psdi:columndefinition description="Invoice"				dataattribute="invoicenum"/>
		</psdi:tablebody>

</psdi:table>

		<psdi:grid id="grid2s" colwidths="180,780" form="mainForm" left="8"	border="true"  gridpadding="1">
			<psdi:label	text="Received Services Total Cost:" gridrow="1" gridcol="1" />
			<psdi:label style="promptleft" gridrow="1" gridcol="2" adjtop="0" text="<%= \"\" + ( MXFormat.doubleToString(ViewPOInfoHandler.getServiceTotal(pageContext),2)) %>" adjtop="0" />
		</psdi:grid>

		<psdi:grid id="grid3" buttons="1" form="mainForm2">
			<psdi:button text="OK" name="ok" default="true" />
		</psdi:grid>
</psdi:grid>
</form>
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\sgtwocm\viewpoinfo.jsp. -->