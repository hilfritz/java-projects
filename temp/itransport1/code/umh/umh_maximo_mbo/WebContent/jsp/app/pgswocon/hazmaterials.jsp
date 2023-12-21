<!-- begin jsp\app\wotrack\hazmaterials.jsp. -->

<%--
*********************************************************************************************************
Name: hazmaterials.jsp

This is the include for the safety plan page, hazardous materials tab.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>
<%@ include file="../../common/system/header.jsp" %>


<psdi:grid id="grid1"  vspacing="0" left="17" border="true" height="300">

<form name="mainForm2" method="post" action="safepl.jsp">
<!--  Hazards Table -->

<psdi:table id="hz_table"
	mbosetid="WOHazMat"
	parentmbo="rec"
	relationship="WOSLHAZMATENABLED"
	scope="sacontext"
	startrow="0"
	rowsperpage="9"
	title="Hazardous Materials"
	tabletype="editable"
	form="mainForm2">

<psdi:tablebody norowmsg="No hazardous materials found." enablefilter="true">
	<psdi:columndefinition description="Hazard"				dataattribute="hazardid"	width="16%"/>
     <psdi:columndefinition description="Description"		dataattribute="hazarddescription" sortable="false"/>
     <psdi:columndefinition description="Related Location"	dataattribute="location"  width="16%"/>
     <psdi:columndefinition description="Related Equipment"	dataattribute="eqnum"  width="16%"/>

</psdi:tablebody>

<psdi:grid id="Tblbuttons1" buttons="1" form="mainForm2" >
	<psdi:tablebutton text="New Row" buttontype="new"/>
</psdi:grid>


<psdi:tabledetails>
<psdi:grid id="4" border="true" form="mainForm2">

		<psdi:grid id="grid3"  left="0" colwidths="140,110,300,110,100,180" form="mainForm2" 	height="140">
			<psdi:textinput label="Hazard:"				gridrow="1" gridcol="2" 		mbosetid="WOHazMat"		mboattribute="hazardid"				defaultfocus="true"	displaytype="DEFAULT"	 lookup="hazards"	menutype="NORMAL"	applink="hazards"/>
			<psdi:textinput title="Hazard Description:"		gridrow="1" gridcol="3" 		mbosetid="WOHazMat" 	mboattribute="hazarddescription"	displaytype="DESCRIPTION" />
			<psdi:textinput label="MSDS:"					gridrow="1" gridcol="5"			mbosetid="WOHazMat"		mboattribute="msdsnum"				displaytype="DEFAULT" />
		</psdi:grid>
		<psdi:grid id="grid8"  left="0" border="true" colwidths="120,100,100,100" form="mainForm2"  title="NFPA Rating"    height="100" top="50">
			<psdi:textinput label="Health :"			gridrow="1" gridcol="2"		mbosetid="WOHazMat"	 	mboattribute="healthrating"			displaytype="DEFAULT"/>
			<psdi:textinput label="Flammability :"		gridrow="1" gridcol="4" 		mbosetid="WOHazMat"		mboattribute="flammabilityrating"	displaytype="DEFAULT"/>
			<psdi:textinput label="Reactivity :"		gridrow="2" gridcol="2" 		mbosetid="WOHazMat" 	mboattribute="reactivityrating"		displaytype="DEFAULT"/>
			<psdi:textinput label="Contact :"			gridrow="2" gridcol="4" 		mbosetid="WOHazMat"		mboattribute="contactrating"		displaytype="DEFAULT"/>
		</psdi:grid>
		<psdi:grid id="grid9"  left="419" border="true" colwidths="110,110,321"  form="mainForm2"  title="Related Assets" height="100" top="50">
			<psdi:textinput label="Location:"		gridrow="1" gridcol="2" 		mbosetid="WOHazMat" 	mboattribute="location"				displaytype="DEFAULT"		lookup="locations"	menutype="EQLOC" applink="location"/>
			<psdi:textinput title="Description:"	gridrow="1" gridcol="3" 		mbosetid="WOHazMat" 	mboattribute="assetdescription"		displaytype="DESCRIPTION"	readonly="true"/>
			<psdi:textinput label="Equipment:"		gridrow="2" gridcol="2" 		mbosetid="WOHazMat" 	mboattribute="eqnum"				displaytype="DEFAULT"	lookup="equipment"	menutype="EQLOC" applink="equipmnt" />
		</psdi:grid>

		<psdi:grid id="TblButtons2" buttons="3" form="mainForm2"    >
			<psdi:tablebutton text="New Row" buttontype="new" default="true"/>
			<psdi:tablebutton text="Done" buttontype="close"/>
			<psdi:tablebutton text="Delete"		buttontype="delete"/>
		</psdi:grid>
	</psdi:grid>


</psdi:tabledetails>

</psdi:table>
</psdi:grid>
</form>

<!-- end jsp\app\wotrack\hazmaterials.jsp. -->