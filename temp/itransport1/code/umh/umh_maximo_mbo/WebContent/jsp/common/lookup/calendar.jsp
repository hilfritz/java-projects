<!-- begin jsp\common\lookup\calendar.jsp-->
<%--
*************************************************************************************
Name:	calendar.jsp

Display a list of all Calendars

Copyright 2000 MRO Software, Inc.
*************************************************************************************
--%>

<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp" 
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>
<psdi:lookupmboset mboname="CALENDAR" /> 

<% 
	if (Lookup.handleRequest(pageContext))
		return;
%>

<html>
<head>
	<!-- import the style sheet -->
	<link rel=stylesheet type="text/css" href="../../css/power.css">
	<title>MAXIMO - Select Calendar</title>
</head>

<body>

<psdi:dialogtitle title="Select Calendar" /> 

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post">

<%@ include file="searchbar.jsp" %>

<psdi:table id="calendarlookupTbl"
  		mbosetid="lookup_mboSet"
		tabletype="lookup"
		scope="session" 
		rowsperpage="20"
		form="mainForm"
		width="980"
		form="mainForm">

	<psdi:tablebody norowmsg="No calendars found."	enablefilter="open">
		<psdi:columndefinition description="Calendar" dataattribute="calnum" width="20%"/>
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
<!-- end jsp\common\lookup\calendar.jsp-->