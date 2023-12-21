<!-- begin jsp\common\lookup\companies.jsp-->
<%--
*************************************************************************************
Name:	companies.jsp

Display a list of all vendors(companies)

Copyright 2000 MRO Software, Inc.
*************************************************************************************
--%>

<%@ page buffer="100kb" autoFlush="false" errorPage="../../common/system/error.jsp"
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>
<psdi:lookupmboset mboname="COMPANIES" />

<%
	if (Lookup.handleRequest(pageContext))
		return;
%>

<html>
<head>
	<!-- import the style sheet -->
	<link rel=stylesheet type="text/css" href="../../css/power.css">
	<title>MAXIMO - Select Company</title>
</head>

<body>

<psdi:dialogtitle title="Select Company" />

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post">

<%@ include file="searchbar.jsp" %>

<psdi:table id="COMPlookupTbl"
  		mbosetid="lookup_mboSet"
		tabletype="lookup"
		scope="session"
		rowsperpage="20"
		form="mainForm">

	<psdi:tablebody norowmsg="No companies found."	enablefilter="open">
		<psdi:columndefinition description="Company" dataattribute="company" width="20%"/>
		<psdi:columndefinition description="Name" dataattribute="name" width="50%"/>
		<psdi:columndefinition description="Contact Person" dataattribute="contact" width="30%"/>
	</psdi:tablebody>

	<psdi:grid id="Tblbuttons" buttons="1">
		<psdi:button text="Cancel" name="cancel"/>
	</psdi:grid>

</psdi:table>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\common\lookup\companies.jsp-->