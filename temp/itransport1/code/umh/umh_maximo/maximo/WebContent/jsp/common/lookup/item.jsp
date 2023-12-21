<!-- begin jsp\common\lookup\item.jsp-->
<%--
*************************************************************************************
Name	:	item.jsp

Display a list of all items

Copyright 2000 MRO Software, Inc.
*************************************************************************************
--%>

<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp"
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>


<psdi:lookupmboset mboname="item" />

<%
	if (Lookup.handleRequest(pageContext))
		return;
%>

<html>
<head>
	<!-- import the style sheet -->
	<link rel=stylesheet type="text/css" href="../../css/power.css">
	<title>MAXIMO - Select Item</title>
</head>

<body>

<psdi:dialogtitle title="Select Item" />

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post">

<%@ include file="searchbar.jsp" %>

<psdi:table id="itemlookupTbl"
		tabletype="lookup"
		mbosetid="lookup_mboSet"
		scope="session"
		rowsperpage="20"
		form="mainForm">

	<psdi:tablebody	norowmsg="No items found."	enablefilter="open">
		<psdi:columndefinition description="Item" 			dataattribute="itemnum" 	width="20%"/>
		<psdi:columndefinition description="Description" 	dataattribute="description" width="60%"/>
		<psdi:columndefinition description="Stock Type" 	dataattribute="stocktype" 	width="20%"/>
	</psdi:tablebody>

	<psdi:grid id="Tblbuttons" buttons="1">
		<psdi:button text="Cancel" name="cancel"/>
	</psdi:grid>

</psdi:table>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\common\lookup\item.jsp-->
