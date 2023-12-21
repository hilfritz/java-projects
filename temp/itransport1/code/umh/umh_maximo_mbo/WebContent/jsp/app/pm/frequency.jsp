<!-- begin jsp\app\pm\frequency.jsp.   -->
<%--
*********************************************************************************************************
Name: main.jsp

PM's Frequency Tab.
This page is used to interact with frequency based columns for a pm.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.pm.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>


<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<html>

<head>
<title>MAXIMO - Preventive Maintenance - Frequency</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>

<form name="mainForm" method="post" action="frequency.jsp">

<psdi:grid id="grid1" colwidths="118,110,752"  form="mainForm" border="true" left="15" vspacing="-10">
	<psdi:textinput label="PM:"			gridrow="1" gridcol="2"		mbosetid="rec" 	mboattribute="pmnum"		displaytype="DEFAULT"/>
	<psdi:textinput 					gridrow="1" gridcol="3"		mbosetid="rec"	mboattribute="description"	displaytype="DESCRIPTION"	lookup="longdesc"  />
</psdi:grid>

<psdi:grid id="grid2" border="true" title="Time-based PMs" colwidths="376" left="15" top="133" height="140">
		<psdi:grid id="grid3" colwidths="115,135" vspacing="-30" left="35"	form="mainForm" >
				<psdi:textinput label="Frequency:"			gridrow="1" gridcol="2" 	mbosetid="rec"	mboattribute="frequency"/>
				<psdi:textinput label="Frequency Units:"	gridrow="2" gridcol="2" 	mbosetid="rec"	mboattribute="frequnit"	lookup="valuelist"/>
				<psdi:textinput label="Next Due Date:"		gridrow="3" gridcol="2" 	mbosetid="rec"	mboattribute="nextdate"	lookup="datelookup"	displaytype="DATETIME" />
		</psdi:grid>
</psdi:grid>

<psdi:grid id="grid4" colwidths="620" title="Work Order Generation Information" top="133" left="375" border="true" height="140" >
		<psdi:grid id="grid5"  colwidths="148,150,150,100" vspacing="-30"	left="10"	form="mainForm" >
			<psdi:textinput label="First Start Date:"				gridrow="1" gridcol="2"			mbosetid="rec"	mboattribute="firstdate"				lookup="datelookup"		displaytype="DATETIME"/>
			<psdi:checkbox	label="Sequenced?"						gridrow="1" gridcol="4" 		mbosetid="rec"	mboattribute="jpseqinuse"/>
			<psdi:textinput label="Last Target Start Date:"			gridrow="2" gridcol="2" 		mbosetid="rec"	mboattribute="laststartdate"			lookup="datelookup"		displaytype="DATETIME"/>
			<psdi:textinput label="Counter:" 						gridrow="2" gridcol="4" 		mbosetid="rec"	mboattribute="pmcounter"				readonly="true"/>
			<psdi:textinput label="Last Completion Date:"			gridrow="3" gridcol="2" 		mbosetid="rec"	mboattribute="lastcompdate"				lookup="datelookup"		displaytype="DATETIME"/>
		</psdi:grid>
		<psdi:grid id="grid5A" colwidths="148,100,200,100" vspacing="-30"	left="10"	form="mainForm" >
			<psdi:checkbox 	label="Use Frequency For Scheduling?"	gridrow="1" gridcol="4" 		mbosetid="rec"	mboattribute="usefrequency"/>
			<psdi:checkbox	label="Use Target Start?"				gridrow="1" gridcol="2" 		mbosetid="rec"	mboattribute="usetargetdate"/>
		</psdi:grid>
</psdi:grid>

<psdi:grid id="grid6" title="Override Due Date" top="272" colwidths="362" border="true" height="100" left="15" >
		<psdi:grid id="grid8" vspacing="-25" colwidths="143,130" left ="7"	form="mainForm" >
			<psdi:textinput label="Extended Date:"			gridrow="1" gridcol="2"		mbosetid="rec" 	mboattribute="extdate"					lookup="datelookup"		displaytype="DATETIME"/>
			<psdi:checkbox label="Adjust Next Due Date?"	gridrow="2" gridcol="2"		mbosetid="rec"	mboattribute="adjnextdue"	/>
		</psdi:grid>
</psdi:grid>

<psdi:grid id="grid9" colwidths="620" title="Meter-based PMs" top="272" left="375" border="true" height="269" >
            <psdi:grid id="grid91" colwidths="415,27" top="35" left="45"  form="mainForm" >
                  <psdi:checkbox label="Base work order generation on meter reading only (do not estimate)?"	gridrow="1" gridcol="2"		mbosetid="rec"	mboattribute="pmactmeter"	/>
		</psdi:grid>
		<psdi:grid id="grid8" colwidths="280,45,127" top="55" left="2" >
			<psdi:label text="Meter 1"	gridid="grid8" gridrow="1" gridcol="1"  style="bold"/>
			<psdi:label text="Meter 2"	gridid="grid8" gridrow="1" gridcol="3"  style="bold" align="right" />
		</psdi:grid>
		<psdi:grid id="grid11"  left="50" top="80" colwidths="160,130" 	vspacing="10"	form="mainForm" >
                  <psdi:textinput	label="Frequency:"				gridrow="1" gridcol="2" 			mbosetid="rec"	mboattribute="meterfrequency"/>
                  <psdi:textinput   label="Reading At Last WO:"		gridrow="2" gridcol="2" 			mbosetid="rec"	mboattribute="lastmeterreading"/>
                  <psdi:textinput	label="Reading At Next WO:"	gridrow="3" gridcol="2" 			mbosetid="rec"	mboattribute="EstNextMeterReading"/>
                  <psdi:textinput	label="Units To Go:"	gridrow="4" gridcol="2" 			mbosetid="rec"	mboattribute="UnitsToGoMeter"/>
                  <psdi:textinput   label="Meter Units:"			gridrow="5" gridcol="2" 			mbosetid="rec"	mboattribute="equipment.meterunit1"		readonly="true"/>
                  <psdi:textinput   label="Avg Meter Units/Day:"	gridrow="6" gridcol="2" 			mbosetid="rec"	mboattribute="equipment.avgmeterunit"/>
                  <psdi:textinput	label="Date Of Last WO:"		gridrow="7" gridcol="2" 			mbosetid="rec"	mboattribute="lastmeterdate"		lookup="datelookup"	displaytype="DATETIME"/>
                  <psdi:textinput	label="Estimated Next Due Date:"	gridrow="8" gridcol="2" 			mbosetid="rec"	mboattribute="EstMeterNextDueDate"	lookup="datelookup"	displaytype="DATETIME"/>
            </psdi:grid>
                  <psdi:grid id="grid12"  left="350"	top="80" vspacing="10" colwidths="40,130" 	form="mainForm" >
                  <psdi:textinput	title="Frequency:"	gridrow="1" gridcol="2" 	mbosetid="rec"	mboattribute="meterfrequency2"/>
                  <psdi:textinput title="Reading At Last WO:"	gridrow="2" gridcol="2" 		mbosetid="rec"	mboattribute="lastmeterreading2"/>
                  <psdi:textinput	title="Reading At Next WO:"	gridrow="3" gridcol="2" 	mbosetid="rec"	mboattribute="EstNextMeterReading2"/>
                  <psdi:textinput	title="Units To Go:"	gridrow="4" gridcol="2" 	mbosetid="rec"	mboattribute="UnitsToGoMeter2"/>
                  <psdi:textinput title="Meter Units:"	gridrow="5" gridcol="2" 		mbosetid="rec"	mboattribute="equipment.meterunit2"		readonly="true"/>
                  <psdi:textinput title="Avg Meter Units/Day:"	gridrow="6" gridcol="2" 		mbosetid="rec" 	mboattribute="equipment.avgmeterunit2"/>
                  <psdi:textinput	title="Date Of Last WO:"	gridrow="7" gridcol="2" 	mbosetid="rec"	mboattribute="lastmeterdate2"			lookup="datelookup"	displaytype="DATETIME"/>
			<psdi:textinput	title="Estimated Next Due Date:"	gridrow="8" gridcol="2" 		mbosetid="rec"	mboattribute="EstMeterNextDueDate2"		lookup="datelookup"	displaytype="DATETIME"/>
		</psdi:grid>
</psdi:grid>

<psdi:grid id="grid13" title="Active Season" top="370" colwidths="361" border="true" height="171" left="15" >
		<psdi:grid id="grid13A" colwidths="176,97" top="45" left="2" >
			<psdi:label text="Month"	gridid="grid13A" gridrow="1" gridcol="1"  style="bold"/>
			<psdi:label text="Day"		gridid="grid13A" gridrow="1" gridcol="2"  style="bold" align="right" />
		</psdi:grid>

		<psdi:grid id="grid14"  top="73" colwidths="50,100,30,100" left="50"	form="mainForm" >
			<psdi:textinput label="Start:"		gridrow="1" gridcol="2"		mbosetid="rec" 	mboattribute="seasonstartmonth"	lookup="valuelist2"  />
			<psdi:textinput label=""			gridrow="1" gridcol="4"		mbosetid="rec" 				mboattribute="seasonstartday"	displaytype="STATE"/>
			<psdi:textinput label="End:"		gridrow="2" gridcol="2"		mbosetid="rec" 	mboattribute="seasonendmonth"	lookup="valuelist2"/>
			<psdi:textinput label=""			gridrow="2" gridcol="4"		mbosetid="rec" 				mboattribute="seasonendday"		displaytype="STATE"/>
		</psdi:grid>
</psdi:grid>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!--end jsp\app\pm\frequency.jsp  -->