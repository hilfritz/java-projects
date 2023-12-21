<!-- begin jsp\app\safeplan\main.jsp.   -->
<%--
*********************************************************************************************************
Name: main.jsp

Safety Plan's Main Form.
This page is used to

Copyright 2000 PSDI and MRO.com, Inc.
*********************************************************************************************************
--%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.safeplan.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<%--  set, rec, query, bookmarks, tempforkey, & prefs beans --%>
<psdi:standardappsets mboname="SAFETYPLAN"  actionclass="psdi.jsp.app.safeplan.Actions" />

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<html>

<head>
<title>MAXIMO - Safety Plans - Safety Plan</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<!-- Include navbar here -->
<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>

<form name="mainForm" method="post" action="main.jsp">

<psdi:grid id="grid1" colwidths="155,100,170,555" form="mainForm" border="true" left="15" vspacing="-10">
		<psdi:textinput label="Safety Plan:"				gridrow="1" gridcol="2"		mbosetid="rec"		mboattribute="safetyplanid"		displaytype="DEFAULT"/>
		<psdi:textinput title="Safety Plan Description:"	      gridrow="1" gridcol="3"		mbosetid="rec"		mboattribute="description"		displaytype="DESCRIPTION"		lookup="longdesc"/>
		<psdi:textinput label="Modified By:"				gridrow="2" gridcol="2"		mbosetid="rec"		mboattribute="changeby"			displaytype="DEFAULT"	/>
		<psdi:textinput label="Modified Date:"				gridrow="2" gridcol="4"		mbosetid="rec"		mboattribute="changedate"		displaytype="DATETIME"		lookup="datelookup"	/>
</psdi:grid>

<psdi:table id="assets_table"
	mbosetid="Plans"
	parentmbo="rec"
	relationship="CHILDSPWORKASSET"
	scope="sacontext"
	form="mainForm"
	rowsperpage="13"
	title="Work Assets"
	tabletype="editable">

	<psdi:tablebody norowmsg="No work assets found."  enablefilter="true">
   		<psdi:columndefinition description="Location" 		 dataattribute="worklocation"/>
            <psdi:columndefinition description="Equipment" 		 dataattribute="workequipment"/>
		<psdi:columndefinition description="Description" 	 dataattribute="assetdescription"  	width="70%"	sortable="n"/>
	</psdi:tablebody>

	<psdi:grid id="Tblbuttons1" buttons="1">
		<psdi:tablebutton text="New Row" buttontype="new"/>
	</psdi:grid>

	<psdi:tabledetails>
	<psdi:grid id="grid3" colwidths="150,130,200,500" form="mainForm" gridpadding="10" border="true">
			<psdi:textinput label="Location:"					gridrow="1" gridcol="2" 			mbosetid="Plans"		mboattribute="worklocation"			displaytype="DEFAULT"	menutype="EQLOC"  applink="location" lookup="locations"	 defaultfocus="true"/>
			<psdi:textinput title="Loc / Eq Description:"			gridrow="1" gridcol="3" 			mbosetid="Plans"  		mboattribute="assetdescription"		displaytype="DESCRIPTION" readonly="true" />
                  <psdi:textinput label="Equipment:"					gridrow="2" gridcol="2" 			mbosetid="Plans"		mboattribute="workequipment"		displaytype="DEFAULT"	menutype="EQLOC"  applink="equipmnt" lookup="equipment" applinkkey="EQNUM"/>
		<psdi:grid id="TblButtons2" top="50" buttons="3" form="mainForm">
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

<!-- end jsp\app\safeplan\main.jsp.   -->