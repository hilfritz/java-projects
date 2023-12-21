<!-- begin jsp\app\pm\master.jsp.   -->
<%--
*********************************************************************************************************
Name: master.jsp

PM's Master PM Form.
This page is used to work with the Master PM.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.pm.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>


<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<html>

<head>
<title>MAXIMO - Preventive Maintenance - Master PM</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>

<form name="mainForm" method="post" action="master.jsp">
	<psdi:grid id="grid3" colwidths="118,115,747" form="mainForm"   border="true" left="15" vspacing="-10">
		<psdi:textinput label="PM:"			gridrow="1" gridcol="2"		mbosetid="rec"	mboattribute="pmnum"/>
		<psdi:textinput 					gridrow="1" gridcol="3"		mbosetid="rec"	mboattribute="description"	displaytype="DESCRIPTION"	lookup="longdesc"  />
	</psdi:grid>

	<psdi:grid id="grid4" colwidths="120,115,30,600,115" title="Create Associated PM Details" border="true" height="90" left="15"	form="mainForm" vspacing="-10">
		<psdi:textinput label="Item:"		gridrow="1" gridcol="2"			mbosetid="rec"	mboattribute="masterpmitemnum"						lookup="item" 		menutype="item"			applink="item"	secondapplink="inventor"/>
		<psdi:textinput 					gridrow="1" gridcol="3" 		mbosetid="rec"	mboattribute="item.description"	displaytype="DESCRIPTION"	lookup="longdesc"	longdescreadonly="true" readonly="true" />
		<psdi:checkbox label="Create Associated PMs for Item's Location?"	gridrow="1" gridcol="5" 	mbosetid="rec"	mboattribute="applymasterpmtoloc"/>
		<psdi:checkbox label="Create Associated PMs for Item's Equipment?"	gridrow="2" gridcol="5" 	mbosetid="rec"	mboattribute="applymasterpmtoeq"/>
	</psdi:grid>

	<psdi:grid id="grid7" title="Update Associated PM Details"  colwidths="980" border="true" height="150" left="15" vspacing="-10">
		<psdi:grid id="grid8" vspacing="-20" colwidths="200,125,135,100" form="mainForm" left="200">
			<psdi:checkbox label="Time Based Frequency?"	gridrow="1" gridcol="2"		mbosetid="rec"  mboattribute="updtimebasedfreq"/>
			<psdi:checkbox label="Seasonal Dates?"			gridrow="1" gridcol="4"		mbosetid="rec"  mboattribute="updseasonaldates"/>
			<psdi:checkbox label="Start Date?"				gridrow="2" gridcol="2"			mbosetid="rec"  mboattribute="updstartdate"/>
			<psdi:checkbox label="Extended Date?"			gridrow="2" gridcol="4"			mbosetid="rec"  mboattribute="updextdate"/>
			<psdi:checkbox label="Meter 1 Frequency?"		gridrow="3" gridcol="2"		mbosetid="rec"  mboattribute="updmeter1"/>
			<psdi:checkbox label="Job Plan Sequence?"		gridrow="3" gridcol="4"		mbosetid="rec"  mboattribute="updjpsequence"/>
			<psdi:checkbox label="Meter 2 Frequency?"		gridrow="4" gridcol="2"			mbosetid="rec"  mboattribute="updmeter2"/>
		</psdi:grid>
	</psdi:grid>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!--end jsp\app\pm\master.jsp  -->

