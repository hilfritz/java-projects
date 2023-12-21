<!-- begin jsp\app\precautn\main.jsp   -->
<%--
*********************************************************************************************************
Name: main.jsp

Safety Precautions Main Form.
This page is used to provide a list of the precautions.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.precautn.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<%--  set, rec, query, bookmarks, tempforkey beans --%>
<psdi:standardappsets mboname="PRECAUTION" actionclass="psdi.jsp.app.precautn.Actions"/>

<!-- Include handlers here -->
<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<html>
<head>
<title>MAXIMO - Safety Precautions - Precaution</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<!-- navbar -->
<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>

<form name="mainForm" method="post" action="main.jsp">

<psdi:grid id="grid1" colwidths="102,100,775" form="mainForm" border="true" left="15" vspacing="-10">
				<psdi:textinput label="Precaution:"		gridrow="1" gridcol="2"				mbosetid="rec"		mboattribute="precautionid" displaytype="DEFAULT" />
				<psdi:textinput title="Precaution Description:"	gridrow="1" gridcol="3"		mbosetid="rec"		mboattribute="description"	displaytype="DESCRIPTION"	lookup="longdesc" />
</psdi:grid>

<!-- Associated Hazards Table -->

<psdi:table id="hp_table"
	mbosetid="HPrec"
	parentmbo="rec"
	relationship="HAZARDPREC"
	rowsperpage="6"
	form="mainForm"
	tabletype="dataonly"
	title="Associated Hazards">

	<psdi:tablebody norowmsg="No associated hazards found." enablefilter="true">

		<psdi:columndefinition description="Hazard"			dataattribute="hazardid"	width="16%"/>
	    <psdi:columndefinition description="Description"	dataattribute="hazard.description" sortable="false"/>

	</psdi:tablebody>
	</psdi:table>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\app\precautn\main.jsp   -->