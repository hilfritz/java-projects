<!-- begin jsp\app\assignqu\main.jsp.   -->
<%--
*********************************************************************************************************
Name: main.jsp

Labor Groups main form.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.assignqu.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:standardappsets mboname="WOASSIGNMNTQUEUE" actionclass="psdi.jsp.app.assignqu.Actions"/>

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<html>

<head>
<title>MAXIMO - Labor Groups - Labor Group</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>

<form name="mainForm" method="post" action="main.jsp?delayedValidation=mainForm">

<psdi:grid id="grid1" colwidths="155,100,360,175,190" form="mainForm" border="true" left="15" vspacing="-10">
		<psdi:textinput label="Labor Group:"					gridrow="1" gridcol="2"	mboattribute="woassignmntqueueid"			mbosetid="rec"			displaytype="DEFAULT"	 		/>
		<psdi:textinput title="Labor Group Description"			gridrow="1" gridcol="3"	mboattribute="description"				mbosetid="rec"			displaytype="DESCRIPTION"	lookup="longdesc"/>
		<psdi:textinput label="Default Workflow Assignee:"		gridrow="1" gridcol="5"	mboattribute="defaultassignee"			mbosetid="rec"			displaytype="DEFAULT" 		lookup="laboronly"		menutype="normal" applink="labor" />
</psdi:grid>

<psdi:table id="leadcraft_table"
	mbosetid="LeadCraft"
	scope="sacontext"
	rowsperpage="6"
	title="Lead Craft/Person"
	form="mainForm"
	tabletype="editable"
	parentmbo="rec" relationship="WOASSIGNMNTPARTY" >

	<psdi:tablebody norowmsg="No lead craft/person found."	enablefilter="true">
		<psdi:columndefinition description="Code" 			dataattribute="resppartygroup" />
   		<psdi:columndefinition description="Description" 		dataattribute="laborparty.name" 	sortable="false"		showfilterfield="true"/>
		<psdi:columndefinition description="Calendar" 	 		dataattribute="laborparty.calnum" 	sortable="false"		showfilterfield="true"/>
		<psdi:columndefinition description="Sequence" 			dataattribute="resppartygroupseq" />
	</psdi:tablebody>

	<psdi:grid id="Tblbuttons3" buttons="1">
		<psdi:tablebutton text="New Row" buttontype="new"/>
	</psdi:grid>

	<psdi:tabledetails>
		<psdi:grid id="grid4" colwidths="100,110,300,110,110,110,140" form="mainForm"  gridpadding="15"	border="true">
			<psdi:textinput label="Code:"			gridrow="1" gridcol="2" 		mboattribute="resppartygroup"			mbosetid="LeadCraft"		displaytype="DEFAULT"	 defaultfocus="true" lookup="labor" menutype="normal" applink="labor"/>
			<psdi:textinput title="Description:"		gridrow="1" gridcol="3" 		mboattribute="laborparty.name"		mbosetid="LeadCraft"		displaytype="DESCRIPTION" 	lookup="longdesc"	longdescreadonly="true"	readonly="true"/>
			<psdi:textinput label="Calendar:"		gridrow="1" gridcol="5" 		mboattribute="laborparty.calnum"		mbosetid="LeadCraft"		displaytype="DEFAULT" 		readonly="true"/>
			<psdi:textinput label="Sequence:"		gridrow="1" gridcol="7" 		mboattribute="resppartygroupseq"		mbosetid="LeadCraft"		displaytype="DEFAULT"/>

			<psdi:grid id="TblButtons4"  buttons="3" form="mainForm"	top="40">
				<psdi:tablebutton text="New Row" buttontype="new" default="true"/>
				<psdi:tablebutton text="Done" buttontype="close"/>
				<psdi:tablebutton text="Delete" buttontype="delete"/>
			</psdi:grid>
		</psdi:grid>
  	</psdi:tabledetails>

</psdi:table>
</form>

<form name="mainForm2" method="post" action="main.jsp?delayedValidation=mainForm">
<psdi:table id="alternates_table"
	mbosetid="Alternates"
	scope="sacontext"
	rowsperpage="6"
	titleattributes="resppartygroup"
	title="Alternates For {0}"
      parentemptytitle="Alternates"
	form="mainForm2"
	tabletype="editable"
	parentmbo="LeadCraft" relationship="ALTERNATES"
      vspacing="-10">

	<psdi:tablebody norowmsg="No alternates found."		enablefilter="true">
		<psdi:columndefinition description="Code" 			dataattribute="respparty" />
   		<psdi:columndefinition description="Description" 		dataattribute="laboralternate.name" 	sortable="false"		showfilterfield="true"/>
		<psdi:columndefinition description="Calendar" 	 		dataattribute="laboralternate.calnum" 	sortable="false"		showfilterfield="true"/>
		<psdi:columndefinition description="Sequence" 			dataattribute="resppartyseq" />
	</psdi:tablebody>

	<psdi:grid id="Tblbuttons5" buttons="1" form="mainForm2">
		<psdi:tablebutton text="New Row" buttontype="new"/>
	</psdi:grid>

	<psdi:tabledetails>
		<psdi:grid id="grid5" colwidths="100,110,300,110,110,110,140" form="mainForm2"	gridpadding="15"	border="true">
			<psdi:textinput label="Code:"			gridrow="1" gridcol="2" 		mboattribute="respparty"					mbosetid="Alternates"			displaytype="DEFAULT"	 defaultfocus="true"  lookup="labor" menutype="normal" applink="labor"/>
			<psdi:textinput title="Description:"		gridrow="1" gridcol="3" 		mboattribute="laboralternate.name"			mbosetid="Alternates"			displaytype="DESCRIPTION" lookup="longdesc"	longdescreadonly="true"	readonly="true"/>
			<psdi:textinput label="Calendar:"		gridrow="1" gridcol="5" 		mboattribute="laboralternate.calnum"		mbosetid="Alternates"			displaytype="DEFAULT" readonly="true"/>
			<psdi:textinput label="Sequence:"		gridrow="1" gridcol="7" 		mboattribute="resppartyseq"				mbosetid="Alternates"			displaytype="DEFAULT"/>

			<psdi:grid id="TblButtons6"  buttons="3"  form="mainForm2"	top="40">
				<psdi:tablebutton text="New Row" buttontype="new" default="true"/>
				<psdi:tablebutton text="Done" buttontype="close"/>
				<psdi:tablebutton text="Delete" buttontype="delete"/>
			</psdi:grid>
		</psdi:grid>
  	</psdi:tabledetails>

</psdi:table>

</form>
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\assignqu\main.jsp.   -->