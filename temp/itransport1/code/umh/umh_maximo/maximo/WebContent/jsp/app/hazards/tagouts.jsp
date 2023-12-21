<!-- begin jsp\app\hazards\tagouts.jsp.   -->
<%--
*********************************************************************************************************
Name: tagouts.jsp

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
	<title>MAXIMO - Safety Hazards - Tag Outs</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<!-- Include navbar here -->

<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>

<form name="mainForm" method="post" action="tagouts.jsp">

	<psdi:grid id="grid3" colwidths="155,100,285,10,145,200,85" left="15" vspacing="-10" border="true" form="mainForm" >
		<psdi:textinput label="Hazard:"					gridrow="1" gridcol="2"		mbosetid="rec"		mboattribute="hazardid"		displaytype="DEFAULT"			/>
		<psdi:textinput title="Hazard Description:"		gridrow="1" gridcol="3"		mbosetid="rec"		mboattribute="description"	displaytype="DESCRIPTION"		lookup="longdesc" />
		<psdi:textinput  label="Type:"					gridrow="1" gridcol="6"		mbosetid="rec"		mboattribute="hazardtype"	displaytype="PHONE"				lookup="valuelist"/>
	</psdi:grid>

<psdi:table id="tagout_table"
	mbosetid="Tagouts"
	parentmbo="rec"
	relationship="SAFETYLEXTAGOUTS"
	scope="sacontext"
	startrow="0"
	form="mainForm"
	rowsperpage="8"
	title="Associated Tag Outs"
	tabletype="list">

	<psdi:tablebody norowmsg="No tag outs found." enablefilter="true">
		<psdi:columndefinition  description="Tag Out ID" dataattribute="tagoutid" width="10%"/>
		<psdi:columndefinition  description="Tag Out Description" dataattribute="tagout.description" sortable="n"/>
		<psdi:columndefinition  description="Location" dataattribute="location" width="9%"/>
		<psdi:columndefinition  description="Equipment" dataattribute="eqnum" width="9%"/>
		<psdi:columndefinition  description="Description" dataattribute="assetdescription" sortable="n" />
	</psdi:tablebody>

</psdi:table>
</form>
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\hazards\tagouts.jsp.   -->