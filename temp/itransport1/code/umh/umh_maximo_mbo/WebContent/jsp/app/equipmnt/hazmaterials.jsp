<!-- begin jsp\app\equipmnt\hazmaterials.jsp. -->

<%--
*********************************************************************************************************
Name: hazmaterials.jsp

This is the include for the Equipment safety plan page, hazardous materials tab.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>
<%@ include file="../../common/system/header.jsp" %>

<psdi:grid id="grid1" left="17" vspacing="0" border="true">

<!--  Hazards Table -->
	<psdi:table id="hz_table"
		mbosetid="Hazardmaterials"
		parentmbo="rec"
		relationship="SAFETYLEXHAZMAT"
		rowsperpage="6"
		form="mainForm"
		tabletype="editable">
	&nbsp;
	<psdi:tablebody norowmsg="No hazardous materials found."	enablefilter="true">
		<psdi:columndefinition description="Material"  			dataattribute="hazardid" width="10%"/>
		<psdi:columndefinition description="Description"  		dataattribute="hazard.description" width="40%"		showfilterfield="true"		sortable="false"/>
		<psdi:columndefinition description="MSDS"  			dataattribute="hazard.msdsnum" width="10%"		showfilterfield="true"		sortable="false"/>
		<psdi:columndefinition description="Health Rating"  		dataattribute="hazard.healthrating" width="9%"		showfilterfield="true"		sortable="false"/>
		<psdi:columndefinition description="Flammability Rating"  	dataattribute="hazard.flammabilityrating" width="9%"	showfilterfield="true"		sortable="false"/>
		<psdi:columndefinition description="Reactivity Rating"  	dataattribute="hazard.reactivityrating" width="9%"	showfilterfield="true"		sortable="false"/>
		<psdi:columndefinition description="Contact Rating"  		dataattribute="hazard.contactrating" width="9%"		showfilterfield="true"		sortable="false"/>
	</psdi:tablebody>

	<psdi:grid id="Tblbuttons1" buttons="1">
		<psdi:tablebutton text="New Row" buttontype="new"/>
	</psdi:grid>

      <psdi:tabledetails>
            <psdi:grid id="4" border="true" form="mainForm">
                <psdi:grid id="grid3"  left="0" colwidths="110,110,300,110,110,200" form="mainForm" 	>
                      <psdi:textinput label="Material:"			gridrow="1" gridcol="2" 	mbosetid="Hazardmaterials"	mboattribute="hazardid"			displaytype="DEFAULT"		lookup="hazards" menutype="normal"	applink="hazards"	defaultfocus="true" required="true"/>
                      <psdi:textinput title="Material Description:"	gridrow="1" gridcol="3" 	mbosetid="Hazardmaterials"  	mboattribute="hazard.description"	readonly="true" displaytype="DESCRIPTION" lookup="longdesc" longdescreadonly="true"/>
                      <psdi:textinput label="MSDS:"			gridrow="1" gridcol="5" 	mbosetid="Hazardmaterials"	mboattribute="hazard.msdsnum"		readonly="true" displaytype="DEFAULT" />
                </psdi:grid>
                <psdi:grid id="grid8"   colwidths="110,100,130,100,120,100,110,100" form="mainForm"  title="NFPA Rating"   gridpadding="15" >
                      <psdi:textinput label="Health:"			gridrow="1" gridcol="2" 	mbosetid="Hazardmaterials"  	mboattribute="hazard.healthrating"		readonly="true" displaytype="DEFAULT"/>
                      <psdi:textinput label="Flammability:"		gridrow="1" gridcol="4" 	mbosetid="Hazardmaterials"	mboattribute="hazard.flammabilityrating"	readonly="true" displaytype="DEFAULT"/>
                      <psdi:textinput label="Reactivity:"		gridrow="1" gridcol="6"  	mbosetid="Hazardmaterials"  		mboattribute="hazard.reactivityrating"		readonly="true" displaytype="DEFAULT"/>
                      <psdi:textinput label="Contact:"			gridrow="1" gridcol="8" 	mbosetid="Hazardmaterials"  	mboattribute="hazard.contactrating"		readonly="true" displaytype="DEFAULT"/>
                </psdi:grid>
                <psdi:grid id="TblButtons2"  buttons="3" form="mainForm">
                      <psdi:tablebutton text="New Row" buttontype="new"	default="true"/>
                      <psdi:tablebutton text="Done" buttontype="close"/>
                      <psdi:tablebutton text="Delete" buttontype="delete"/>
                </psdi:grid>

            </psdi:grid>
      </psdi:tabledetails>

	</psdi:table>
<br>
</psdi:grid>

<!-- end jsp\app\equipmnt\hazmaterials.jsp. -->