<!-- begin jsp\common\lookup\schargecode.jsp-->
<%--
*************************************************************************************
Name:	schargecode.jsp

Display a list of all schargecodes

Copyright 2000 MRO Software, Inc.
*************************************************************************************
--%>

<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp" 
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>

<psdi:lookupmboset mboname="scharges"  />

<% 
	if (Lookup.handleRequest(pageContext))
		return;
%>

<html>
<head>
	<!-- import the style sheet -->
	<link rel=stylesheet type="text/css" href="../../css/power.css">
	<title>MAXIMO - Select Standard Service</title>
</head>

<body>

<psdi:dialogtitle title="Select Standard Service" /> 

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post">

<%@ include file="searchbar.jsp" %>

<psdi:table id="SchargelookupTbl" 
		mbosetid="lookup_mboSet"
		scope="session" 
		rowsperpage="20"
		tabletype="lookup"
		form="mainForm" >
		
		<psdi:tablebody norowmsg="No standard services found."	enablefilter="open">
			<psdi:columndefinition description="Charge Code" dataattribute="schargecode" />
			<psdi:columndefinition description="Description" dataattribute="description" />
			<psdi:columndefinition description="Prorate" dataattribute="prorateservdflt" />
			<psdi:columndefinition description="GL Debit Account" dataattribute="gldebitacct" />
			<psdi:columndefinition description="Tax Code" dataattribute="tax1code" />
		</psdi:tablebody>

	<psdi:grid id="Tblbuttons" buttons="1">
		<psdi:button text="Cancel" name="cancel"/> 
	</psdi:grid>	

</psdi:table>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\common\lookup\schargecode.jsp-->