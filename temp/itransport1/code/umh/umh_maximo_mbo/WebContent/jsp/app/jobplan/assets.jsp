<!-- begin jsp\app\jobplan\assets.jsp.   -->
<%--
*********************************************************************************************************
Name: assets.jsp

Job Plans Main Form.
This page is used to provide a list of the tasks, materials, labor, and tools required for a job.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.jobplan.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>


<!-- Include handlers here -->
<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<html>
<head>
<title>MAXIMO - Job Plans - Work Assets</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>

<form name="mainForm" method="post" action="assets.jsp">

	<psdi:grid id="grid1" colwidths="100,100,300,480" border="true" form="mainForm" left="17" vspacing="-10">
		<psdi:textinput label="Job Plan:"				gridrow="1" gridcol="2"		mbosetid="rec" 		mboattribute="jpnum"			displaytype="DEFAULT"		/>
		<psdi:textinput title="Job Plan Description"  	gridrow="1" gridcol="3"		mbosetid="rec"		mboattribute="description"		displaytype="DESCRIPTION"	lookup="longdesc" />
	</psdi:grid>

<psdi:table id="jpassets_table"
	mbosetid="JPAssets"
	parentmbo="rec"
	relationship="JPASSETSPLINK"
	form="mainForm"
	rowsperpage="6"
	title="Work Assets and Safety Plans"
	tabletype="editable">

	<psdi:tablebody norowmsg="No assets found." enablefilter="true">
		  <psdi:columndefinition description="Location"  dataattribute="location" width="9%"/>
		  <psdi:columndefinition description="Equipment"  dataattribute="eqnum" width="9%"/>
		  <psdi:columndefinition description="Item"  dataattribute="itemnum" width="6%"/>
		  <psdi:columndefinition description="Description"  dataattribute="assetdescription" sortable="n"width="25%"/>
		  <psdi:columndefinition description="Safety Plan" dataattribute="safetyplanid" width="9%"/>
		  <psdi:columndefinition description="Safety Plan Description" dataattribute="safetyplan.description" sortable="n" width="25%"/>
		  <psdi:columndefinition description="Default?"  dataattribute="isdefaultassetsp" width="6%"	/>
		  <psdi:columndefinition description="Work Type"  dataattribute="wotypewhenpurch" width="7%"	/>
	</psdi:tablebody>

	<psdi:grid id="buttongrid1" buttons="1">
		<psdi:tablebutton text="New Row" buttontype="new"/>
	</psdi:grid>

	<psdi:tabledetails>
		<psdi:grid id="outergrid" colwidths="980" form="mainForm" gridpadding="10" border="true">
			<psdi:grid id="grid3" colwidths="168,100,140,110,300,160" form="mainForm">
				<psdi:textinput label="Location:"						gridrow="1" gridcol="2" 	mbosetid="JPAssets"		mboattribute="location" 		lookup="locations" menutype="EQLOC" applink="location" defaultfocus="true"/>
				<psdi:textinput label="Safety Plan:"					gridrow="1" gridcol="4" 	mbosetid="JPAssets"		mboattribute="safetyplanid" 	lookup="safetyplan"	menutype="normal" applink="safeplan"/>
				<psdi:textinput title="Safety Plan Description:"			gridrow="1" gridcol="5" 	mbosetid="JPAssets"		mboattribute="safetyplan.description"	displaytype="DESCRIPTION"  readonly="true" lookup="longdesc"  longdescreadonly="true" sizeintable="30"/>

				<psdi:textinput label="Equipment:"						gridrow="2" gridcol="2" 	mbosetid="JPAssets"  	mboattribute="eqnum" 			lookup="equipment" menutype="EQLOC" applink="equipmnt"/>
				<psdi:checkbox label="Default Safety Plan?"				gridrow="2" gridcol="4" 	mbosetid="JPAssets"		mboattribute="isdefaultassetsp"/>
				<psdi:textinput label="Item:"							gridrow="3" gridcol="2" 	mbosetid="JPAssets"		mboattribute="itemnum"	 		lookup="item" menutype="ITEM" applink="item"	secondapplink="inventor"/>
			</psdi:grid>
			<psdi:grid id="grid4" colwidths="168,300,190,40,100,180" form="mainForm" >
				<psdi:textinput label="Eq / Loc / Item Description:"		gridrow="1" gridcol="2" 	mbosetid="JPAssets"		mboattribute="assetdescription" 		displaytype="DESCRIPTION" readonly="true" lookup="longdesc" longdescreadonly="true" sizeintable="30"/>
				<psdi:checkbox label="Create WO When Purchased?"			gridrow="1" gridcol="4"		mbosetid="JPAssets"		mboattribute="woreqwhenpurch" 	value="woreqwhenpurch" />
				<psdi:textinput label="Work Type:"						gridrow="1" gridcol="6" 	mbosetid="JPAssets"		mboattribute="wotypewhenpurch"			displaytype="DEFAULT"  lookup="worktype"/>
			</psdi:grid>

			<psdi:grid id="buttongrid2" buttons="3" form="mainForm">
				<psdi:tablebutton text="New Row" buttontype="new" default="true"/>
				<psdi:tablebutton text="Done" buttontype="close"/>
				<psdi:tablebutton text="Delete"		buttontype="delete"/>
			</psdi:grid>
		</psdi:grid>
	</psdi:tabledetails>
</psdi:table>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\jobplan\assets.jsp.   -->