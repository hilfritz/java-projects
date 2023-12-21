<!-- begin jsp\app\pm\main.jsp.   -->
<%--
*********************************************************************************************************
Name: main.jsp

PM's Main Form.
This page is used to create a new pm, view an existing pm, and edit a pm.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.pm.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<%--  set, rec, query, bookmarks, tempforkey, & prefs beans --%>
<psdi:standardappsets mboname="PM" actionclass="psdi.jsp.app.pm.Actions" orderby="pmnum" />

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<html>

<head>
<title>MAXIMO - Preventive Maintenance - PM</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>

<form name="mainForm" method="post" action="main.jsp?delayedValidation=mainForm">

	<!--Main PM Section-->
	<psdi:grid id="grid2" border="true" colwidths="118,110,340,250,162"  height="50"	form="mainForm" border="true" left="15" vspacing="-10">
			<psdi:textinput label="PM:"			gridrow="1" gridcol="2"		mbosetid="rec"	mboattribute="pmnum"/>
			<psdi:textinput 					gridrow="1" gridcol="3"		mbosetid="rec"	mboattribute="description"	displaytype="DESCRIPTION"	lookup="longdesc"  />
			<psdi:checkbox	label="Master PM?"	gridrow="1" gridcol="5" 	mbosetid="rec"	mboattribute="ismasterpm"/>
	</psdi:grid>

	<psdi:grid id="grid4" border="true" title="Work Assets" colwidths="118,110,340,300,112" height="110"	form="mainForm" border="true" left="15" vspacing="-10">
			<psdi:textinput label="Location:"	gridrow="1" gridcol="2" 	mbosetid="rec" 	mboattribute="location"					lookup="locations"	menutype="eqloc"	applink="location" />
			<psdi:textinput 					gridrow="1" gridcol="3" 	mbosetid="rec"	mboattribute="locations.description"	displaytype="DESCRIPTION"	lookup="longdesc"	longdescreadonly="true" readonly="true" />
			<psdi:textinput label="Equipment:"	gridrow="2" gridcol="2" 	mbosetid="rec"	mboattribute="eqnum"					lookup="equipment"	menutype="eqloc"	applink="equipmnt" />
			<psdi:textinput 					gridrow="2" gridcol="3" 	mbosetid="rec"	mboattribute="equipment.description"	displaytype="DESCRIPTION"	lookup="longdesc"	longdescreadonly="true" readonly="true" />
			<psdi:textinput label="Route:"		gridrow="3" gridcol="2" 	mbosetid="rec"	mboattribute="route"					lookup="routes"	menutype="normal"	applink="routes" />
			<psdi:textinput 					gridrow="3" gridcol="3" 	mbosetid="rec"	mboattribute="routes.description"		displaytype="DESCRIPTION"	lookup="longdesc"	longdescreadonly="true" readonly="true" />
			<psdi:checkbox	label="Change Status on Tasks & Child Work Orders?"	gridrow="1" gridcol="5" mboattribute="changechildstatus"	mbosetid="rec" value="changechildstatus"/>
	</psdi:grid>

	<!--Details Section-->
<psdi:grid id="grid5" 	border="true"	title="Details"	colwidths="118,110,752"	height="170"	form="mainForm" border="true" left="15" vspacing="-10">

			<psdi:textinput label="Next Job Plan:"		gridrow="1" gridcol="2"		mbosetid="rec"	mboattribute="jpnum"		lookup="jobplan"		menutype="normal" applink="jobplan" />
			<psdi:textinput 							gridrow="1" gridcol="3" 	mbosetid="rec"	mboattribute="jobplan.description"	displaytype="DESCRIPTION"	lookup="longdesc"	longdescreadonly="true" readonly="true" />

	<psdi:grid id="grid7" colwidths="118,157,152,230,159,152" form="mainForm"	>
			<psdi:textinput label="Supervisor:"			gridrow="1" gridcol="2" 	mbosetid="rec"	mboattribute="supervisor"	lookup="labor"	menutype="normal"	applink="labor"/>
			<psdi:textinput label="Work Order Status:" 	gridrow="1" gridcol="4" 	mbosetid="rec"	mboattribute="wostatus"		lookup="valuelist"/>
			<psdi:textinput label="Storeroom:" 			gridrow="1" gridcol="6" 	mbosetid="rec"	mboattribute="storeloc"		lookup="storeroom" menutype="normal" applink="storeroom"/>
			<psdi:textinput label="Crew:"				gridrow="2" gridcol="2" 	mbosetid="rec"	mboattribute="crewid"		lookup="valuelist"/>
			<psdi:textinput label="WO Priority:"	 	gridrow="2" gridcol="4" 	mbosetid="rec"	mboattribute="priority"		displaytype="PRIORITYOP"/>
			<psdi:checkbox	label="Lead Time Active?"	gridrow="2" gridcol="6" 	mbosetid="rec"	mboattribute="leadtimeactive"/>
			<psdi:textinput label="GL Account:"			gridrow="3" gridcol="2" 	mbosetid="rec"	mboattribute="glaccount"	displaytype="GLACCOUNT"		lookup="glnavigator"/>
			<psdi:textinput label="Work Type:"		 	gridrow="3" gridcol="4" 	mbosetid="rec"	mboattribute="worktype"		lookup="worktype"/>
			<psdi:textinput	label="Lead Time (Days):"	gridrow="3" gridcol="6" 	mbosetid="rec"	mboattribute="leadtime" displaytype="PRIORITYOP" />
			<psdi:checkbox  label="Interruptible?"		gridrow="4" gridcol="2"		mbosetid="rec"  mboattribute="interruptable"/>
	</psdi:grid>
</psdi:grid>

<!--Source Section-->
<psdi:grid id="grid8" title="Source" colwidths="118,110,340,250,162" height="70" form="mainForm" border="true" left="15" vspacing="-10">
          <psdi:textinput label="Master PM:" 		gridrow="1" gridcol="2"		mbosetid="rec"	mboattribute="masterpm"		lookup="pm"/>
          <psdi:textinput 						gridrow="1" gridcol="3"		mbosetid="rec"	mboattribute="masterpm.description"	displaytype="DESCRIPTION"	lookup="longdesc"  />
          <psdi:checkbox label="Override Master PM Updates?"	gridrow="1" gridcol="5"	mboattribute="overridemasterupd"	mbosetid="rec"  mboattribute="overridemasterupd"/>
</psdi:grid>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!--end jsp\app\pm\main.jsp  -->

