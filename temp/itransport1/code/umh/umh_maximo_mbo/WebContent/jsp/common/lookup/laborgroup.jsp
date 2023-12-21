<!-- begin jsp\common\lookup\laborgroup.jsp-->
<%--
*************************************************************************************
Name:	laborgroup.jsp

Display a list of all labor groups

Copyright 2000 MRO Software, Inc.
*************************************************************************************
--%>

<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp"
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>


<psdi:lookupmboset mboname="WOASSIGNMNTQUEUE" />

<%
	if (Lookup.handleRequest(pageContext))
		return;
%>

<html>
<head>
	<!-- import the style sheet -->
	<link rel=stylesheet type="text/css" href="../../css/power.css">
	<title>MAXIMO - Select Labor Group</title>
</head>

<body>

<psdi:dialogtitle title="Select Labor Group" />

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post">

<%@ include file="searchbar.jsp" %>

<psdi:table id="LGrouplookupTbl"
		tabletype="lookup"
		mbosetid="lookup_mboSet"
		scope="session"
		rowsperpage="20"
		form="mainForm" >

	<psdi:tablebody	norowmsg="No labor groups found."	enablefilter="open">
		<psdi:columndefinition description="Labor Group" dataattribute="woassignmntqueueid" width="20%"/>
		<psdi:columndefinition description="Description" dataattribute="description" width="80%"/>
	</psdi:tablebody>

	<psdi:grid id="Tblbuttons" buttons="1">
		<psdi:button text="Cancel" name="cancel"/>
	</psdi:grid>

</psdi:table>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!--end jsp\common\lookup\laborgroup.jsp-->
