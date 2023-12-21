<!-- begin jsp\app\sgtwocm\aclabor.jsp. -->

<%--
*********************************************************************************************************
Name: aclabor.jsp

This is the include for the actions page , labor tab.

Copyright 2000 PSDI and MRO.com, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>


<psdi:grid id="grid4" left="17" border="true" vspacing="0">
<br>
	<psdi:table id="aclabor_table"
		mbosetid="Labtrans"
		parentmbo="rec"
		relationship="SHOWACTUALLABOR"
		rowsperpage="6"
		tabletype="editable"
		form="mainForm2"
		headertitle="Labor">

		<psdi:tablebody norowmsg="No labor codes found."  enablefilter="true">
				<psdi:columndefinition description="Task ID" 		dataattribute="actualstaskid"  sortable="false"/>
			     <psdi:columndefinition description="Labor Code"		dataattribute="laborcode"/>
				<psdi:columndefinition description="Name"			dataattribute="labor.name" />
				<psdi:columndefinition description="Approved?"		dataattribute="genapprservreceipt"/>
				<psdi:columndefinition description="Start Date"		dataattribute="startdate"/>
				<psdi:columndefinition description="Start Time"		dataattribute="starttime"/>
				<psdi:columndefinition description="Finish Time"		dataattribute="finishtime"/>
				<psdi:columndefinition description="Hours"			dataattribute="regularhrs"/>
				<psdi:columndefinition description="Rate"			dataattribute="payrate"/>
		</psdi:tablebody>

		<psdi:grid id="Tblbuttons1" buttons="3" buttonwidth="125,125,80" form="mainForm2">
			<psdi:button text="Select Labor" buttonlink="actuals.jsp?tabletab=aclabor&actions=selectlaboronactuals" name="selectlaboronactuals"/>
			<psdi:button text="Planned Labor" buttonlink="actuals.jsp?tabletab=aclabor&actions=aclabor"	name="plannedlabor"/>
			<psdi:tablebutton text="New Row" buttontype="new"/>
		</psdi:grid>

		<psdi:tabledetails >
			<psdi:grid id="grid6" colwidths="960"  form="mainForm2" gridpadding="10" border="true">
				<psdi:grid id="grid7" colwidths="110,100,100,110,40,300,40,130"  form="mainForm2" >
					<psdi:textinput label="Task ID:"					gridrow="1"	gridcol="2"  	mboattribute="actualstaskid"			mbosetid="Labtrans"  							displaytype="DEFAULT" lookup="wptask" 	defaultfocus="true" sizeintable="4"/>
					<psdi:textinput label="Labor Code:" 				gridrow="1"	gridcol="4"	mboattribute="laborcode"				mbosetid="Labtrans"		displaytype="DEFAULT"	 	lookup="labor" menutype="normal" applink="labor" dynamic="true"/>
					<psdi:textinput label="Name:" 					gridrow="1" 	gridcol="6"	mboattribute="labor.name" 			mbosetid="Labtrans"   	displaytype="DESCRIPTION"  lookup="longdesc"  readonly="true" longdescreadonly="true"/>
					<psdi:textinput label="Craft:" 					gridrow="1"	gridcol="8"	mboattribute="craft"				mbosetid="Labtrans"  	displaytype="DEFAULT"  lookup="labor" menutype="normal" applink="craft" dynamic="true"  />
				</psdi:grid>

				<psdi:grid id="grid8" colwidths="110,100,120,100,120,100,130,100"  form="mainForm2" >

					<psdi:textinput label="Start Date:"  		gridrow="1"    gridcol="2"	mboattribute="startdate"			mbosetid="Labtrans"  	displaytype="DATE" 	lookup="datelookup" dynamic="true"/>
					<psdi:textinput label="Start Time:" 		gridrow="1"	gridcol="4"	mboattribute="starttime"			mbosetid="Labtrans"  	displaytype="TIMEDURATION" 	dynamic="true"   />
					<psdi:textinput label="Finish Date:" 		gridrow="1"	gridcol="6"	mboattribute="finishdate"		mbosetid="Labtrans"		displaytype="DATETIME"  lookup="datelookup"   dynamic="true" />
					<psdi:textinput label="Finish Time:" 		gridrow="1"	gridcol="8"	mboattribute="finishtime"		mbosetid="Labtrans"		displaytype="TIMEDURATION"    dynamic="true"  />

					<psdi:textinput label="Hours:" 			gridrow="2"	gridcol="2"	mboattribute="regularhrs"		mbosetid="Labtrans"		displaytype="DEFAULT"	  dynamic="true" />
					<psdi:textinput label="Rate:" 			gridrow="2"	gridcol="4"	mboattribute="payrate"			mbosetid="Labtrans"		displaytype="DEFAULT"    dynamic="true" />
					<psdi:textinput label="Overtime:" 			gridrow="2"	gridcol="6"	mboattribute="othrs"			mbosetid="Labtrans" 	displaytype="DEFAULT" 		dynamic="true"   />
					<psdi:textinput label="OT Scale:" 			gridrow="2"	gridcol="8"	mboattribute="otscale"			mbosetid="Labtrans" 	displaytype="DEFAULT" lookup="valuelist"  dynamic="true"  />
					<psdi:textinput label="Line Cost:" 		gridrow="3"	gridcol="2"	mboattribute="linecost"			mbosetid="Labtrans"		displaytype="DEFAULT"    readonly="true"  />
					<psdi:textinput label="Type:" 			gridrow="3"	gridcol="4"	mboattribute="transtype"			mbosetid="Labtrans"		displaytype="DEFAULT" lookup="valuelist" 	  />
					<psdi:checkbox  label="Outside?" 			gridrow="3"	gridcol="6"	mboattribute="outside"				mbosetid="Labtrans"	  	dynamic="true"   />
					<psdi:checkbox  label="Approved?"  		gridrow="3"	gridcol="8"    mboattribute="genapprservreceipt" 		mbosetid="Labtrans"		 />
					<psdi:textinput label="PO:" 				gridrow="4"	gridcol="2"	mboattribute="ponum"				mbosetid="Labtrans"		displaytype="DEFAULT" lookup="po" menutype="normal" applink="po"   dynamic="true" />
					<psdi:textinput label="PO Line:" 			gridrow="4"	gridcol="4"	mboattribute="polinenum"			mbosetid="Labtrans"	 	displaytype="DEFAULT"   dynamic="true" lookup="poline"  />
					<psdi:textinput label="GL Debit Account:" 	gridrow="4"	gridcol="6"	mboattribute="gldebitacct"			mbosetid="Labtrans"		displaytype="GLACCOUNT"  lookup="glnavigator"	   dynamic="true" />
					<psdi:textinput label="GL Credit Account:" 	gridrow="4"	gridcol="8"	mboattribute="glcreditacct"			mbosetid="Labtrans"		displaytype="GLACCOUNT"   lookup="glnavigator" dynamic="true" />
				</psdi:grid>

				<psdi:grid id="grid9" colwidths="110,110,300,100,330"  form="mainForm2" >
					<psdi:textinput label="Location:" 				gridrow="1"	gridcol="2"	mboattribute="location"				mbosetid="Labtrans"		displaytype="DEFAULT" lookup="locations" menutype="EQLOC" applink="location"     dynamic="true"   />
					<psdi:textinput title="Location Description:" 	gridrow="1" 	gridcol="3"	mboattribute="location.description" 	mbosetid="Labtrans"   	displaytype="DESCRIPTION"  lookup="longdesc"  readonly="true" longdescreadonly="true"/>
					<psdi:textinput label="Equipment:" 			gridrow="2"	gridcol="2"	mboattribute="eqnum"				mbosetid="Labtrans"		displaytype="DEFAULT" lookup="equipment" menutype="EQLOC" applink="equipmnt"   dynamic="true"    />
					<psdi:textinput title="Equipment Description:" 	gridrow="2" 	gridcol="3"	mboattribute="equipment.description" 	mbosetid="Labtrans"   	displaytype="DESCRIPTION"  lookup="longdesc"  readonly="true" longdescreadonly="true"/>
				</psdi:grid>

				<psdi:grid id="grid10" colwidths="110,110,120,120,100,310"  form="mainForm2" >
					<psdi:textinput label="Entered By:" 		gridrow="1"	gridcol="2"	mboattribute="enterby"				mbosetid="Labtrans"   	displaytype="DEFAULT"	dynamic="true"   />
					<psdi:textinput label="Entered Date:" 		gridrow="1"	gridcol="4"	mboattribute="enterdate"			mbosetid="Labtrans"		displaytype="DATETIME" lookup="datelookup"    dynamic="true"  />
					<psdi:textinput label="Memo:" 			gridrow="1"	gridcol="6"	mboattribute="memo"					mbosetid="Labtrans"	    dynamic="true"  displaytype="DESCRIPTION" />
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
<!-- end jsp\app\sgtwocm\aclabor.jsp. -->

