<!-- begin jsp\common\lookup\poline.jsp-->
<%--
*************************************************************************************
Name:	poline.jsp

Display a list of polines.

Copyright 2000 MRO Software, Inc.
*************************************************************************************
--%>

<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp"
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>

<psdi:lookupmboset mboname="poline" />

<%
	if (Lookup.handleRequest(pageContext))
		return;
%>

<html>
<head>
	<!-- import the style sheet -->
	<link rel=stylesheet type="text/css" href="../../css/power.css">
	<title>MAXIMO - Select PO Line</title>
</head>

<body>

<psdi:dialogtitle title="Select PO Line" />

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post">

<%@ include file="searchbar.jsp" %>

<psdi:table id="POLinelookupTbl"
		mbosetid="lookup_mboSet"
		scope="session"
		rowsperpage="20"
		tabletype="lookup"
		form="mainForm">


		<psdi:tablebody norowmsg="No PO lines found." returnattribute="polinenum"	enablefilter="open">
			<psdi:columndefinition description="PO Line" dataattribute="polinenum"  width="20%" />
			<psdi:columndefinition description="Description" dataattribute="description" width="80%" />
		</psdi:tablebody>

	<psdi:grid id="Tblbuttons" buttons="1">
		<psdi:button text="Cancel" name="cancel"/>
	</psdi:grid>

</psdi:table>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\common\lookup\poline.jsp-->
