<!-- begin jsp\common\lookup\servicecontract.jsp-->

<%--
*************************************************************************************

Lookup for servicecontract records for servicecontract.

Copyright 2000 MRO Software, Inc.
*************************************************************************************
--%>

<%@ page buffer="128kb" autoFlush="false" errorPage="../../common/system/error.jsp" 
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
	<title>MAXIMO - Select Service Contracts</title>
</head>

<body>
<psdi:dialogtitle title="Select servicecontract /> 

<%@ include file="../../common/system/menubar.jsp" %>

<form name="lookupForm" method="post">

<%@ include file="searchbar.jsp" %>

<psdi:table id="eqmodellookupTbl" 
		mbosetid="lookup_mboSet"
		tabletype="lookup"  
		scope="session" 
		rowsperpage="20">

	<psdi:tablebody norowmsg="<br>No Values Found.<br><br>" enablefilter="open">
		<psdi:columndefinition description="System ID" dataattribute="contract" width="25%"/>
		<psdi:columndefinition description="Contract No" dataattribute="VENDORSCONTRACTNUM" width="10%"/>
		<psdi:columndefinition description="Contract Type" dataattribute="CONTRACTTYPE" width="15%"/>
		<psdi:columndefinition description="Description" dataattribute="Description" width="30%"/>
		<psdi:columndefinition description="Contractor" dataattribute="vendor" width="10%"/>
		<psdi:columndefinition description="Contract Sum" dataattribute="amt" width="10%"/>	
  </psdi:tablebody>

	<psdi:grid id="Tblbuttons" buttons="1" colwidths="970" left="15" >
		<psdi:button text="Cancel" name="cancel"/> 
	</psdi:grid>	

</psdi:table>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\common\lookup\eqmodel.jsp-->
