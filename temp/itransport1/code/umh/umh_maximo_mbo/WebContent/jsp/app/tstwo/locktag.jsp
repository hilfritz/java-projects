<!-- begin jsp\app\wotrack\locktag.jsp. -->

<%--
*********************************************************************************************************
Name: locktag.jsp

This is the include for the safety plan page, lock out/tag out tab.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>
<%@ include file="../../common/system/header.jsp" %>

<%--  WO HazTag bean --%>
<psdi:usembosetbean scope="sacontext" id="WOHazTag" parentmbo="rec" relationship="WOSLTAGENABLED" classname="psdi.jsp.beans.MboSetBean" />


<psdi:grid id="grid1" vspacing="0" border="true" left="17" >

<psdi:table id="hz_table"
	mbosetid="WOHazTag"
	scope="sacontext"
	startrow="0"
	rowsperpage="5"
	title="Hazards"
	tabletype="editable">


<psdi:tablebody norowmsg="No hazards found." enablefilter="true">
	<psdi:columndefinition description="Hazard"			dataattribute="hazardid" width="16%"/>
     	<psdi:columndefinition description="Description"	dataattribute="hazarddescription" sortable="false"/>
    	<psdi:columndefinition description="Related Location"  dataattribute="location"  width="16%"/>
     	<psdi:columndefinition description="Related Equipment"  dataattribute="eqnum"  width="16%"/>

</psdi:tablebody>

<psdi:grid id="Tblbuttons1" buttons="1" form="mainForm" >
	<psdi:tablebutton text="New Row" buttontype="new"/>
</psdi:grid>

<psdi:tabledetails>

	<psdi:grid id="grid3" colwidths="130,110,300,110,310" form="mainForm" gridpadding="10" border="true">
		<psdi:textinput label="Hazard:"				gridrow="1" gridcol="2" 		mbosetid="WOHazTag"		mboattribute="hazardid"			displaytype="DEFAULT"	 lookup="hazards"	menutype="NORMAL" applink="hazards" 	defaultfocus="true"/>
		<psdi:textinput title="Hazard Description:"		gridrow="1" gridcol="3" 		mbosetid="WOHazTag"  	mboattribute="hazarddescription" displaytype="DESCRIPTION" />
		<psdi:textinput label="Hazard Type:"			gridrow="1" gridcol="5" 		mbosetid="WOHazTag"  	mboattribute="hazardtype"		displaytype="DEFAULT" lookup="valuelist"/>
		<psdi:textinput label="Related Location:"		gridrow="2" gridcol="2" 		mbosetid="WOHazTag"  	mboattribute="location"			displaytype="DEFAULT" lookup="locations" menutype="EQLOC" applink="location" />
		<psdi:textinput title="Description:"			gridrow="2" gridcol="3" 		mbosetid="WOHazTag"  	mboattribute="assetdescription"	displaytype="DESCRIPTION" readonly="true" />
		<psdi:textinput label="Related Equipment:"		gridrow="3" gridcol="2" 		mbosetid="WOHazTag"  	mboattribute="eqnum"			displaytype="DEFAULT" lookup="equipment" menutype="EQLOC" applink="equipmnt"/>

		<psdi:grid id="TblButtons2" buttons="3" form="mainForm" top="80">
			<psdi:tablebutton text="New Row" buttontype="new" default="true"/>
			<psdi:tablebutton text="Done" buttontype="close"/>
			<psdi:tablebutton text="Delete"		buttontype="delete"/>
		</psdi:grid>

	</psdi:grid>

</psdi:tabledetails>

</psdi:table>

<%
	boolean showall = false;

	if (!Util.isNull((String)saContext.getValue("showalltag")))
	{
		String showalltagmsg = (String)saContext.getValue("showalltag");
		if (showalltagmsg.equals("true"))
			showall = true;
	}		
%>
<%
if (showall)
{
%>
<psdi:table id="all_tagout_table"
	mbosetid="WOAllTagOut"
	parentmbo="WOHazTag"
	relationship="WOALLSAFETYLINKTAG"
	scope="sacontext"
	startrow="0"
	rowsperpage="5"
	title="Tag Outs for All Hazards"
	parentemptytitle="Tag Outs"
	tabletype="editable"
	form="mainForm"
	vspacing="10"
	>

	<psdi:tablebody norowmsg="No tag outs found." enablefilter="true">
		<psdi:columndefinition description="Tag Out ID"  dataattribute="tagoutid"	width="16%"/>
		<psdi:columndefinition description="Description"  dataattribute="tagoutdescription" sortable="false"/>
		<psdi:columndefinition description="Location"  dataattribute="tagoutlocation"	sortable="false" width="16%"/>
		<psdi:columndefinition description="Equipment"  dataattribute="tagouteqnum"	sortable="false" width="16%"/>
	</psdi:tablebody>

	<psdi:grid id="Tblbuttons3A1" buttons="1" buttonwidth="250"  form="mainForm">
		<psdi:button text="Show Tag Outs for Selected Hazard" buttonlink="safepl.jsp?tabletab=locktag&actions=showalltag"  name="showalltag"/>
	</psdi:grid>

	<psdi:tabledetails>	
		<psdi:grid id="grid6" colwidths="130,110,300,110,310" border="true" form="mainForm" gridpadding="10">
			<psdi:textinput label="Tag Out ID:"			gridrow="1" gridcol="2" 	mbosetid="WOAllTagOut"	mboattribute="tagoutid"		defaultfocus="true"	displaytype="DEFAULT" lookup="tagout"	menutype="NORMAL"	applink="taglocks"/>
			<psdi:textinput title="Tag Out Description:"		gridrow="1" gridcol="3" 	mbosetid="WOAllTagOut"  	mboattribute="tagoutdescription"		displaytype="DESCRIPTION" readonly="true"/>
			<psdi:textinput label="Required State:"			gridrow="1" gridcol="5" 	mbosetid="WOAllTagOut"  	mboattribute="requiredstate"		displaytype="DEFAULT"/>
			<psdi:textinput label="Location:"			gridrow="2" gridcol="2" 	mbosetid="WOAllTagOut"  	mboattribute="tagoutlocation"			displaytype="DEFAULT" lookup="locations" menutype="EQLOC" applink="location" readonly="true"	 />
			<psdi:textinput title="Description:"			gridrow="2" gridcol="3" 	mbosetid="WOAllTagOut"  	mboattribute="tagoutassetdescription"	displaytype="DESCRIPTION"  readonly="true" />
			<psdi:textinput label="Equipment:"			gridrow="3" gridcol="2" 	mbosetid="WOAllTagOut"  	mboattribute="tagouteqnum"			displaytype="DEFAULT" lookup="equipment" menutype="EQLOC" applink="equipmnt" readonly="true"	 />

			<psdi:grid id="TblButtons3A2"  buttons="1" form="mainForm" top="80" >
				<psdi:tablebutton text="Done" buttontype="close"/>
			</psdi:grid>
		</psdi:grid>
	</psdi:tabledetails>
	
</psdi:table>

<psdi:table id="lockout_table"
	mbosetid="WOLockOut"
	parentmbo="WOAllTagOut"
	relationship="WOTAGLOCK"
	scope="sacontext"
	startrow="0"
	rowsperpage="5"
	titleattributes="tagoutid"
	title="Lock Out Tasks for {0}"
	parentemptytitle="Lock Out Tasks"
	tabletype="editable"
	form="mainForm"
	vspacing="15"
	>

	<psdi:tablebody norowmsg="No lock outs found." enablefilter="true">
			<psdi:columndefinition description="Location"  dataattribute="location"	sortable="false"	width="16%"/>
			<psdi:columndefinition description="Equipment"  dataattribute="eqnum" sortable="false"	width="16%"/>
			<psdi:columndefinition description="Description" sortable="false" dataattribute="devicedescription"/>

	</psdi:tablebody>

	<psdi:grid id="Tblbuttons5" buttons="1" form="mainForm" >
		<psdi:tablebutton text="New Row" buttontype="new"/>
	</psdi:grid>


	<psdi:tabledetails>
		<psdi:grid id="outer_grid" colwidths="960"  form="mainForm" gridpadding="10" border="true">
			<psdi:grid id="grid9" colwidths="120,125,200,300,110,100"  form="mainForm"  >
				<psdi:textinput label="Location:"			gridrow="1" gridcol="2" 	mbosetid="WOLockOut"  		mboattribute="location"				displaytype="DEFAULT" lookup="locations" menutype="EQLOC" applink="location" />
				<psdi:textinput label="Loc/Eq/Device Description:"	gridrow="1" gridcol="4" 	mbosetid="WOLockOut"  		mboattribute="devicedescription"	displaytype="DESCRIPTION" />
				<psdi:textinput label="Equipment:"			gridrow="2" gridcol="2" 	mbosetid="WOLockOut"		mboattribute="eqnum"				displaytype="DEFAULT" lookup="equipment" menutype="EQLOC" applink="equipmnt" />
			</psdi:grid>
			<psdi:grid id="grid10" colwidths="120,110,150,110,150,210,100"  form="mainForm"  >
				<psdi:textinput label="Required State:"			gridrow="1" gridcol="2" 	mbosetid="WOLockOut"  		mboattribute="requiredstate"		displaytype="DEFAULT"/>
				<psdi:textinput label="Apply Sequence:"			gridrow="1" gridcol="4" 	mbosetid="WOLockOut"  		mboattribute="applyseq"				displaytype="YORN"/>
				<psdi:textinput label="Remove Sequence:"		gridrow="1" gridcol="6" 	mbosetid="WOLockOut"  		mboattribute="removeseq"			displaytype="YORN"/>
			</psdi:grid>
			<psdi:grid id="TblButtons6" buttons="3" form="mainForm" >
				<psdi:tablebutton text="New Row" buttontype="new" default="true"/>
				<psdi:tablebutton text="Done" buttontype="close"/>
				<psdi:tablebutton text="Delete"		buttontype="delete"/>
			</psdi:grid>

		</psdi:grid>

	</psdi:tabledetails>
</psdi:table>

<%
}
else
{
%>

<psdi:table id="tagout_table"
	mbosetid="WOTagOut"
	parentmbo="WOHazTag"
	relationship="WOSAFETYLINKTAG"
	scope="sacontext"
	startrow="0"
	rowsperpage="3"
	titleattributes="hazardid"
	title="Tag Outs for {0}"
	parentemptytitle="Tag Outs"
	tabletype="editable"
	form="mainForm"
	vspacing="10"
	>
	
	<psdi:tablebody norowmsg="No tag outs found." enablefilter="true">
		<psdi:columndefinition description="Tag Out ID"  dataattribute="tagoutid"	width="16%"/>
		<psdi:columndefinition description="Description"  dataattribute="tagoutdescription" sortable="false"/>
		<psdi:columndefinition description="Location"  dataattribute="tagoutlocation"	sortable="false" width="16%"/>
		<psdi:columndefinition description="Equipment"  dataattribute="tagouteqnum"	sortable="false"	width="16%"/>
	</psdi:tablebody>


	<psdi:grid id="Tblbuttons3B1"  buttonwidth="225,80"  form="mainForm">
		<psdi:button text="Show Tag Outs for All Hazards" buttonlink="safepl.jsp?tabletab=locktag&actions=showalltag"  name="showalltag"/>
		<psdi:tablebutton text="New Row" buttontype="new"/>
	</psdi:grid>

		<psdi:tabledetails>
			<psdi:grid id="grid6" colwidths="130,110,300,110,310" border="true" form="mainForm" gridpadding="10">
				<psdi:textinput label="Tag Out ID:"		gridrow="1" gridcol="2" 	mbosetid="WOTagOut"	mboattribute="tagoutid"		defaultfocus="true"	displaytype="DEFAULT" lookup="tagout"	menutype="NORMAL"	applink="taglocks"/>
				<psdi:textinput title="Tag Out Description:"	gridrow="1" gridcol="3" 	mbosetid="WOTagOut"  	mboattribute="tagoutdescription"	displaytype="DESCRIPTION" />
				<psdi:textinput label="Required State:"		gridrow="1" gridcol="5" 	mbosetid="WOTagOut"  	mboattribute="requiredstate"		displaytype="DEFAULT"/>
				<psdi:textinput label="Location:"		gridrow="2" gridcol="2" 	mbosetid="WOTagOut"  	mboattribute="tagoutlocation"		displaytype="DEFAULT" lookup="locations" menutype="EQLOC" applink="location"	 />
				<psdi:textinput title="Description:"		gridrow="2" gridcol="3" 	mbosetid="WOTagOut"  	mboattribute="tagoutassetdescription"	displaytype="DESCRIPTION"  readonly="true" />
				<psdi:textinput label="Equipment:"		gridrow="3" gridcol="2" 	mbosetid="WOTagOut"  	mboattribute="tagouteqnum"		displaytype="DEFAULT" lookup="equipment" menutype="EQLOC" applink="equipmnt"	 />

				<psdi:grid id="TblButtons3B2"  buttons="3" form="mainForm" top="80" >
					<psdi:tablebutton text="New Row" buttontype="new" default="true"/>
					<psdi:tablebutton text="Done" buttontype="close"/>
					<psdi:tablebutton text="Delete"		buttontype="delete"/>
				</psdi:grid>
			</psdi:grid>	
		</psdi:tabledetails>
</psdi:table>
	
<psdi:table id="lockout_table1"
	mbosetid="WOLockOut1"
	parentmbo="WOTagOut"
	relationship="WOTAGLOCK"
	scope="sacontext"
	startrow="0"
	rowsperpage="5"
	titleattributes="tagoutid"
	title="Lock Out Tasks for {0}"
	parentemptytitle="Lock Out Tasks"
	tabletype="editable"
	form="mainForm"
	vspacing="15"
	>

	<psdi:tablebody norowmsg="No lock outs found." enablefilter="true">
			<psdi:columndefinition description="Location"  dataattribute="location"	sortable="false"	width="16%"/>
			<psdi:columndefinition description="Equipment"  dataattribute="eqnum" sortable="false"	width="16%"/>
			<psdi:columndefinition description="Description" sortable="false" dataattribute="devicedescription"/>

	</psdi:tablebody>

	<psdi:grid id="Tblbuttons5" buttons="1" form="mainForm" >
		<psdi:tablebutton text="New Row" buttontype="new"/>
	</psdi:grid>


	<psdi:tabledetails>
		<psdi:grid id="outer_grid" colwidths="960"  form="mainForm" gridpadding="10" border="true">
			<psdi:grid id="grid9" colwidths="120,125,200,300,110,100"  form="mainForm"  >
				<psdi:textinput label="Location:"			gridrow="1" gridcol="2" 	mbosetid="WOLockOut1"  		mboattribute="location"				displaytype="DEFAULT" lookup="locations" menutype="EQLOC" applink="location" />
				<psdi:textinput label="Loc/Eq/Device Description:"	gridrow="1" gridcol="4" 	mbosetid="WOLockOut1"  		mboattribute="devicedescription"	displaytype="DESCRIPTION" />
				<psdi:textinput label="Equipment:"			gridrow="2" gridcol="2" 	mbosetid="WOLockOut1"		mboattribute="eqnum"				displaytype="DEFAULT" lookup="equipment" menutype="EQLOC" applink="equipmnt" />
			</psdi:grid>
			<psdi:grid id="grid10" colwidths="120,110,150,110,150,210,100"  form="mainForm"  >
				<psdi:textinput label="Required State:"			gridrow="1" gridcol="2" 	mbosetid="WOLockOut1"  		mboattribute="requiredstate"		displaytype="DEFAULT"/>
				<psdi:textinput label="Apply Sequence:"			gridrow="1" gridcol="4" 	mbosetid="WOLockOut1"  		mboattribute="applyseq"				displaytype="YORN"/>
				<psdi:textinput label="Remove Sequence:"		gridrow="1" gridcol="6" 	mbosetid="WOLockOut1"  		mboattribute="removeseq"			displaytype="YORN"/>
			</psdi:grid>
			<psdi:grid id="TblButtons6" buttons="3" form="mainForm" >
				<psdi:tablebutton text="New Row" buttontype="new" default="true"/>
				<psdi:tablebutton text="Done" buttontype="close"/>
				<psdi:tablebutton text="Delete"		buttontype="delete"/>
			</psdi:grid>

		</psdi:grid>

	</psdi:tabledetails>

</psdi:table>
<%
}
%>
<br><br>
</psdi:grid>

<!-- end jsp\app\wotrack\locktag.jsp. -->