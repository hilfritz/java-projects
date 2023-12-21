<!-- begin jsp\common\lookup\document.jsp-->
<%--
*************************************************************************************
Name:	document.jsp

Display a list of all documents registered

Copyright 2000 MRO Software, Inc
*************************************************************************************
--%>

<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp" 
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>

<psdi:lookupmboset mboname="docinfo" />


<% 	
	if (Lookup.handleRequest(pageContext))
		return;
%>

<html>
<head>
	<!-- import the style sheet -->
	<link rel=stylesheet type="text/css" href="../../css/power.css">
	<title>MAXIMO - Select Document </title>
</head>

<body>

<psdi:dialogtitle title="Select Document" /> 

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post">

<%@ include file="searchbar.jsp" %><br>

<psdi:table id="DOClookupTbl"
		mbosetid="lookup_mboSet"
		scope="session" 
		tabletype="lookup"
		rowsperpage="20"
		form="mainForm">
		
	<psdi:tablebody norowmsg="No document found."	enablefilter="open">
		<psdi:columndefinition description="Document Name" dataattribute="document" width="10%"/>
		<psdi:columndefinition description="Description" dataattribute="description" width="50%"/>
		<psdi:columndefinition description="File\URL Name" dataattribute="urlname" width="20%"/>		
		<psdi:columndefinition description="Document Type" dataattribute="doctype" width="10%"/>
		<psdi:columndefinition description="File Type" dataattribute="urltype" width="10%"/>
	</psdi:tablebody>

	<psdi:grid id="Tblbuttons" buttons="1">
		<psdi:button text="Cancel" name="cancel"/> 
	</psdi:grid>	
	
</psdi:table>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\common\lookup\document.jsp-->