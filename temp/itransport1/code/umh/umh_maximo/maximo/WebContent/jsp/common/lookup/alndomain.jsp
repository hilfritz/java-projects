<!-- begin jsp\common\lookup\alndomin.jsp-->
<%--
*************************************************************************************
Name:	alndomain.jsp

Display a list of all alndomain values.

Copyright 2000 MRO Software, Inc. 
*************************************************************************************
--%>

<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp" 
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>

<psdi:lookupmboset mboname="ALNDOMAINVALUE" />

<% 
	if (Lookup.handleRequest(pageContext))
		return;
%>

<html>
<head>
	<!-- import the style sheet -->
	<link rel=stylesheet type="text/css" href="../../css/power.css">
	<title>MAXIMO - Select Domain Value</title>
</head>

<body>

<psdi:dialogtitle title="Select Domain Value" /> 

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post">

<%@ include file="searchbar.jsp" %>

<psdi:table id="alndomainvalue1" 
		mbosetid="lookup_mboSet"
		scope="session" 
		rowsperpage="20" 
		form="mainForm"  tabletype="lookup">
		
		<psdi:tablebody	norowmsg="No domain values found."		returnattribute="alnvalue"		enablefilter="open">
			<psdi:columndefinition description="ALN Value" dataattribute="alnvalue" width="20%"/>
			<psdi:columndefinition description="Description" dataattribute="description" width="80%"/>
		</psdi:tablebody>

	<psdi:grid id="Tblbuttons" buttons="1">
		<psdi:button text="Cancel" name="cancel"/> 
	</psdi:grid>	

</psdi:table>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!--end jsp\common\lookup\alndomain.jsp-->
