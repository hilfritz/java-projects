<!-- begin jsp\common\lookup\mr.jsp-->
<%--
*************************************************************************************
Name: mr.jsp

Display a list of all material reqs

Copyright 2000 MRO Software, Inc.
*************************************************************************************
--%>

<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp" 
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>


<psdi:lookupmboset mboname="mr" />

<% 	
	if (Lookup.handleRequest(pageContext))
		return;
%>

<html>
<head>
	<!-- import the style sheet -->
	<link rel=stylesheet type="text/css" href="../../css/power.css">
	<title>MAXIMO - Select Material Requisition</title>
</head>

<body>

<psdi:dialogtitle title="Select Material Requisition" /> 

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post">

<%@ include file="searchbar.jsp" %>

<psdi:table id="MRlookupTbl" 
		mbosetid="lookup_mboSet"
		scope="session" 
		rowsperpage="20"
		tabletype="lookup"
		form="mainForm">

	<psdi:tablebody	norowmsg="No requisitions found."	enablefilter="open">
		<psdi:columndefinition description="Requisition" dataattribute="mrnum" />
		<psdi:columndefinition description="Description" dataattribute="description" />
	</psdi:tablebody>

	<psdi:grid id="Tblbuttons" buttons="1">
		<psdi:button text="Cancel" name="cancel"/> 
	</psdi:grid>	
	
</psdi:table>

</form>

</body>
</html>


<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\common\lookup\mr.jsp-->
