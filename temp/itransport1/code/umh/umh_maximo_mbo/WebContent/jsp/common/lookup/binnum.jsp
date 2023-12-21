<!-- begin jsp\common\lookup\binnum.jsp-->
<%--
*************************************************************************************
Name:	binnum.jsp

Display a list of all Bins

Copyright 2000 MRO Software, Inc.
*************************************************************************************
--%>

<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp" 
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>

<psdi:lookupmboset mboname="invbalances" />

<% 
	if (Lookup.handleRequest(pageContext))
		return;
%>

<html>
<head>
	<!-- import the style sheet -->
	<link rel=stylesheet type="text/css" href="../../css/power.css">
	<title>MAXIMO - Select Bin</title>
</head>

<body>

<psdi:dialogtitle title="Select Bin" /> 

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post">

<%@ include file="searchbar.jsp" %>

<psdi:table id="BinlookupTbl"
		tabletype="lookup"  
		mbosetid="lookup_mboSet"
		scope="session" 
		rowsperpage="20"
		form="mainForm">

	<psdi:tablebody	norowmsg="No bins found." returnattribute="binnum"	enablefilter="open">
		<psdi:columndefinition description="Bin" dataattribute="binnum" />
		<psdi:columndefinition description="Lot" dataattribute="lotnum" />
		<psdi:columndefinition description="Balance" dataattribute="curbal" />
	</psdi:tablebody>

	<psdi:grid id="Tblbuttons" buttons="1">
		<psdi:button text="Cancel" name="cancel"/> 
	</psdi:grid>	

</psdi:table>
		
</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\common\lookup\equipment.jsp-->