<!-- begin jsp\common\lookup\po.jsp-->
<%--
*************************************************************************************
Name:	po.jsp

Display a list of all purchase orders.

Copyright 2000 MRO Software, Inc.
*************************************************************************************
--%>

<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp" 
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>

<psdi:lookupmboset mboname="po" />

<% 
	if (Lookup.handleRequest(pageContext))
		return;
%>

<html>
<head>
	<!-- import the style sheet -->
	<link rel=stylesheet type="text/css" href="../../css/power.css">
	<title>MAXIMO - Select Purchase Order</title>
</head>

<body>

<psdi:dialogtitle title="Select Purchase Order" /> 

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post">

<%@ include file="searchbar.jsp" %>

<psdi:table id="POlookupTbl" 
		mbosetid="lookup_mboSet"
		scope="session" 
		rowsperpage="20"
		tabletype="lookup"
		form="mainForm">


		<psdi:tablebody norowmsg="No purchase orders found."	enablefilter="open">
			<psdi:columndefinition description="Purchase Order" dataattribute="ponum"  width="15%" />
			<psdi:columndefinition description="Description" dataattribute="description" width="55%" />
			<psdi:columndefinition description="PO Status" dataattribute="status"  width="15%" />
			<psdi:columndefinition description="Receipt Status" dataattribute="receipts" width="15%" />
		</psdi:tablebody>

	<psdi:grid id="Tblbuttons" buttons="1">
		<psdi:button text="Cancel" name="cancel"/> 
	</psdi:grid>	

</psdi:table>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\common\lookup\po.jsp-->
