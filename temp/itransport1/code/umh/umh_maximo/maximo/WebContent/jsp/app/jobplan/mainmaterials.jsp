<!-- begin jsp\app\jobplan\mainmaterials.jsp.   -->
<%--
*********************************************************************************************************
Name: mainmaterials.jsp

This page is the include for the materials tab of the job plans main page.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>
<%@ include file="../../common/system/header.jsp" %>

<psdi:grid id="grid5" vspacing="0" left="17" border="true">

<%-- Job Plan Materials bean --%>
<br>
<psdi:table id="jpmaterial_table"
	mbosetid="JPMaterial"
	parentmbo="rec"
	relationship="JOBMATERIAL"
	rowsperpage="6"
	form="mainForm2"
	tabletype="editable" >

	<psdi:tablebody norowmsg="No materials found." enablefilter="true">
		<psdi:columndefinition description="Task ID"	dataattribute="jptask"/>
		<psdi:columndefinition description="Item" 	dataattribute="itemnum"/>
		<psdi:columndefinition description="Description"	dataattribute="item.description" sortable="false"/>
		<psdi:columndefinition description="Category" 		dataattribute="inventory.category" sortable="false"/>
		<psdi:columndefinition description="Storeroom" 		dataattribute="location"/>
		<psdi:columndefinition description="Quantity" 		dataattribute="itemqty"/>
		<psdi:columndefinition description="Unit Cost" 		dataattribute="unitcost" sortable="false" />
		<psdi:columndefinition description="Line Cost" 		dataattribute="linecost" sortable="false" />
		<psdi:columndefinition description="Direct Issue" 	dataattribute="directreq"/>
		<psdi:columndefinition description="Vendor" 		dataattribute="vendor"/>

	</psdi:tablebody>

	<psdi:grid id="Tblbuttons1" buttons="2" buttonwidth="150,80" form="mainForm2">
		<psdi:button text="Select Spare Parts" buttonlink="main.jsp?tabletab=mainmaterials&actions=equipparts"	name="equipparts"/>
		<psdi:tablebutton text="New Row" buttontype="new"/>
	</psdi:grid>

	<psdi:tabledetails>
		<psdi:grid id="grid6" colwidths="960"  border="true" form="mainForm2" gridpadding="10">
			<psdi:grid id="grid7" colwidths="100,100,120,110,300,70,100"   form="mainForm2" >
				<psdi:textinput label="Task ID:"			gridrow="1" gridcol="2" 		mbosetid="JPMaterial"		mboattribute="jptask"  				lookup="jptask"  defaultfocus="true"  sizeintable="5"/>
				<psdi:textinput label="Item:"				gridrow="1" gridcol="4" 		mbosetid="JPMaterial"  		mboattribute="itemnum"				menutype="ITEM"		lookup="item"		applink="item"	secondapplink="inventor"/>
				<psdi:textinput title="Descripion:"		gridrow="1" gridcol="5" 		mbosetid="JPMaterial"		mboattribute="item.description"		displaytype="DESCRIPTION" lookup="longdesc" readonly="true" longdescreadonly="true" sizeintable="30"/>
				<psdi:textinput label="Category:"			gridrow="1" gridcol="7" 		mbosetid="JPMaterial"		mboattribute="inventory.category"	displaytype="DEFAULT"/>
			</psdi:grid>
			<psdi:grid id="grid8" colwidths="100,100,120,100,100,100,100,180"   form="mainForm2" >
				<psdi:textinput label="Storeroom:"			gridrow="1" gridcol="2" 		mbosetid="JPMaterial"		mboattribute="location"				menutype="NORMAL"	lookup="storeroom"	applink="storeroom"/>
				<psdi:textinput label="Quantity:"			gridrow="1" gridcol="4" 		mbosetid="JPMaterial"		mboattribute="itemqty"/>
				<psdi:textinput label="Unit Cost:"			gridrow="1" gridcol="6" 		mbosetid="JPMaterial"		mboattribute="unitcost"				readonly="true"/>
				<psdi:textinput label="Line Cost:"			gridrow="1" gridcol="8" 		mbosetid="JPMaterial"		mboattribute="linecost"				readonly="true"/>
			</psdi:grid>
			<psdi:grid id="grid9" colwidths="100,110,300,100,340"   form="mainForm2" >
				<psdi:textinput label="Vendor:"			gridrow="1" gridcol="2" 		mbosetid="JPMaterial"		mboattribute="vendor"				menutype="NORMAL"	lookup="companies"	applink="company"/>
				<psdi:textinput title="Vendor Description:"	gridrow="1" gridcol="3" 		mbosetid="JPMaterial"		mboattribute="company.name"			displaytype="DESCRIPTION"	lookup="longdesc"	readonly="true"		longdescreadonly="true"/>
				<psdi:checkbox label="Direct Issue?"		gridrow="1" gridcol="5" 		mbosetid="JPMaterial"		mboattribute="directreq"/>
			</psdi:grid>
			<psdi:grid id="buttongrid2" buttons="3" form="mainForm2">
				<psdi:tablebutton text="New Row" buttontype="new" default="true"/>
				<psdi:tablebutton text="Done" buttontype="close"/>
				<psdi:tablebutton text="Delete"		buttontype="delete"/>
			</psdi:grid>
		</psdi:grid>
	</psdi:tabledetails>
</psdi:table>
<br>
</psdi:grid>

<!-- end jsp\app\jobplan\mainmaterials.jsp.  -->
