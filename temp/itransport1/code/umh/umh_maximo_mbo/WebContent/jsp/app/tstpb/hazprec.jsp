<!-- begin jsp\app\location\hazprec.jsp. -->

<%--
*********************************************************************************************************
Name: hazprec.jsp

This is the include for the Location safety plan page, hazardous and precautions tab.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>
<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm2" method="post" action="safepl.jsp">

<psdi:grid id="grid1" left="17" vspacing="-19" border="true">

<!--  Hazards Table -->

<psdi:table id="hz_table"
	mbosetid="Hazards"
	parentmbo="rec"
	relationship="SAFETYLEXHAZPREC"
	rowsperpage="6"
	title="Hazards"
	form="mainForm2"
	tabletype="editable">


<psdi:tablebody norowmsg="No hazards found."	enablefilter="true">
	<psdi:columndefinition description="Hazard"  						dataattribute="hazardid"  width="25%"/>
    <psdi:columndefinition description="Description"  					dataattribute="hazard.description" width="75%" 	sortable="false"	showfilterfield="true"/>
</psdi:tablebody>

<psdi:grid id="Tblbuttons1" buttons="1" form="mainForm2">
	<psdi:tablebutton text="New Row" buttontype="new"/>
</psdi:grid>

<psdi:tabledetails>

	<psdi:grid id="grid3" colwidths="100,110,300,190,40,110,110" form="mainForm2" gridpadding="15"		border="true">
		<psdi:textinput label="Hazard:"						gridrow="1" gridcol="2" 		mbosetid="Hazards"		mboattribute="hazardid"					displaytype="DEFAULT"		menutype="normal"		lookup="hazards"	applink="hazards"	defaultfocus="true" required="true"/>
		<psdi:textinput title="Hazard Description:"				gridrow="1" gridcol="3" 		mbosetid="Hazards"  	mboattribute="hazard.description"		readonly="true" displaytype="DESCRIPTION" 							lookup="longdesc" longdescreadonly="true"/>
		<psdi:checkbox  label="Hazardous Material Enabled?"		gridrow="1" gridcol="5"    	mbosetid="Hazards"		mboattribute="hazard.hazmatenabled"		readonly="true"/>
		<psdi:textinput label="Hazard Type:"					gridrow="1" gridcol="7" 		mbosetid="Hazards"		mboattribute="hazard.hazardtype"		readonly="true" displaytype="DEFAULT"/>

		<psdi:grid id="TblButtons2"  colwidths="960" buttons="3" form="mainForm2"	top="30">
			<psdi:tablebutton text="New Row" buttontype="new"	default="true"/>
			<psdi:tablebutton text="Done" buttontype="close"/>
			<psdi:tablebutton text="Delete"		buttontype="delete"/>
		</psdi:grid>

	</psdi:grid>
</psdi:tabledetails>

</psdi:table>
</form>

<form name="mainForm3" method="post" action="safepl.jsp">
<psdi:table id="prec_table"
	mbosetid="Precautions"
	parentmbo="Hazards"
	relationship="HAZARDPREC"
	startrow="0"
	rowsperpage="6"
	titleattributes="hazardid"
	title="Precautions for {0}"
      parentemptytitle="Precautions"
	form="mainForm3"
      tabletype="editable"
      vspacing="-10">

	<psdi:tablebody norowmsg="No precautions found."	enablefilter="true">
		<psdi:columndefinition description="Precaution"  	dataattribute="precautionid" width="25%"/>
		<psdi:columntextinput  description="Description"  	mboattribute="precaution.description" width="75%"	sortable="false"	showfilterfield="true"	displaytype="DESCRIPTION"	lookup="longdesc"		readonly="true"		longdescreadonly="true"/>
	</psdi:tablebody>
	<psdi:tabledetails>

		<psdi:grid id="grid4" colwidths="100,110,300,190,40,110,110" form="mainForm3" gridpadding="15"	border="true">
			<psdi:textinput label="Precaution:"					gridrow="1" gridcol="2" 		mbosetid="Precautions"		mboattribute="precautionid"		displaytype="DEFAULT" 		lookup="precaution"	menutype="normal" applink="precautn" defaultfocus="true"/>
			<psdi:textinput title="Precaution Description:"		gridrow="1" gridcol="3" 		mbosetid="Precautions"  	mboattribute="description"		displaytype="DESCRIPTION"  	lookup="longdesc" readonly="true" longdescreadonly="true"/>
		</psdi:grid>

	</psdi:tabledetails>

</psdi:table>
</psdi:grid>
</form>
<!-- end jsp\app\location\hazprec.jsp. -->