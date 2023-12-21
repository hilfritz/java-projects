<!-- begin jsp\app\equipmnt\safepl.jsp. -->

<%--
*********************************************************************************************************
Name: safepl.jsp

Safety Plans for Equipmnt.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="128kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.equipmnt.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<html>
<head>
<title>MAXIMO - Equipment - Safety</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>

<form name="mainForm" method="post" action="safepl.jsp?">

	<psdi:grid id="grid1" colwidths="102,100,778" left="15" form="mainForm" border="true" vspacing="-10">
		<!-- Row One -->
			<psdi:textinput label="Equipment:"		gridrow="1" gridcol="2" 	title="Equipment"				mbosetid="rec" 		mboattribute="eqnum"			displaytype="DEFAULT"/>
			<psdi:textinput 						gridrow="1" gridcol="3" 	title="Equipment Description"	mbosetid="rec"		mboattribute="description"		displaytype="DESCRIPTION" 	lookup="longdesc"   />
	</psdi:grid>

	<psdi:tabgroup id="safepl" tabcount="4" type="table" param="tabletab" width="655" left="15">
		<psdi:tab
			default="true"
			tabid="hazprec"
			text="Hazards and Precautions"
			href="safepl.jsp?tabletab=hazprec"/>

		<psdi:tab
			tabid="hazmaterials"
			text="Hazardous Materials"
			href="safepl.jsp?tabletab=hazmaterials"/>

		<psdi:tab
			tabid="locktag"
			text="Lock Out/Tag Out"
			href="safepl.jsp?tabletab=locktag"/>

		<psdi:tab
			tabid="saferel"
			text="Safety-Related Assets"
			href="safepl.jsp?tabletab=saferel"/>
	</psdi:tabgroup>


	<psdi:tabbody tabgroup="safepl" tabid="hazmaterials" include="hazmaterials.jsp"/>
	<psdi:tabbody tabgroup="safepl" tabid="hazprec" include="hazprec.jsp" />
	<psdi:tabbody tabgroup="safepl" tabid="locktag" include="locktag.jsp" />
	<psdi:tabbody tabgroup="safepl" tabid="saferel" include="saferel.jsp"	/>
</form>
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\equipmnt\safepl.jsp. -->