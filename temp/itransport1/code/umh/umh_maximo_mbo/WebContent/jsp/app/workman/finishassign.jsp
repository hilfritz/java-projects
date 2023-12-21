<!-- begin jsp\app\workman\finishassign.jsp.   -->
<%--
*********************************************************************************************************
Name: finishassign.jsp

Assignment Manager Finish Assignment Dispatch Labor Form.
This page is used to display single Work Order Assignments that are ready to be marked as 
Complete.  The user is to review it and modify if necessary.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:usembosetbean   mboname="dispatchassign"  id="assignfinish"  parentmbo="set"    relationship="DISPATCHASSIGN"    actionset="true"  /> 
<psdi:usembosetbean scope="sacontext" id="AssignRec" mboname="assignment" classname="psdi.jsp.beans.MboSetBean" />
 
<psdi:handlerequest classname="psdi.jsp.app.workman.FinishAssignHandler" />


<html>
<head>
<title>MAXIMO - Assignment Manager - Finish Assignment</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<psdi:dialogtitle title="Finish Assignment" />
<%@ include file="../../common/system/menubar.jsp" %>

<br>

<psdi:helpgrid id="help" cssclass="helpgrid">
	<table width="100%" align="center">
		<tr>
			<td width="3%" valign="top">
			<IMG border="0" SRC="../../images/icon_details.gif">
			</td>
			<td class="help" >
			<li>To finish an Assignment, click OK. </li>
			<li>When all Assignments on a work order are finished, MAXIMO either completes or closes the work order. </li>
			</td>
		</tr>
	</table>
</psdi:helpgrid>


<form name="mainForm" method="post" action="finishassign.jsp?delayedValidation=mainForm">

<psdi:grid id="grid1" border="true" vspacing="-10" height = "75" >
	<psdi:grid id="grid2" colwidths="115,190" left = "300"  form="mainForm" >
		<psdi:textinput	label="Start Date"		gridrow="1"	gridcol="2"	mboattribute="scheduledate" 	mbosetid="assignfinish"	displaytype="DATETIME"	lookup="datelookup" />
		<psdi:textinput	label="Finish Date"		gridrow="2"	gridcol="2" 	mboattribute="finishdate"	mbosetid="assignfinish"	displaytype="DATETIME"	lookup="datelookup" />
	</psdi:grid>
</psdi:grid>


<psdi:table id="finishassign_table"
	mbosetid="AssignRec"
	rowsperpage="1"
	form="mainForm" >

	<psdi:tablebody norowmsg="No assignments found." enablefilter="false">
		<psdi:columntextinput description="Craft" 	   width="100"	mboattribute="craft"  			readonly="true" sortable="false" />
 		<psdi:columntextinput description="Labor Code"     width="100"	mboattribute="laborcode"   		displaytype="DEFAULT"	readonly="true" sortable="false" />
 		<psdi:columntextinput description="Name"     	   width="190"	mboattribute="labor.name"   		displaytype="DESCRIPTION"  readonly="true"	sortable="false" />
		<psdi:columntextinput description="Start Date" 	   width="100"	mboattribute="startdate"   displaytype="DATETIME" 	readonly="true" sortable="false" />
		<psdi:columntextinput description="Call #" 	   width="100"	mboattribute="labor.callid"   				readonly="true" sortable="false" />
	</psdi:tablebody>

	<psdi:grid id="grid5" buttons="2" left = "14"  form="mainForm">
		<psdi:button text="OK" 	name="ok" default="true" />
		<psdi:button text="Cancel" name="cancel" default="true" />
	</psdi:grid>

</psdi:table>
</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\app\workman\finishassign.jsp  -->

