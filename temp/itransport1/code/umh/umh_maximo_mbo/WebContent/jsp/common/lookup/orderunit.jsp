<!-- begin jsp\common\lookup\orderunit.jsp-->
<%--
*************************************************************************************
Name:	orderunit.jsp

Display a list of all orderunits and their conversions

Copyright 2000 MRO Software, Inc.
*************************************************************************************
--%>

<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp" 
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>

<psdi:lookupmboset mboname="orderunit" />

<% 
	if (Lookup.handleRequest(pageContext))
		return;
%>

<html>
<head>
	<!-- import the style sheet -->
	<link rel=stylesheet type="text/css" href="../../css/power.css">
	<title>MAXIMO - Select Order/Issue Unit</title>
</head>

<body>

<psdi:dialogtitle title="Select Order/Issue Unit" /> 

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post">

<%@ include file="searchbar.jsp" %>

<psdi:table id="OUlookupTbl" 
		mbosetid="lookup_mboSet"
		scope="session" 
		rowsperpage="20"
		tabletype="lookup"
		form="mainForm">
		
		<psdi:tablebody norowmsg="No order units found."	enablefilter="open">
			<psdi:columndefinition description="Order Unit" dataattribute="orderunit"  width="20%" />
			<psdi:columndefinition description="Conversion" dataattribute="conversion" width="80%" />
		</psdi:tablebody>

	<psdi:grid id="Tblbuttons" buttons="1">
		<psdi:button text="Cancel" name="cancel"/> 
	</psdi:grid>	

</psdi:table>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\common\lookup\orderunit.jsp-->