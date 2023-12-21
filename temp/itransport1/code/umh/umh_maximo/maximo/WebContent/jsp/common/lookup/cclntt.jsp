<!-- begin jsp\common\lookup\cclntt.jsp-->

<%--
*************************************************************************************
Name:cclntt.jsp

Lookup for ENTITY records.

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
	<title>MAXIMO - Select Cclntt</title>
</head>

<body>
<psdi:dialogtitle title="Select Cclntt" /> 

<%@ include file="../../common/system/menubar.jsp" %>

<form name="lookupForm" method="post">

<%@ include file="searchbar.jsp" %>

<psdi:table id="cclnttlookupTbl" 
		mbosetid="lookup_mboSet"
		tabletype="lookup"  
		scope="session" 
		rowsperpage="13">

	<psdi:tablebody enablefilter="open" norowmsg="No Values Found.">
		<psdi:columndefinition description="Entitycode" dataattribute="ENTITYCODE" width="20%"/>
		<psdi:columndefinition description="Description" dataattribute="description" width="80%"/>
	</psdi:tablebody>

	<psdi:grid id="Tblbuttons" buttons="1" colwidths="970" left="15" >
		<psdi:button text="Cancel" name="cancel"/> 
	</psdi:grid>	

</psdi:table>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\common\lookup\cclntt.jsp-->
