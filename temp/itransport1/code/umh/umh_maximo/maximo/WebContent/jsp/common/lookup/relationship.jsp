<!-- begin jsp\common\lookup\DVLworkorderWO1.jsp-->

<%--
*************************************************************************************
Name:DVLworkorderWO1.jsp

Lookup for WORKORDER records.

Copyright 2000 MRO Software, Inc.
*************************************************************************************
--%>

<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp" 
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>

<psdi:usembosetbean	id="lookup_mboSet" scope="session" classname="psdi.jsp.beans.MboSetBean" orderby="NAME"/>

<% 
	if (Lookup.handleRequest(pageContext))
		return;
%>

<html>
<head>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
	<title>MAXIMO - RELATIONSHIPS</title>
</head>

<body>

<% String pagetitle="LOCATION"; %>

<%@ include file="../../common/system/menubar.jsp" %>

<form name="lookupForm" method="post">

<%@ include file="searchbar.jsp" %>

<psdi:table id="workorderlookupTbl" 
		mbosetid="lookup_mboSet"
		tabletype="lookup"  
		scope="session" 
		rowsperpage="20"
		form="lookupForm">

	<psdi:tablebody norowmsg="<br>No Values Found.<br><br>"returnattribute="NAME" >
	
		<psdi:columndefinition description="NAME" dataattribute="NAME" width="20%"/>
		<psdi:columndefinition description="PARENT" dataattribute="PARENT" width="20%"/>
		<psdi:columndefinition description="CHILD" dataattribute="CHILD" width="20%"/>
		<psdi:columndefinition description="WHERECLAUSE" dataattribute="WHERECLAUSE" width="40%"/>
		
	</psdi:tablebody>
	

	<psdi:grid id="Tblbuttons" buttons="1">
		<psdi:button text="Cancel" name="cancel"/> 
	</psdi:grid>	


</psdi:table>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\common\lookup\DVLworkorderWO1.jsp-->
