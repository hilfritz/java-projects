<!-- begin jsp\app\sgtwocm\hazprec.jsp. -->

<%--
*********************************************************************************************************
Name: hazprec.jsp

This is the include for the Safety Plan page, Hazards and Precautions tab.

Copyright 2000-2002 MRO Software, Inc.
*********************************************************************************************************
--%>
<%@ include file="../../common/system/header.jsp" %>

<%--  WO HazPrec bean --%>
<psdi:usembosetbean scope="sacontext" id="WOHazPrec" mboname="WOSAFETYLINK" parentmbo="rec" relationship="WOSLHAZPRECENABLED" classname="psdi.jsp.beans.MboSetBean" />

<psdi:grid id="gridA1" vspacing="0" border="true" left="17">

<!--  Hazards Table -->

<psdi:table id="hz_table"
	mbosetid="WOHazPrec"
	scope="sacontext"
	startrow="0"
	rowsperpage="6"
	title="Hazards"
	tabletype="editable"
	form="mainForm">

	<psdi:tablebody norowmsg="No hazards found." enablefilter="true">
		<psdi:columndefinition description="Hazard"  			dataattribute="hazardid"	width="16%"/>
		<psdi:columndefinition description="Description" 		dataattribute="hazarddescription" sortable="false"/>
		<psdi:columndefinition description="Hazard Type"  		dataattribute="hazardtype"	sortable="false" width="16%"/>
		<psdi:columndefinition description="Related Location"	dataattribute="location"  width="16%"/>
		<psdi:columndefinition description="Related Equipment"	dataattribute="eqnum"  width="16%"/>
	</psdi:tablebody>

	<psdi:grid id="TblbuttonsA1" buttons="1" form="mainForm" >
		<psdi:tablebutton text="New Row" buttontype="new"/>
	</psdi:grid>


	<psdi:tabledetails>

	<psdi:grid id="gridA2" colwidths="130,110,290,180,40,100,110" form="mainForm" gridpadding="10" border="true">
		<psdi:textinput label="Hazard:"					gridrow="1" gridcol="2" 		mbosetid="WOHazPrec"  		mboattribute="hazardid"				displaytype="DEFAULT"		lookup="hazards"	menutype="normal" applink="hazards" defaultfocus="true"/>
		<psdi:textinput title="Hazard Description:"			gridrow="1" gridcol="3" 		mbosetid="WOHazPrec"  		mboattribute="hazarddescription"	displaytype="DESCRIPTION"	/>
		<psdi:checkbox  label="Hazardous Material Enabled?"  	gridrow="1" gridcol="5" 		mbosetid="WOHazPrec"		mboattribute="hazmatenabled" />
		<psdi:textinput label="Hazard Type:"				gridrow="1" gridcol="7" 		mbosetid="WOHazPrec"		mboattribute="hazardtype"			displaytype="DEFAULT"		lookup="valuelist" />
		<psdi:textinput label="Related Location:"			gridrow="2" gridcol="2" 		mbosetid="WOHazPrec"		mboattribute="location"				displaytype="DEFAULT"		lookup="locations"	menutype="EQLOC" applink="location"/>
		<psdi:textinput title="Description:"				gridrow="2" gridcol="3" 		mbosetid="WOHazPrec"		mboattribute="assetdescription"		displaytype="DESCRIPTION"	readonly="true"/>
		<psdi:textinput label="Related Equipment:"			gridrow="3" gridcol="2" 		mbosetid="WOHazPrec"		mboattribute="eqnum"				displaytype="DEFAULT"		lookup="equipment"	menutype="EQLOC" applink="equipmnt" />

		<psdi:grid id="TblButtonsA2" buttons="3" form="mainForm" top="70"  >
			<psdi:tablebutton text="New Row" buttontype="new" default="true"/>
			<psdi:tablebutton text="Done" buttontype="close"/>
			<psdi:tablebutton text="Delete"		buttontype="delete"/>
		</psdi:grid>

	</psdi:grid>
	</psdi:tabledetails>

</psdi:table>


<!-- The first table shows the precautions for all hazards -->
<!-- The second table shows the precautions for the selected hazard -->
<%
	boolean showall = false;

	if (!Util.isNull((String)saContext.getValue("showallprec")))
	{
		String showallprecmsg = (String)saContext.getValue("showallprec");
		if (showallprecmsg.equals("true"))
			showall = true;
	}
	if (showall)
	{
%>

<psdi:table id="all_prec_table"
	mbosetid="WOAllPrecaution"
	parentmbo="WOHazPrec"
	relationship="WOALLHAZARDPREC"
	scope="sacontext"
	rowsperpage="6"
	tabletype="editable"
	title="Precautions for All Hazards"
	form="mainForm"
	vspacing="10">

	<psdi:tablebody norowmsg="No precautions found." enablefilter="true">
		<psdi:columndefinition description="Precaution"  dataattribute="precautionid"	width="16%"/>
		<psdi:columndefinition description="Description"  dataattribute="description" sortable="false"/>
	</psdi:tablebody>

	<psdi:grid id="TblbuttonsB1" buttons="1" buttonwidth="250"  form="mainForm">
		<psdi:button text="Show Precautions for Selected Hazard" buttonlink="safepl.jsp?tabletab=hazprec&actions=showallprec"  name="showallprec"/>
	</psdi:grid>

	<psdi:tabledetails>

		<psdi:grid id="gridB1" colwidths="130,110,300,420" form="mainForm" gridpadding="10" border="true">
			<psdi:textinput label="Precaution:"				gridrow="1" gridcol="2"	mbosetid="WOAllPrecaution"	mboattribute="precautionid"		displaytype="DEFAULT" 	lookup="precaution"	menutype="normal" applink="precautn" defaultfocus="true"/>
			<psdi:textinput title="Precaution Description:"	gridrow="1" gridcol="3"	mbosetid="WOAllPrecaution"	mboattribute="description"		displaytype="DESCRIPTION" readonly="true"/>

			<psdi:grid id="TblButtonsB2" buttons="1" form="mainForm" top="30">
				<psdi:tablebutton text="Done" buttontype="close"/>
			</psdi:grid>
		</psdi:grid>

	</psdi:tabledetails>

</psdi:table>


<%
	}
	else
	{
%>

<psdi:table id="prec_table"
	mbosetid="WOPrecaution"
	parentmbo="WOHazPrec"
	relationship="WOHAZARDPREC"
	scope="sacontext"
	rowsperpage="6"
	tabletype="editable"
	titleattributes="hazardid"
	title="Precautions for {0}"
	parentemptytitle="Precautions"
	form="mainForm"
	vspacing="10">

	<psdi:tablebody norowmsg="No precautions found." enablefilter="true">
		<psdi:columndefinition description="Precaution"   dataattribute="precautionid" width="16%"/>
		<psdi:columndefinition description="Description"  dataattribute="description" sortable="false"/>
	</psdi:tablebody>

	<psdi:grid id="TblbuttonsC1"  buttonwidth="225,80"  form="mainForm">
		<psdi:button text="Show Precautions for All Hazards" buttonlink="safepl.jsp?tabletab=hazprec&actions=showallprec"  name="showallprec"/>
		<psdi:tablebutton text="New Row" buttontype="new"/>
	</psdi:grid>

	<psdi:tabledetails>

		<psdi:grid id="gridC1" colwidths="130,110,300,420" form="mainForm" gridpadding="10" border="true">
			<psdi:textinput label="Precaution:"				gridrow="1" gridcol="2" 		mbosetid="WOPrecaution"		mboattribute="precautionid"		displaytype="DEFAULT" 	lookup="precaution"	menutype="normal" applink="precautn" defaultfocus="true"/>
			<psdi:textinput title="Precaution Description:"	gridrow="1" gridcol="3" 	mbosetid="WOPrecaution"  	mboattribute="description"		displaytype="DESCRIPTION" readonly="true"/>

			<psdi:grid id="TblButtonsC2" buttons="3" form="mainForm" top="30">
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
<!-- end jsp\app\sgtwocm\hazprec.jsp. -->