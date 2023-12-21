<!-- begin jsp\app\jobplan\main.jsp.   -->
<%--
*********************************************************************************************************
Name: main.jsp

Job Plans Main Form.
This page is used to provide a list of the Tasks, materials, labor, and tools required for a job.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.jobplan.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>

<%@ include file="../../common/system/header.jsp" %>

<%--  set, rec, query, bookmarks, tempforkey, & prefs beans --%>
<psdi:standardappsets mboname="JOBPLAN" actionclass="psdi.jsp.app.jobplan.Actions"/>

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<html>
<head>
<title>MAXIMO - Job Plans - Job Plan</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>
<form name="mainForm" method="post" action="main.jsp">

<psdi:grid id="outergrid1" colwidths="980" form="mainForm" border="true" height="100" left="15" vspacing="-10">
	<psdi:grid id="grid1" colwidths="100,110,300,165,140,150" form="mainForm"  >
		<psdi:textinput label="Job Plan:"				gridrow="1" gridcol="2"			mbosetid="rec"		mboattribute="jpnum"			displaytype="DEFAULT"	/>
		<psdi:textinput title="Job Plan Description"		gridrow="1" gridcol="3"			mbosetid="rec"		mboattribute="description"		displaytype="DESCRIPTION"	lookup="longdesc"  />
	</psdi:grid>
	<psdi:grid id="grid2" colwidths="100,110,140,120,125,370" form="mainForm"  >
		<psdi:textinput label="Supervisor:"			gridrow="1" gridcol="2"			mbosetid="rec"		mboattribute="supervisor" 		lookup="labor" menutype="normal" applink="labor" />
		<psdi:textinput label="Lead Craft:"			gridrow="1" gridcol="4"			mbosetid="rec"		mboattribute="laborcode"   	 	lookup="labor" menutype="normal" applink="craft"/>
		<psdi:textinput label="Crew:"					gridrow="1" gridcol="6"			mbosetid="rec"		mboattribute="crewid"  			lookup="valuelist" />
		<psdi:textinput label="Duration:"				gridrow="2" gridcol="2"			mbosetid="rec"		mboattribute="jpduration"/>
		<psdi:textinput label="WO Priority:"			gridrow="2" gridcol="4"			mbosetid="rec"		mboattribute="priority"/>
		<psdi:checkbox  label="Interruptible?"			gridrow="2" gridcol="6"			mbosetid="rec"		mboattribute="interruptable"/>
	</psdi:grid>
</psdi:grid>

<psdi:table id="jpop_table"
	mbosetid="JPTask"
	parentmbo="rec"
	relationship="JOBTASK"
	form="mainForm"
	rowsperpage="6"
      orderby="tasksequence"
	title="Job Plan Tasks"
	tabletype="editable">

	<psdi:tablebody norowmsg="No job plan tasks found." enablefilter="true">
            <psdi:columndefinition description="Sequence"	dataattribute="tasksequence" width="75"/>
		<psdi:columndefinition description="Task ID"		dataattribute="jptask" width="75"/>
		<psdi:columndefinition description="Description"	dataattribute="description"/>
		<psdi:columndefinition description="Duration"			dataattribute="taskduration"/>
		<psdi:columndefinition description="Point Name"		dataattribute="pointname"/>
	</psdi:tablebody>

	<psdi:grid id="buttongrid1" buttons="1">
		<psdi:tablebutton text="New Row" buttontype="new"/>
	</psdi:grid>
	
	<psdi:tabledetails>
		<psdi:grid id="outergrid2" colwidths="980" form="mainForm" border="true" >
			<psdi:grid id="grid4" colwidths="90,100,300,90,100,100,110,80" form="mainForm"   > 
				<psdi:textinput label="Task ID:"	gridrow="1" gridcol="2" 		mbosetid="JPTask"		mboattribute="jptask"  />
				<psdi:textinput title="Description:"	gridrow="1" gridcol="3" 		mbosetid="JPTask"  		mboattribute="description"		displaytype="DESCRIPTION" lookup="longdesc" defaultfocus="true"/>
				<psdi:textinput label="Sequence:"	gridrow="1" gridcol="5" 		mbosetid="JPTask"		mboattribute="tasksequence"		/>
			</psdi:grid>
			<psdi:grid id="grid4" colwidths="90,100,90,100,100,100,360" form="mainForm" >
				<psdi:textinput label="Duration:"	gridrow="1" gridcol="2" 		mbosetid="JPTask"		mboattribute="taskduration"		displaytype="TIMEDURATION"/>
				<psdi:textinput label="Point Name:"	gridrow="1" gridcol="4" 		mbosetid="JPTask"		mboattribute="pointname"		lookup="measpointname"	menutype="normal" applink="cond" applinkkey="pointname" applinkreturn="pointname"/>
			</psdi:grid>
			<psdi:grid id="buttongrid2" buttons="3" form="mainForm" >
				<psdi:tablebutton text="New Row" buttontype="new" default="true"/>
				<psdi:tablebutton text="Done" buttontype="close"/>
				<psdi:tablebutton text="Delete"		buttontype="delete"/>
			</psdi:grid>
		</psdi:grid>
	</psdi:tabledetails>
</psdi:table>
</form>

<form name="mainForm2" method="post" action="main.jsp">

	<psdi:tabgroup id="jobplan" tabcount="3" type="table" param="tabletab" width ="341" left="15" >
		   <psdi:tab
			default="true"
			tabid="labor"
			text="Labor"
			href="main.jsp?tabletab=labor" />

		<psdi:tab
			default="true"
			tabid="materials"
			text="Materials"
			href="main.jsp?tabletab=materials" />

		<psdi:tab
			default="true"
			tabid="tools"
			text="Tools"
			href="main.jsp?tabletab=tools" />
	</psdi:tabgroup>

	<psdi:tabbody tabgroup="jobplan" tabid="labor" include="mainlabor.jsp"/>
	<psdi:tabbody tabgroup="jobplan" tabid="materials" include="mainmaterials.jsp" />
	<psdi:tabbody tabgroup="jobplan" tabid="tools" include="maintools.jsp" />

</form>

</body>
</html>
<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\app\jobplan\main.jsp.   -->