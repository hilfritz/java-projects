<!-- begin jsp\common\lookup\entityList.jsp-->
<%--
*************************************************************************************
Name:	entityList.jsp

Display a list of all entityList

Copyright 2000 MRO Software, Inc.
*************************************************************************************
--%>

<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp" 
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>


<psdi:lookupmboset mboname="ENTITY" />

<% 
	if (Lookup.handleRequest(pageContext))
		return;
%>

<html>
<head>
	<!-- import the style sheet -->
	<link rel=stylesheet type="text/css" href="../../css/power.css">
	<title>	MAXIMO - Select Entity</title>
</head>

<body>

<psdi:dialogtitle title="Select Entity" /> 

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post">

<%@ include file="searchbar.jsp" %>

<psdi:table id="LOClookupTbl"
		tabletype="lookup" 
		mbosetid="lookup_mboSet"
		scope="session" 
		rowsperpage="20"
		form="mainForm" 
		orderby="ENTITYCODE">
		
	<psdi:tablebody	norowmsg="No Entity Code found."	enablefilter="open" >
		<psdi:columndefinition description="Entity Code" 		dataattribute="ENTITYCODE" 	width="20%"/>
		<psdi:columndefinition description="Description" 	dataattribute="description" />
		<psdi:columndefinition description="Entity Type" 		dataattribute="entity_type" 	width="20%"/>
		<psdi:columndefinition description="Entity Parent" 			dataattribute="parent" 		width="20%"/>
	</psdi:tablebody>

	<psdi:grid id="Tblbuttons" buttons="1">
		<psdi:button text="Cancel" name="cancel"/> 
	</psdi:grid>	
	
</psdi:table>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\common\lookup\entityList.jsp-->
