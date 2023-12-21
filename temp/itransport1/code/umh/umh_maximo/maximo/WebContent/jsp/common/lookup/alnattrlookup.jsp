<!-- begin jsp\common\lookup\alnattrlookup.jsp-->
<%--
*************************************************************************************
Name:	alnattrlookup.jsp

Display a list of all alndomainvalues for a particular classstructureid/attribute.

Copyright 2000 MRO Software, Inc.
*************************************************************************************
--%>

<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp" 
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>

<psdi:usembosetbean scope="sacontext" id="lookup_mboSet" mboname="alndomainvalue" classname="psdi.jsp.beans.MboSetBean"/>

<!-- assetattribute bean -->
<psdi:usembosetbean scope="sacontext" id="attribute" mboname="ASSETATTRIBUTE" classname="psdi.jsp.common.assetcatalog.AttributeSetBean" />
<%	
	if (AttrLookup.handleRequest(pageContext))
		return;
%>

<html>
<head>
	<!-- import the style sheet -->
	<link rel=stylesheet type="text/css" href="../../css/power.css">
	<title>MAXIMO - Select Asset Value</title>
</head>

<body>


<psdi:dialogtitle title="Select Asset Value" /> 
<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post">

<%@ include file="searchbar.jsp" %>

<psdi:table id="alnattrlookup" 
		mbosetid="lookup_mboSet"
		scope="sacontext" 
		rowsperpage="20" 
		tabletype="lookup"
		form="mainForm">
		
	<psdi:tablebody norowmsg="No attribute values found." returnattribute="alnvalue"	enablefilter="open">
		<psdi:columndefinition description="Attribute Value" dataattribute="alnvalue" width="20%"/>
		<psdi:columndefinition description="Description" dataattribute="description" width="80%"/>
	</psdi:tablebody>

	<psdi:grid id="Tblbuttons" buttons="1" form="mainForm">
		<psdi:button name ="cancel" text="Cancel" default="true" /> 
	</psdi:grid>
</psdi:table>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!--end jsp\common\lookup\alnattrlookup.jsp-->
