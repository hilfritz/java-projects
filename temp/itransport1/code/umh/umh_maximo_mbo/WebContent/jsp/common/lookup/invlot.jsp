<!-- begin jsp\common\lookup\invlot.jsp-->
<%--
*************************************************************************************
Name:	invlot.jsp

Display a list of all alndomainvalues for a particular classstructureid/attribute.

Copyright 2000 MRO Software, Inc.
*************************************************************************************
--%>

<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp" 
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>

<psdi:lookupmboset mboname="invlot" />

<% 
	if (Lookup.handleRequest(pageContext))
		return;
%>

<html>
<head>
	<!-- import the style sheet -->
	<link rel=stylesheet type="text/css" href="../../css/power.css">
	<title>MAXIMO - Select Lot</title>
</head>

<body>

<psdi:dialogtitle title="Select Lot" /> 

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post">

<%@ include file="searchbar.jsp" %>

<psdi:table id="invlotlookup" 
		mbosetid="lookup_mboSet"
		scope="session" 
		rowsperpage="20" 
		tabletype="lookup"
		form="mainForm">
		
	<psdi:tablebody norowmsg="No lots found." 	enablefilter="open">
		<psdi:columndefinition description="Lot" dataattribute="lotnum" width="20%"/>
		<psdi:columndefinition description="Manufacturer Lot" dataattribute="mfglotnum" width="80%"/>
	</psdi:tablebody>


	<psdi:grid id="Tblbuttons" buttons="1">
			<psdi:button text="Cancel" name="cancel"/> 
	</psdi:grid>	


</psdi:table>


</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!--end jsp\common\lookup\invlot.jsp-->
