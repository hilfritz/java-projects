<!-- begin jsp\common\lookup\meter.jsp-->
<%--
*************************************************************************************
Name:	address.jsp

Display a list of all Addresses

Copyright 2000 MRO Software, Inc.
*************************************************************************************
--%>

<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp" 
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>

<psdi:lookupmboset mboname="METER" />

<% 
	if (Lookup.handleRequest(pageContext))
		return;
%>

<html>
<head>
	<!-- import the style sheet -->
	<link rel=stylesheet type="text/css" href="../../css/power.css">
	<title>MAXIMO - Select Meter</title>
</head>

<body>

<psdi:dialogtitle title="Select Meter" /> 

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post">

<%@ include file="searchbar.jsp" %>

<psdi:table id="meterlookupTbl"
  		mbosetid="lookup_mboSet"
		tabletype="lookup"
		scope="session" 
		rowsperpage="20"
		form="mainForm">

	<psdi:tablebody norowmsg="No meters found."		enablefilter="open">
		<psdi:columndefinition description="Meter Name" dataattribute="metername" width="20%"/>
		<psdi:columndefinition description="Description" dataattribute="description" width="60%"/>
		<psdi:columndefinition description="Type" dataattribute="metertype" width="20%"/>	
	</psdi:tablebody>

	<psdi:grid id="Tblbuttons" buttons="1">
		<psdi:button text="Cancel" name="cancel"/> 
	</psdi:grid>	

</psdi:table>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\common\lookup\meter.jsp-->