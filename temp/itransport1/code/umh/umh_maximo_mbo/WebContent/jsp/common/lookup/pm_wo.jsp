<!--beginsp\common\lookup\pm.jsp-->
<%--
*************************************************************************************
Name:	pm.jsp

Display a list of all pm's

Copyright 2000 MRO Software, Inc.
*************************************************************************************
--%>

<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp" 
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>

<psdi:lookupmboset mboname="PM" />

<% 
	if (Lookup.handleRequest(pageContext))
		return;
%>

<html>
<head>
	<!-- import the style sheet -->
	<link rel=stylesheet type="text/css" href="../../css/power.css">
	<title>MAXIMO - Select PM</title>
</head>

<body>

<psdi:dialogtitle title="Select PM" /> 

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post">

<%@ include file="searchbar.jsp" %>

<psdi:table id="PMlookupTbl" 
		mbosetid="lookup_mboSet"
		scope="session" 
		rowsperpage="20"
		tabletype="lookup"
		form="mainForm">
		
		
		<psdi:tablebody norowmsg="No PMs found."	enablefilter="open">
			<psdi:columndefinition description="PM ID" dataattribute="pmnum" width="20%" />
			<psdi:columndefinition description="PM Type" dataattribute="PM_TYP" width="20%" />
			<psdi:columndefinition description="Description" dataattribute="description" width="60%" />
		</psdi:tablebody>

	<psdi:grid id="Tblbuttons" buttons="1">
		<psdi:button text="Cancel" name="cancel"/> 
	</psdi:grid>	

</psdi:table>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\common\lookup\pm.jsp-->