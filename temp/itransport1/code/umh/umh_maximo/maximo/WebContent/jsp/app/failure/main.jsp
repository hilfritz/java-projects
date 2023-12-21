<!-- begin jsp\app\failure\main.jsp.   -->
<%--
*********************************************************************************************************
Name: main.jsp

Failure Codes Main Form.


Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.failure.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:standardappsets	mboname="FAILURELIST" actionclass="psdi.jsp.app.failure.Actions"/>

<!-- Include handlers here -->

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<html>

<head>
<title>MAXIMO - Failure Codes - Failure Codes</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>


<body>
<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>

<form name="mainForm" method="post" action="main.jsp?delayedValidation=mainForm">

<psdi:grid id="grid1" colwidths="155,100,725" form="mainForm"  border="true" vspacing="-10">
		<psdi:textinput label="Failure Class:"				gridrow="1" gridcol="2"			mbosetid="rec"		mboattribute="failurecode"					displaytype="DEFAULT"/>
		<psdi:textinput title="Failure Class Description"	gridrow="1" gridcol="3"			mbosetid="rec"		mboattribute="failurecode.description"				displaytype="DESCRIPTION"		lookup="longdesc"/>
</psdi:grid>

<psdi:table id="problem_table"
	mbosetid="problem"
	parentmbo="rec"
	relationship="CHILDREN"
	rowsperpage="10"
	title="Problems"
	form="mainForm"
	tabletype="editable">

	<psdi:appdefault mboattribute="type" defaultvalue="PROBLEM" />

	<psdi:tablebody norowmsg="No problems found."	enablefilter="true">
		<psdi:columndefinition description="Problem" 		dataattribute="failurecode" width="25%" />
   		<psdi:columndefinition description="Description" 	dataattribute="failurecode.description" sortable="false" 	showfilterfield="true"/>
	</psdi:tablebody>

	<psdi:grid id="Tblbuttons1" buttons="1" form="mainForm">
		<psdi:tablebutton text="New Row" buttontype="new"/>
	</psdi:grid>

	<psdi:tabledetails>
		<psdi:grid id="grid3" colwidths="125,130,100,300,150,175" form="mainForm"  border="true"	gridpadding="15"	form="mainForm">
			<psdi:textinput label="Problem:"			gridrow="1" gridcol="2" 		mbosetid="problem"		mboattribute="failurecode"					displaytype="DEFAULT"		lookup="failurecode"	 defaultfocus="true" />
			<psdi:textinput label="Description:"		gridrow="1" gridcol="4" 		mbosetid="problem"		mboattribute="failurecode.description"		displaytype="DESCRIPTION"	lookup="longdesc" />

			<psdi:grid id="TblButtons2"  buttons="3" form="mainForm"	top="30">
				<psdi:tablebutton text="New Row" buttontype="new" default="true"/>
				<psdi:tablebutton text="Done" buttontype="close"/>
				<psdi:tablebutton text="Delete"		buttontype="delete"/>
			</psdi:grid>
		</psdi:grid>

  	</psdi:tabledetails>
</psdi:table>

</form>
<form name="mainForm2" method="post" action="main.jsp?delayedValidation=mainForm2">

<psdi:table id="cause_table"
	mbosetid="cause"
	parentmbo="problem"
	relationship="CHILDREN"
	rowsperpage="10"
	titleattributes="failurecode"
	title="Causes for {0}"
      parentemptytitle="Causes"
	form="mainForm2"
	tabletype="editable"
      vspacing="-10">

	<psdi:appdefault mboattribute="type" defaultvalue="CAUSE" />

	<psdi:tablebody norowmsg="No causes found."	enablefilter="true">
		<psdi:columndefinition description="Cause"	 		dataattribute="failurecode" width="25%" />
   		<psdi:columndefinition description="Description" 		dataattribute="failurecode.description" sortable="false" 	showfilterfield="true"/>
	</psdi:tablebody>

	<psdi:grid id="Tblbuttons1" buttons="1" form="mainForm2">
		<psdi:tablebutton text="New Row" buttontype="new"/>
	</psdi:grid>

	<psdi:tabledetails>
		<psdi:grid id="grid3" colwidths="125,130,100,300,150,175" form="mainForm2"  border="true"	gridpadding="15">
			<psdi:textinput label="Cause:"				gridrow="1" gridcol="2" 	mbosetid="cause"		mboattribute="failurecode"		displaytype="DEFAULT"	lookup="failurecode"	 defaultfocus="true" />
			<psdi:textinput label="Description:"			gridrow="1" gridcol="4" 	mbosetid="cause"		mboattribute="failurecode.description"		displaytype="DESCRIPTION"  lookup="longdesc"/>

			<psdi:grid id="TblButtons2"   buttons="3" form="mainForm2"	top="30">
				<psdi:tablebutton text="New Row" buttontype="new" default="true"/>
				<psdi:tablebutton text="Done" buttontype="close"/>
				<psdi:tablebutton text="Delete"		buttontype="delete"/>
			</psdi:grid>
		</psdi:grid>
  	</psdi:tabledetails>
</psdi:table>

</form>
<form name="mainForm3" method="post" action="main.jsp?delayedValidation=mainForm3">

<psdi:table id="remedy_table"
	mbosetid="remedy"
	parentmbo="cause"
	relationship="CHILDREN"
	rowsperpage="10"
	titleattributes="failurecode"
	title="Remedies for {0}"
      parentemptytitle="Remedies"
	form="mainForm3"
      tabletype="editable"
      vspacing="-20">

	<psdi:appdefault mboattribute="type" defaultvalue="REMEDY" />

	<psdi:tablebody norowmsg="No remedies found."	enablefilter="true">
		<psdi:columndefinition description="Remedy" 		dataattribute="failurecode" width="25%" />
   		<psdi:columndefinition description="Description" 	dataattribute="failurecode.description" sortable="false" 	showfilterfield="true"/>
	</psdi:tablebody>

	<psdi:grid id="Tblbuttons1" buttons="1" form="mainForm3">
		<psdi:tablebutton text="New Row" buttontype="new"/>
	</psdi:grid>

	<psdi:tabledetails>
		<psdi:grid id="grid3" colwidths="125,130,100,300,150,175" form="mainForm3" 	border="true"		gridpadding="15">
			<psdi:textinput label="Remedy:"				gridrow="1" gridcol="2" 		mbosetid="remedy"		mboattribute="failurecode"		displaytype="DEFAULT"	lookup="failurecode"	 defaultfocus="true" />
			<psdi:textinput label="Description:"		gridrow="1" gridcol="4" 		mbosetid="remedy"		mboattribute="failurecode.description"		displaytype="DESCRIPTION"  lookup="longdesc"/>

			<psdi:grid id="TblButtons2"  buttons="3" form="mainForm3"	top="30">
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

<!-- end jsp\app\failure\main.jsp.   -->