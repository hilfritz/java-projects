<!-- begin jsp\app\jobplan\maintools.jsp.   -->
<%--
*********************************************************************************************************
Name: maintools.jsp

This page is the include for the tools tab of the job plans main page.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>
<%@ include file="../../common/system/header.jsp" %>


<%-- Job Plan Tools bean --%>

<psdi:grid id="grid5" vspacing="0" left="17" border="true">
<br>
<psdi:table id="jptools_table"
	mbosetid="JPTool"
	parentmbo="rec"
	relationship="JOBTOOL"
	rowsperpage="6"
	form="mainForm2"
	tabletype="editable">

	<psdi:tablebody norowmsg="No tools found." enablefilter="true">
		<psdi:columndefinition description="Task ID"		dataattribute="jptask" width="75"/>
		<psdi:columndefinition description="Tool" 	dataattribute="toolnum" width="7%"/>
		<psdi:columndefinition description="Description" 	dataattribute="tool.description" sortable="false" />
		<psdi:columndefinition description="Quantity" 		dataattribute="toolqty" width="8%"/>
		<psdi:columndefinition description="Hours" 			dataattribute="toolhrs" width="6%"/>
		<psdi:columndefinition description="Rate" 			dataattribute="toolrate" sortable="false" width="7%" />
		<psdi:columndefinition description="Line Cost" 		dataattribute="linecost" sortable="false" width="9%" />
	</psdi:tablebody>

	<psdi:grid id="buttongrid1" buttons="1" form="mainForm2">
		<psdi:tablebutton text="New Row" buttontype="new"/>
	</psdi:grid>

	<psdi:tabledetails>
		<psdi:grid id="grid6" colwidths="960" border="true" form="mainForm2" gridpadding="10">
			<psdi:grid id="grid7" colwidths="100,100,100,110,300,90,140" form="mainForm2" >
				<psdi:textinput label="Task ID:"		gridrow="1" gridcol="2" 		mbosetid="JPTool"		mboattribute="jptask"  				lookup="jptask" defaultfocus="true"  sizeintable="5"/>
				<psdi:textinput label="Tool:"			gridrow="1" gridcol="4"			mbosetid="JPTool"  		mboattribute="toolnum"				menutype="NORMAL"	lookup="tool" 	applink="tool"/>
				<psdi:textinput title="Description:"	gridrow="1" gridcol="5" 		mbosetid="JPTool"		mboattribute="tool.description"		displaytype="DESCRIPTION" lookup="longdesc" readonly="true" longdescreadonly="true"/>
			</psdi:grid>
			<psdi:grid id="grid8" colwidths="100,100,100,40,90,100,80,330" form="mainForm2" >
				<psdi:textinput label="Quantity:"		gridrow="1" gridcol="2" 		mbosetid="JPTool"		mboattribute="toolqty"/>
				<psdi:textinput label="Hours:"		gridrow="1" gridcol="4" 		mbosetid="JPTool"		mboattribute="toolhrs"				displaytype="TIMEDURATION"/>
				<psdi:textinput label="Rate:"			gridrow="1" gridcol="6" 		mbosetid="JPTool"		mboattribute="toolrate" 			readonly="true"/>
				<psdi:textinput label="Line Cost:"		gridrow="1" gridcol="8" 		mbosetid="JPTool"		mboattribute="linecost" 			readonly="true"/>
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

<!-- end jsp\app\jobplan\maintools.jsp.   -->
