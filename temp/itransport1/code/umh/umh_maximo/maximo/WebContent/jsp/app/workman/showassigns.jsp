<!-- begin jsp\app\workman\showassigns.jsp.   -->
<%--
*********************************************************************************************************
Name: showassigns.jsp

Work Manager Show Assignments Form.
This page is used to display the Work Order Assignments for the selected Laborcode within 
the "window" of time specified by the Work Date.  (The window is the seven days that begin 
with the Work Date.)

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>

<%@ include file="../../common/system/header.jsp" %>


<psdi:usembosetbean   mboname="assignment"  id="showassignments"   orderby="scheduledate"  actionset="true"  /> 

<psdi:handlerequest classname="psdi.jsp.app.workman.ShowAssignsHandler" />


<html>
<head>
<title>MAXIMO - Assignment Manager - Show Assignments</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<psdi:dialogtitle title="Show Assignments" />
<%@ include file="../../common/system/menubar.jsp" %>

<br>

<psdi:helpgrid id="help" cssclass="helpgrid">
	<table width="100%" align="center">
		<tr>
			<td width="3%" valign="top">
			<IMG border="0" SRC="../../images/icon_details.gif">
			</td>
			<td class="help" >
			<li>The table displays work assigned to the Labor Code over the seven day period.  </li>
			<li>To reschedule an assignment, click the row and edit the Scheduled Date field.  </li>
			<li>To reassign a work assignment, click the row and edit the Labor Code field.  </li>
			<li>To un-assign a work assignment, click the row and clear the Labor Code field.  </li>
			</td>
		</tr>
	</table>
</psdi:helpgrid>


<form name="mainForm" method="post" action="showassigns.jsp?delayedValidation=mainForm">


<psdi:grid id="grid1" border="true" height="75" left="15" vspacing="-10">
	<psdi:grid id="grid2" colwidths="150,100,300,95,95,95,145"   vspacing="12"  form="mainForm" >
		<psdi:textinput label="Labor Code:"  	gridcol="2"  gridrow="1"   mbosetid="labor"   mboattribute="laborcode"	displaytype="DEFAULT" 	   readonly="true"  />
		<psdi:textinput	title="Name:"	    	gridcol="3"  gridrow="1"   mbosetid="labor"   mboattribute="name"	displaytype="DESCRIPTION"  readonly="true"  />
		<psdi:textinput label="Craft:"	    	gridcol="5"  gridrow="1"   mbosetid="labor"   mboattribute="craft"	displaytype="DEFAULT"      readonly="true"  />
		<psdi:textinput label="Shift:"		gridcol="7"  gridrow="1"   mbosetid="labor"   mboattribute="shiftnum"	displaytype="DEFAULT"      readonly="true"  />
	</psdi:grid>
</psdi:grid>


<psdi:table id="showassign_table"
	mbosetid="showassignments"
	tabletype="editablenodetails"  
	rowsperpage="15"
	form="mainForm" >

	<psdi:tablebody norowmsg="No assignments found." enablefilter="true">
		<psdi:columntextinput description="Work Order"     width="100"	mboattribute="wonum"  			readonly="true"    lookup="workorder"   menutype="CUSTOM:HYPERLINK" applink="wotrack"  	  />
		<psdi:columntextinput description="Description "   width="300"	mboattribute="workorder.description"  	readonly="true"    sortable="false"     showfilterfield="true"  displaytype="DESCRIPTION" />
		<psdi:columntextinput description="Craft" 	   width="100"	mboattribute="craft"  			readonly="true" 							    		  />
		<psdi:columntextinput description="Labor Code"     width="100"	mboattribute="laborcode"   				   lookup="labor"      	menutype="normal" applink="labor"    		  />
 		<psdi:columntextinput description="Name"     	   width="140"	mboattribute="labor.name"   		readonly="true"	   sortable="false"	showfilterfield="true"			  	  />
		<psdi:columntextinput description="Scheduled Date" width="140"	mboattribute="scheduledate"   				   lookup="datelookup" 				displaytype="DATETIME"	  />
		<psdi:columntextinput description="Required Hours" width="100"	mboattribute="laborhrs"  													  />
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
<!-- end jsp\app\workman\showassigns.jsp  -->

