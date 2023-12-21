<!-- begin jsp\common\lookup\restrictionList.jsp-->

<%--
*************************************************************************************
Name:restrictionList.jsp

Lookup for Restriction records.

author: adji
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
	<title>MAXIMO - Select Restriction</title>
</head>

<body>
<psdi:dialogtitle title="Select Restriction" /> 

<%@ include file="../../common/system/menubar.jsp" %>

<form name="lookupForm" method="post">

<%@ include file="searchbar.jsp" %>

<psdi:table id="restrictionListlookupTbl" 
		mbosetid="lookup_mboSet"
		tabletype="lookup"  
		scope="session" 
		rowsperpage="10">

	<psdi:tablebody enablefilter="open" norowmsg="No Restriction Found.">
		<psdi:columndefinition description="Restriction" dataattribute="name" width="20%"/>
		<psdi:columndefinition description="Description" dataattribute="description"/>
	</psdi:tablebody>

	<psdi:grid id="Tblbuttons" buttons="1" colwidths="980" left="15" >
		<psdi:button text="Cancel" name="cancel"/> 
	</psdi:grid>	

</psdi:table>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\common\lookup\restrictionList.jsp-->
