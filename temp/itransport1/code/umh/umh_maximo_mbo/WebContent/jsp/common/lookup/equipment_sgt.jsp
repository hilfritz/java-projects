<!-- begin jsp\common\lookup\equipment_sgt.jsp-->
<%--
*************************************************************************************
Name:	equipment_sgt.jsp

Display a list of all equipment

Copyright 2000 MRO Software, Inc. 
*************************************************************************************
--%>

<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp" 
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>

<psdi:lookupmboset mboname="equipment" 
		orderby="eqnum asc" />

<%
	if (Lookup.handleRequest(pageContext))
		return;
%>

<html>
<head>
	<!-- import the style sheet -->
	<link rel=stylesheet type="text/css" href="../../css/power.css">
	<title>MAXIMO - Select Equipment</title>
</head>

<body>

<psdi:dialogtitle title="Select Equipment" /> 

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post">

<%@ include file="searchbar.jsp" %>

<psdi:table id="EQlookupTbl"
		tabletype="lookup"  
		mbosetid="lookup_mboSet"
		scope="session" 
		rowsperpage="20"
		form="mainForm" apprestrictions="SITEID = 'SGT'">

	<psdi:tablebody	norowmsg="No equipment found."	enablefilter="open" returnattribute="eqnum">
		<psdi:columndefinition description="Equipment" 		dataattribute="eqnum" 		width="20%"/>
		<psdi:columndefinition description="MT Code" 		dataattribute="mt_code" 	width="10%"/>
		<psdi:columndefinition description="Description" 	dataattribute="description" width="50%"/>
		<psdi:columndefinition description="Location" 		dataattribute="location" 	width="20%"/>
	</psdi:tablebody>

	<psdi:grid id="Tblbuttons" buttons="1">
		<psdi:button text="Cancel" name="cancel"/> 
	</psdi:grid>	

</psdi:table>
		
</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\common\lookup\equipment_sgt.jsp-->