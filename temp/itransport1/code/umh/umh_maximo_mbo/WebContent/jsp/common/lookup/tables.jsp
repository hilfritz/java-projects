<!-- begin jsp\common\lookup\table.jsp-->
<%--
*************************************************************************************
Name:	table.jsp

Display a list of all sites

Copyright 2000 MRO Software, Inc.
*************************************************************************************
--%>

<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp" 
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>
<psdi:lookupmboset mboname="MAXTABLES" orderby="tbname" /> 

<% 
	if (Lookup.handleRequest(pageContext))
		return;
%>

<html>
<head>
	<!-- import the style sheet -->
	<link rel=stylesheet type="text/css" href="../../css/power.css">
	<title>MAXIMO - Select Table Name </title>
</head>

<body>

<% String pagetitle="Select Table Name"; %>

<%@ include file="../../common/system/menubar.jsp" %>

<form name="lookupForm" method="post">

<%@ include file="searchbar.jsp" %>

<psdi:table id="maxtableslookuptbl"
  		mbosetid="lookup_mboSet"
		tabletype="lookup"
		scope="session"
		rowsperpage="20"
		form="lookupForm" >

	<psdi:tablebody norowmsg="<br>No Tables  Found.<br><br>" returnattribute="tbname" >
		<psdi:columndefinition description="Table Name" dataattribute="TBNAME" width="20%"/>
		<psdi:columndefinition description="Description" dataattribute="DESCRIPTION" width="80%"/>
	</psdi:tablebody>

	<psdi:grid id="Tblbuttons" buttons="1">
		<psdi:button text="Cancel" name="cancel"/> 
	</psdi:grid>	

</psdi:table>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\common\lookup\t.jsp-->