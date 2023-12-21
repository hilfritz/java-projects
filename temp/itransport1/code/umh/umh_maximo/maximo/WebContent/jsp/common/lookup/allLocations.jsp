<!-- begin jsp\common\lookup\locations.jsp-->
<%--
*************************************************************************************
Name:	locations.jsp

Display a list of all locations

author:adji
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
	<title>	MAXIMO - Select Junction/Region/Division</title>
</head>

<body>

<psdi:dialogtitle title="Select Junction/Region/Division" /> 

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post">

<%@ include file="searchbar.jsp" %>

<psdi:table id="LOClookupTbl"
		tabletype="lookup" 
		mbosetid="lookup_mboSet"
		scope="session" 
		rowsperpage="20"
		form="mainForm" >
		
	<psdi:tablebody	norowmsg="No Junction/Region/Division found."	enablefilter="open">
		<psdi:columndefinition description="Junction/Region/Division" 		dataattribute="location" 	width="30%"/>
		<psdi:columndefinition description="Description" 	dataattribute="description" width="50%"/>
		<psdi:columndefinition description="Type" 			dataattribute="loc_typ" 		width="20%"/>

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
