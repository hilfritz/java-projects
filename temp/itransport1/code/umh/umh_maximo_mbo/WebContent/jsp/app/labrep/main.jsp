<!-- begin jsp\app\labrep\main.jsp.   -->
<%--
*********************************************************************************************************
Name: main.jsp

Labor Reporting main page.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.labrep.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:standardappsets mboname="LABOR" actionclass="psdi.jsp.app.labrep.Actions" />

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<html>

<head>
<title>MAXIMO - Labor Reporting - Labor Reporting</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>

<form name="mainForm" method="post" action="main.jsp?delayedValidation=mainForm">

<psdi:grid id="grid1" colwidths="155,100,725" form="mainForm" border="true" left="15" vspacing="-10">
		<psdi:textinput label="Labor/Craft:"				gridrow="1" gridcol="2"	mboattribute="laborcode"		mbosetid="rec"			displaytype="DEFAULT" 		defaultfocus="true"/>
		<psdi:textinput title="Labor/Craft Description"		gridrow="1" gridcol="3"	mboattribute="name"			mbosetid="rec"			displaytype="DESCRIPTION"	lookup="longdesc" readonly = "true" longdescreadonly="true"/>
</psdi:grid>

<psdi:table id="time_table"
	mbosetid="LabTrans"
	scope="sacontext"
	rowsperpage="6"
	title="Daily Time"
	form="mainForm"
	tabletype="editable" mboname="LABTRANS" parentmbo="rec"	relationship="LABTRANS" >

	<psdi:tablebody norowmsg="No daily time found." enablefilter="true">
		<psdi:columndefinition description="Work Order" 		dataattribute="wonum" 	sortable="false" showfilterfield="true"/>
   		<psdi:columndefinition description="GL Debit Account" 	dataattribute="gldebitacct" />
		<psdi:columndefinition description="Start Date" 	 	dataattribute="startdate" />
		<psdi:columndefinition description="Hours" 	 		dataattribute="regularhrs" />
		<psdi:columndefinition description="OT Hours" 	 	dataattribute="othrs" />
		<psdi:columndefinition description="Rate" 	 		dataattribute="payrate" />
		<psdi:columndefinition description="Line Cost" 	 	dataattribute="linecost" />
		<psdi:columndefinition description="Approved" 	 	dataattribute="genapprservreceipt" />
	</psdi:tablebody>

	<psdi:grid id="Tblbuttons1" buttons="1" form="mainForm">
		<psdi:tablebutton text="New Row" buttontype="new"/>
	</psdi:grid>

	<psdi:tabledetails>
		<psdi:grid id="grid3" colwidths="120,130,100,130,120,130,120,130" form="mainForm" left="15" gridpadding="10" border="true">
			<psdi:textinput label="Work Order:"				gridrow="1" gridcol="2"		mboattribute="wonum"				mbosetid="LabTrans"		displaytype="DEFAULT"	menutype="normal"  applink="wotrack" lookup="workorderistask"		 defaultfocus="true"/>
			<psdi:textinput label="WO Task ID:"				gridrow="1" gridcol="4"		mboattribute="taskid"				mbosetid="LabTrans"		displaytype="DEFAULT"	lookup="wptask"/>
			<psdi:textinput label="Parent WO:"				gridrow="1" gridcol="6"		mboattribute="workorder.parent"		mbosetid="LabTrans"		displaytype="DEFAULT" 	readonly="true"/>

			<psdi:textinput label="Start Date:"				gridrow="2" gridcol="2" 	mboattribute="startdate"			mbosetid="LabTrans"		displaytype="DEFAULT" 	lookup="datelookup"/>
			<psdi:textinput label="Start Time:"				gridrow="2" gridcol="4" 	mboattribute="starttime"			mbosetid="LabTrans"		displaytype="DEFAULT"/>
			<psdi:textinput label="Finish Date:"			gridrow="2" gridcol="6" 	mboattribute="finishdate"			mbosetid="LabTrans"		displaytype="DEFAULT"	 lookup="datelookup"/>
			<psdi:textinput label="Finish Time:"			gridrow="2" gridcol="8" 	mboattribute="finishtime" 			mbosetid="LabTrans"		displaytype="DEFAULT"/>

			<psdi:textinput label="Hours:"					gridrow="3" gridcol="2" 	mboattribute="regularhrs"			mbosetid="LabTrans"		displaytype="DEFAULT"/>
			<psdi:textinput label="Rate:"					gridrow="3" gridcol="4" 	mboattribute="payrate"				mbosetid="LabTrans"		displaytype="DEFAULT"/>
			<psdi:textinput label="OT Hours:"				gridrow="3" gridcol="6" 	mboattribute="othrs"				mbosetid="LabTrans"		displaytype="DEFAULT"/>
			<psdi:textinput label="OT Scale:"				gridrow="3" gridcol="8" 	mboattribute="otscale"				mbosetid="LabTrans"		displaytype="DEFAULT"	lookup="valuelist"/>

			<psdi:textinput label="Line Cost:"				gridrow="4" gridcol="2" 	mboattribute="linecost"				mbosetid="LabTrans"		displaytype="DEFAULT"/>
			<psdi:checkbox 	label="Approved?"				gridrow="4" gridcol="4" 	mboattribute="genapprservreceipt"	mbosetid="LabTrans"			/>
			<psdi:textinput label="Type:"					gridrow="4" gridcol="6" 	mboattribute="transtype"			mbosetid="LabTrans"		displaytype="DEFAULT" 	lookup="valuelist"/>
			<psdi:checkbox 	label="Outside?"				gridrow="4" gridcol="8" 	mboattribute="outside"				mbosetid="LabTrans"				/>

			<psdi:textinput label="Location:"				gridrow="5" gridcol="2" 	mboattribute="location"				mbosetid="LabTrans"		displaytype="DEFAULT"	menutype="eqloc"  applink="location" lookup="locations"/>
			<psdi:textinput title="Location Description:"		gridrow="5" gridcol="3" 	mboattribute="location.description"	mbosetid="LabTrans"		displaytype="DESCRIPTION"	lookup="longdesc" longdescreadonly="true" readonly="true"/>

			<psdi:textinput label="Equipment:"				gridrow="6" gridcol="2" 	mboattribute="eqnum"				mbosetid="LabTrans"		displaytype="DEFAULT"	menutype="eqloc"  applink="equipmnt" lookup="equipment"/>
			<psdi:textinput title="Equipment Description:"		gridrow="6" gridcol="3" 	mboattribute="equipment.description"mbosetid="LabTrans"		displaytype="DESCRIPTION"	lookup="longdesc" longdescreadonly="true" readonly="true"/>

			<psdi:textinput label="PO:"						gridrow="7" gridcol="2" 	mboattribute="ponum"			mbosetid="LabTrans"		displaytype="DEFAULT"	menutype="normal"  applink="po" lookup="po"/>
			<psdi:textinput label="PO Line:"				gridrow="7" gridcol="4" 	mboattribute="polinenum"			mbosetid="LabTrans"		displaytype="DEFAULT" 	lookup="poline" />
			<psdi:textinput label="GL Debit Account:"		gridrow="7" gridcol="6" 	mboattribute="gldebitacct"		mbosetid="LabTrans"		displaytype="GLACCOUNT" lookup="glnavigator"/>
			<psdi:textinput label="GL Credit Account:"		gridrow="7" gridcol="8" 	mboattribute="glcreditacct"		mbosetid="LabTrans"		displaytype="GLACCOUNT" 	lookup="glnavigator"/>


			<psdi:textinput label="Entered By:"				gridrow="8" gridcol="2" 	mboattribute="enterby"			mbosetid="LabTrans"		displaytype="DEFAULT"	lookup="labor"	applink="labor"	menutype="normal"/>
			<psdi:textinput label="Enter Date:"				gridrow="8" gridcol="4" 	mboattribute="enterdate"			mbosetid="LabTrans"		displaytype="DATETIME"	 lookup="datelookup"/>
			<psdi:textinput label="Craft:"					gridrow="8" gridcol="6" 	mboattribute="craft"			mbosetid="LabTrans"		displaytype="DEFAULT"	menutype="normal"  applink="labor" lookup="labor"/>
			<psdi:textinput label="Recorded As Received:"	gridrow="8" gridcol="8" 	mboattribute="paymenttransdate"	mbosetid="LabTrans"		displaytype="DEFAULT"/>

			<psdi:textinput label="Memo:"					gridrow="9" gridcol="2" 	mboattribute="memo"				mbosetid="LabTrans"		displaytype="DESCRIPTION"/>

			<psdi:grid id="TblButtons2" buttons="3" form="mainForm" top="215">
				<psdi:tablebutton text="New Row" 	buttontype="new" default="true"/>
				<psdi:tablebutton text="Done" 		buttontype="close"/>
				<psdi:tablebutton text="Delete"		buttontype="delete"/>
			</psdi:grid>

		</psdi:grid>
  	</psdi:tabledetails>

</psdi:table>

</form>
<form name="mainForm1" method="post" action="main.jsp?delayedValidation=mainForm1">

<psdi:table id="attendance_table"
	mbosetid="Attendance"
	scope="sacontext"
	rowsperpage="6"
	form="mainForm1"
	title="Daily Attendance"
	tabletype="editable" mboname="ATTENDANCE" parentmbo="rec"  relationship="ATTENDANCE"
      vspacing="-10">

	<psdi:tablebody norowmsg="No daily attendance found." enablefilter="true">
		<psdi:columndefinition description="Start Time" 		dataattribute="starttime" />
   		<psdi:columndefinition description="Finish Time" 		dataattribute="finishtime" />
		<psdi:columndefinition description="Hours" 	 		dataattribute="laborhours" />
		<psdi:columndefinition description="Start Date" 		dataattribute="startdate" />
		<psdi:columndefinition description="Finish Date" 		dataattribute="finishdate" />
		<psdi:columndefinition description="Enter Date" 		dataattribute="enterdate" />
		<psdi:columndefinition description="Entered By" 	 	dataattribute="enterby" />
		<psdi:columndefinition description="Date/Time Stamp" 	dataattribute="transdate" />
	</psdi:tablebody>

	<psdi:grid id="Tblbuttons3" buttons="1" form="mainForm1">
		<psdi:tablebutton text="New Row" buttontype="new"/>
	</psdi:grid>

	<psdi:tabledetails>
		<psdi:grid id="grid4" colwidths="202,300,150,328" form="mainForm1"  gridpadding="10"	border="true">
			<psdi:textinput label="Start Time:"			gridrow="1" gridcol="2" 		mboattribute="starttime"			mbosetid="Attendance"			displaytype="DEFAULT"	 defaultfocus="true"/>
			<psdi:textinput label="Finish Time:"			gridrow="1" gridcol="4" 		mboattribute="finishtime"		mbosetid="Attendance"			displaytype="DEFAULT"/>
			<psdi:textinput label="Hours:"				gridrow="2" gridcol="2" 		mboattribute="laborhours"		mbosetid="Attendance"			displaytype="DEFAULT"/>
			<psdi:textinput label="Start Date:"			gridrow="2" gridcol="4" 		mboattribute="startdate"			mbosetid="Attendance"			displaytype="DATETIME" 	lookup="datelookup"/>
			<psdi:textinput label="Finish Date:"			gridrow="3" gridcol="2" 		mboattribute="finishdate"  		mbosetid="Attendance"			displaytype="DEFAULT" 	lookup="datelookup"/>
			<psdi:textinput label="Enter Date:"			gridrow="3" gridcol="4" 		mboattribute="enterdate"			mbosetid="Attendance"			displaytype="DATETIME" 	lookup="datelookup"/>
			<psdi:textinput label="Entered By:"			gridrow="4" gridcol="2" 		mboattribute="enterby"			mbosetid="Attendance"			displaytype="DEFAULT"/>
			<psdi:textinput label="Date/Time Stamp:"		gridrow="4" gridcol="4" 		mboattribute="transdate"			mbosetid="Attendance"			displaytype="DATETIME" 	lookup="datelookup"/>

			<psdi:grid id="TblButtons4" buttons="3" form="mainForm1" top="100">
				<psdi:tablebutton text="New Row" buttontype="new" default="true"/>
				<psdi:tablebutton text="Done" buttontype="close"/>
				<psdi:tablebutton text="Delete"		buttontype="delete"/>
			</psdi:grid>

		</psdi:grid>

  	</psdi:tabledetails>

</psdi:table>

</form>

<form name="mainForm2" method="post" action="main.jsp">
		<psdi:grid id="defaultvalues"  colwidths="150,175,190,150,195" form="mainForm2"	title="Default Daily Time Table Data" 	border="true" vspacing="-20">
			<psdi:textinput label="Work Order:"				gridrow="1" gridcol="2" 		mboattribute="wonum"			mbosetid="LabTrans"		displaytype="DEFAULT"	menutype="normal"  	applink="wotrack" 	lookup="workorder"		defaultinput="true"/>
			<psdi:textinput label="GL Debit Account:"		gridrow="2" gridcol="2" 		mboattribute="gldebitacct"		mbosetid="LabTrans"		displaytype="GLACCOUNT" 									lookup="glnavigator"	defaultinput="true"/>
			<psdi:textinput label="Equipment:"				gridrow="1" gridcol="4" 		mboattribute="eqnum"			mbosetid="LabTrans"		displaytype="DEFAULT"	menutype="eqloc"  	applink="equipmnt" 	lookup="equipment"		defaultinput="true"/>
			<psdi:textinput label="Start Date:"				gridrow="2" gridcol="4" 		mboattribute="startdate"			mbosetid="LabTrans"		displaytype="DEFAULT" 									lookup="datelookup"		defaultinput="true"/>
			<psdi:textinput label="Location:"				gridrow="1" gridcol="6" 		mboattribute="location"			mbosetid="LabTrans"		displaytype="DEFAULT"	menutype="eqloc"  	applink="location" 	lookup="locations"		defaultinput="true"/>
		</psdi:grid>
</form>
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\labrep\main.jsp.   -->