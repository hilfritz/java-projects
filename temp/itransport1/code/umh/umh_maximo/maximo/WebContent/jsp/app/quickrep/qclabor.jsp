<!-- begin jsp\app\quickrep\qclabor.jsp. -->

<%--
*********************************************************************************************************
Name: qclabor.jsp

This is the include for the main page , labor tab.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:grid id="grid4" left="17" vspacing="0" border="true">
<br>
<psdi:table id="qclabor_table"
		mbosetid="QuickLabor"
		parentmbo="rec"
		relationship="SHOWACTUALLABOR"
		rowsperpage="6"
		form="mainForm2"
		tabletype="editable">

		<psdi:tablebody norowmsg="No labor codes found." enablefilter="true">
				<psdi:columndefinition description="Task ID" 		dataattribute="actualstaskid"/>
			     <psdi:columndefinition description="Labor Code"		dataattribute="laborcode" />
				<psdi:columndefinition description="Name"			dataattribute="labor.name" sortable="false"/>
				<psdi:columndefinition description="Approved?"		dataattribute="genapprservreceipt"/>
				<psdi:columndefinition description="Start Date"		dataattribute="startdate"/>
				<psdi:columndefinition description="Start Time"		dataattribute="starttime"/>
				<psdi:columndefinition description="Finish Time"		dataattribute="finishtime"/>
				<psdi:columndefinition description="Hours"			dataattribute="regularhrs"/>
				<psdi:columndefinition description="Rate"			dataattribute="payrate"/>
		</psdi:tablebody>
		<psdi:grid id="Tblbuttons1" buttons="3" buttonwidth="120,120,80" form="mainForm2">
			<psdi:button text="Select Labor" buttonlink="main.jsp?tabletab=qclabor&actions=selectlabor" name="selectlabor"/>
			<psdi:button text="Planned Labor" buttonlink="main.jsp?tabletab=qclabor&actions=qclabor"	name="plannedlabor"/>
			<psdi:tablebutton text="New Row" buttontype="new"/>
		</psdi:grid>

		<psdi:tabledetails >

					<psdi:grid id="grid6" left="9" colwidths="130,100,400,330" form="mainForm2" gridpadding="10" border="true">
						<psdi:grid id="grid7" colwidths="110,100,120,110,40,300,40,130"  form="mainForm2" >
							<psdi:textinput label="Task ID:"			gridrow="1"	gridcol="2"	mbosetid="QuickLabor"	mboattribute="actualstaskid"	displaytype="DEFAULT"	lookup="wptask" 	defaultfocus="true" sizeintable="4"/>
							<psdi:textinput label="Labor Code:" 		gridrow="1"	gridcol="4" 	mbosetid="QuickLabor"	mboattribute="laborcode"		displaytype="DEFAULT"	lookup="labor" menutype="normal" applink="labor" dynamic="true"  />
							<psdi:textinput label="Name:" 			gridrow="1"	gridcol="6" 	mbosetid="QuickLabor"	mboattribute="labor.name"		displaytype="DESCRIPTION"	lookup="longdesc" readonly="true" longdescreadonly="true" sizeintable="45"/>
							<psdi:textinput label="Craft:" 			gridrow="1"	gridcol="8"	mbosetid="QuickLabor"  	mboattribute="craft"			displaytype="DEFAULT"  lookup="labor" menutype="normal" applink="labor" dynamic="true"  />
						</psdi:grid>

						<psdi:grid id="grid8" colwidths="110,100,120,100,120,100,130,100"  form="mainForm2" >
							<psdi:textinput label="Start Date:"  		gridrow="1"	gridcol="2"		mbosetid="QuickLabor"  	mboattribute="startdate"		displaytype="DATE" 	lookup="datelookup" dynamic="true"/>
							<psdi:textinput label="Start Time:" 		gridrow="1"	gridcol="4"		mbosetid="QuickLabor"	mboattribute="starttime"		displaytype="TIMEDURATION" 	dynamic="true"   />
							<psdi:textinput label="Finish Time:" 		gridrow="1"	gridcol="6"		mbosetid="QuickLabor"	mboattribute="finishtime"		displaytype="TIMEDURATION"    dynamic="true"  />
							<psdi:textinput label="Finish Date:" 		gridrow="1"	gridcol="8" 	mbosetid="QuickLabor"	mboattribute="finishdate"		displaytype="DATETIME"  lookup="datelookup"   dynamic="true" />

							<psdi:textinput label="Hours:" 			gridrow="2"	gridcol="2"	mbosetid="QuickLabor"	mboattribute="regularhrs"		displaytype="DEFAULT"	  dynamic="true" />
							<psdi:textinput label="Rate:" 			gridrow="2"	gridcol="4"	mbosetid="QuickLabor"	mboattribute="payrate"			displaytype="DEFAULT"    dynamic="true" />
							<psdi:textinput label="Overtime:" 			gridrow="2"	gridcol="6"  	mbosetid="QuickLabor" 	mboattribute="othrs"			displaytype="DEFAULT" 		dynamic="true"   />
							<psdi:textinput label="OT Scale:" 			gridrow="2"	gridcol="8" 	mbosetid="QuickLabor"	mboattribute="otscale"			displaytype="DEFAULT" lookup="valuelist"  dynamic="true"  />

							<psdi:textinput label="Line Cost:" 		gridrow="3"	gridcol="2" 	mbosetid="QuickLabor"	mboattribute="linecost"			displaytype="DEFAULT"    readonly="true"  />
							<psdi:textinput label="Type:" 			gridrow="3"	gridcol="4"	mbosetid="QuickLabor"	mboattribute="transtype"		displaytype="DEFAULT" lookup="valuelist" 	  />
							<psdi:checkbox label="Outside?" 			gridrow="3"	gridcol="6"	mbosetid="QuickLabor"	mboattribute="outside"		  	dynamic="true"   />
							<psdi:checkbox label="Approved?"  			gridrow="3"	gridcol="8"   	mbosetid="QuickLabor"	mboattribute="genapprservreceipt"	 />



							<psdi:textinput label="PO:" 				gridrow="4"	gridcol="2"	mbosetid="QuickLabor"	mboattribute="ponum"			displaytype="DEFAULT" lookup="po" menutype="normal" applink="po"   dynamic="true" />
							<psdi:textinput label="PO Line:" 			gridrow="4"	gridcol="4"	mbosetid="QuickLabor"	mboattribute="polinenum"		displaytype="DEFAULT"   dynamic="true"   />
							<psdi:textinput label="GL Credit Account:" 	gridrow="4"	gridcol="6"	mbosetid="QuickLabor"	mboattribute="glcreditacct"		displaytype="GLACCOUNT"   lookup="glnavigator" dynamic="true" />
							<psdi:textinput label="GL Debit Account:" 	gridrow="4"	gridcol="8"  	mbosetid="QuickLabor"	mboattribute="gldebitacct"		displaytype="GLACCOUNT"  lookup="glnavigator"	   dynamic="true" />
						</psdi:grid>

						<psdi:grid id="grid9" colwidths="110,110,300,100,310"  form="mainForm2" >
							<psdi:textinput label="Location:" 				gridrow="1"	gridcol="2" 	mbosetid="QuickLabor"	mboattribute="location"	displaytype="DEFAULT" lookup="locations" 	menutype="EQLOC" applink="location"     dynamic="true"   />
							<psdi:textinput title="Location Description:" 	gridrow="1" 	gridcol="3"	mbosetid="QuickLabor"	mboattribute="location.description" 	   	displaytype="DESCRIPTION"  lookup="longdesc"  readonly="true" longdescreadonly="true"/>
							<psdi:textinput label="Equipment:" 			gridrow="2"	gridcol="2"	mbosetid="QuickLabor"	mboattribute="eqnum"			displaytype="DEFAULT" lookup="equipment" menutype="EQLOC" applink="equipmnt"   dynamic="true"    />
							<psdi:textinput title="Equipment Description:" 	gridrow="2" 	gridcol="3"	mbosetid="QuickLabor"	mboattribute="equipment.description" 	   	displaytype="DESCRIPTION"  lookup="longdesc"  readonly="true" longdescreadonly="true"/>
						</psdi:grid>

						<psdi:grid id="grid10" colwidths="110,100,120,120,100,400"  form="mainForm2" >
							<psdi:textinput label="Entered By:" 		gridrow="1"	gridcol="2"   	mbosetid="QuickLabor"   mboattribute="enterby"			displaytype="DEFAULT"	dynamic="true"   />
							<psdi:textinput label="Entered Date:" 		gridrow="1"	gridcol="4"  	mbosetid="QuickLabor"	mboattribute="enterdate"		displaytype="DATETIME" lookup="datelookup"    dynamic="true"  />
							<psdi:textinput label="Memo:" 			gridrow="1"	gridcol="6" 	mbosetid="QuickLabor"	mboattribute="memo"				dynamic="true"  displaytype="DESCRIPTION" />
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
<!-- end jsp\app\quickrep\qclabor.jsp. -->

