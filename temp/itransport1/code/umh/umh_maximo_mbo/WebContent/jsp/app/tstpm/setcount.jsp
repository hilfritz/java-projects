<!-- begin jsp\app\tstpm\setcount.jsp.   -->
<%--
*********************************************************************************************************
Name: setcount.jsp

Preventitive Maintenance Set PM Counter page.
This page is used to

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>


<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.pm.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>


 <!-- Include handlers here -->
<psdi:handlerequest classname="psdi.jsp.app.pm.SetCounterHandler" />

<html>

<head>
<title>MAXIMO - Preventive Maintenance - Set PM Counter</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<psdi:dialogtitle title="Set PM Counter" />
<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post" action="setcount.jsp">

<psdi:grid id="grid1" colwidths="980" form="mainForm" left="15"	border="true" vspacing="-10">

	<psdi:grid id="grid2" colwidths="150,100,150,100" form="mainForm" left="235" gridpadding="10">
		<psdi:textinput label="Current PM Counter:" 		gridrow="1" gridcol="2" mbosetid="rec"	mboattribute="pmcounter"		readonly="true"/>
 		<psdi:label text="New PM Counter:" gridrow="1" gridcol="3"/>
            <psdi:outputhtml gridrow="1" gridcol="4" text="<input type='text' size='10' name='counter' style='position:absolute;top=6;left:0'>"/>
	</psdi:grid>

	<psdi:grid id="grid3" buttons="2" form="mainForm">
		<psdi:button text="OK" name="ok" default="true" />
	 	<psdi:button text="Cancel" name="cancel" />
	</psdi:grid>

</psdi:grid>

</form>
</body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

 <!-- end jsp\app\tstpm\setcount.jsp.   -->