<!-- begin jsp\app\wotrack\showallplanmaterial.jsp. -->

<%--
*********************************************************************************************************
Name: showallplanmaterial.jsp

This is the include for the showplan page , materials tab.

Copyright 2000 PSDI and MRO.com, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm" method="post" action="showplan.jsp?tabletab=showallplanmaterial">

<psdi:grid id="grid1"  vspacing="-19" border="true" left="17">
<br>
<psdi:table id="showallplanmaterial_table"
	mbosetid="showallplanmaterial"
	rowsperpage="15"
	tabletype="editable"
	form="mainForm2">

	<psdi:tablebody norowmsg="No materials found." noactioncolumn="true" enablefilter="open">
		<psdi:columndefinition description="Work Order" dataattribute="displaywonum"  />
		<psdi:columndefinition description="Task ID" dataattribute="displaytaskid" />
		<psdi:columndefinition description="Item" dataattribute="itemnum"  />
		<psdi:columndefinition description="Description" dataattribute="description" />
		<psdi:columndefinition description="Quantity" dataattribute="itemqty" />
		<psdi:columndefinition description="Unit Cost" dataattribute="unitcost" />
		<psdi:columndefinition description="Line Cost" dataattribute="linecost"  />
		<psdi:columndefinition description="Storeroom" dataattribute="location"  />
		<psdi:columndefinition description="Direct Issue" dataattribute="directreq"  />
	</psdi:tablebody>

	<psdi:tabledetails>

		<psdi:grid id="grid6" border="true" form="mainForm2" gridpadding="10">

			<psdi:grid id="grid7" colwidths="100,100,120,100,100,100,300"   form="mainForm2" >
				<psdi:textinput label="Work Order:"				gridrow="1" gridcol="2" mboattribute="displaywonum"		mbosetid="showallplanmaterial"  	lookup="wptask" 	readonly="true"/>
				<psdi:textinput label="Task ID:"			gridrow="1" gridcol="4" mboattribute="displaytaskid"		mbosetid="showallplanmaterial"  	lookup="wptask" 	readonly="true" sizeintable="3"/>
				<psdi:textinput label="Item:"				gridrow="1" gridcol="6" mboattribute="itemnum"		mbosetid="showallplanmaterial"	lookup="item" menutype="ITEM" applink="item" secondapplink="inventor" readonly="true"/>
				<psdi:textinput title="Description:"		gridrow="1" gridcol="7" mboattribute="description"	mbosetid="showallplanmaterial"	displaytype="DESCRIPTION" lookup="longdesc" readonly="true" />
			</psdi:grid>

			<psdi:grid id="grid8" colwidths="100,100,120,100,100,100,100,180"   form="mainForm2" >
				<psdi:textinput label="Quantity:"			gridrow="1" gridcol="2" mboattribute="itemqty"		mbosetid="showallplanmaterial"	readonly="true"/>
				<psdi:textinput label="Unit Cost:"			gridrow="1" gridcol="4" mboattribute="unitcost"		mbosetid="showallplanmaterial" 	readonly="true"/>
				<psdi:textinput label="Line Cost:"			gridrow="1" gridcol="6" mboattribute="linecost"		mbosetid="showallplanmaterial" 	readonly="true" />

				<psdi:textinput label="Storeroom:"			gridrow="2" gridcol="2" mboattribute="location"		mbosetid="showallplanmaterial"	lookup="storeroom"menutype="normal" applink="storeroom"  readonly="true"/>
				<psdi:checkbox  label="Direct Issue?"		gridrow="2" gridcol="4" mboattribute="directreq"	mbosetid="showallplanmaterial" />
				<psdi:textinput label="Vendor:"			gridrow="2" gridcol="6" mboattribute="vendor"		mbosetid="showallplanmaterial"	lookup="companies" menutype="normal" applink="company" readonly="true" />
				<psdi:textinput label="Category:"			gridrow="2" gridcol="8" mboattribute="inventory.category"	mbosetid="showallplanmaterial" />

				<psdi:textinput label="Issue To:"			gridrow="3" gridcol="2" mboattribute="issueto"		mbosetid="showallplanmaterial"	lookup="labor" menutype="normal" applink="labor" readonly="true" />
				<psdi:textinput label="Required Date:"		gridrow="3" gridcol="4" mboattribute="requiredate"	mbosetid="showallplanmaterial"	displaytype="DATE" readonly="true"/>
				<psdi:textinput label="Requested By:"		gridrow="3" gridcol="6" mboattribute="requestby"	mbosetid="showallplanmaterial"	readonly="true"/>

				<psdi:textinput label="PR:"				gridrow="4" gridcol="2" mboattribute="pr"			mbosetid="showallplanmaterial"	lookup="pr" menutype="normal" applink="pr" readonly="true" />
				<psdi:textinput label="PR Line:"			gridrow="4" gridcol="4" mboattribute="prlinenum"	mbosetid="showallplanmaterial"	readonly="true"/>
			</psdi:grid>

			<psdi:grid id="TblButtons2"  buttons="1" form="mainForm2" >
				<psdi:tablebutton text="Done" buttontype="close" default="true"/>
			</psdi:grid>

		</psdi:grid>

	</psdi:tabledetails>

</psdi:table>
<psdi:grid id="grid4" buttons="1" form="mainForm">
	<psdi:button text="OK" name="ok" default="true" />
</psdi:grid>
</psdi:grid>
</form>


<!-- end jsp\app\wotrack\showallplanmaterial.jsp. -->

