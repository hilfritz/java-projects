<!-- begin jsp\common\lookup\entityList.jsp-->
<%--
*************************************************************************************
Name:	entityList.jsp

Display a list of all entityList

Copyright 2000 MRO Software, Inc.
*************************************************************************************
--%>

<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp" 
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>


<psdi:usembosetbean scope="sacontext" id="equipment_search" mboname="ENTITY" classname="psdi.jsp.common.ResultSetBean" />
<psdi:drilldown id="entitydrilldown" mboname="ENTITY" keyattribute="entitycode" orderby="entitycode" />
<psdi:handlerequest classname="psdi.jsp.common.drilldown.DrilldownPageHandler" />

<psdi:lookupmboset mboname="ENTITY" />

<% 
	if (Lookup.handleRequest(pageContext))
		return;
%>

<html>
<head>
	<!-- import the style sheet -->
	<link rel=stylesheet type="text/css" href="../../css/power.css">
	<title>	MAXIMO - Select Entity</title>
</head>

<body>

<psdi:dialogtitle title="Select Entity" /> 

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post">

<%@ include file="searchbar.jsp" %>


<psdi:grid id="eqdrilldowngrid2" colwidths="5,10,185" form="mainForm" top="124" left="20">
	<psdi:button text="Show Path to Top" 		name="showhierarchy" 	gridcol="1" gridrow="1"   width="180" image="../../images/drill_showhier.gif"/>
	<psdi:button text="View Work Orders & PMs" 	name="viewwopms" 		gridcol="1" gridrow="2" width="180" />
</psdi:grid>

<psdi:drilldowntreeframe drilldownid="entitydrilldown" htmlclass="drilldownTreeFrame" source="entitydrilldowntree.jsp"/>
		

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\common\lookup\entityList.jsp-->
