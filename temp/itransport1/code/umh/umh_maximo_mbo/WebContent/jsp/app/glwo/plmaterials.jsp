<!-- begin jsp\app\wotrack\plmaterials.jsp. -->

<%--
*********************************************************************************************************
Name: pllabor.jsp

This is the include for the plans page , labor tab.

Copyright 2000 PSDI and MRO.com, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:grid id="grid4" border="true" left="17" border="true" vspacing="0">
<br>
<psdi:table id="materials_table"
		mbosetid="WPMaterial"
		parentmbo="rec"
		relationship="SHOWPLANMATERIAL"
		rowsperpage="6"
		tabletype="editable"
		form="mainForm2"
		classname="psdi.jsp.app.wotrack.WPMaterialBean">

		<psdi:tablebody norowmsg="No materials found." enablefilter="true">
		 	<psdi:columndefinition description="Task ID" dataattribute="taskid"  sortable="false"/>
			<psdi:columndefinition description="Item" dataattribute="itemnum" width="8%"/>
			<psdi:columndefinition description="Description" dataattribute="description"/>
			<psdi:columndefinition description="Quantity" dataattribute="itemqty" width="8%"/>
			<psdi:columndefinition description="Unit Cost" dataattribute="unitcost" width="8%"/>
			<psdi:columndefinition description="Line Cost" dataattribute="linecost" sortable="n" width="8%"/>
			<psdi:columndefinition description="Storeroom" dataattribute="location" width="9%"/>
			<psdi:columndefinition description="Direct Issue" dataattribute="directreq" />
		</psdi:tablebody>

		<psdi:grid id="Tblbuttons1" buttonwidth="150,150,150,80"  form="mainForm2" >
			<psdi:button text="Select Materials" 			buttonlink="plans.jsp?tabletab=plmaterials&actions=selectmaterialsonplans" name="selectmaterialsonplans"/>
			<psdi:button text="Search Catalogs&nbsp;&nbsp;" buttonlink="Javascript: showButtonMenu('ECAT','itemnum','false','WPMaterial')" image="../../images/txt_btn_blank_menu.gif" name="catalogs"/>
			<psdi:button text="Select Spare Parts" name="plequipparts" action="plequipparts"/>
			<psdi:tablebutton text="New Row" buttontype="new"/>
		</psdi:grid>


		<psdi:tabledetails>

			<psdi:grid id="grid6" colwidths="960"  border="true" form="mainForm2" gridpadding="10">

				<psdi:grid id="grid7" colwidths="100,100,120,110,470"   form="mainForm2" >
					<psdi:textinput label="Task ID:"			gridrow="1" gridcol="2" mboattribute="taskid"		mbosetid="WPMaterial"  	lookup="wptask" 	defaultfocus="true"/>
					<psdi:textinput label="Item:"				gridrow="1" gridcol="4" mboattribute="itemnum"		mbosetid="WPMaterial"	lookup="item" menutype="ITEM" applink="item" secondapplink="inventor"/>
					<psdi:textinput title="Description:"		gridrow="1" gridcol="5" mboattribute="description"	mbosetid="WPMaterial"	displaytype="DESCRIPTION" lookup="longdesc" />
				</psdi:grid>

				<psdi:grid id="grid8" colwidths="100,100,120,100,100,100,100,180"   form="mainForm2" >
					<psdi:textinput label="Quantity:"			gridrow="1" gridcol="2" mboattribute="itemqty"		mbosetid="WPMaterial"	/>
					<psdi:textinput label="Order Unit:"			gridrow="1" gridcol="4" mboattribute="orderunit"	mbosetid="WPMaterial"	lookup="orderunit"/>
					<psdi:textinput label="Unit Cost:"			gridrow="1" gridcol="6" mboattribute="unitcost"		mbosetid="WPMaterial" 	/>
					<psdi:textinput label="Line Cost:"			gridrow="1" gridcol="8" mboattribute="linecost"		mbosetid="WPMaterial" 	readonly="true" />

					<psdi:textinput label="Storeroom:"			gridrow="2" gridcol="2" mboattribute="location"		mbosetid="WPMaterial"	lookup="storeroom"	menutype="normal" applink="storeroom" />
					<psdi:checkbox  label="Direct Issue?"		gridrow="2" gridcol="4" mboattribute="directreq"	mbosetid="WPMaterial"  />
					<psdi:textinput label="Vendor:"				gridrow="2" gridcol="6" mboattribute="vendor"		mbosetid="WPMaterial"	lookup="companies" 	menutype="normal" applink="company"/>
					<psdi:textinput label="Category:"			gridrow="2" gridcol="8" mboattribute="inventory.category"	mbosetid="WPMaterial" />

					<psdi:textinput label="Issue To:"			gridrow="3" gridcol="2" mboattribute="issueto"		mbosetid="WPMaterial"	lookup="laboronly" menutype="normal" applink="labor"/>
					<psdi:textinput label="Required Date:"		gridrow="3" gridcol="4" mboattribute="requiredate"	mbosetid="WPMaterial"	displaytype="DATE" lookup="datelookup" />
					<psdi:textinput label="Requested By:"		gridrow="3" gridcol="6" mboattribute="requestby"	mbosetid="WPMaterial"	/>

					<psdi:textinput label="PR:"				gridrow="4" gridcol="2" mboattribute="pr"			mbosetid="WPMaterial"	lookup="pr" menutype="normal" applink="pr" />
					<psdi:textinput label="PR Line:"			gridrow="4" gridcol="4" mboattribute="prlinenum"	mbosetid="WPMaterial"	/>
				</psdi:grid>

				<psdi:grid id="TblButtons2"  buttons="3" form="mainForm2" >
						<psdi:tablebutton text="New Row" buttontype="new" default="true"/>
						<psdi:tablebutton text="Done" buttontype="close"/>
						<psdi:tablebutton text="Delete"		buttontype="delete"/>
				</psdi:grid>

			</psdi:grid>

		</psdi:tabledetails>

</psdi:table>

<br>
</psdi:grid>

<!-- end jsp\app\wotrack\plmaterials.jsp. -->

