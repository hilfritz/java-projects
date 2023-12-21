<!-- begin jsp\common\lookup\worktype.jsp-->
<%--
*************************************************************************************
Name:	worktype.jsp

Display a list of all work types

Copyright 2000 MRO Software, Inc. 
*************************************************************************************
--%>

<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp" 
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>

<psdi:lookupmboset mboname="worktype" />

<% 
	if (Lookup.handleRequest(pageContext))
		return;
%>

<html>
<head>
	<!-- import the style sheet -->
	<link rel=stylesheet type="text/css" href="../../css/power.css">
	<title>MAXIMO - Select Work Type</title>
</head>

<body>

<psdi:dialogtitle title="Select Work Type" /> 

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post">

<%@ include file="searchbar.jsp" %>

<psdi:table id="worktypelookupTbl" 
		mbosetid="lookup_mboSet"
		scope="session" 
		rowsperpage="20" 
		tabletype="lookup"
		form="mainForm" >
		
		<psdi:tablebody	norowmsg="No work types found."	enablefilter="open">
			<psdi:columndefinition description="Work Type" dataattribute="worktype" width="20%"/>
			<psdi:columndefinition description="Description" dataattribute="wtypedesc" width="80%"/>
		</psdi:tablebody>

	<psdi:grid id="Tblbuttons" buttons="1">
		<psdi:button text="Cancel" name="cancel"/> 
	</psdi:grid>	

</psdi:table>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!--end jsp\common\lookup\worktype.jsp-->
