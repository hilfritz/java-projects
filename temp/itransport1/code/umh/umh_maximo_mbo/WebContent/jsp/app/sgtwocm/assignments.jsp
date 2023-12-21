<!-- begin jsp\app\sgtwocm\assignments.jsp. -->
<%--
*********************************************************************************************************
Name: assignments.jsp

Page to display the work plan assignments for the work orders

Copyright 2000-2002 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.wotrack.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<html>
<head>
<title>MAXIMO - Work Order Tracking - Assignments</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<%@ include file="../../common/system/navbar.jsp" %>

<%@ include file="tabbar.jsp" %>



<form name="mainForm" method="post" action="assignments.jsp?actions=assignlabor">
<psdi:grid id="grid1" border="true" height="75" left="15" vspacing="-10">
	<psdi:grid id="grid2" colwidths="125,100,300,118,90,127,100" form="mainForm" >
			<psdi:textinput label="Work Order:"		gridcol="2"		gridrow="1" 	mboattribute="wonum"		mbosetid="rec"  displaytype="DEFAULT" />
			<psdi:textinput							gridcol="3"		gridrow="1"		mboattribute="description" 	mbosetid="rec"  displaytype="DESCRIPTION" 	lookup="longdesc" />
			<psdi:textinput label="Status:"			gridcol="5"		gridrow="1"  	mboattribute="status" 		mbosetid="rec"  displaytype="DEFAULT" />
			<psdi:textinput label="Parent WO:"		gridcol="7"		gridrow="1" 	mboattribute="parent"		mbosetid="rec"	displaytype="DEFAULT" menutype="hier" movetoattribute="wonum"   lookup="workorderistask" />
	</psdi:grid>
	<psdi:grid id="grid3" colwidths="125,135,145,555" form="mainForm">
			<psdi:textinput label="Scheduled Start:"	gridcol="2"	gridrow="1"		mboattribute="schedstart"		mbosetid="rec"	displaytype="DATETIME"	lookup="datelookup" />
			<psdi:textinput label="Target Start:"		gridcol="4"	gridrow="1"		mboattribute="targstartdate"	mbosetid="rec"	displaytype="DATETIME"	lookup="datelookup" />
	</psdi:grid>
</psdi:grid>

<!-- Tasks Table -->

<psdi:table id="assignments_table"
	mbosetid="assignment"
	tabletype="editable"
	rowsperpage="18"
	form="mainForm"
	title = "Assignments"
	>

	<psdi:tablebody norowmsg="No assignments found." enablefilter="true">
		<psdi:columndefinition description="Craft" 				dataattribute="craft" />
		<psdi:columndefinition description="Labor Code" 		dataattribute="laborcode"				width="10%" />
		<psdi:columndefinition columntype="returnrow" 			parameters="actions,row"  returnvalues="{checkavailability}" image="../../images/icon_assignlabor.gif" imagealttextkey="tooltip_availability" width="17"/>
		<psdi:columndefinition description="Name" 				dataattribute="labor.name"				width="20%" sortable="false" />
		<psdi:columndefinition description="Status" 			dataattribute="status" />
		<psdi:columndefinition description="Labor Hours"		dataattribute="laborhrs"				width="6%" />
		<psdi:columndefinition description="Task"				dataattribute="workorder.description"	width="35%"  sortable="false"/>
	</psdi:tablebody>

	<psdi:grid id="Tblbuttons2" buttons="1" form="mainForm" >
		<psdi:tablebutton text="New Row" buttontype="new"/>
	</psdi:grid>

	<psdi:tabledetails >
		<psdi:grid id="grid4" colwidths="90,100,106,115,127,270,82,90"  form="mainForm" gridpadding="10" border="true" >
			<psdi:textinput label="Craft:"			gridrow="1" gridcol="2" mbosetid="assignment"	mboattribute="craft"		displaytype="DEFAULT"	lookup="labor"	menutype="normal" applink="craft" defaultfocus="true"	 />
 			<psdi:textinput label="Labor Code:"		gridrow="1" gridcol="4" mbosetid="assignment"	mboattribute="laborcode"	displaytype="DEFAULT" 	lookup="laboronly"	menutype="normal" applink="labor" />
			<psdi:textinput label="Name:"				gridrow="1" gridcol="6" mbosetid="assignment"	mboattribute="labor.name"	displaytype="DESCRIPTION" 	lookup="longdesc"  readonly="true" longdescreadonly="true" sizeintable="30"/>
			<psdi:textinput label="Status:"			gridrow="1" gridcol="8" mbosetid="assignment"	mboattribute="status"		displaytype="DEFAULT" />
			<psdi:textinput label="Labor Hours:"		gridrow="2" gridcol="2" mbosetid="assignment"	mboattribute="laborhrs"		displaytype="DEFAULT" />
			<psdi:textinput label="Scheduled Start:"		gridrow="2" gridcol="4" mbosetid="assignment"	mboattribute="scheduledate"	displaytype="DATETIME"	lookup="datelookup"/>
			<psdi:textinput label="Scheduled Finish:"		gridrow="2" gridcol="6" mbosetid="assignment"	mboattribute="finishdate"	displaytype="DATETIME"	lookup="datelookup"/>
			<psdi:textinput label="Task:"				gridrow="3" gridcol="2" mbosetid="assignment"	mboattribute="workorder.description"	displaytype="DESCRIPTION"	lookup="longdesc" readonly="true" longdescreadonly="true"	/>

			<psdi:grid id="TblButtons4"  buttons="5" form="mainForm" buttonwidth="140,140,80,80,80"	top="70" >
				<psdi:button text="&nbsp;&nbsp;&nbsp;Available Labor" name="availab" buttonlink="assignments.jsp?actions=assignlabor"	image="../../images/txt_btn_assignlabor.gif"	default="true"/>
				<psdi:button text="Complete Assignment" name="complete" buttonlink="assignments.jsp?actions=complete"/>
				<psdi:tablebutton text="New Row" 	buttontype="new" />
				<psdi:tablebutton text="Done" 		buttontype="close"/>
				<psdi:tablebutton text="Delete"		buttontype="delete"/>
			</psdi:grid>

		</psdi:grid>
	</psdi:tabledetails>
</psdi:table>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\sgtwocm\assignments.jsp. -->
