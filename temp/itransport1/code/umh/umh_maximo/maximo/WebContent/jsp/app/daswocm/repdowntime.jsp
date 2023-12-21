<!-- begin jsp\app\wotrack\repdowntime.jsp. -->
<%--
*********************************************************************************************************
Name: repdowntime.jsp

Correct comment needed here.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.wotrack.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>

<%@ include file="../../common/system/header.jsp" %>


<!--  WO Equipment bean -->
<psdi:usembosetbean id="virtualset" parentmbo="rec" relationship="DOWNTIMEREPORT" actionset="true" />

<psdi:handlerequest classname="psdi.jsp.common.ActionPageHandler" />

<html>

<head>
	<title>MAXIMO - Work Order Tracking - Report Downtime</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>


<psdi:dialogtitle title="Report Downtime" />

<%@ include file="../../common/system/menubar.jsp" %>
<br>
<psdi:helpgrid id="help" cssclass="helpgrid">
	<table width="100%" align="center">
		<tr>    
			<td width="3%" valign="top">
			<IMG border="0" SRC="../../images/icon_details.gif">
			</td>
			<td class="help">
				<li>Select <strong>Change Status</strong> to change the Equipment's current state from UP to DOWN or DOWN to UP. </li>
				<li>Select <strong>Report Downtime</strong> to record the start and end of the Equipment's downtime, leaving the 
				Equipment in its current state. </li>
				
			</td>
		</tr>
	</table>			
</psdi:helpgrid>

<form name="mainForm" method="post" action="repdowntime.jsp">
<psdi:grid id="grid2" colwidths="120,120,300,200,240" form="mainForm" border="true"  vspacing="-10">
    <psdi:textinput label="Equipment"					gridrow="1" gridcol="2"		 mbosetid="rec" 		mboattribute="eqnum" 					displaytype="DEFAULT"	readonly="true" />
    <psdi:textinput										gridrow="1" gridcol="3"		 mbosetid="rec" 		mboattribute="equipment.description" 	displaytype="DESCRIPTION"	readonly="true" lookup="longdesc"	longdescreadonly="true"/>
    <psdi:textinput label="Equipment Status"			gridrow="1" gridcol="5"		 mbosetid="virtualset" 	mboattribute="CURRENTSTATUS" 			displaytype="DEFAULT"	readonly="true" />

	<psdi:grid id="grid6" buttons="2" form="mainForm"	top="196">
	    <psdi:button text="OK" name="ok" default="true" clickmessage="Downtime updated"/>
	    <psdi:button text="Cancel" name="cancel" />
	</psdi:grid>

</psdi:grid>

<psdi:grid id="grid3" colwidths="220" form="mainForm"  top="135" left="16" height="170"	border="true">
	<psdi:radiobuttongroup height="40" 	colwidths="112,280,148" id="downtimereport" mbosetid="virtualset" form="mainForm"  mboattribute="ISDOWNTIMEREPORT" >
		<psdi:radiobutton 	gridrow="1" gridcol="2" value="N" 	text="Change Status"/>
		<psdi:radiobutton 	gridrow="1" gridcol="3" value="Y"	text="Report Downtime"/>
	</psdi:radiobuttongroup>

	<psdi:grid id="grid4" colwidths="140,150,130,151" 	form="mainForm" >
		<psdi:textinput	label="Change Date:" 	gridrow="1" gridcol="2"	 	mbosetid="virtualset" mboattribute="statuschangedate" 	displaytype="DATETIME" 	lookup="datelookup"/>
		<psdi:textinput	label="Downtime Code:" 	gridrow="2" gridcol="2"	 	mbosetid="virtualset" mboattribute="statuschangecode" 	displaytype="DATETIME" 	lookup="valuelist"/>

		<psdi:textinput	label="Start Date:" 	gridrow="1" gridcol="4"	 	mbosetid="virtualset" mboattribute="startdate" 		displaytype="DATETIME" lookup="datelookup"/>
		<psdi:textinput	label="End Date:" 		gridrow="2" gridcol="4"	 	mbosetid="virtualset" mboattribute="enddate" 		displaytype="DATETIME" lookup="datelookup"/>
		<psdi:textinput	label="Hours:" 			gridrow="3" gridcol="4"	 	mbosetid="virtualset" mboattribute="downtime" 		displaytype="DATETIME" />
		<psdi:textinput	label="Downtime Code:" 	gridrow="4" gridcol="4"	 	mbosetid="virtualset" mboattribute="code" 			displaytype="DATETIME" 		lookup="valuelist"/>
	</psdi:grid>
</psdi:grid>

<psdi:radiobuttongroup height="170" colwidths="40,170" left="587" top="135" id="startdate" mbosetid="virtualset" title="Start Date Default" border="true" form="mainForm"  mboattribute="startdatesource" >
    <psdi:radiobutton 	gridrow="2" gridcol="2" value="REPORTDATE" 	text="Reported Date"/>
    <psdi:radiobutton 	gridrow="3" gridcol="2" value="ACTSTART" 	text="Actual Start Date"/>
    <psdi:radiobutton 	gridrow="4" gridcol="2" value="NONE" 		text="None"/>
</psdi:radiobuttongroup>

<psdi:radiobuttongroup height="170" colwidths="40,160" left="796" top="135" id="downtimetype" mbosetid="virtualset" title="Downtime Type" border="true" form="mainForm"  mboattribute="operational" >
    <psdi:radiobutton 	gridrow="2" gridcol="2" value="Y" 	text="Operational"/>
    <psdi:radiobutton 	gridrow="3" gridcol="2" value="N" 	text="Non-operational"/>
</psdi:radiobuttongroup>


</form>
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\wotrack\repdowntime.jsp. -->