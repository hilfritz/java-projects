<!-- begin jsp\common\lookup\toinvloc.jsp-->
<%--
*************************************************************************************
Name:	toinvloc.jsp

Display a list of all storeroom locations

Copyright 2000 MRO Software, Inc
*************************************************************************************
--%>

<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp" 
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>

<psdi:lookupmboset mboname="inventory" /> 

<% 	
	if (Lookup.handleRequest(pageContext))
		return;
%>

<html>
<head>
	<!-- import the style sheet -->
	<link rel=stylesheet type="text/css" href="../../css/power.css">
	<title>MAXIMO - Select Storeroom</title>
</head>

<body>

<psdi:dialogtitle title="Select Storeroom" /> 

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post">

<%@ include file="searchbar.jsp" %>

<psdi:table id="InvloclookupTbl" 
		mbosetid="lookup_mboSet"
		scope="session" 
		rowsperpage="20" 
		tabletype="lookup">

		<psdi:tablebody norowmsg="No storerooms found."  returnattribute="location"		enablefilter="open">
			<psdi:columndefinition description="Storeroom" 		dataattribute="location"  	width="30%" />
			<psdi:columndefinition description="Description" 	dataattribute="locations.description" width="80%" />
		</psdi:tablebody>

	<psdi:grid id="Tblbuttons" buttons="1">
		<psdi:button text="Cancel" name="cancel"/> 
	</psdi:grid>	

</psdi:table>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\common\lookup\toinvloc.jsp-->
