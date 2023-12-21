<!-- begin jsp\app\wotrack\actools.jsp. -->

<%--
*********************************************************************************************************
Name: actools.jsp

This is the include for the plans page , labor tab.

Copyright 2000 PSDI and MRO.com, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:grid id="grid4" left="17" border="true" vspacing="0">
<br>
<psdi:table id="actools_table"
		mbosetid="Tooltrans"
		parentmbo="rec"
		relationship="SHOWACTUALTOOL"
		rowsperpage="6"
		tabletype="editable"
		form="mainForm2">

		<psdi:tablebody norowmsg="No tools found." enablefilter="true">
				<psdi:columndefinition description="Task ID" 		dataattribute="actualstaskid"  sortable="false"/>
				<psdi:columndefinition description="Tool"			dataattribute="toolnum" />
				<psdi:columndefinition description="Description"	dataattribute="tool.description"/>
				<psdi:columndefinition description="Quantity"		dataattribute="toolqty" />
				<psdi:columndefinition description="Hours"			dataattribute="toolhrs" />
				<psdi:columndefinition description="Rate"			dataattribute="toolrate" />
				<psdi:columndefinition description="Line Cost"		dataattribute="linecost" />
				<psdi:columndefinition description="Outside?"		dataattribute="outside" />
				<psdi:columndefinition description="Location"		dataattribute="location" />
		</psdi:tablebody>
		<psdi:grid id="Tblbuttons1" buttons="3"  buttonwidth="125,125,80"  form="mainForm2">
			<psdi:button text="Select Tools"	buttonlink="actuals.jsp?tabletab=actools&actions=selecttoolsonactuals" name="selecttoolsonactuals"/>
			<psdi:button text="Planned Tools" buttonlink="actuals.jsp?tabletab=actools&actions=actools"	name="plannedtool"/>
			<psdi:tablebutton text="New Row" buttontype="new"/>
		</psdi:grid>

		<psdi:tabledetails >

			<psdi:grid id="grid12" colwidths="960"  form="mainForm2" gridpadding="10" border="true">
				<psdi:grid id="grid7" colwidths="120,100,120,110,310,100,90"  form="mainForm2" >
					<psdi:textinput label="Task ID:"				gridrow="1" 	gridcol="2" 	mboattribute="actualstaskid"			mbosetid="Tooltrans"  		displaytype="DEFAULT" lookup="wptask" 	defaultfocus="true" sizeintable="4"/>
					<psdi:textinput label="Tool:"  				gridrow="1"	gridcol="4" 	mboattribute="toolnum"				mbosetid="Tooltrans"  		dynamic="true" 		displaytype="DEFAULT" 		lookup="tool"	menutype="normal" applink="tool"/>
					<psdi:textinput title="Description:"  			gridrow="1" 	gridcol="5"  	mboattribute="tool.description"				mbosetid="Tooltrans"    		dynamic="true" 		displaytype="DESCRIPTION" 	lookup="longdesc" longdescreadonly="true" readonly="true"  sizeintable="30"/>
					<psdi:checkbox label="Outside?" 				gridrow="1"	gridcol="7"	mboattribute="outside"				mbosetid="Tooltrans"		dynamic="true"		/>
				</psdi:grid>
				<psdi:grid id="grid8" colwidths="120,100,120,110,100,100,110,190"  form="mainForm2" >
					<psdi:textinput label="Quantity:"  			gridrow="1" 	gridcol="2"	mboattribute="toolqty"				mbosetid="Tooltrans"		dynamic="true"		displaytype="DEFAULT"  />
					<psdi:textinput label="Hours:" 				gridrow="1"	gridcol="4" 	mboattribute="toolhrs"				mbosetid="Tooltrans"		dynamic="true" 		displaytype="DEFAULT" />
					<psdi:textinput label="Rate:"			  		gridrow="1"	gridcol="6"	mboattribute="toolrate"				mbosetid="Tooltrans"		dynamic="true" 		displaytype="DEFAULT" />
					<psdi:textinput label="Line Cost:" 			gridrow="1" 	gridcol="8"	mboattribute="linecost"				mbosetid="Tooltrans"		dynamic="true"		displaytype="DEFAULT" />

				</psdi:grid>

				<psdi:grid id="grid9" colwidths="120,110,300,140,100,120"  form="mainForm2" >
					<psdi:textinput label="Location:"  			gridrow="1"	gridcol="2"  	mboattribute="location"				mbosetid="Tooltrans"		dynamic="true" 		displaytype="DEFAULT" 	lookup="locations" menutype="EQLOC" applink="location"  />
					<psdi:textinput title="Location Description:" 	gridrow="1" 	gridcol="3"	mboattribute="locations.description"	mbosetid="Tooltrans"   		displaytype="DESCRIPTION"  lookup="longdesc"  readonly="true" longdescreadonly="true"/>
					<psdi:textinput label="Equipment:" 	 		gridrow="2"	gridcol="2" 	mboattribute="eqnum"				mbosetid="Tooltrans"		dynamic="true" 		lookup="equipment" menutype="EQLOC" applink="equipmnt" />
					<psdi:textinput title="Equipment Description:" 	gridrow="2" 	gridcol="3"	mboattribute="equipment.description"	mbosetid="Tooltrans"   		displaytype="DESCRIPTION"  lookup="longdesc"  readonly="true" longdescreadonly="true"/>
				</psdi:grid>
				<psdi:grid id="grid10" colwidths="120,100,120,110,100,100,110,190"  form="mainForm2" >
					<psdi:textinput label="GL Debit Account:" 		gridrow="1"	gridcol="2"	mboattribute="gldebitacct"			mbosetid="Tooltrans"		dynamic="true"		displaytype="GLACCOUNT" lookup="glnavigator" />
					<psdi:textinput label="GL Credit Account:" 		gridrow="1"	gridcol="4" 	mboattribute="glcreditacct"			mbosetid="Tooltrans"		dynamic="true"		displaytype="GLACCOUNT"  lookup="glnavigator"     />
					<psdi:textinput label="Entered By:"  	 		gridrow="1"	gridcol="6"	mboattribute="enterby"				mbosetid="Tooltrans"		dynamic="true" 		displaytype="DATETIME"  />
					<psdi:textinput label="Enter Date:" 	 		gridrow="1"	gridcol="8" 	mboattribute="enterdate"				mbosetid="Tooltrans"		dynamic="true"		displaytype="DATETIME"    lookup="datelookup"   />
				</psdi:grid>

				<psdi:grid id="TblButtons2" buttons="3" form="mainForm2" >
					<psdi:tablebutton text="New Row" buttontype="new" default="true"/>
					<psdi:tablebutton text="Done" buttontype="close"/>
					<psdi:tablebutton text="Delete"		buttontype="delete"/>
				</psdi:grid>
			</psdi:grid>
		</psdi:tabledetails>

</psdi:table>

<br>
</psdi:grid>
<!-- end jsp\app\wotrack\actools.jsp. -->

