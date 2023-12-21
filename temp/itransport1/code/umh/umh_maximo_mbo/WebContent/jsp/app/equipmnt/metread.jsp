<!-- begin jsp\app\equipmnt\metread.jsp. -->
<%--
*********************************************************************************************************
Name: metread.jsp

Page to display/entere Meter Readings
Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.equipmnt.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:usembosetbean scope="sacontext" 	id="eqmeter" 	mboname="EQUIPMENTMETER" 	parentmbo="rec"  relationship="EQUIPMENTMETER" 	classname="psdi.jsp.beans.MboSetBean" actionset="true"/>

<psdi:handlerequest classname="psdi.jsp.app.equipmnt.MeterReadingsHandler" />


<html>
<head>
<title>MAXIMO - Equipment - Enter Meter Readings</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<psdi:dialogtitle title="Enter Meter Readings" />

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post" action="<%=request.getRequestURI() %>">

<psdi:grid id="grid1" border="true"  >
	<psdi:grid id="grid2" colwidths="160,150,150,150,150,150" form="mainForm" title="Filter By" titlealign="left">
		<psdi:textinput label="Equipment:" 	  	gridrow="1" gridcol="2" title="Equipment"		  	mbosetid="eqmeter"		mboattribute="eqnum"			displaytype="DEFAULT"		query="true" 	lookup="equipment"			menutype="eqloc"/>
		<psdi:textinput label="Meter Name:" 	gridrow="1" gridcol="4" title="Meter Name"		  	mbosetid="eqmeter"		mboattribute="metername"		displaytype="DEFAULT"		query="true" 	lookup="metername"			menutype="normal"	applink="meter"/>
		<psdi:textinput label="Meter Type:" 	gridrow="1" gridcol="6" title="Meter Type"		  	mbosetid="eqmeter"		mboattribute="meter.metertype"	displaytype="DEFAULT"		query="true" 	lookup="valuelist"	/>
	</psdi:grid>

	<psdi:grid id="grid3" buttons="2" form="mainForm">
		<psdi:button text="Find" 			name="queryfind" default="true" />
	 	<psdi:button text="Clear" 			name="queryclear" />
	</psdi:grid>
</psdi:grid>

</form>

<form name="mainForm2" method="post" action="metread.jsp?delayedValidation=mainForm2">

	<psdi:table id="meter_read"
		mbosetid="eqmeter"
		parentmbo="eqmeter"
		relationship="EQUIPMENTMETER"
		rowsperpage="20"
		title="Meter Readings"
		tabletype="editable"
		form="mainForm2">

		<psdi:tablebody norowmsg="No equipment meters found.">
			<psdi:columndefinition description="Equipment"    			dataattribute="eqnum" 			sortable="true"		/>
			<psdi:columndefinition description="Meter Name"    			dataattribute="metername" 		sortable="true"		/>
			<psdi:columndefinition description="Meter Type"    			dataattribute="meter.metertype" sortable="false"	/>
			<psdi:columndefinition description="Current Reading"   		dataattribute="newreading" 		sortable="false" 	/>
			<psdi:columndefinition description="Current Reading Date:" 	dataattribute="newreadingdate" 	sortable="false"	/>
			<psdi:columndefinition description="Inspector" 				dataattribute="inspector"		sortable="false"	/>
	    </psdi:tablebody>

		<psdi:tabledetails >
			<psdi:grid id="grid4" colwidths="180,130,140,150,150,230" form="mainForm2" left="15" gridpadding="15"	border="true">
				<psdi:textinput label="Meter Name:"				gridrow="1" gridcol="2" 	title="Table Window Meter Name"   			mbosetid="eqmeter"		mboattribute="metername"			displaytype="DEFAULT"		defaultfocus="true"		lookup="metername"/>
				<psdi:textinput 								gridrow="1" gridcol="3" 	title="Table Window Meter Description"  	mbosetid="eqmeter"		mboattribute="description"			displaytype="DESCRIPTION"	lookup="longdesc"	readonly="true"	longdescreadonly="true"/>
				<psdi:textinput label="Meter Type:"				gridrow="1" gridcol="6" 	title="Table Window Meter Type"   			mbosetid="eqmeter"		mboattribute="metertype"			displaytype="DEFAULT"		readonly="true"		/>

				<psdi:textinput label="Current Reading:"		gridrow="2" gridcol="2" 	title="Table Window Current Reading"   		mbosetid="eqmeter"		mboattribute="lastreading"			displaytype="DEFAULT"				/>
				<psdi:textinput label="Current Reading Date:"	gridrow="2" gridcol="4" 	title="Table Window Current Reading Date"   mbosetid="eqmeter"		mboattribute="lastreadingdate"		displaytype="DATETIME"				/>

				<psdi:textinput label="New Reading:"			gridrow="3" gridcol="2" 	title="Table Window New Reading"   			mbosetid="eqmeter"		mboattribute="newreading"			displaytype="DEFAULT"				/>
				<psdi:textinput label="New Reading Date:"		gridrow="3" gridcol="4" 	title="Table Window New Reading Date"   	mbosetid="eqmeter"		mboattribute="newreadingdate"		displaytype="DATETIME"				/>
				<psdi:textinput label="Inspector:"				gridrow="3" gridcol="6" 	title="Table Window Inspector"   			mbosetid="eqmeter"		mboattribute="inspector"			displaytype="DEFAULT"		lookup="labor" 		menutype="normal" 	applink="labor"/>

				<psdi:checkbox  label="Delta:"					gridrow="4" gridcol="2" 	title="Table Window Delta"   				mbosetid="eqmeter"		mboattribute="isdelta"					/>
				<psdi:textinput label="Since Last Overhaul:"   	gridrow="4" gridcol="4" 	title="Table Window Since Last Overhaul"   	mbosetid="eqmeter"		mboattribute="sincelastoverhaul"	displaytype="DEFAULT"				/>
				<psdi:textinput label="Since Last Inspection:"	gridrow="4" gridcol="6" 	title="Table Window Since Last Inspection"  mbosetid="eqmeter"		mboattribute="inspector"			displaytype="DEFAULT"			/>

				<psdi:textinput label="Since Last Repair:"		gridrow="5" gridcol="2" 	title="Table Window Since Last Repair"   	mbosetid="eqmeter"		mboattribute="sincelastrepair"		displaytype="DEFAULT"				/>
				<psdi:textinput label="Since Install:"			gridrow="5" gridcol="4" 	title="Table Window Since Install"   		mbosetid="eqmeter"		mboattribute="sinceinstall"			displaytype="DEFAULT"				/>
				<psdi:textinput label="Life To Date:"			gridrow="5" gridcol="6" 	title="Table Window Life To Date"   		mbosetid="eqmeter"		mboattribute="lifetodate"			displaytype="DEFAULT"		/>

				<psdi:textinput label="Average Units/Day:"		gridrow="6" gridcol="2" 	title="Table Window Average Units/Day"   	mbosetid="eqmeter"		mboattribute="AvgMeterUnits"		displaytype="DEFAULT"		lookup="measureunit"	readonly="true"	/>
				<psdi:textinput label="Remarks:"				gridrow="6" gridcol="4" 	title="Table Window Remarks"   				mbosetid="eqmeter"		mboattribute="remarks"				displaytype="DESCRIPTION"				/>

 			</psdi:grid>

		</psdi:tabledetails>


	</psdi:table>

	<psdi:grid id="grid6" buttons="2" left="15"	form="mainForm2"   >
		<psdi:button text="OK" 				name="ok" default="true" />
	 	<psdi:button text="Cancel"			name="cancel" />
	</psdi:grid>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\equipmnt\metread.jsp. -->
