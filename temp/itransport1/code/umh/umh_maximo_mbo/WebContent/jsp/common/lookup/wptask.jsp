<!-- begin jsp\common\lookup\wptask.jsp-->
<%--
*************************************************************************************
Name:	wptask.jsp

Display a list of all WP Tasks

Copyright 2000 MRO Software, Inc.
*************************************************************************************
--%>

<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp" 
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>

<psdi:lookupmboset mboname="WORKORDER" />

<% 
	if (Lookup.handleRequest(pageContext))
		return;
%>


<html>

<head>
	<!-- import the style sheet -->
	<link rel=stylesheet type="text/css" href="../../css/power.css">
	<title>MAXIMO - Select Task ID</title>
</head>

<body>

<psdi:dialogtitle title="Select Task ID" /> 

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post">

<%@ include file="searchbar.jsp" %>

<psdi:table id="WPTasklookupTbl"
		tabletype="lookup"  
		mbosetid="lookup_mboSet"
		scope="session" 
		rowsperpage="20"
		form="mainForm" >

	<psdi:tablebody	norowmsg="No task IDs found." returnattribute="taskid"	enablefilter="open">
		<psdi:columndefinition description="Task ID" dataattribute="taskid" width="30%" sortable="false"/>
		<psdi:columndefinition description="Description" dataattribute="description" width="70%" sortable="false"/>
	</psdi:tablebody>

	<psdi:grid id="Tblbuttons" buttons="1">
		<psdi:button text="Cancel" name="cancel"/> 
	</psdi:grid>	

</psdi:table>
		
</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\common\lookup\wptask.jsp-->