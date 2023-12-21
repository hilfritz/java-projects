<!-- begin jsp\app\fincntrl\main.jsp.   -->
<%--
*********************************************************************************************************
Name: main.jsp

Cost Management Main Form.
This page is used to provide a list of the details.

Copyright 2000-2002 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.fincntrl.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:standardappsets mboname="FINCNTRL" actionclass="psdi.jsp.app.fincntrl.Actions"/>

<psdi:usembosetbean scope="sacontext" id="Tasks" mboname="FINCNTRL" parentmbo="rec" relationship="FINCONTROLTASKS" 	classname="psdi.jsp.beans.MboSetBean" />


<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<html>

<head>
<title>MAXIMO - Cost Management- Project</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<%@ include file="../../common/system/navbar.jsp" %>


<%@ include file="tabbar.jsp" %>

<form name="mainForm" method="post" action="main.jsp">
<psdi:grid id="grid1" border="true" height="110" form="mainForm" left="15" vspacing="-10">
		<psdi:grid id="grid2"  colwidths="109,120,240,120,120,252" left="0"  form="mainForm">
			<psdi:textinput label="Project:"		gridrow="1" gridcol="2"	mbosetid="rec"	mboattribute="projectid" />
			<psdi:textinput title="Project description"	gridrow="1" gridcol="3"	mbosetid="rec"	mboattribute="description" displaytype="DESCRIPTION" lookup="longdesc"/>
			<psdi:checkbox  label="Is Chargeable?"	gridrow="1" gridcol="6"	mbosetid="rec"	mboattribute="ischargeable" />
			<psdi:textinput label="Type:"			gridrow="2" gridcol="2" mbosetid="rec" 	mboattribute="projecttype"   />
			<psdi:textinput label="Parent Project:"	gridrow="2" gridcol="4" mbosetid="rec" 	mboattribute="parentprojectid" lookup="parentproject"/>
			<psdi:textinput label="Budget:"			gridrow="3" gridcol="2" mbosetid="rec" 	mboattribute="budgetid"     />
			<psdi:textinput label="Budget Line:"	gridrow="3" gridcol="4" mbosetid="rec" 	mboattribute="budgetlineid"    />
			<psdi:textinput label="Start Date:"		gridrow="3" gridcol="6" mbosetid="rec" 	mboattribute="startdate" displaytype="DATETIME" lookup="datelookup"/>
			<psdi:textinput label="Value:"			gridrow="4" gridcol="2" mbosetid="rec" 	mboattribute="actualcost"     />
			<psdi:textinput label="Status:"			gridrow="4" gridcol="4" mbosetid="rec" 	mboattribute="fcstatus"   lookup="valuelist"/>
			<psdi:textinput label="End Date:"		gridrow="4" gridcol="6" mbosetid="rec" 	mboattribute="enddate" displaytype="DATETIME" lookup="datelookup"/>
		</psdi:grid>
</psdi:grid>

<psdi:table id="tasks_table"
	mbosetid="Tasks"
	tabletype="editable"
	rowsperpage="10"
	title = "Tasks"
	form="mainForm">

	<psdi:tablebody norowmsg="No tasks found." enablefilter="true">
			<psdi:columndefinition description="Task" dataattribute="taskid" sortable="true"  />
			<psdi:columndefinition description="Description" dataattribute="description" sortable="true" width="400"/>
			<psdi:columndefinition description="Type" dataattribute="tasktype" sortable="true"  />
			<psdi:columndefinition description="Budget" dataattribute="budgetid" sortable="true"  />
			<psdi:columndefinition description="Budget Line" dataattribute="budgetlineid" sortable="true"  />
			<psdi:columndefinition description="Parent Task" dataattribute="parenttaskid" sortable="true"  />
			<psdi:columndefinition description="Value" dataattribute="actualcost" sortable="true"  />
	</psdi:tablebody>

<psdi:grid id="Tblbuttons1" buttons="1" form="mainForm">
	<psdi:tablebutton text="New Row" buttontype="new"/>
</psdi:grid>

	<psdi:tabledetails >
		<psdi:grid id="grid2" border="true" gridpadding="10" >

			<psdi:grid id="grid3" border="false" colwidths="110,100,133,87,230,120,100,92" form="mainForm"  height="100">
				<psdi:textinput label="Task:"				gridrow="1" gridcol="2" mbosetid="Tasks"		mboattribute="taskid"	defaultfocus="true" />
				<psdi:textinput title="Task description"		gridrow="1" gridcol="3" mbosetid="Tasks"		mboattribute="description" 		displaytype="DESCRIPTION" lookup="longdesc"  />
				<psdi:checkbox  label="Is Chargeable?"		gridrow="1" gridcol="6"	mbosetid="Tasks"		mboattribute="ischargeable" />
			</psdi:grid>

			<psdi:grid id="grid3a" border="false" top="40" left="1" colwidths="109,120,240,70,120,302" form="mainForm">
				<psdi:textinput label="Type:"			gridrow="1" gridcol="2" mbosetid="Tasks"  	mboattribute="tasktype"	 />
				<psdi:textinput label="Parent Task:"	gridrow="1" gridcol="4" mbosetid="Tasks"	mboattribute="parenttaskid"	lookup="parenttask" 	/>
				<psdi:textinput label="Budget:"			gridrow="2" gridcol="2" mbosetid="Tasks"  	mboattribute="budgetid"	   />
				<psdi:textinput label="Budget Line:"	gridrow="2" gridcol="4" mbosetid="Tasks"  	mboattribute="budgetlineid"	/>
				<psdi:textinput label="Start Date:"		gridrow="2" gridcol="6" mbosetid="Tasks" 	mboattribute="startdate" displaytype="DATETIME" lookup="datelookup"/>
				<psdi:textinput label="Value:"			gridrow="3" gridcol="2" mbosetid="Tasks"	mboattribute="actualcost"	 	/>
				<psdi:textinput label="Status:"			gridrow="3" gridcol="4" mbosetid="Tasks"	mboattribute="fcstatus"	lookup="valuelist" />
				<psdi:textinput label="End Date:"		gridrow="3" gridcol="6" mbosetid="Tasks" 	mboattribute="enddate" displaytype="DATETIME" lookup="datelookup"/>
			</psdi:grid>

			<psdi:grid id="TblButtons3"  buttons="3" form="mainForm">
				<psdi:tablebutton text="New Row" buttontype="new" default="true"/>
				<psdi:tablebutton text="Done" buttontype="close"/>
				<psdi:tablebutton text="Delete"		buttontype="delete"/>
			</psdi:grid>

		</psdi:grid>

	</psdi:tabledetails>
</psdi:table>

</form>
</body>
</html>
<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\app\fincntrl\main.jsp.   -->