<!-- begin jsp\app\inventor\zeroyeartodate.jsp. -->
<%--
*********************************************************************************************************
Name: zeroyeartodate.jsp


Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.inventor.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* , psdi.jsp.util.Util"%>

<%@ include file="../../common/system/header.jsp" %>

	<!-- Handler for page -->
	<psdi:handlerequest classname="psdi.jsp.app.inventor.YearToDate" />

<html>
<head>
	<title>MAXIMO - Inventory - Zero Year To Date Quantities</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
<body>

<%-- Menu Bar --%>
<psdi:dialogtitle title="Zero Year To Date Quantities" />

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post" action="zeroyeartodate.jsp">
<psdi:grid id="grid1" left="15" border="true" colwidths="980" vspacing="-10">
	<psdi:grid id="grid2" colwidths="502,301,100" title="Move all Year to Date quantities back one year and change the current Year to Date Quantity to zero" gridpadding="1" form="mainForm">
	</psdi:grid>

	<psdi:grid id="grid3" buttons="2" form="mainForm">
		<psdi:button text="OK" 		name="ok" default="true" clickmessage="Year To Date Quantities have been zeroed."/>
	 	<psdi:button text="Cancel" 	name="cancel" />
	</psdi:grid>
</psdi:grid>

</form>
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\inventor\zeroyeartodate.jsp. -->