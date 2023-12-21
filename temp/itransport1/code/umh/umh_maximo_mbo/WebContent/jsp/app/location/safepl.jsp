<!-- begin jsp\app\location\safepl.jsp. -->

<%--
*********************************************************************************************************
Name: safepl.jsp

Safety Plans for Locations.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="128kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.location.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>


<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<html>
<head>
<title>MAXIMO - Locations - Safety</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<%@ include file="../../common/system/navbar.jsp" %>

<%@ include file="tabbar.jsp" %>


<form name="mainForm" method="post" action="safepl.jsp?">

	<psdi:grid id="grid1" colwidths="102,100,778" form="mainForm" border="true" left="15" vspacing="-10">
		<!-- Row One -->
			<psdi:textinput label="Location:"		gridrow="1" gridcol="2" mboattribute="location"		title="Location"				mbosetid="rec" 		displaytype="DEFAULT"/>
			<psdi:textinput 						gridrow="1" gridcol="3" mboattribute="description"  title="Location Description"	mbosetid="rec"		displaytype="DESCRIPTION" 	lookup="longdesc"			defaultfocus="true"/>
	</psdi:grid>


			<psdi:tabgroup id="safepl" tabcount="4" type="table" param="tabletab" left="15">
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
</form>
	<psdi:tabbody tabgroup="safepl" tabid="hazmaterials" include="hazmaterials.jsp"/>
	<psdi:tabbody tabgroup="safepl" tabid="hazprec" include="hazprec.jsp" />
	<psdi:tabbody tabgroup="safepl" tabid="locktag" include="locktag.jsp" />
	<psdi:tabbody tabgroup="safepl" tabid="saferel" include="saferel.jsp"	/>
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\location\safepl.jsp. -->