<!-- begin jsp\common\lookup\taxcode.jsp-->
<%--
*************************************************************************************
Name:	taxcode.jsp

Display a list of all taxcodes

Copyright 2000 MRO Software, Inc.
*************************************************************************************
--%>

<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp" 
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>


<psdi:lookupmboset mboname="TAX" />

<% 
	if (Lookup.handleRequest(pageContext))
		return;
%>

<html>
<head>
	<!-- import the style sheet -->
	<link rel=stylesheet type="text/css" href="../../css/power.css">
	<title>	MAXIMO - Select Tax Code</title>
</head>

<body>

<psdi:dialogtitle title="Select Tax Code" /> 

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post">

<%@ include file="searchbar.jsp" %>

<psdi:table id="TAXlookupTbl"
		tabletype="lookup" 
		mbosetid="lookup_mboSet"
		scope="session" 
		rowsperpage="20"
		form="mainForm" >
		
	<psdi:tablebody	norowmsg="No tax codes found." returnattribute="taxcode"	enablefilter="open">
		<psdi:columndefinition description="Tax Code" dataattribute="taxcode" width="50%"/>
		<psdi:columndefinition description="Tax Rate" dataattribute="taxrate" width="50%"/>
	</psdi:tablebody>

	<psdi:grid id="Tblbuttons" buttons="1">
		<psdi:button text="Cancel" name="cancel"/> 
	</psdi:grid>	
	
</psdi:table>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\common\lookup\taxcode.jsp-->
