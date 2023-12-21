<!-- begin jsp\common\lookup\laboronly.jsp-->
<%--
*************************************************************************************
Name:	laboronly.jsp

Display a list of all labor codes

Copyright 2000 MRO Software, Inc.
*************************************************************************************
--%>

<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp" 
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>


<psdi:lookupmboset mboname="labor" />

<% 
	if (Lookup.handleRequest(pageContext))
		return;	
%>

<html>
<head>
	<!-- import the style sheet -->
	<link rel=stylesheet type="text/css" href="../../css/power.css">
	<title>MAXIMO - Select Labor Code</title>
</head>

<body>
	
<psdi:dialogtitle title="Select Labor Code" /> 

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post">

<%@ include file="searchbar.jsp" %>

<psdi:table id="notcraftlookupTbl" 
		mbosetid="lookup_mboSet"
		scope="session" 
		rowsperpage="20" 
		tabletype="lookup"
		form="mainForm">
		
		<psdi:tablebody norowmsg="No labor codes found." enablefilter="open">
			<psdi:columndefinition description="Labor Code" dataattribute="laborcode" />
			<psdi:columndefinition description="Name" dataattribute="name" />
			<psdi:columndefinition description="Craft" dataattribute="craft" />
		</psdi:tablebody>

	<psdi:grid id="Tblbuttons" buttons="1">
		<psdi:button text="Cancel" name="cancel"/> 
	</psdi:grid>	

</psdi:table>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\common\lookup\laboronly.jsp-->
