<!-- begin jsp\common\lookup\tlsfailurelist.jsp-->
<%--
*************************************************************************************
Name:	tlsfailurelist.jsp

Display a list of "failure" codes.

Copyright 2000 MRO Software, Inc.
*************************************************************************************
--%>

<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp" 
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>

<psdi:lookupmboset mboname="failurelist" />

<% 
	if (Lookup.handleRequest(pageContext))
		return;
%>

<html>
<head>
	<!-- import the style sheet -->
	<link rel=stylesheet type="text/css" href="../../css/power.css">
	<title>MAXIMO - Select Equipment</title>
</head>

<body>

<psdi:dialogtitle title="Select Equipment" /> 

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post">

<%@ include file="searchbar.jsp" %>

<psdi:table id="faillistlookupTbl"
		tabletype="lookup"
		mbosetid="lookup_mboSet"
		scope="session" 
		rowsperpage="25"
		form="mainForm">

	<psdi:tablebody norowmsg="No Equipment found." returnattribute="failurecode"	enablefilter="open">
		<psdi:columndefinition description="Equipment" dataattribute="failurecode" width="20%"/>
		<psdi:columndefinition description="Description" dataattribute="failurecode.description" width="80%"/>
	</psdi:tablebody>

	<psdi:grid id="Tblbuttons" buttons="1">
		<psdi:button text="Cancel" name="cancel"/> 
	</psdi:grid>	
	
</psdi:table>

		
</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\common\lookup\tlsfailurelist.jsp-->