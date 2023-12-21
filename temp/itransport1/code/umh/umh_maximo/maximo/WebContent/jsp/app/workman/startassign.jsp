<!-- begin jsp\app\workman\startassign.jsp.   -->
<%--
*********************************************************************************************************
Name: startassign.jsp

Assignment Manager Dispatch Labor Form.
This page is used to display single Work Order Assignments ready to be started.  The user 
is to review it and modify if necessary.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>


<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.workman.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:usembosetbean   mboname="dispatchassign"  id="assignstart"  parentmbo="set"    relationship="DISPATCHASSIGN"    actionset="true"  /> 

<psdi:handlerequest classname="psdi.jsp.app.workman.StartAssignHandler" />


<html>
<head>
<title>MAXIMO - Assignment Manager - Start Assignment</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<psdi:dialogtitle title="Start Assignment" />
<%@ include file="../../common/system/menubar.jsp" %>

<br>

<psdi:helpgrid id="help" cssclass="helpgrid">
	<table width="100%" align="center">
		<tr>
			<td width="3%" valign="top">
			<IMG border="0" SRC="../../images/icon_details.gif">
			</td>
			<td class="help" >
			<li>To start work on an Assignment, click OK. </li>
			<li>To modify the start time, click the Start Date field. </li>
			</td>
		</tr>
	</table>
</psdi:helpgrid>

<form name="mainForm" method="post" action="startassign.jsp?delayedValidation=mainForm">

<psdi:grid id="grid2"  border="true" top = "100" left ="15"  form="mainForm" >
	<psdi:grid id="grid3" colwidths="350,90,60,190,190" vspacing = "5"  form="mainForm" >	
		<psdi:textinput label="Work Order"		gridrow="1" 	gridcol="2"	mboattribute="wonum" 	mbosetid="assignstart"	displaytype="DEFAULT"	readonly = "true"/>
		<psdi:textinput 				gridrow="1" 	gridcol="3"	mboattribute="description"	mbosetid="assignstart"   displaytype="DESCRIPTION"	readonly = "true"/>
		<psdi:textinput	label="Start Date"			gridrow="2"	gridcol="2"	mboattribute="scheduledate" 	mbosetid="assignstart"	displaytype="DATETIME"	lookup="datelookup"	/>			
	</psdi:grid>
	<psdi:grid id="grid3" buttons="2" form="mainForm" >
	     <psdi:button text="OK" name="ok" default="true" clickmessage="Work Orders initiated."/>
	     <psdi:button text="Cancel" name="cancel" />
	</psdi:grid>
</psdi:grid>
</form>
</body>
</html>
<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\app\workman\startassign.jsp.   -->