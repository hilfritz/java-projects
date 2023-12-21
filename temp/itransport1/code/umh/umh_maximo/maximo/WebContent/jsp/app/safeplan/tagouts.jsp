<!-- begin jsp\app\safeplan\tagouts.jsp.   -->
<%--
*********************************************************************************************************
Name: tagouts.jsp

Safety Plan's Tag Outs Form.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.safeplan.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>


<!-- Include handlers here -->
<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<html>

<head>
<title>MAXIMO - Safety Plans - Tag Outs</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<!-- Include navbar here -->
<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>

<form name="mainForm" method="post" action="tagouts.jsp">

<psdi:grid id="grid1" colwidths="155,100,725" form="mainForm" border="true" left="15" vspacing="-10">
		<psdi:textinput label="Safety Plan:"				gridrow="1" gridcol="2"			mbosetid="rec"		mboattribute="safetyplanid"		displaytype="DEFAULT"	 />
		<psdi:textinput title="Safety Plan Description:"		gridrow="1" gridcol="3"			mbosetid="rec"		mboattribute="description"		displaytype="DESCRIPTION"		lookup="longdesc"/>
</psdi:grid>

<psdi:table id="hazardstag_table"
	mbosetid="HazardsTag"
	parentmbo="rec"
	relationship="ASSOCHAZTAG"
	scope="sacontext"
	rowsperpage="3"
	title="Hazards"
	form="mainForm"
	tabletype="editable">

	<psdi:tablebody norowmsg="No hazards found." enablefilter="true">
		<psdi:columndefinition description="Hazard" 			 	dataattribute="hazardid"	sortable="n" width="9%"/>
		<psdi:columndefinition description="Description" 			dataattribute="hazarddescription" 	sortable="n"	width="30%"/>
            <psdi:columndefinition description="Work Location" 			dataattribute="worklocation"	width="14%" sortable="n"/>
            <psdi:columndefinition description="Work Equipment" 	 	dataattribute="workequipment"	width="14%" sortable="n"/>
		<psdi:columndefinition description="Description" 		 	dataattribute="workassetdescription" sortable="n"	width="30%"/>
	</psdi:tablebody>

	<psdi:grid id="Tblbuttons1" buttons="1" form="mainForm">
		<psdi:tablebutton text="New Row" buttontype="new"/>
	</psdi:grid>

	<psdi:tabledetails>
	<psdi:grid id="grid3" colwidths="152,110,150,80,150,110,228" form="mainForm" left="15" gridpadding="10" border="true" form="mainForm">
			<psdi:textinput label="Hazard:"						gridrow="1" gridcol="2" 		mbosetid="HazardsTag"		mboattribute="hazardid"				displaytype="DEFAULT"	 		defaultfocus="true"	menutype="normal"	applink="hazards"	lookup="hazards" required="true"/>
			<psdi:textinput title="Hazard Description:" size="35" gridrow="1" gridcol="3" 		mbosetid="HazardsTag"  		mboattribute="hazarddescription"	displaytype="DESCRIPTION" 		readonly="true" />
                  <psdi:textinput label="Work Location:"				gridrow="2" gridcol="2" 		mbosetid="HazardsTag"		mboattribute="worklocation"			displaytype="DEFAULT"		menutype="EQLOC"	applink="location"	lookup="locations" />
                  <psdi:textinput title="Work Asset Description:"	 size="35" 	gridrow="2" gridcol="3" 		mbosetid="HazardsTag"		mboattribute="workassetdescription"	displaytype="DESCRIPTION" 		readonly="true" />
                  <psdi:textinput label="Related Location:"			gridrow="2" gridcol="6"			mbosetid="HazardsTag"		mboattribute="location"				displaytype="DEFAULT" 			menutype="EQLOC"	applink="location"	lookup="locations"/>
			<psdi:textinput title="Related Asset Description:"  size="35" 	gridrow="2" gridcol="7" 		mbosetid="HazardsTag"		mboattribute="assetdescription"		displaytype="DESCRIPTION" 		readonly="true" />
                  <psdi:textinput label="Work Equipment:"				gridrow="3" gridcol="2" 		mbosetid="HazardsTag"		mboattribute="workequipment"		displaytype="DEFAULT"		menutype="EQLOC"	applink="equipmnt"	lookup="equipment" />
			<psdi:textinput label="Related Equipment:"			gridrow="3" gridcol="6" 		mbosetid="HazardsTag"		mboattribute="eqnum"				displaytype="DEFAULT" 			menutype="EQLOC"	applink="equipmnt"	lookup="equipment" />

		<psdi:grid id="TblButtons2" buttons="3" form="mainForm" top="70">
			<psdi:tablebutton text="New Row" buttontype="new" default="true"/>
			<psdi:tablebutton text="Done" buttontype="close"/>
			<psdi:tablebutton text="Delete"		buttontype="delete"/>
		</psdi:grid>
	</psdi:grid>
	</psdi:tabledetails>

</psdi:table>
</form>

<form name="mainForm2" method="post" action="tagouts.jsp">

<psdi:table id="tagout_table"
	mbosetid="Tagout"
	parentmbo="HazardsTag"
	relationship="SPLLTAGOUTS"
	scope="sacontext"
	startrow="0"
	rowsperpage="3"
	titleattributes="hazardid"
	form="mainForm2"
	title="Tag Out Procedures for {0}"
      parentemptytitle="Tag Out Procedures"
	tabletype="editable"
      vspacing="-10">

	<psdi:tablebody norowmsg="No tag out procedures found." enablefilter="true">
		<psdi:columndefinition description="Tag Out ID" 			 	dataattribute="tagoutid"	width="9%" sortable="n"/>
		<psdi:columndefinition description="Location to Tag Out" 	 	dataattribute="tagoutlocation"	width="15%" sortable="n"/>
		<psdi:columndefinition description="Equipment to Tag Out" 		dataattribute="tagouteqnum"		width="18%" sortable="n"/>
		<psdi:columndefinition description="Description" 			 	dataattribute="assetdescription" sortable="n"/>
		<psdi:columndefinition description="Required State" 		 	dataattribute="singletagout.requiredstate"	width="14%" sortable="n"/>
	</psdi:tablebody>

	<psdi:grid id="Tblbuttons3" buttons="1" form="mainForm2">
		<psdi:tablebutton text="New Row" buttontype="new"/>
	</psdi:grid>

	<psdi:tabledetails>
	<psdi:grid id="grid6" colwidths="152,110,130,100,185,303" form="mainForm2" left="15" gridpadding="10" border="true">
			<psdi:textinput label="Tag Out ID:"						gridrow="1" gridcol="2" 		mbosetid="Tagout"		mboattribute="tagoutid"						displaytype="DEFAULT"	 	lookup="tagout"	defaultfocus="true" required="true"/>
			<psdi:textinput title="Tag Out Description:"			gridrow="1" gridcol="3" 		mbosetid="Tagout"		mboattribute="tagoutdescription"			displaytype="DESCRIPTION"	readonly="true" />
                  <psdi:textinput label="Location to Tag Out:"			gridrow="2" gridcol="2" 		mbosetid="Tagout"		mboattribute="tagoutlocation"				displaytype="DEFAULT"		menutype="EQLOC"	applink="location"	lookup="locations" />
                  <psdi:textinput title="Loc / Eq Description:"			gridrow="2" gridcol="3" 		mbosetid="Tagout"		mboattribute="assetdescription"				displaytype="DESCRIPTION"	readonly="true" />
			<psdi:textinput label="Equipment to Tag Out:"			gridrow="3" gridcol="2" 		mbosetid="Tagout"  		mboattribute="tagouteqnum"					displaytype="DEFAULT"		menutype="EQLOC"	applink="equipmnt"	lookup="equipment" />
			<psdi:textinput label="Required State:"					gridrow="4" gridcol="2" 		mbosetid="Tagout"		mboattribute="singletagout.requiredstate"	displaytype="DEFAULT"		readonly="true"/>
			<psdi:textinput label="Apply Sequence:"					gridrow="4" gridcol="4" 		mbosetid="Tagout"		mboattribute="applyseq"						displaytype="DEFAULT"		readonly="true"/>
			<psdi:textinput label="Remove Sequence:"				gridrow="4" gridcol="6" 		mbosetid="Tagout"		mboattribute="removeseq"					displaytype="DEFAULT"		readonly="true"/>
		<psdi:grid id="TblButtons4" buttons="3" form="mainForm2" top="90">
			<psdi:tablebutton text="New Row" buttontype="new" default="true"/>
			<psdi:tablebutton text="Done" buttontype="close"/>
			<psdi:tablebutton text="Delete"		buttontype="delete"/>
		</psdi:grid>
	</psdi:grid>
	</psdi:tabledetails>

</psdi:table>
</form>

<form name="mainForm3" method="post" action="tagouts.jsp">

<psdi:table id="lockout_table"
	mbosetid="Taglock"
	parentmbo="Tagout"
	relationship="TAGLOCK"
	scope="sacontext"
	startrow="0"
	rowsperpage="5"
	titleattributes="tagoutid"
	form="mainForm3"
	title="Lock Out Operations for {0}"
      parentemptytitle="Lock Out Operations"
      tabletype="editable"
      vspacing="-20">

	<psdi:tablebody norowmsg="No lock out operations found." enablefilter="true">
		<psdi:columndefinition description="Location" 			 	dataattribute="lockout.location"  sortable="n"	width="9%"/>
		<psdi:columndefinition description="Equipment" 			 	dataattribute="lockout.eqnum"	 sortable="n" width="9%"/>
		<psdi:columndefinition description="Description" 			dataattribute="lockout.devicedescription" sortable="n"/>
		<psdi:columndefinition description="Required State" 	 	dataattribute="lockout.requiredstate"  sortable="n"	width="12%"/>
		<psdi:columndefinition description="Apply Sequence" 	 	dataattribute="applyseq"	width="14%"/>
		<psdi:columndefinition description="Remove Sequence" 	 	dataattribute="removeseq"	width="14%"/>
	</psdi:tablebody>

	<psdi:tabledetails>
	<psdi:grid id="grid9" colwidths="152,90,200,100,185,253" form="mainForm3" left="15" gridpadding="10" border="true">
			<psdi:textinput label="Location:"						gridrow="1" gridcol="2" 	mbosetid="Taglock"  	mboattribute="lockout.location"				displaytype="DEFAULT"		menutype="EQLOC"	applink="location"	lookup="locations" readonly="true"/>
			<psdi:textinput label="Loc / Eq / Device Description:"					gridrow="1" gridcol="4" 	mbosetid="Taglock"		mboattribute="lockout.devicedescription"	displaytype="DESCRIPTION"	readonly="true"/>
                  <psdi:textinput label="Equipment:"						gridrow="2" gridcol="2" 	mbosetid="Taglock"		mboattribute="lockout.eqnum"				displaytype="DEFAULT"		menutype="EQLOC"	applink="equipmnt"	lookup="equipment"  defaultfocus="true" readonly="true"/>
			<psdi:textinput label="Required State:"					gridrow="3" gridcol="2" 	mbosetid="Taglock"		mboattribute="lockout.requiredstate"		displaytype="DEFAULT"		readonly="true"/>
			<psdi:textinput label="Apply Sequence:"					gridrow="3" gridcol="4" 	mbosetid="Taglock"		mboattribute="applyseq"						displaytype="DEFAULT"		readonly="true"/>
			<psdi:textinput label="Remove Sequence:"				gridrow="3" gridcol="6" 	mbosetid="Taglock"		mboattribute="removeseq"					displaytype="DEFAULT"		readonly="true"/>

		<psdi:grid id="TblButtons5" buttons="1" form="mainForm3" top="70">
			<psdi:tablebutton text="Done" buttontype="close"/>
		</psdi:grid>
	</psdi:grid>
 	</psdi:tabledetails>

</psdi:table>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>


<!-- end jsp\app\safeplan\tagouts.jsp.   -->