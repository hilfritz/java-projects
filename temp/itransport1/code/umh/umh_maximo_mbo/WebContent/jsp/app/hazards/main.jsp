<!-- begin jsp\app\hazards\main.jsp.   -->
<%--
*********************************************************************************************************
Name: main.jsp

Safety Hazard's Main Form.
This page is used to

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.hazards.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>


<%--  set, rec, query, bookmarks, tempforkey, & prefs beans --%>
<psdi:standardappsets mboname="HAZARD" actionclass="psdi.jsp.app.hazards.Actions"/>

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<html>

<head>
	<title>MAXIMO - Safety Hazards - Hazards</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<!-- Include navbar here -->

<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>

<form name="mainForm" method="post" action="main.jsp">

<psdi:grid id="grid1" border="true" height="240" left="15" vspacing="-10">

	<psdi:grid id="grid2" colwidths="155,100,285,10,145,200" form="mainForm" >
		<psdi:textinput label="Hazard:"				gridrow="1" gridcol="2"		mbosetid="rec"		mboattribute="hazardid"		displaytype="DEFAULT"	 	/>
		<psdi:textinput title="Hazard Description:"	gridrow="1" gridcol="3"		mbosetid="rec"		mboattribute="description"		displaytype="DESCRIPTION"	lookup="longdesc" />
		<psdi:textinput  label="Type:"				gridrow="1" gridcol="6"		mbosetid="rec"		mboattribute="hazardtype"	displaytype="PHONE" 		lookup="valuelist"/>
	</psdi:grid>

	<psdi:grid id="grid3" title="Available Associations" top="50" left="0" border="true" height="190" colwidths="252,254" form="mainForm" >
		<psdi:checkbox label="Precautions?"			gridrow="2" gridcol="2"			mbosetid="rec" 		mboattribute="precautionenabled"/>
		<psdi:checkbox label="Hazardous Materials?"	gridrow="3" gridcol="2"			mbosetid="rec" 		mboattribute="hazmatenabled"	/>
		<psdi:checkbox label="Tag Out Procedures?"		gridrow="4" gridcol="2"		mbosetid="rec" 		mboattribute="tagoutenabled"	/>
	</psdi:grid>

	<psdi:grid id="grid4" title="Hazardous Material Information" top="50" left="467" colwidths="152,102,102,157" border="true" height="190" form="mainForm" >
		<psdi:label text="NFPA Ratings"			gridid="grid4" gridrow="1" gridcol="2" align="left" />
		<psdi:textinput label="Health:"			gridrow="2" gridcol="2"		mbosetid="rec"		mboattribute="healthrating"				displaytype="DEFAULT" />
		<psdi:textinput label="MSDS:"			gridrow="2" gridcol="4"		mbosetid="rec"		mboattribute="msdsnum"					displaytype="DEFAULT" />
		<psdi:textinput label="Flammability:"	gridrow="3" gridcol="2"		mbosetid="rec"		mboattribute="flammabilityrating"		displaytype="DEFAULT" />
		<psdi:textinput label="Reactivity:"		gridrow="4" gridcol="2"		mbosetid="rec"		mboattribute="reactivityrating"			displaytype="DEFAULT" />
		<psdi:textinput label="Contact:"		gridrow="5" gridcol="2"		mbosetid="rec"		mboattribute="contactrating"			displaytype="DEFAULT" />
	</psdi:grid>

</psdi:grid>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\hazards\main.jsp.   -->