<!-- begin jsp\common\lookup\site.jsp-->
<%--
*************************************************************************************
Name:	site.jsp

Display a list of all sites

Copyright 2000 MRO Software, Inc.
*************************************************************************************
--%>

<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp" 
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>
<psdi:lookupmboset mboname="SITE" classname="psdi.jsp.beans.MboSetBean"/> 

<% 
	if (Lookup.handleRequest(pageContext))
		return;
%>

<html>
<head>
	<!-- import the style sheet -->
	<link rel=stylesheet type="text/css" href="../../css/power.css">
	<title>MAXIMO - Select Site</title>
</head>

<body>

<psdi:dialogtitle title="Select Site" /> 

<%@ include file="../../common/system/menubar.jsp" %>

<form name="lookupForm" method="post">

<%@ include file="searchbar.jsp" %>

<psdi:table id="orglookuptbl"
  		mbosetid="lookup_mboSet"
		tabletype="lookup"
		scope="session" 
		rowsperpage="20"
		form="lookupForm" >

	<psdi:tablebody norowmsg="<br>No Organizations  Found.<br><br>">
		<%-- PLEASE DO NOT CHANGE THE DATAATTRIBUTE=SITEID to ADDRESSCODE, INSTEAD USE ADDRESS LOOKUP --%>
		<psdi:columndefinition description="Organization ID" dataattribute="orgid" width="20%"/>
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
<!-- end jsp\common\lookup\site.jsp-->