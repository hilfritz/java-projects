<!-- begin jsp\app\location\locktag.jsp. -->

<%--
*********************************************************************************************************
Name: locktag.jsp

This is the include for the Equipment safety plan page, lock out/tag out tab.

Copyright 2000 PSDI and MRO.com, Inc.
*********************************************************************************************************
--%>
<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm2" method="post" action="safepl.jsp">
<psdi:grid id="grid1" left="17" vspacing="-19" border="true" >
<psdi:table id="hz_table"
	mbosetid="hazardstoelim"
	parentmbo="rec"
	relationship="SAFETYLEXTAGOUT"
	rowsperpage="3"
	title="Hazards"
	form="mainForm2"
	tabletype="editable">


<psdi:tablebody norowmsg="No hazards found."	enablefilter="true">
	<psdi:columndefinition description="Hazard"  			dataattribute="hazardid" />
    <psdi:columndefinition description="Description"  		dataattribute="hazard.description" 	sortable="false"	showfilterfield="true"/>
</psdi:tablebody>

<psdi:grid id="Tblbuttons1" buttons="1" form="mainForm2">
	<psdi:tablebutton text="New Row" buttontype="new"/>
</psdi:grid>
	<psdi:tabledetails>
		<psdi:grid id="grid3" colwidths="100,110,300,120,330" form="mainForm2" 	gridpadding="15"	border="true">
			<psdi:textinput label="Hazard:"				gridrow="1" gridcol="2" 				mbosetid="hazardstoelim"		mboattribute="hazardid"				displaytype="DEFAULT"	 lookup="hazards"		menutype="normal"	applink="hazards"	defaultfocus="true" required="true"/>
			<psdi:textinput title="Description:"			gridrow="1" gridcol="3" 				mbosetid="hazardstoelim"  		mboattribute="hazard.description"	displaytype="DESCRIPTION" lookup="longdesc"  readonly="true" longdescreadonly="true"/>
			<psdi:textinput label="Hazard Type:"			gridrow="1" gridcol="5" 				mbosetid="hazardstoelim"  		mboattribute="hazard.hazardtype"	displaytype="DEFAULT"	lookup="valuelist" readonly="true"/>

			<psdi:grid id="TblButtons2"  buttons="3" form="mainForm2" top="50">
				<psdi:tablebutton text="New Row" buttontype="new"	default="true"/>
				<psdi:tablebutton text="Done" buttontype="close"/>
				<psdi:tablebutton text="Delete"		buttontype="delete"/>
			</psdi:grid>

		</psdi:grid>

	</psdi:tabledetails>

</psdi:table>

</form>
<form name="mainForm3" method="post" action="safepl.jsp">
<psdi:table id="tagout_table"
	mbosetid="tagoutprocs"
	parentmbo="hazardstoelim"
	relationship="SAFETYLEXTAG"
	rowsperpage="3"
	titleattributes="hazardid"
	title="Tag Out Procedures for {0}"
      parentemptytitle="Tag Out Procedures"
	form="mainForm3"
      tabletype="editable"
      vspacing="-10">

	<psdi:tablebody norowmsg="No tag outs found."	enablefilter="true">
		<psdi:columndefinition description="Tag Out ID"  	dataattribute="tagoutid"/>
		<psdi:columndefinition description="Description"  	dataattribute="tagout.description"	sortable="false"	showfilterfield="true"/>
		<psdi:columndefinition description="Location"  		dataattribute="tagout.location"		sortable="false"	showfilterfield="true"/>
		<psdi:columndefinition description="Equipment"  	dataattribute="tagout.eqnum"		sortable="false"	showfilterfield="true"/>
	</psdi:tablebody>

	<psdi:grid id="Tblbuttons3" buttons="1" form="mainForm3">
		<psdi:tablebutton text="New Row" buttontype="new"/>
	</psdi:grid>

	<psdi:tabledetails>
		<psdi:grid id="outer_grid" colwidths="960" form="mainForm3" gridpadding="15"	border="true">
			<psdi:grid id="grid6" colwidths="150,110,300,110,280" form="mainForm3" >
				<psdi:textinput label="Tag Out ID:"		gridrow="1" gridcol="2" 		mbosetid="tagoutprocs"	mboattribute="tagoutid"					displaytype="DEFAULT" 		lookup="tagout"	menutype="normal"	applink="taglocks" defaultfocus="true" required="true"/>
				<psdi:textinput title="Tag Out Description:"	gridrow="1" gridcol="3" 		mbosetid="tagoutprocs"	mboattribute="tagout.description"		displaytype="DESCRIPTION"	lookup="longdesc"  readonly="true" longdescreadonly="true"/>
				<psdi:textinput label="Location to Tag Out:"	gridrow="2" gridcol="2" 		mbosetid="tagoutprocs"	mboattribute="tagout.location"			displaytype="DEFAULT"	menutype="eqloc"		lookup="locations"	readonly="true"	/>
				<psdi:textinput title="Loc/Eq Description:"	gridrow="2" gridcol="3" 		mbosetid="tagoutprocs"	mboattribute="tagout.assetdescription"	displaytype="DESCRIPTION"	lookup="longdesc"	readonly="true"		longdescreadonly="true"/>
				<psdi:textinput label="Equipment to Tag Out:" gridrow="3" gridcol="2" 	mbosetid="tagoutprocs"	mboattribute="tagout.eqnum"				displaytype="DEFAULT"	menutype="eqloc"	applink="equipmnt" 		lookup="equipment"  readonly="true" />
			</psdi:grid>
			<psdi:grid id="grid6" colwidths="150,110,120,110,150,310" form="mainForm3" >
				<psdi:textinput label="Required State:"			gridrow="1" gridcol="2" 		mbosetid="tagoutprocs"	mboattribute="tagout.requiredstate"		displaytype="DEFAULT"		readonly="true"/>
				<psdi:textinput label="Apply Sequence:"			gridrow="1" gridcol="4" 		mbosetid="tagoutprocs"	mboattribute="applyseq"					displaytype="YORN"		/>
				<psdi:textinput label="Remove Sequence:"		gridrow="1" gridcol="6" 		mbosetid="tagoutprocs"	mboattribute="removeseq"				displaytype="YORN"		/>
			</psdi:grid>
			<psdi:grid id="TblButtons4"  buttons="3" form="mainForm3"		>
				<psdi:tablebutton text="New Row" 	buttontype="new"		default="true"/>
				<psdi:tablebutton text="Done" 		buttontype="close"/>
				<psdi:tablebutton text="Delete"		buttontype="delete"/>
			</psdi:grid>

			</psdi:grid>

</psdi:tabledetails>
</psdi:table>

</form>
<form name="mainForm4" method="post" action="safepl.jsp">

<psdi:table id="lockout_table"
	mbosetid="lockoutops"
	parentmbo="tagoutprocs"
	relationship="TAGLOCK"
	rowsperpage="5"
	titleattributes="tagoutid"
	title="Lock Out Operations for {0}"
      parentemptytitle="Lock Out Operations"
	form="mainForm4"
	tabletype="editable"
      width="960"
      vspacing="-20">

	<psdi:tablebody norowmsg="No lock outs found."	enablefilter="true">
		<psdi:columntextinput 	description="Location"  			mboattribute="lockout.location"				sortable="false" 		showfilterfield="true"	lookup="locations" menutype="EQLOC" readonly="true"/>
		<psdi:columntextinput 	description="Equipment"  			mboattribute="lockout.eqnum"				sortable="false"		showfilterfield="true"	lookup="equipment" menutype="EQLOC" applink="equipmnt"	readonly="true"/>
		<psdi:columntextinput 	description="Description"  			mboattribute="lockout.devicedescription"	sortable="false"		showfilterfield="true"	displaytype="DESCRIPTION"	lookup="longdesc"	readonly="true"	longdescreadonly="true" />
		<psdi:columntextinput 	description="Required State"  		mboattribute="lockout.requiredstate"		sortable="false"		showfilterfield="true"	readonly="true"/>
		<psdi:columndefinition 	description="Apply Sequence"  		dataattribute="applyseq"					sortable="false"		showfilterfield="true"/>
		<psdi:columndefinition 	description="Remove Sequence"  		dataattribute="removeseq"					sortable="false"		showfilterfield="true"/>
	</psdi:tablebody>
	<psdi:tabledetails>
		<psdi:grid id="outer_grid" colwidths="960"  form="mainForm4"  border="true" height="115">
			<psdi:grid id="grid9" colwidths="120,325,300,110,100"  form="mainForm4"  >
				<psdi:textinput label="Lock Out ID:"			gridrow="1" gridcol="2" 		mbosetid="lockoutops"		mboattribute="lockoutid"					displaytype="DEFAULT"  lookup="lockout" 	/>
				<psdi:textinput label="Location:"				gridrow="2" gridcol="2" 		mbosetid="lockoutops"  		mboattribute="lockout.location"				displaytype="DEFAULT" lookup="locations" menutype="EQLOC"  defaultfocus="true" readonly="true"/>
				<psdi:textinput label="Loc/Eq/Device Description:"	gridrow="2" gridcol="3" 	mbosetid="lockoutops"  		mboattribute="lockout.devicedescription"	displaytype="DESCRIPTION" 	lookup="longdesc"	readonly="true"	longdescreadonly="true"/>
				<psdi:textinput label="Equipment:"				gridrow="3" gridcol="2" 		mbosetid="lockoutops"		mboattribute="lockout.eqnum"				displaytype="DEFAULT" lookup="equipment" menutype="EQLOC" applink="equipmnt" 	readonly="true"/>
			</psdi:grid>
			<psdi:grid id="grid10" colwidths="120,110,150,110,150,210,100"  form="mainForm4"  >
				<psdi:textinput label="Required State:"			gridrow="1" gridcol="2" 	mbosetid="lockoutops"  		mboattribute="requiredstate"		displaytype="DEFAULT"	readonly="true"/>
				<psdi:textinput label="Apply Sequence:"			gridrow="1" gridcol="4" 	mbosetid="lockoutops"  		mboattribute="applyseq"			displaytype="YORN"			readonly="true"/>
				<psdi:textinput label="Remove Sequence:"		gridrow="1" gridcol="6" 	mbosetid="lockoutops"  		mboattribute="removeseq"			displaytype="YORN"		readonly="true"/>
			</psdi:grid>
		</psdi:grid>
	</psdi:tabledetails>

</psdi:table>

</psdi:grid>
</form>
<!-- end jsp\app\location\locktag.jsp. -->