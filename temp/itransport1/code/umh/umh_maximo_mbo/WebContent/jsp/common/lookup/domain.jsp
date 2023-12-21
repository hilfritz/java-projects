<!-- begin jsp\common\lookup\domain.jsp-->
<%--
*************************************************************************************
Name:	domain.jsp

Display a list of all alndomain values.

Copyright 2000 MRO Software, Inc. 
*************************************************************************************
--%>

<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp" 
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>

<psdi:lookupmboset mboname="MAXDOMAIN" />

<% 
	if (Lookup.handleRequest(pageContext))
		return;
%>

<html>
<head>
	<!-- import the style sheet -->
	<link rel=stylesheet type="text/css" href="../../css/power.css">
	<title>MAXIMO - Select Value</title>
</head>

<body>

<psdi:dialogtitle title="Select Value" /> 

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post">

<%@ include file="searchbar.jsp" %>

<psdi:table id="domainvalue" 
		mbosetid="lookup_mboSet"
		scope="session" 
		rowsperpage="20" 
		form="mainForm"  tabletype="lookup">
		
		<psdi:tablebody	norowmsg="No values found."		enablefilter="open">
			<psdi:columndefinition description="Domain" dataattribute="domainid" width="20%"/>
			<psdi:columndefinition description="Description" dataattribute="description" width="50%"/>
                        <psdi:columndefinition description="Type" dataattribute="domaintype" width="30%"/>
		</psdi:tablebody>

	<psdi:grid id="Tblbuttons" buttons="1">
		<psdi:button text="Cancel" name="cancel"/> 
	</psdi:grid>	

</psdi:table>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!--end jsp\common\lookup\domain.jsp-->
