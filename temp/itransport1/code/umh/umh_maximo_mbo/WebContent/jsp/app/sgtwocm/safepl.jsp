<!-- begin jsp\app\sgtwocm\safepl.jsp. -->

<%--
*********************************************************************************************************
Name: safepl.jsp

Correct comment needed here.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.wotrack.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:handlerequest classname="psdi.jsp.app.wotrack.SafetySaveHandler" />
<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<html>
<head>
<title>MAXIMO - Work Order Tracking - Safety Plan</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<%@ include file="../../common/system/navbar.jsp" %>

<%@ include file="tabbar.jsp" %>


<form name="mainForm" method="post" action="safepl.jsp?">

	<psdi:grid id="grid1" colwidths="102,100,300,118,60,150,150" form="mainForm" border="true" left="17" vspacing="-10">
		<!-- Row One -->
			<psdi:textinput label="Work Order:"		gridrow="1" gridcol="2" 	mbosetid="rec" 		mboattribute="wonum"			displaytype="DEFAULT"/>
			<psdi:textinput 						gridrow="1" gridcol="3"   	mbosetid="rec"		mboattribute="description"		displaytype="DESCRIPTION" 	lookup="longdesc"   />
			<psdi:textinput label="Status:" 		gridrow="1" gridcol="5" 	mbosetid="rec"		mboattribute="status"			displaytype="DEFAULT"  />
			<psdi:textinput label="Parent WO:" 	    gridrow="1" gridcol="7"		mbosetid="rec"		mboattribute="parent"			displaytype="DEFAULT" 		menutype="hier" movetoattribute="wonum"  lookup="workorderistask" />
	</psdi:grid>
	<psdi:tabgroup id="safepl" tabcount="3" type="table" param="tabletab" left="15">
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
	</psdi:tabgroup>

	<psdi:tabbody tabgroup="safepl" tabid="hazmaterials" include="hazmaterials.jsp"/>
	<psdi:tabbody tabgroup="safepl" tabid="hazprec" include="hazprec.jsp" />
	<psdi:tabbody tabgroup="safepl" tabid="locktag" include="locktag.jsp" />

</form>
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\sgtwocm\safepl.jsp. -->