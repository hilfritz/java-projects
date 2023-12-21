<!-- begin jsp\common\lookup\usergroups.jsp-->
<%--
*************************************************************************************
Name	:	usergroups.jsp

Display a list of groups for the user

Copyright 2000 MRO Software, Inc.
*************************************************************************************
--%>

<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp" 
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>


<psdi:lookupmboset mboname="USERGROUPAUTH" />

<% 
	if (Lookup.handleRequest(pageContext))
		return;
%>

<html>
<head>
	<!-- import the style sheet -->
	<link rel=stylesheet type="text/css" href="../../css/power.css">
	<title>MAXIMO - Select User Group</title>
</head>

<body>

<psdi:dialogtitle title="Select User Group" /> 

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post">

<%@ include file="searchbar.jsp" %>

<psdi:table id="UGrouplookupTbl"
		tabletype="lookup"  
		mbosetid="lookup_mboSet"
		scope="session" 
		rowsperpage="20"
		form="mainForm" >

	<psdi:tablebody	norowmsg="No user groups found."	enablefilter="open">
		<psdi:columndefinition description="Group Name" dataattribute="grpname" width="100%"/>
	</psdi:tablebody>

	<psdi:grid id="Tblbuttons" buttons="1">
		<psdi:button text="Cancel" name="cancel"/> 
	</psdi:grid>	
	
</psdi:table>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!--end jsp\common\lookup\usergroups.jsp-->
