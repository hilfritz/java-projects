<!-- begin jsp\common\lookup\contractRoutes.jsp-->
<%--
*************************************************************************************
Name:	contractroutes.jsp

Display a list of all contract route

author : adji
*************************************************************************************
--%>

<%@ page buffer="100kb" autoFlush="false" errorPage="../../common/system/error.jsp"
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>
<psdi:lookupmboset mboname="dyna_list" />

<%
	if (Lookup.handleRequest(pageContext))
		return;
%>

<html>
<head>
	<!-- import the style sheet -->
	<link rel=stylesheet type="text/css" href="../../css/power.css">
	<title>MAXIMO - Select Contract Type</title>
</head>

<body>

<psdi:dialogtitle title="Select Contract Route" />

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post">

<%@ include file="searchbar.jsp" %>

<psdi:table id="COMPlookupTbl"
  		mbosetid="lookup_mboSet"
		tabletype="lookup"
		scope="session"
		rowsperpage="20"
		form="mainForm">

	<psdi:tablebody norowmsg="No contract Route found."	enablefilter="open">
		<psdi:columndefinition description="Contract Route" dataattribute="name" width="30%"/>
		<psdi:columndefinition description="Description" dataattribute="Description" width="70%"/>
	</psdi:tablebody>

	<psdi:grid id="Tblbuttons" buttons="1">
		<psdi:button text="Cancel" name="cancel"/>
	</psdi:grid>

</psdi:table>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\common\lookup\contractRoutes.jsp-->