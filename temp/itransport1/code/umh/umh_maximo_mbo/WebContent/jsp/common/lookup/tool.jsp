<!-- begin jsp\common\lookup\tool.jsp-->
<%--
*************************************************************************************
Name:	tool.jsp

Display a list of all tools

Copyright 2000 MRO Software, Inc.
*************************************************************************************
--%>

<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp" 
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>

<psdi:lookupmboset mboname="tool" />

<% 
	if (Lookup.handleRequest(pageContext))
		return;
%>

<html>
<head>
	<!-- import the style sheet -->
	<link rel=stylesheet type="text/css" href="../../css/power.css">
	<title>MAXIMO - Select Tool</title>
</head>

<body>

<psdi:dialogtitle title="Select Tool" /> 

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post">

<%@ include file="searchbar.jsp" %>

<psdi:table id="toollookupTbl" 
		mbosetid="lookup_mboSet"
		scope="session" 
		rowsperpage="20"
		tabletype="lookup"
		form="mainForm" >

		<psdi:tablebody norowmsg="No tools found."	enablefilter="open">
			<psdi:columndefinition description="Tool" dataattribute="toolnum"  width="20%" />
			<psdi:columndefinition description="Description" dataattribute="description" width="80%" />
		</psdi:tablebody>

	<psdi:grid id="Tblbuttons" buttons="1">
		<psdi:button text="Cancel" name="cancel"/> 
	</psdi:grid>	

</psdi:table>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\common\lookup\tool.jsp-->
