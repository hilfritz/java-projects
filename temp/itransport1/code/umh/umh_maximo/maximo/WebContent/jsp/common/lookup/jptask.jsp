<!-- begin jsp\common\lookup\jptask.jsp-->
<%--
*************************************************************************************
Name:	jptask.jsp

Display a list of all jptask

Copyright 2000 MRO Software, Inc.
*************************************************************************************
--%>

<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp" 
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>

<psdi:lookupmboset mboname="JOBTASK" >

</psdi:lookupmboset>

<% 
	if (Lookup.handleRequest(pageContext))
		return;
%>

<html>

<head>
	<!-- import the style sheet -->
	<link rel=stylesheet type="text/css" href="../../css/power.css">
	<title>MAXIMO - Select Job Plan Task</title>
</head>

<body>

<psdi:dialogtitle title="Select Job Plan Task" /> 

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post">

<%@ include file="searchbar.jsp" %>

<psdi:table id="JPTasklookupTbl"
		tabletype="lookup"  
		mbosetid="lookup_mboSet"
		scope="session" 
		rowsperpage="20"
		form="mainForm">

	<psdi:tablebody	norowmsg="No job plan tasks found." returnattribute="jptask"	enablefilter="open">
		<psdi:columndefinition description="Job Plan Task" dataattribute="jptask" width="30%" sortable="false"/>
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
<!-- end jsp\common\lookup\jptask.jsp-->