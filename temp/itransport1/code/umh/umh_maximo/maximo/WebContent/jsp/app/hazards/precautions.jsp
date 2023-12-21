 <!-- begin jsp\app\hazards\precautions.jsp.   -->
<%--
*********************************************************************************************************
Name: precautions.jsp

Safety Hazard's Precautions Form.
This page is used to view precautions associated with hazards.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.hazards.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>


<!-- Include handlers here -->
<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<html>

<head>
	<title>MAXIMO - Safety Hazards - Precautions</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<!-- Include navbar here -->

<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>

<form name="mainForm" method="post" action="precautions.jsp">

	<psdi:grid id="grid3" colwidths="155,100,285,10,145,200,85" form="mainForm" left="15" vspacing="-10" border="true">
		<psdi:textinput label="Hazard:"					gridrow="1" gridcol="2"			mbosetid="rec"		mboattribute="hazardid"		displaytype="DEFAULT"	/>
		<psdi:textinput title="Hazard Description:"		gridrow="1" gridcol="3"			mbosetid="rec"		mboattribute="description"		displaytype="DESCRIPTION"	lookup="longdesc" />
		<psdi:textinput  label="Type:"					gridrow="1" gridcol="6"			mbosetid="rec"		mboattribute="hazardtype"	displaytype="PHONE"		lookup="valuelist"/>
	</psdi:grid>

<psdi:table id="precaution_table"
	mbosetid="Hazard"
	parentmbo="rec"
	relationship="HAZARDPREC"
	scope="sacontext"
	startrow="0"
	form="mainForm"
	rowsperpage="13"
	title="Associated Precautions"
	tabletype="editable">

	<psdi:tablebody norowmsg="No precautions found." enablefilter="true">
		<psdi:columndefinition  description="Precaution" dataattribute="precautionid" width="16%"/>
		<psdi:columndefinition  description="Description" dataattribute="precaution.description" sortable="n"/>
	</psdi:tablebody>

	<psdi:grid id="Tblbuttons1" buttons="1">
		<psdi:tablebutton text="New Row" buttontype="new"/>
	</psdi:grid>

	<psdi:tabledetails>
	<psdi:grid id="grid3" colwidths="150,130,700" form="mainForm" left="15" gridpadding="10" border="true">
			<psdi:textinput label="Precaution:"		gridrow="1" gridcol="2" 	mbosetid="Hazard"	mboattribute="precautionid"	displaytype="DEFAULT" 		lookup="precaution" menutype="NORMAL" applink="PRECAUTN"	defaultfocus="true"/>
			<psdi:textinput title="Precaution Description:"	gridrow="1" gridcol="3" 	mbosetid="Hazard"	mboattribute="precaution.description"	displaytype="DESCRIPTION" 	lookup="longdesc" readonly="true" longdescreadonly="true"/>

		<psdi:grid id="TblButtons2" buttons="3" form="mainForm" top="30">
			<psdi:tablebutton text="New Row" buttontype="new"	default="true"/>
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

<!-- end jsp\app\hazards\precautions.jsp.   -->