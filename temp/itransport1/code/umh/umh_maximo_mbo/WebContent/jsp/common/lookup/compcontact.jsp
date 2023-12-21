<!-- begin jsp\common\lookup\compcontact.jsp-->
<%--
*************************************************************************************
Name:	compcontact.jsp

Display a list of all compcontact

Copyright 2000 MRO Software, Inc.
*************************************************************************************
--%>

<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp" 
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>

<psdi:lookupmboset mboname="compcontact" />

<% 
	if (Lookup.handleRequest(pageContext))
		return;
%>

<html>											 
<head>
	<!-- import the style sheet -->
	<link rel=stylesheet type="text/css" href="../../css/power.css">
	<title>MAXIMO - Select Company Contact</title>
</head>

<body>

<psdi:dialogtitle title="Select Company Contact" /> 

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post">

<%@ include file="searchbar.jsp" %>

<psdi:table id="CClookupTbl"
		tabletype="lookup"  
		mbosetid="lookup_mboSet"
		scope="session" 
		rowsperpage="20"
		form="mainForm">

	<psdi:tablebody	norowmsg="No company contacts found." returnattribute="contact"		enablefilter="open">
		<psdi:columndefinition description="Company Contact" dataattribute="contact" width="20%"/>
		<psdi:columndefinition description="Staff Type" dataattribute="position" width="60%"/>
		<psdi:columndefinition description="Phone" dataattribute="voicephone" width="20%"/>
	</psdi:tablebody>

	<psdi:grid id="Tblbuttons" buttons="1">
		<psdi:button text="Cancel" name="cancel"/> 
	</psdi:grid>	

</psdi:table>
		
</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\common\lookup\compcontact.jsp-->