<!-- begin jsp\app\workman\assignlab.jsp.   -->
<%--
*********************************************************************************************************
Name: assignlab.jsp

Assignment Manager Assign Labor Form.
This page is used to display Work Order Assignments to be assigned to the selected Labor 
Code, with the splits, hours, and so on set according to the objects' best guess as to 
what the user wants.  The user is to review them and modify them if necessary.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>

<%@ include file="../../common/system/header.jsp" %>


<psdi:usembosetbean   mboname="assignment"  id="assignment"   actionset="true"  /> 

<psdi:handlerequest classname="psdi.jsp.app.workman.AssignLabHandler" />


<html>
<head>
<title>MAXIMO - Assignment Manager - Assign Labor</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<psdi:dialogtitle title="Assign Labor" />
<%@ include file="../../common/system/menubar.jsp" %>

<br>

<psdi:helpgrid id="help" cssclass="helpgrid">
	<table width="100%" align="center">
		<tr>
			<td width="3%" valign="top">
			<IMG border="0" SRC="../../images/icon_details.gif">
			</td>
			<td class="help" >
			<li>To assign the selected work requirements to the laborer, click OK. </li>
			<li>To assign a work requirement to a different laborer or craft, edit the Labor Code field for the requirement. </li>
			<li>To reschedule the work assignment edit the Scheduled Date field for the requirement. </li>
			</td>
		</tr>
	</table>
</psdi:helpgrid>


<form name="mainForm" method="post" action="assignlab.jsp?delayedValidation=mainForm">


<psdi:table id="assignlab_table"
	mbosetid="assignment"
	tabletype="editablenodetails"  
	rowsperpage="10"
	form="mainForm" >

	<psdi:tablebody norowmsg="No assignments found." enablefilter="false">
		<psdi:columntextinput description="Work Order"     width="100"	mboattribute="wonum"  			readonly="true"  lookup="workorder"  menutype="CUSTOM:HYPERLINK" applink="wotrack"  	  sortable="false" />
		<psdi:columntextinput description="Description "   width="300"	mboattribute="workorder.description"  	readonly="true"  sortable="false"    showfilterfield="true"   	displaytype="DESCRIPTION" sortable="false" />
		<psdi:columntextinput description="Craft" 	   width="100"	mboattribute="craft"  			readonly="true" 									  sortable="false" />
 		<psdi:columntextinput description="Labor Code"     width="100"	mboattribute="laborcode"   				 lookup="labor"      menutype="normal" applink="labor"  		  sortable="false" />
 		<psdi:columntextinput description="Name"     	   width="140"	mboattribute="labor.name"   		readonly="true"	 sortable="false"    showfilterfield="true"    			  	  sortable="false" />
		<psdi:columntextinput description="Scheduled Date" width="140"	mboattribute="scheduledate"   				 lookup="datelookup"  				displaytype="DATETIME" 	  sortable="false" />
		<psdi:columntextinput description="Required Hours" width="100"	mboattribute="laborhrs"   													  sortable="false" />
	</psdi:tablebody>

	<psdi:grid id="grid1" buttons="2" form="mainForm">
		<psdi:button text="OK" 	name="ok" default="true" />
		<psdi:button text="Cancel" name="cancel" default="true" />
	</psdi:grid>

</psdi:table>


</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\app\workman\assignlab.jsp  -->

