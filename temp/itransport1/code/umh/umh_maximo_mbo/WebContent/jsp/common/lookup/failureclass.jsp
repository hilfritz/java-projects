<!-- begin jsp\common\lookup\failureclass.jsp-->
<%--
*************************************************************************************
Name:	failureclass.jsp


Display a list of all Failure Classes.

Copyright 2000 MRO Software, Inc.
*************************************************************************************
--%>

<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp" 
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>

<psdi:lookupmboset mboname="failurecode" /> 

<% 
	if (Lookup.handleRequest(pageContext))
		return;
%>

<html>
<head>
	<!-- import the style sheet -->
	<link rel=stylesheet type="text/css" href="../../css/power.css">
	<title>MAXIMO - Select Failure Class</title>
</head>

<body>

<psdi:dialogtitle title="Select Failure Class" /> 

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post">

<%@ include file="searchbar.jsp" %>

<psdi:table id="failclasslookupTbl"
		tabletype="lookup" 
		mbosetid="lookup_mboSet"
		scope="session" 
		rowsperpage="20"
		form="mainForm">
		
	<psdi:tablebody norowmsg="No failure classes found." returnattribute="failurecode"	enablefilter="open">
		<psdi:columndefinition description="Failure Class"	dataattribute="failurecode" width="20%"/>
		<psdi:columndefinition description="Description"	dataattribute="failurecode.description" width="80%" sortable="false"	showfilterfield="true"/>
	</psdi:tablebody>

	<psdi:grid id="Tblbuttons" buttons="1">
		<psdi:button text="Cancel" name="cancel"/> 
	</psdi:grid>	
	
</psdi:table>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\common\lookup\failureclass.jsp-->