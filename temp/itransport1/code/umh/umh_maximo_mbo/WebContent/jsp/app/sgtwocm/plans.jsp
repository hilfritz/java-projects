<!-- begin jsp\app\sgtwocm\plans.jsp. -->
<%--
*********************************************************************************************************
Name: plans.jsp

Page to display the work plan information for the work order

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.wotrack.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />
<psdi:handlerequest classname="psdi.jsp.common.ecatalog.ECatalogHandler" />

<html>
<head>
<title>MAXIMO - Work Order Tracking - Plans</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>

<form name="mainForm" method="post" action="plans.jsp?">

	<psdi:grid id="grid1" colwidths="102,100,300,118,60,150,85,10,55" form="mainForm" border="true" left="15" vspacing="-10">
		<psdi:textinput label="Work Order:"    gridcol="2" 		gridrow="1" 	mboattribute="wonum"		mbosetid="rec"  displaytype="DEFAULT" />
		<psdi:textinput  				 	   gridcol="3" 		gridrow="1"		mboattribute="description" 	mbosetid="rec"  displaytype="DESCRIPTION" 	lookup="longdesc" />
		<psdi:textinput label="Status:"  	   gridcol="5"		gridrow="1"  	mboattribute="status" 		mbosetid="rec"  displaytype="DEFAULT" />
		<psdi:textinput label="Parent WO:" 	   gridcol="7" 		gridrow="1" 	mboattribute="parent"		mbosetid="rec"	displaytype="DEFAULT"  menutype="hier" movetoattribute="wonum"   lookup="workorderistask"  />
	</psdi:grid>

	<psdi:table id="children_table"
			mbosetid="children"
			tabletype="editable"
			rowsperpage="5"
			orderby="wosequence"
			title = "Work Order {0}''s Children"
			titleattributes = "wonum"
			collapsable="true"
			collapsedtitle="Work Order {0} has {1} child Work Order(s)"
			collapsedtitleattributes="wonum,{COUNT}"
			collapsedemptytitle="There are currently no child Work Orders"
		      form="mainForm">
		<psdi:tablebody norowmsg="No children found." noactioncolumn="true" enablefilter="true">
			<psdi:columndefinition description="Sequence" dataattribute="wosequence" width="75" />
			<psdi:columndefinition description="WO" dataattribute="wonum"  />
			<psdi:columndefinition description="Description" dataattribute="description"/>
			<psdi:columndefinition description="Location" dataattribute="location"/>
			<psdi:columndefinition description="Equipment" dataattribute="eqnum"/>
			<psdi:columndefinition description="Status" dataattribute="status"/>

			<psdi:columndefinition columntype="returnrow" dataattribute="status" parameters="actions,row"  returnvalues="{childstatus}" image="../../images/changestatus_whitebg.gif" imagealttextkey="tooltip_status" width="17"/>
		</psdi:tablebody>

		<psdi:grid id="Tblbuttons1_child" buttons="2" buttonwidth="150,80"  form="mainForm" >
			<psdi:button text="Select Work Orders" buttonlink="plans.jsp?actions=selectallworkorders" name="selectallworkorders"/>
			<psdi:tablebutton text="New Row" buttontype="new"/>
		</psdi:grid>
		<psdi:tabledetails >
			<psdi:grid id="grid130"   form="mainForm"  border="true"  height="218">
				<psdi:grid id="TblButtons4"  buttons="3" top="190" form="mainForm" >
					<psdi:tablebutton text="New Row" buttontype="new" default="true"/>
					<psdi:tablebutton text="Done" buttontype="close"/>
					<psdi:tablebutton text="Delete"		buttontype="delete"/>
				</psdi:grid>
				<psdi:grid id="children_details1"  form="mainForm"  title="Child Information" colwidths="90,110,280,100" border="true" top="0" left="0" height="120" >
					<psdi:textinput label="Work Order:"		gridrow="1" gridcol="2" mbosetid="children"		mboattribute="wonum"		displaytype="DEFAULT"   menutype="QUICKLINK:MOVETO"	/>
					<psdi:textinput title="Description:"		gridrow="1" gridcol="3" mbosetid="children"  	mboattribute="description"		displaytype="DESCRIPTION" lookup="longdesc" defaultfocus="true"/>

					<psdi:textinput label="Location:"			gridrow="2" gridcol="2" mbosetid="children"		mboattribute="location"		lookup="locations"	menutype="eqloc"	applink="location" />
					<psdi:textinput title="Location Description:"gridrow="2" gridcol="3" mbosetid="children"	mboattribute="location.description"	displaytype="DESCRIPTION"	lookup="longdesc"	longdescreadonly="true" readonly="true" />

					<psdi:textinput label="Equipment:"			gridrow="3" gridcol="2" mbosetid="children"		mboattribute="eqnum"		lookup="equipment"	menutype="eqloc"	applink="equipmnt" />
					<psdi:textinput title="Equipment Description:"gridrow="3" gridcol="3" mbosetid="children"	mboattribute="equipment.description"	displaytype="DESCRIPTION"	lookup="longdesc"	longdescreadonly="true" readonly="true" />
				</psdi:grid>
				<psdi:grid id="children_details2"  form="mainForm" colwidths="90,100,230,100,10" border="true" top="110" left="0"  height="109">
					<psdi:textinput label="Status:"			gridrow="1" gridcol="2" mbosetid="children"  	mboattribute="status"			displaytype="DEFAULT" />
					<psdi:textinput label="Sequence:"			gridrow="1" gridcol="4" mbosetid="children"  	mboattribute="wosequence"		displaytype="PRIORITYOP"  />
					<psdi:textinput label="GL Account:" 		gridrow="2" gridcol="2"		mbosetid="children"		mboattribute="glaccount"				displaytype="GLACCOUNT"	lookup="glnavigator" />
					<psdi:textinput label="WO Priority:"		gridrow="2"	gridcol="4"		mbosetid="children"		mboattribute="wopriority"				displaytype="PRIORITYOP" />
					<psdi:checkbox	label="Change Status on Child Work Orders?"	gridrow="3" gridcol="4" mboattribute="changechildstatus"	mbosetid="children" value="changechildstatus"/>
				</psdi:grid>

				<!--Scheduling Information Section-->
				<psdi:grid id="Scheduling_grid1" top="0" title="Scheduling Information" colwidths="455" left="525" border="true" height="219" >
					<psdi:grid id="grid11" colwidths="200,200" top="35" left="2" height="25" >
						<psdi:label text="Start"	gridid="grid11" gridrow="1" gridcol="1"  style="bold"/>
						<psdi:label text="Finish"	gridid="grid11" gridrow="1" gridcol="2"  style="bold" align="right" />
					</psdi:grid>
					<psdi:grid id="Scheduling_grid2" colwidths="130,100,90,132" form="mainForm" top="60" left="2" height="155">
						<psdi:textinput label="Target:"				gridrow="1" gridcol="2"	mboattribute="targstartdate"	mbosetid="children"	displaytype="DATETIME"	lookup="datelookup" />
						<psdi:textinput 							gridrow="1" gridcol="4"	mboattribute="targcompdate"		mbosetid="children"	displaytype="DATETIME"	lookup="datelookup" />
						<psdi:textinput label="Scheduled:"			gridrow="2" gridcol="2" mboattribute="schedstart"		mbosetid="children"	displaytype="DATETIME"	lookup="datelookup" />
						<psdi:textinput form="mainForm"	 			gridrow="2" gridcol="4"	mboattribute="schedfinish"		mbosetid="children"	displaytype="DATETIME"	lookup="datelookup" />
						<psdi:textinput label="Actual:"				gridrow="3" gridcol="2"	mboattribute="actstart"			mbosetid="children"	displaytype="DATETIME"	lookup="datelookup" />
						<psdi:textinput								gridrow="3" gridcol="4"	mboattribute="actfinish"		mbosetid="children"	displaytype="DATETIME"	lookup="datelookup" />
						<psdi:textinput label="Estimated Duration:"	gridrow="5" gridcol="2" mboattribute="estdur"			mbosetid="children"	  />
						<psdi:textinput label="Crew:" 				gridrow="5" gridcol="4" mboattribute="crewid"   		mbosetid="children"							lookup="valuelist" />
						<psdi:textinput label="Remaining Duration:" gridrow="6" gridcol="2"	mboattribute="remdur"			mbosetid="children" />
						<psdi:checkbox	label="Interruptible?"		gridrow="6" gridcol="4" mboattribute="interruptable"	mbosetid="children" value="interruptable" />
					</psdi:grid>
				</psdi:grid>

				</psdi:grid>

		</psdi:tabledetails>
	</psdi:table>

	</form>

<!-- Tasks Table -->
<form name="mainForm1" method="post" action="plans.jsp?">

<psdi:table id="task_table"
	mbosetid="WOTask"
	parentmbo="rec"
	relationship="SHOWTASKS"
	tabletype="editable"
	rowsperpage="6"
	form="mainForm1"
	orderby="wosequence"
	titleattributes="wonum"
	title = "Tasks for Work Order {0}"
      vspacing="-10">

	<psdi:tablebody norowmsg="No tasks found." enablefilter="true" >
			<psdi:columndefinition description="Sequence" dataattribute="wosequence" width="75" />
			<psdi:columndefinition description="Task ID" dataattribute="taskid"  width="75"/>
			<psdi:columndefinition description="Description" dataattribute="description"/>
			<psdi:columndefinition description="Duration" dataattribute="estdur"/>
			<psdi:columndefinition description="Status" dataattribute="status"/>
			<psdi:columndefinition columntype="returnrow" dataattribute="status" parameters="actions,row"  returnvalues="{taskstatus}" image="../../images/changestatus_whitebg.gif" imagealttextkey="tooltip_status" width="17"/>
	</psdi:tablebody>

	<psdi:grid id="Tblbuttons1" buttons="1" form="mainForm1" >
		<psdi:tablebutton text="New Row" buttontype="new"/>
	</psdi:grid>

	<psdi:tabledetails >

		<psdi:grid id="grid30" colwidths="90,100,300,90,100,90,100,110"  form="mainForm1" gridpadding="10" border="true" title="Task Information">
			<psdi:textinput label="Task ID:"		gridrow="1" gridcol="2" mbosetid="WOTask"	mboattribute="taskid"		displaytype="DEFAULT"	/>
			<psdi:textinput title="Description:"		gridrow="1" gridcol="3" mbosetid="WOTask"  	mboattribute="description"		displaytype="DESCRIPTION" lookup="longdesc" defaultfocus="true"/>
			<psdi:textinput label="Sequence:"		gridrow="1" gridcol="5" mbosetid="WOTask"  	mboattribute="wosequence"		displaytype="DEFAULT" />
			<psdi:textinput label="Duration:"		gridrow="1" gridcol="7" mbosetid="WOTask"  	mboattribute="estdur"			displaytype="DEFAULT" />
		</psdi:grid>

		<psdi:grid id="grid31" colwidths="150,180,150,100,200,200"  form="mainForm1" gridpadding="10" border="true" title="Measurement Information">
				<psdi:textinput label="Observation:"		gridrow="1" gridcol="2" mbosetid="WOTask"	mboattribute="observation"		displaytype="DEFAULT"/>
				<psdi:textinput label="Inspector:"			gridrow="1" gridcol="4" mbosetid="WOTask"	mboattribute="inspector"		displaytype="DEFAULT" lookup="labor"	menutype="normal" applink="labor"/>
				<psdi:textinput label="Measurement Point:"	gridrow="2" gridcol="2" mbosetid="WOTask"	mboattribute="pointnum"			displaytype="DEFAULT" 	lookup="measurementpoint"	menutype="normal"	applink="cond"/>
				<psdi:textinput label="Measurement:"		gridrow="2" gridcol="4" mbosetid="WOTask"	mboattribute="measurementvalue"	displaytype="DEFAULT"/>
				<psdi:textinput label="Measurement Date:"	gridrow="2" gridcol="6" mbosetid="WOTask"	mboattribute="measuredate"		displaytype="DATETIME"			lookup="datelookup"/>
		</psdi:grid>
		<psdi:grid id="grid32" colwidths="150,110,270,100,200,150"  form="mainForm1" gridpadding="10" border="true" title="Work Reference Information">
				<psdi:textinput label="Schedule Start:"		gridrow="1" gridcol="2" mbosetid="WOTask"	mboattribute="schedstart"		displaytype="DATETIME" lookup="datelookup"/>
				<psdi:textinput label="Schedule Finish:"	gridrow="2" gridcol="2" mbosetid="WOTask"	mboattribute="schedfinish"		displaytype="DATETIME" lookup="datelookup"/>
				<psdi:textinput label="Target Start:"		gridrow="1" gridcol="4" mbosetid="WOTask"	mboattribute="targstartdate"		displaytype="DATETIME" lookup="datelookup"/>
				<psdi:textinput label="Target Finish:"		gridrow="2" gridcol="4" mbosetid="WOTask"	mboattribute="targcompdate"		displaytype="DATETIME" lookup="datelookup"/>
				<psdi:textinput label="Actual Start:"		gridrow="1" gridcol="6" mbosetid="WOTask"	mboattribute="actstart"		displaytype="DATETIME" lookup="datelookup"/>
				<psdi:textinput label="Actual Finish:"		gridrow="2" gridcol="6" mbosetid="WOTask"	mboattribute="actfinish"		displaytype="DATETIME" lookup="datelookup"/>
				<psdi:textinput label="Remaining Duration:"	gridrow="3" gridcol="6" mbosetid="WOTask"	mboattribute="remdur"			displaytype="DEFAULT" />
				<psdi:textinput label="Location:"			gridrow="4" gridcol="2" mbosetid="WOTask"	mboattribute="location"	lookup="locations"	menutype="eqloc"	applink="location" />
				<psdi:textinput title="Location Description:"gridrow="4" gridcol="3" mbosetid="WOTask"	mboattribute="location.description"	displaytype="DESCRIPTION"	lookup="longdesc"	longdescreadonly="true" readonly="true" />
				<psdi:textinput label="Reference WO:" 		gridrow="4" gridcol="6" mbosetid="WOTask"	mboattribute="wonum" displaytype="DEFAULT" menutype="hier" movetoattribute="wonum" readonly="true"/>
				<psdi:textinput label="Equipment:"			gridrow="5" gridcol="2" mbosetid="WOTask"	mboattribute="eqnum"			displaytype="DEFAULT" 	lookup="equipment"	menutype="eqloc"	applink="equipmnt"/>
				<psdi:textinput title="Equipment Description:"gridrow="5" gridcol="3" mbosetid="WOTask"	mboattribute="equipment.description"	displaytype="DESCRIPTION"	lookup="longdesc"	longdescreadonly="true" readonly="true" />
				<psdi:textinput label="Status:"  	   		gridrow="5" gridcol="6" mbosetid="WOTask" 	mboattribute="status" 		  displaytype="DEFAULT" />

			<psdi:grid id="TblButtons4"  buttons="3" form="mainForm1"	top="110" >
				<psdi:tablebutton text="New Row" buttontype="new" default="true"/>
				<psdi:tablebutton text="Done" buttontype="close"/>
				<psdi:tablebutton text="Delete"		buttontype="delete"/>
			</psdi:grid>

		</psdi:grid>

	</psdi:tabledetails>
</psdi:table>

</form>
<form id="cataloglist" name="cataloglist" method="post"	action="plans.jsp?">
	<input id="cataloginput" type="hidden" name="catalog" value="">
	<input type="hidden" name="databean" value="WPMaterial">
	<input type="hidden" name="carturl" value="<%= request.getContextPath() %>/jsp/app/sgtwocm/plans.jsp">
</form>

	<form name="mainForm2" method="post" action="plans.jsp?">
	<psdi:tabgroup id="plans" tabcount="3" type="table" param="tabletab" width="300" left="15" title="Plan for Work Order {0} and its Tasks" titleparamattribute="rec.wonum" >
	   	<psdi:tab
			default="true"
			tabid="labor"
			text="Labor"
			href="plans.jsp?tabletab=labor" />

		<psdi:tab
			default="true"
			tabid="materials"
			text="Materials"
			href="plans.jsp?tabletab=materials" />

		<psdi:tab
			default="true"
			tabid="tools"
			text="Tools"
			href="plans.jsp?tabletab=tools" />
	</psdi:tabgroup>

	<psdi:tabbody tabgroup="plans" tabid="labor" include="pllabor.jsp"/>
	<psdi:tabbody tabgroup="plans" tabid="materials" include="plmaterials.jsp" />
	<psdi:tabbody tabgroup="plans" tabid="tools" include="pltools.jsp" />

</form>
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\sgtwocm\plans.jsp. -->
