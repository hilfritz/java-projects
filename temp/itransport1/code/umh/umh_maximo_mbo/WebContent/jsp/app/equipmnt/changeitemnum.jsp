<!-- begin jsp\app\equipmnt\changeitemnum.jsp.   -->
<%--
*********************************************************************************************************
Name: changeitemnum.jsp

Equipment Change Item Number Dialog.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.equipmnt.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:usembosetbean id="virtualset" 	parentmbo="rec" 	relationship="CHANGEITEMNUM" actionset="true"/>
<psdi:handlerequest classname="psdi.jsp.common.ActionPageHandler" />

<html>

<head>
<title>MAXIMO - Equipment - Change Item Number</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<%-- Menu Bar --%>
<psdi:dialogtitle title="Change Item Number" />

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post" action="changeitemnum.jsp">

<psdi:grid id="grid1" left="15" border="true" vspacing="-10">
	<psdi:grid id="grid2" colwidths="440,500"  form="mainForm" 	left="8">
		<psdi:textinput label="Old Item:"		gridrow="1" gridcol="2"		title="Old Item"	mbosetid="virtualset"		mboattribute="currentitemnum"	displaytype="DEFAULT"   />
		<psdi:textinput label="New Item:"		gridrow="2" gridcol="2"		title="New Item"	mbosetid="virtualset"		mboattribute="newitemnum"		displaytype="DEFAULT"	lookup="item"  menutype="item" applink="item" secondapplink="inventor"/>
	</psdi:grid>

	<psdi:grid id="grid3" buttons="2" form="mainForm" colwidths="980" >
		<psdi:button text="OK" name="ok" default="true" />
	 	<psdi:button text="Cancel" name="cancel" />
	</psdi:grid>
</psdi:grid>

</form>
</body>
</html>
<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\app\equipmnt\changeitemnum.jsp.   -->