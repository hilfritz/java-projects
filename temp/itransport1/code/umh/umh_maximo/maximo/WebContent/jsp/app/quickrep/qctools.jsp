<!-- begin jsp\app\quickrep\qctools.jsp. -->

<%--
*********************************************************************************************************
Name: qctools.jsp

This is the include for the main page , tools tab.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:grid id="grid4" left="17" vspacing="0" border="true">
<br>
<psdi:table id="qctools_table"
		mbosetid="QCTooltrans"
		parentmbo="rec"
		relationship="SHOWACTUALTOOL"
		rowsperpage="6"
		form="mainForm2"
		tabletype="editable">

		<psdi:tablebody norowmsg="No tools found." enablefilter="true">

			<psdi:columndefinition description="Task ID" 		dataattribute="actualstaskid" width="75"/>
			<psdi:columndefinition description="Tool"			dataattribute="toolnum" width="8%"/>
			<psdi:columndefinition description="Description"	dataattribute="tool.description" sortable="false"/>
			<psdi:columndefinition description="Quantity"		dataattribute="toolqty" width="7%"/>
			<psdi:columndefinition description="Hours"			dataattribute="toolhrs" width="6%"/>
			<psdi:columndefinition description="Rate"			dataattribute="toolrate" width="7%"/>
			<psdi:columndefinition description="Line Cost"		dataattribute="linecost" width="8%"/>
			<psdi:columndefinition description="Outside?"		dataattribute="outside" width="8%"/>
			<psdi:columndefinition description="Location"		dataattribute="location" width="9%"/>

		</psdi:tablebody>
		<psdi:grid id="Tblbuttons1" buttons="3" buttonwidth="120,120,80" form="mainForm2">
			<psdi:button text="Select Tools"	buttonlink="main.jsp?tabletab=qctools&actions=selecttools" name="selecttools"/>
			<psdi:button text="Planned Tools" buttonlink="main.jsp?tabletab=qctools&actions=qctools"	name="plannedtool"/>
			<psdi:tablebutton text="New Row" buttontype="new"/>
		</psdi:grid>

		<psdi:tabledetails >
		<psdi:grid id="grid12" colwidths="960"  form="mainForm2" gridpadding="10" border="true">
			<psdi:grid id="grid7" colwidths="120,100,120,110,310,100,90"  form="mainForm2" >
				<psdi:textinput label="Task ID:"			gridrow="1" 	gridcol="2" 	mboattribute="actualstaskid"	mbosetid="QCTooltrans"  	displaytype="DEFAULT" lookup="wptask" 	defaultfocus="true" sizeintable="4"/>
				<psdi:textinput label="Tool:"  			gridrow="1"	gridcol="4" 	mboattribute="toolnum"			mbosetid="QCTooltrans"  	dynamic="true" 		displaytype="DEFAULT" 		lookup="tool"	menutype="normal" applink="tool"	    />
				<psdi:textinput title="Description:"  		gridrow="1" 	gridcol="5"  	mboattribute="tool.description"	mbosetid="QCTooltrans"    	dynamic="true" 		displaytype="DESCRIPTION" 	lookup="longdesc" longdescreadonly="true" readonly="true"  sizeintable="45"/>
				<psdi:checkbox  label="Outside?" 			gridrow="1"	gridcol="7"		mboattribute="outside"		mbosetid="QCTooltrans"		dynamic="true"/>
			</psdi:grid>
			<psdi:grid id="grid8" colwidths="120,100,120,110,100,100,110,190"  form="mainForm2" >
				<psdi:textinput label="Quantity:"  		gridrow="1" 	gridcol="2"		mboattribute="toolqty"		mbosetid="QCTooltrans"		dynamic="true"		displaytype="DEFAULT"  />
				<psdi:textinput label="Hours:" 			gridrow="1"	gridcol="4" 	mboattribute="toolhrs"			mbosetid="QCTooltrans"		dynamic="true" 		displaytype="DEFAULT" />
				<psdi:textinput label="Rate:"			  	gridrow="1"	gridcol="6"		mboattribute="toolrate"		mbosetid="QCTooltrans"		dynamic="true" 		displaytype="DEFAULT" />
				<psdi:textinput label="Line Cost:" 		gridrow="1" 	gridcol="8"		mboattribute="linecost"		mbosetid="QCTooltrans"		dynamic="true"		displaytype="DEFAULT" />
			</psdi:grid>

			<psdi:grid id="grid9" colwidths="120,110,300,140,100,120"  form="mainForm2" >
				<psdi:textinput label="Location:"  		gridrow="1"	gridcol="2"  	mboattribute="location"				mbosetid="QCTooltrans"		dynamic="true" 		displaytype="DEFAULT" 	lookup="locations" menutype="EQLOC" applink="location"  />
				<psdi:textinput title="Location Description:"gridrow="1" 	gridcol="3"	mboattribute="locations.description"	mbosetid="QCTooltrans"   		displaytype="DESCRIPTION"  lookup="longdesc"  readonly="true" longdescreadonly="true"/>
				<psdi:textinput label="Equipment:" 	 	gridrow="2"	gridcol="2" 	mboattribute="eqnum"				mbosetid="QCTooltrans"		dynamic="true" 		lookup="equipment" menutype="EQLOC" applink="equipmnt" />
				<psdi:textinput title="Equipment Description:" gridrow="2" 	gridcol="3"	mboattribute="equipment.description"	mbosetid="QCTooltrans"   		displaytype="DESCRIPTION"  lookup="longdesc"  readonly="true" longdescreadonly="true"/>
			</psdi:grid>
			<psdi:grid id="grid10" colwidths="120,100,120,110,100,100,110,190"  form="mainForm2" >
				<psdi:textinput label="GL Debit Account:" 	gridrow="1"	gridcol="2"		mboattribute="gldebitacct"		mbosetid="QCTooltrans"		dynamic="true"		displaytype="GLACCOUNT" lookup="glnavigator" />
				<psdi:textinput label="GL Credit Account:" 	gridrow="1"	gridcol="4" 	mboattribute="glcreditacct"			mbosetid="QCTooltrans"		dynamic="true"		displaytype="GLACCOUNT"  lookup="glnavigator"     />
				<psdi:textinput label="Entered By:"  	 	gridrow="1"	gridcol="6"		mboattribute="enterby"			mbosetid="QCTooltrans"		dynamic="true" 		displaytype="DEFAULT"  />
				<psdi:textinput label="Enter Date:" 	 	gridrow="1"	gridcol="8" 	mboattribute="enterdate"				mbosetid="QCTooltrans"		dynamic="true"		displaytype="DATETIME"    lookup="datelookup"   />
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
<!-- end jsp\app\quickrep\qctools.jsp. -->

