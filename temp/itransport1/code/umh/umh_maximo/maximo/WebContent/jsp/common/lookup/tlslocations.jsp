<!-- begin jsp\common\lookup\locations.jsp-->
<%--
*************************************************************************************
Name:	locations.jsp

Display a list of all locations

Copyright 2000 MRO Software, Inc.
*************************************************************************************
--%>

<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp" 
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>


<psdi:lookupmboset mboname="LOCATIONS" />

<% 
	if (Lookup.handleRequest(pageContext))
		return;
%>

<html>
<head>
	<!-- import the style sheet -->
	<link rel=stylesheet type="text/css" href="../../css/power.css">
	<title>	MAXIMO - Select Location</title>
</head>

<body>

<psdi:dialogtitle title="Select Region" /> 

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post">

<%@ include file="searchbar.jsp" %>

<psdi:table id="LOClookupTbl"
		tabletype="lookup" 
		mbosetid="lookup_mboSet"
		scope="session" 
		rowsperpage="20"
		form="mainForm" 
		orderby="location">
		
	<psdi:tablebody	norowmsg="No locations found."	enablefilter="open" >
		<psdi:columndefinition description="Region" 		dataattribute="location" 	width="20%"/>
		<psdi:columndefinition description="Description" 	dataattribute="description" width="40%"/>
		<psdi:columndefinition description="Priority" 		dataattribute="priority" 	width="20%"/>
		<psdi:columndefinition description="Type" 			dataattribute="loc_typ" 		width="10%"/>
		<psdi:columndefinition description="Disabled" 			dataattribute="disabled" 		width="10%"/>
	</psdi:tablebody>

	<psdi:grid id="Tblbuttons" buttons="1">
		<psdi:button text="Cancel" name="cancel"/> 
	</psdi:grid>	
	
</psdi:table>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\common\lookup\locations.jsp-->
