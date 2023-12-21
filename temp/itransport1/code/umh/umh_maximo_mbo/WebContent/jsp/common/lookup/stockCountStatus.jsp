<!-- begin jsp\common\lookup\stockCountStatus.jsp-->

<%--
*************************************************************************************
Name:stockCountStatus.jsp

Lookup for Count Book Status records.

Copyright 2000 MRO Software, Inc.
*************************************************************************************
--%>

<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp" 
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>

<psdi:usembosetbean	id="lookup_mboSet" scope="session" classname="psdi.jsp.beans.MboSetBean" />

<% 
	if (Lookup.handleRequest(pageContext))
		return;
%>

<html>
<head>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
	<title>MAXIMO - Select Count Book Status</title>
</head>

<body>
<psdi:dialogtitle title="Select Count Book Status" /> 

<%@ include file="../../common/system/menubar.jsp" %>

<form name="lookupForm" method="post">

<%@ include file="searchbar.jsp" %>

<psdi:table id="cclcostlookupTbl" 
		mbosetid="lookup_mboSet"
		tabletype="lookup"  
		scope="session" 
		rowsperpage="10">

	<psdi:tablebody enablefilter="open" norowmsg="No Count Book Status Found.">
		<psdi:columndefinition description="Count Book Status" dataattribute="name" width="20%"/>
		<psdi:columndefinition description="Description" dataattribute="description" />
	</psdi:tablebody>

	<psdi:grid id="Tblbuttons" buttons="1" colwidths="980" left="15" >
		<psdi:button text="Cancel" name="cancel"/> 
	</psdi:grid>	

</psdi:table>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\common\lookup\stockCountStatus.jsp-->
