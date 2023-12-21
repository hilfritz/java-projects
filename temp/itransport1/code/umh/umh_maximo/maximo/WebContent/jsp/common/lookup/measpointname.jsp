<!-- begin jsp\common\lookup\measpointname.jsp-->
<%--
*************************************************************************************
Name:	measpointname.jsp

Display a list of all measure pointname

Copyright 2000 MRO Software, Inc.
*************************************************************************************
--%>

<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp" 
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>

<psdi:lookupmboset mboname="measurepoint" />

<% 
	if (Lookup.handleRequest(pageContext))
		return;
%>

<html>
<head>
	<!-- import the style sheet -->
	<link rel=stylesheet type="text/css" href="../../css/power.css">
	<title>MAXIMO - Select Measurement Point </title>
</head>

<body>

<psdi:dialogtitle title="Select Measurement Point" /> 

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post">

<%@ include file="searchbar.jsp" %>

<psdi:table id="MPlookupTbl"
		tabletype="lookup"  
		mbosetid="lookup_mboSet"
		scope="session" 
		rowsperpage="20"
		form="mainForm">

	<psdi:tablebody	norowmsg="No measurement points found." returnattribute="pointname" 	enablefilter="open">
		<psdi:columndefinition description="Measurement Point" dataattribute="pointname" width="30%"/>
		<psdi:columndefinition description="Description" dataattribute="description" width="70%"/>
	</psdi:tablebody>

	<psdi:grid id="Tblbuttons" buttons="1">
		<psdi:button text="Cancel" name="cancel"/> 
	</psdi:grid>	

</psdi:table>
		
</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\common\lookup\measpointname.jsp-->