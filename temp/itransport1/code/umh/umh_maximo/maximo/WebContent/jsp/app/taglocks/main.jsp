<!-- begin jsp\app\taglocks\main.jsp.   -->
<%--
*********************************************************************************************************
Name: main.jsp

Lock Out / Tag Out Main Form.
This page is used to provide a list of the lock out / tag out.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.taglocks.* ,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<%--  set, rec, query, bookmarks, tempforkey beans --%>
<psdi:standardappsets mboname="TAGOUT" actionclass="psdi.jsp.app.taglocks.Actions"/>

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<html>
<head>
<title>MAXIMO - Lock Out / Tag Out - Lock Out / Tag Out</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<!-- navbar -->
<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>

<form name="mainForm" method="post" action="main.jsp">

		<psdi:grid id="grid2" colwidths="155,100,725" form="mainForm"	border="true" left="15" vspacing="-10">
			<!-- Row One -->
				<psdi:textinput label="Tag Out Procedure ID:"				gridrow="1" gridcol="2"		mbosetid="rec" 		mboattribute="tagoutid"				/>
				<psdi:textinput title="Tag Out Procedure Description:"	gridrow="1" gridcol="3"		mbosetid="rec"		mboattribute="description"				displaytype="DESCRIPTION"		lookup="longdesc"/>
			<!-- Row Two -->
				<psdi:textinput label="Equipment:"							gridrow="2" gridcol="2" 	mbosetid="rec" 		mboattribute="eqnum"												lookup="equipment"		  	menutype="eqloc" 	applink="equipmnt"	/>
				<psdi:textinput title="Equipment Description:"				gridrow="2" gridcol="3" 	mbosetid="rec"		mboattribute="equipment.description"	displaytype="DESCRIPTION"	longdescreadonly="true" readonly="true" lookup="longdesc"/>

			<!-- Row Three -->
				<psdi:textinput label="Location:"							gridrow="3" gridcol="2" 	mbosetid="rec" 		mboattribute="location"												lookup="locations" menutype="eqloc" 	applink="location" />
				<psdi:textinput title="Location Description:"				gridrow="3" gridcol="3" 	mbosetid="rec"		mboattribute="locations.description"	displaytype="DESCRIPTION"	longdescreadonly="true" readonly="true" lookup="longdesc"/>
			<!-- Row Four -->
				<psdi:textinput label="Required State:"						gridrow="4" gridcol="2"		mbosetid="rec" 		mboattribute="requiredstate"	 />
		</psdi:grid>

<!-- Associated Hazards Table -->

<psdi:table id="lockout_table"
	mbosetid="LOOper"
	parentmbo="rec"
	relationship="LOCKOUT"
	rowsperpage="6"
	form="mainForm"
	title="Lock Out Operations"
	tabletype="editable">

	<psdi:tablebody norowmsg="No lock out operations found." enablefilter="true">
		<psdi:columndefinition description="Equipment" 						dataattribute="eqnum" 				width="9%"/>
		<psdi:columndefinition description="Location"  						dataattribute="location" 			width="9%"/>
		<psdi:columndefinition description="Description"  					dataattribute="devicedescription" 	width="50%"/>
		<psdi:columndefinition description="Locking Device Required State"  dataattribute="requiredstate" 		width="16%"/>
		<psdi:columndefinition description="Apply Sequence"  				dataattribute="applyseq" 			width="8%" 		sortable="false"/>
		<psdi:columndefinition description="Remove Sequence"  				dataattribute="removeseq" 			width="8%" 		sortable="false"/>

	</psdi:tablebody>

	<psdi:grid id="buttongrid1" buttons="1">
		<psdi:tablebutton text="New Row" buttontype="new"/>
	</psdi:grid>

	<psdi:tabledetails>
		<psdi:grid id="grid3" colwidths="130,290,250,309" form="mainForm" left="15" gridpadding="10" border="true">
				  <psdi:textinput label="Equipment:"		gridrow="1" gridcol="2" 				mbosetid="LOOper"		mboattribute="eqnum"					lookup="equipment" menutype="EQLOC" applink="equipmnt" defaultfocus="true"/>
				  <psdi:textinput label="Location:"			gridrow="1" gridcol="4" 				mbosetid="LOOper"  		mboattribute="location"					lookup="locations" menutype="EQLOC" applink="location" />
				  <psdi:textinput label="Description:"		gridrow="2" gridcol="2" 				mbosetid="LOOper"		mboattribute="devicedescription"		displaytype="DESCRIPTION" />
				  <psdi:textinput label="Locking Device Required State:" gridrow="2" gridcol="4" 	mbosetid="LOOper"		mboattribute="requiredstate" />
				  <psdi:textinput label="Apply Sequence:"	gridrow="3" gridcol="2" 				mbosetid="LOOper"		mboattribute="applyseq"	 />
				  <psdi:textinput label="Remove Sequence:"	gridrow="3" gridcol="4" 				mbosetid="LOOper"		mboattribute="removeseq" />

			<psdi:grid id="buttongrid2" buttons="3" top="70" form="mainForm">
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
<!-- end jsp\app\taglocks\main.jsp.   -->
