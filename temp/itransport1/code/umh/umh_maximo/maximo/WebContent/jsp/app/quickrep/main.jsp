<!-- begin jsp\app\quickrep\main.jsp. -->
<%--
*********************************************************************************************************
Name: main.jsp

Page to display Quick Reporting.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.wotrack.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<%--  Result set, Workorder, query, bookmark, userprefs beans --%>
<psdi:standardappsets mboname="WORKORDER" recordclass="psdi.jsp.app.wotrack.WorkOrderBean" actionclass="psdi.jsp.app.quickrep.Actions" />

<psdi:actionpopupslist actionslist="STATUS"/>

<psdi:usembosetbean scope="sacontext" id="WPLabor" parentmbo="rec"   relationship="SHOWPLANLABOR"  	classname="psdi.jsp.beans.MboSetBean" />
<psdi:usembosetbean scope="sacontext" id="WPTool" parentmbo="rec"   relationship="SHOWPLANTOOL"  	classname="psdi.jsp.beans.MboSetBean" />
<psdi:usembosetbean scope="sacontext" id="assignment" parentmbo="rec"   relationship="SHOWASSIGNMENT"  	classname="psdi.jsp.beans.MboSetBean" />

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<html>

<head>
	<title>MAXIMO - Quick Reporting - Quick Reporting</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<%@ include file="../../common/system/navbar.jsp" %>

<%@ include file="tabbar.jsp" %>

<form name="mainForm" method="post" action="main.jsp?">

	<psdi:grid id="grid1"  colwidths="102,110,300,108,110,110,140" form="mainForm" border="true" left="15" vspacing="-10">
		<psdi:textinput label="Work Order:"    			gridrow="1"	gridcol="2"	mbosetid="rec"  mboattribute="wonum"		displaytype="DEFAULT" />
		<psdi:textinput title="Work Order Description"	gridrow="1"	gridcol="3"	mbosetid="rec"  mboattribute="description"  displaytype="DESCRIPTION" 	lookup="longdesc" />
		<psdi:textinput label="Status:"  	   			gridrow="1"	gridcol="5"	mbosetid="rec"  mboattribute="status"  		displaytype="DEFAULT" />
		<psdi:checkbox  label="In Workflow?"			gridrow="1" gridcol="7"	mbosetid="rec"  mboattribute="wfactive" 	/>
		<psdi:textinput label="Location:"    			gridrow="2"	gridcol="2"	mbosetid="rec"  mboattribute="location"  	displaytype="DEFAULT" lookup="locations" menutype="eqloc"	applink="location"/>
		<psdi:textinput title="Location Description"	gridrow="2"	gridcol="3"	mbosetid="rec"  mboattribute="location.description"  displaytype="DESCRIPTION" 	lookup="longdesc" readonly="true" longdescreadonly="true" />
		<psdi:textinput label="GL Account:"    			gridrow="2"	gridcol="5"	mbosetid="rec"  mboattribute="glaccount"  	displaytype="DEFAULT" lookup="glnavigator" />
		<psdi:textinput label="Equipment:"    			gridrow="3"	gridcol="2"	mbosetid="rec"  mboattribute="eqnum"  		displaytype="DEFAULT" lookup="equipment"	menutype="eqloc"	applink="equipmnt"  />
		<psdi:textinput title="Equipment Description"	gridrow="3"	gridcol="3"	mbosetid="rec"  mboattribute="equipment.description"  displaytype="DESCRIPTION" 	lookup="longdesc"  readonly="true" longdescreadonly="true" />
		<psdi:textinput label="Reported By:"			gridrow="3"	gridcol="5"	mbosetid="rec"  mboattribute="reportedby"		lookup="laboronly" menutype="normal" 	applink="labor"  />
		<psdi:textinput label="Reported Date:"			gridrow="3"	gridcol="7"	mbosetid="rec"  mboattribute="reportdate"	displaytype="DATETIME"	lookup="datelookup"  />
		<psdi:textinput label="Parent WO:" 	   			gridrow="4"	gridcol="2"	mbosetid="rec"	mboattribute="parent"		displaytype="DEFAULT"  menutype="hier" movetoattribute="wonum" movetoresultset="rec" lookup="workorderistask" />
	</psdi:grid>

	<!-- Tasks Table -->

	<psdi:table id="quicktask_table"
		mbosetid="Quick"
		parentmbo="rec"
		relationship="SHOWTASKS"
		orderby="taskid"
		rowsperpage="6"
		tabletype="editable"
		form="mainForm"
		title="Tasks">

			<psdi:tablebody norowmsg="No tasks found." enablefilter="true">
				<psdi:columndefinition description="Task ID" 			dataattribute="taskid" width="75"/>
				<psdi:columndefinition description="Description"		dataattribute="description" width="350"/>
				<psdi:columndefinition description="Duration" 			dataattribute="estdur"/>
				<psdi:columndefinition description="Measurement Point"	dataattribute="pointnum"/>
				<psdi:columndefinition description="Measurement"		dataattribute="measurementvalue"/>
				<psdi:columndefinition description="Measurement Date"	dataattribute="measuredate"/>
			</psdi:tablebody>

			<psdi:grid id="Tblbuttons1" buttons="1">
				<psdi:tablebutton text="New Row" buttontype="new"/>
			</psdi:grid>

			<psdi:tabledetails >

				<psdi:grid id="grid30" colwidths="100,100,350,100,100,100,130"  form="mainForm" gridpadding="10" border="true" title="Task Information">
						<psdi:textinput label="Task ID:"			gridrow="1" gridcol="2" mbosetid="Quick"	mboattribute="taskid"			displaytype="DEFAULT"		defaultfocus="true"/>
						<psdi:textinput title="Description:"		gridrow="1" gridcol="3" mbosetid="Quick"  	mboattribute="description"		displaytype="DESCRIPTION"	lookup="longdesc"/>
						<psdi:textinput label="Sequence:"			gridrow="1" gridcol="5" mbosetid="Quick"  	mboattribute="wosequence"			displaytype="DEFAULT" />
						<psdi:textinput label="Duration:"			gridrow="1" gridcol="7" mbosetid="Quick"  	mboattribute="estdur"			displaytype="DEFAULT" />
				</psdi:grid>

				<psdi:grid id="grid31" colwidths="150,180,150,100,200,200"  form="mainForm" gridpadding="10" border="true" title="Measurement Information">
						<psdi:textinput label="Observation:"		gridrow="1" gridcol="2" mbosetid="Quick"	mboattribute="observation"		displaytype="DEFAULT"/>
						<psdi:textinput label="Inspector:"			gridrow="1" gridcol="4" mbosetid="Quick"	mboattribute="inspector"		displaytype="DEFAULT"	lookup="labor"	menutype="normal" applink="labor"/>
						<psdi:textinput label="Measurement Point:"	gridrow="2" gridcol="2" mbosetid="Quick"	mboattribute="pointnum"			displaytype="DEFAULT" 	lookup="measurementpoint"	menutype="normal"	applink="cond" applinkreturn="pointnum"/>
						<psdi:textinput label="Measurement:"		gridrow="2" gridcol="4" mbosetid="Quick"	mboattribute="measurementvalue"	displaytype="DEFAULT"/>
						<psdi:textinput label="Measurement Date:"	gridrow="2" gridcol="6" mbosetid="Quick"	mboattribute="measuredate"		displaytype="DATETIME"	lookup="datelookup"/>
				</psdi:grid>

				<psdi:grid id="grid32" colwidths="150,110,270,100,200,150"  form="mainForm" gridpadding="10" border="true" title="Work Reference Information">
						<psdi:textinput label="Schedule Start:"		gridrow="1" gridcol="2" mbosetid="Quick"	mboattribute="schedstart"				displaytype="DATETIME"		lookup="datelookup"/>
						<psdi:textinput label="Schedule Finish:"	gridrow="2" gridcol="2" mbosetid="Quick"	mboattribute="schedfinish"				displaytype="DATETIME"		lookup="datelookup"/>
						<psdi:textinput label="Target Start:"		gridrow="1" gridcol="4" mbosetid="Quick"	mboattribute="targstartdate"			displaytype="DATETIME"		lookup="datelookup"/>
						<psdi:textinput label="Target Finish:"		gridrow="2" gridcol="4" mbosetid="Quick"	mboattribute="targcompdate"				displaytype="DATETIME"		lookup="datelookup"/>
						<psdi:textinput label="Actual Start:"		gridrow="1" gridcol="6" mbosetid="Quick"	mboattribute="actstart"					displaytype="DATETIME"		lookup="datelookup"/>
						<psdi:textinput label="Actual Finish:"		gridrow="2" gridcol="6" mbosetid="Quick"	mboattribute="actfinish"				displaytype="DATETIME"		lookup="datelookup"/>
						<psdi:textinput label="Remaining Duration:"	gridrow="3" gridcol="6" mbosetid="Quick"	mboattribute="remdur"					displaytype="DEFAULT" />
						<psdi:textinput label="Location:"			gridrow="5" gridcol="2" mbosetid="Quick" 	mboattribute="location"					displaytype="DEFAULT"		lookup="locations"	menutype="eqloc"		applink="location" />
						<psdi:textinput title="Location Description:"gridrow="5" gridcol="3" mbosetid="Quick"	mboattribute="location.description"		displaytype="DESCRIPTION"	lookup="longdesc"	longdescreadonly="true" readonly="true" />
						<psdi:textinput label="Equipment:"			gridrow="4" gridcol="2" mbosetid="Quick"	mboattribute="eqnum"					displaytype="DEFAULT" 		lookup="equipment"	menutype="eqloc"		applink="equipmnt"/>
						<psdi:textinput title="Equipment Description:"gridrow="4" gridcol="3" mbosetid="Quick"	mboattribute="equipment.description"	displaytype="DESCRIPTION"	lookup="longdesc"	longdescreadonly="true" readonly="true" />
						<psdi:textinput label="Reference WO:" 		gridrow="4" gridcol="6" mbosetid="Quick"	mboattribute="wonum" 					displaytype="DEFAULT" 		menutype="hier" 	movetoattribute="wonum" readonly="true"/>
						<psdi:textinput label="Status:"  	   		gridrow="5" gridcol="6" mbosetid="Quick" 	mboattribute="status" 		  displaytype="DEFAULT" />


					<psdi:grid id="TblButtons2"  buttons="3" form="mainForm" top="125">
						<psdi:tablebutton text="New Row"	buttontype="new" default="true"/>
						<psdi:tablebutton text="Done" 		buttontype="close"/>
						<psdi:tablebutton text="Delete"		buttontype="delete"/>
					</psdi:grid>

				</psdi:grid>
			</psdi:tabledetails>
	</psdi:table>

</form>

<form name="mainForm2" method="post" action="main.jsp?">

	<psdi:tabgroup id="quickrep" tabcount="5" type="table" param="tabletab" left="15" >
		<psdi:tab
			default="true"
			tabid="qclabor"
			text="Labor"
			href="main.jsp?tabletab=qclabor"/>

		<psdi:tab
			tabid="qcmaterials"
			text="Materials"
			href="main.jsp?tabletab=qcmaterials"/>

		<psdi:tab
			tabid="qctools"
			text="Tools"
			href="main.jsp?tabletab=qctools"/>

		<psdi:tab
			tabid="meters"
			text="Meters"
			href="main.jsp?tabletab=meters"/>

		<psdi:tab
			tabid="failrep"
			text="Failure Reporting"
			href="main.jsp?tabletab=failrep"/>
	</psdi:tabgroup>

	<psdi:tabbody tabgroup="quickrep" tabid="qclabor" 		include="qclabor.jsp"/>
	<psdi:tabbody tabgroup="quickrep" tabid="qcmaterials" 	include="qcmaterials.jsp" />
	<psdi:tabbody tabgroup="quickrep" tabid="qctools" 		include="qctools.jsp" />
	<psdi:tabbody tabgroup="quickrep" tabid="meters" 		include="meters.jsp" />
	<psdi:tabbody tabgroup="quickrep" tabid="failrep" 		include="failrep.jsp" />

</form>
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\quickrep\main.jsp. -->