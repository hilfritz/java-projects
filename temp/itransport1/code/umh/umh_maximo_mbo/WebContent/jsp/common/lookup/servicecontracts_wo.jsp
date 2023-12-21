<!-- begin jsp\common\lookup\servicecontracts.jsp-->
<%--
*************************************************************************************
Name:	servicecontracts.jsp

Display a list of all contracts

author : adji
*************************************************************************************
--%>

<%@ page buffer="100kb" autoFlush="false" errorPage="../../common/system/error.jsp"
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>
<psdi:lookupmboset mboname="servicecontract" />

<%
	if (Lookup.handleRequest(pageContext))
		return;
%>

<html>
<head>
	<!-- import the style sheet -->
	<link rel=stylesheet type="text/css" href="../../css/power.css">
	<title>MAXIMO - Select Service Contract</title>
</head>

<body>

<psdi:dialogtitle title="Select Service Contract" />

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post">

<%@ include file="searchbar.jsp" %>

<psdi:table id="COMPlookupTbl"
  		mbosetid="lookup_mboSet"
		tabletype="lookup"
		scope="session"
		rowsperpage="20"
		form="mainForm">

	
	<psdi:tablebody norowmsg="No servicecontracts found."	enablefilter="open">
		<psdi:columndefinition description="Contract ID" dataattribute="contract" width="10%"/>
		<psdi:columndefinition description="Contract No" dataattribute="VENDORSCONTRACTNUM" width="10%"/>
		<psdi:columndefinition description="Contract Type" dataattribute="CONTRACTTYPE" width="5%"/>
		<psdi:columndefinition description="Description" dataattribute="Description" width="45%"/>
		<psdi:columndefinition description="Contractor" dataattribute="vendor" width="20%"/>
		<psdi:columndefinition description="Contract Sum" dataattribute="amt" width="10%"/>
	</psdi:tablebody>
	

	<psdi:grid id="Tblbuttons" buttons="1">
		<psdi:button text="Cancel" name="cancel"/>
	</psdi:grid>

</psdi:table>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\common\lookup\servicecontracts.jsp-->