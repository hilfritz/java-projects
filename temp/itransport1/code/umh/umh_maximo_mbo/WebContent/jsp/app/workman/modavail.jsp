<!-- begin jsp\app\workman\modavail.jsp.   -->
<%--
*********************************************************************************************************
Name: modavail.jsp

Assignment Manager Modify Availability Form.
This page is used to allow the user to modify the available work hours for some selected 
Labor Code.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:usembosetbean   mboname="labavailview"  id="labavail"  parentmbo="labor"    relationship="LABAVAILVIEW"    actionset="true"  /> 

<psdi:handlerequest classname="psdi.jsp.app.workman.ModAvailHandler" />


<html>
<head>
<title>MAXIMO - Assignment Manager - Modify Availability</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<psdi:dialogtitle title="Modify Availability" />
<%@ include file="../../common/system/menubar.jsp" %>

<br>

<psdi:helpgrid id="help" cssclass="helpgrid">
	<table width="100%" align="center">
		<tr>
			<td width="3%" valign="top">
			<IMG border="0" SRC="../../images/icon_details.gif">
			</td>
			<td class="help" >
			<li>The table displays days and hours the selected laborer is scheduled to be available to be assigned work. </li>
			<li>To modify a laborer's availability edit the Start Time, End Time, or Total Hours fields. &nbsp; You must also enter a Reason. </li>
			<li>To finish, click OK. </li>
			</td>
		</tr>
	</table>
</psdi:helpgrid>


<form name="mainForm" method="post" action="modavail.jsp?delayedValidation=mainForm">


<psdi:grid id="grid1" border="true" height="75" left="15" vspacing="-10">
	<psdi:grid id="grid2" colwidths="150,100,300,95,95,95,145"   vspacing="12"  form="mainForm" >
			<psdi:textinput label="Labor Code:"  gridcol="2"  gridrow="1" 	mbosetid="labor"   mboattribute="laborcode"	displaytype="DEFAULT"      readonly="true"  />
			<psdi:textinput	title="Name:"	     gridcol="3"  gridrow="1"	mbosetid="labor"   mboattribute="name"		displaytype="DESCRIPTION"  readonly="true"  />
			<psdi:textinput label="Craft:"	     gridcol="5"  gridrow="1"   mbosetid="labor"   mboattribute="craft"		displaytype="DEFAULT"      readonly="true"  />
			<psdi:textinput label="Shift:"       gridcol="7"  gridrow="1" 	mbosetid="labor"   mboattribute="shiftnum"	displaytype="DEFAULT"      readonly="true"  />
	</psdi:grid>
</psdi:grid>


<psdi:table id="modavail_table"
	mbosetid="labavail"
	tabletype="dataonly"  
	rowsperpage="7"
	form="mainForm" >

	<psdi:tablebody norowmsg="No work periods found." enablefilter="false">
		<psdi:columntextinput description="Work Date" 	width="163"	mboattribute="workdate"    readonly="true" sortable="false" />
		<psdi:columntextinput description="Start Time" 	width="163"	mboattribute="starttime" sortable="false"  />
		<psdi:columntextinput description="End Time" 	width="163"	mboattribute="endtime"  sortable="false"   />
		<psdi:columntextinput description="Total Hours" width="164"	mboattribute="workhours" sortable="false"  />
		<psdi:columntextinput description="Reason" 	width="164"	mboattribute="reasoncode"  lookup="valuelist" sortable="false"  />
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
<!-- end jsp\app\workman\modavail.jsp  -->

