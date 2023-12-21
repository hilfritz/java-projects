<!-- begin jsp\app\jobplan\mainlabor.jsp.   -->
<%--
*********************************************************************************************************
Name: mainlabor.jsp

This page is the include for the labor tab of the job plans main page.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>
<%@ include file="../../common/system/header.jsp" %>


<psdi:grid id="grid5" vspacing="0" left="17" border="true">

<%-- Job Plan Labor bean --%>
<br>
<psdi:table id="jplabor_table"
	mbosetid="JPLabor"
	mboname="JOBLABOR"
	parentmbo="rec"
	relationship="JOBLABOR"
	form="mainForm2"
	rowsperpage="6"
	tabletype="editable" >

	<psdi:tablebody norowmsg="No labor codes found." enablefilter="true">
		<psdi:columndefinition description="Task ID"		dataattribute="jptask"/>
	    <psdi:columndefinition description="Labor/Craft"	dataattribute="laborcode" width="10%"/>
	    <psdi:columndefinition description="Description"	dataattribute="labor.name" sortable="false" />
		<psdi:columndefinition description="Quantity"		dataattribute="craftqty" width="8%"/>
		<psdi:columndefinition description="Hours" 			dataattribute="laborhrs" width="7%"/>
		<psdi:columndefinition description="Rate" 			dataattribute="labor.payrate" sortable="false" width="8%" />
  		<psdi:columndefinition description="Line Cost" 		dataattribute="linecost" sortable="false"	width="9%" />
	</psdi:tablebody>

	<psdi:grid id="buttongrid1" buttons="1" form="mainForm2">
		<psdi:tablebutton text="New Row" buttontype="new"/>
	</psdi:grid>

	<psdi:tabledetails>
		<psdi:grid id="grid6" colwidths="960" form="mainForm2" gridpadding="10" border="true">
			<psdi:grid id="grid7" colwidths="100,100,100,110,40,300,90,100" form="mainForm2" >
				<psdi:textinput label="Task ID:"		gridrow="1" gridcol="2" 	mbosetid="JPLabor"		mboattribute="jptask"  			lookup="jptask" defaultfocus="true"   sizeintable="5"/>
				<psdi:textinput label="Labor/Craft:"	gridrow="1" gridcol="4" 	mbosetid="JPLabor"  	mboattribute="laborcode"		menutype="normal"	lookup="labor" applink="labor"/>
				<psdi:textinput title="Description:"	gridrow="1" gridcol="5" 	mbosetid="JPLabor"		mboattribute="labor.name"		displaytype="DESCRIPTION" lookup="longdesc" longdescreadonly="true" readonly="true" />
			</psdi:grid>
			<psdi:grid id="grid8" colwidths="100,100,100,40,90,100,80,330" form="mainForm2" >
				<psdi:textinput label="Quantity:"		gridrow="1" gridcol="2" 	mbosetid="JPLabor"		mboattribute="craftqty"/>
				<psdi:textinput label="Hours:"		gridrow="1" gridcol="4" 	mbosetid="JPLabor"	mboattribute="laborhrs"			displaytype="TIMEDURATION"/>
				<psdi:textinput label="Rate:"			gridrow="1" gridcol="6" 	mbosetid="JPLabor"		mboattribute="labor.payrate"	readonly="true"/>
				<psdi:textinput label="Line Cost:"		gridrow="1" gridcol="8" 	mbosetid="JPLabor"		mboattribute="linecost" 		readonly="true"/>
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

<!-- end jsp\app\jobplan\mainlabor.jsp.   -->