<!-- begin jsp\app\sgtwocm\assignlabor.jsp. -->
<%--
*********************************************************************************************************
Name: assignlabor.jsp

Page to assign the labor for the work plan assignments for the work orders

Copyright 2000-2002 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.wotrack.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:usembosetbean id="assignlabor" 	parentmbo="assignment" 	relationship="ASSIGNLABOR" actionset="true"/>
<psdi:usembosetbean scope="sacontext" id="laborAssign" mboname="LABOR" classname="psdi.jsp.beans.MboSetBean" />

<psdi:handlerequest classname="psdi.jsp.app.wotrack.AssignLaborHandler" />

<html>
<head>
<title>MAXIMO - Work Order Tracking - Available Labor</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<psdi:dialogtitle title="Available Labor" />

<%@ include file="../../common/system/menubar.jsp" %>
<br>
<psdi:helpgrid id="help" cssclass="helpgrid">
	<table width="100%" align="center">
		<tr>
			<td width="3%" valign="top">
			<IMG border="0" SRC="../../images/icon_details.gif">
			</td>
			<td class="help">
				<li>To find Labor available during a specific date range, enter the dates in the
				 <b>Available From:</b> and <b>To:</b> dates.</li>
				 <li>To see Labor available on a specific shift, enter the <strong>Shift:</strong>.</li>
				 <li>To include Labor who are already assigned to other jobs, check the box next to <b>Include Assigned Labor:</b>.</li>
				<li>To refine your search, enter filter criteria for the column(s) and press <b>Enter</b>
				 or click the &nbsp<IMG border="0" SRC="../../images/qf_find.gif"> icon.</li>
				<li>To select a value and return, click the
				<IMG border="0" SRC="../../images/lookup_select.gif" align="absbottom"> icon on
				the row containing the value.</li>
			</td>
		</tr>
	</table>
</psdi:helpgrid>

<form name="mainForm" method="post" action="assignlabor.jsp?">

<psdi:grid id="grid1" border="true" vspacing="-10">
	<psdi:grid id="grid2" colwidths="115,90,75,90,110,90,70,90,180,10" form="mainForm" >
			<psdi:textinput	label="Available From:"	gridrow="1"	gridcol="2"				mboattribute="fromdate" 	mbosetid="assignlabor"	displaytype="DATETIME"	lookup="datelookup" />
			<psdi:textinput	label="To:"				gridrow="1"	gridcol="4"				mboattribute="todate" 		mbosetid="assignlabor"	displaytype="DATETIME"	lookup="datelookup" />
			<psdi:textinput label="Location:"		gridrow="1" gridcol="6"	  			mboattribute="location" 	mbosetid="assignlabor"	displaytype="DEFAULT"	lookup="locations" />
 			<psdi:textinput label="Shift:"			gridrow="1" gridcol="8"				mboattribute="shiftnum" 	mbosetid="assignlabor"	displaytype="DEFAULT"	lookup="shift"/>
			<psdi:checkbox	label="Include Assigned Labor:"	gridrow="1"	gridcol="10" 	mboattribute="assigned"		mbosetid="assignlabor"	value="occupied"  />
 	</psdi:grid>

	<psdi:grid id="Tblbuttons2" buttons="1" form="mainForm" >
			<psdi:button text="Refresh"  name="query" default="true" />
	</psdi:grid>
</psdi:grid>

<psdi:table id="assign_table"
	mbosetid="laborAssign"
	scope="sacontext"
	tabletype="lookup"
	rowsperpage="13"
	form="mainForm">

	<psdi:tablebody norowmsg="No available labor found." enablefilter="open">
		<psdi:columndefinition description="Labor" 		dataattribute="laborcode" 	width="8%"/>
		<psdi:columndefinition description="Name" 		dataattribute="name"		width="22%"/>
		<psdi:columndefinition description="Craft" 		dataattribute="craft"/>
		<psdi:columndefinition description="Location" 	dataattribute="worklocation"/>
		<psdi:columndefinition description="Supervisor" 	dataattribute="supervisor"/>
		<psdi:columndefinition description="Available Date" 	dataattribute="StartTime" sortable="false" width="10%"/>
		<psdi:columndefinition description="Shift"	dataattribute="shift" sortable="false" width="5%"/>
		<psdi:columndefinition description="Work Type" 	dataattribute="type"/>
		<psdi:columndefinition description="Available Hours"	dataattribute="availability" sortable="false" width="5%"/>
 		<psdi:columndefinition description="Assigned?"	dataattribute="available"	width="5%"	sortable="false"/>
	</psdi:tablebody>

	<psdi:grid id="Tblbuttons3" buttons="1" form="mainForm">
	 	<psdi:button text="Cancel" name="cancel" />
	</psdi:grid>
</psdi:table>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\sgtwocm\assignlabor.jsp. -->
