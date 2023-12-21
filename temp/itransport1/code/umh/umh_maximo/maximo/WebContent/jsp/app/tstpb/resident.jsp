<!-- begin jsp\app\location\resident.jsp.   -->
<%--
*********************************************************************************************************
Name: main.jsp

Location Resident Form.


Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.location.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>


<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<html>

<head>
<title>MAXIMO - Locations - Equipment</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>


<form name="mainForm" method="post" action="resident.jsp?delayedValidation=mainForm">

	<!--Main Location Section-->
	<psdi:grid id="grid1" colwidths="102,100,778" form="mainForm" border="true" left="15" vspacing="-10">
			<psdi:textinput label="Location:"		gridrow="1" gridcol="2"		title="Location"				mboattribute="location"		mbosetid="rec"	displaytype="DEFAULT" />
			<psdi:textinput 						gridrow="1" gridcol="3"		title="Location Description"	mboattribute="description"	mbosetid="rec"	displaytype="DESCRIPTION"	lookup="longdesc"  />
	</psdi:grid>

	<psdi:table id="resident_table"
		mbosetid="resident"
		parentmbo="rec"
		relationship="EQUIPMENT"
		orderby="eqnum"
		scope="sacontext"
		rowsperpage="20"
		form="mainForm"
		title="Equipment"
		tabletype="editable">

		<psdi:tablebody norowmsg="No equipment found."	enablefilter="true">
			<psdi:columndefinition description="Equipment" 			dataattribute="eqnum" 		width="9%"/>
			<psdi:columndefinition description="Description" 	 	dataattribute="description"/>
			<psdi:columndefinition description="Belongs To" 		dataattribute="parent" 		width="10%"/>
			<psdi:columndefinition description="Item" 				dataattribute="itemnum" 	width="9%"/>
			<psdi:columndefinition description="Priority"			dataattribute="priority" 	width="9%"		showfilterfield="false"/>
			<psdi:columndefinition description="Up?" 				dataattribute="isrunning" 	width="7%"		showfilterfield="false"/>
			<psdi:columndefinition description="Calendar" 		 	dataattribute="calnum" 		width="9%"/>
		</psdi:tablebody>

		<psdi:tabledetails>
			<psdi:grid id="grid3" colwidths="116,110,345,225,184" form="mainForm"  border="true">
				<psdi:textinput label="Equipment:"					gridrow="1" gridcol="2" 	title="Equipment"					mbosetid="resident"		mboattribute="eqnum"								displaytype="DEFAULT"							lookup="equipment"			menutype="eqlochier"		defaultfocus="true"/>
				<psdi:textinput 									gridrow="1" gridcol="3" 	title="Equipment Description"		mbosetid="resident"  	mboattribute="description"							displaytype="DESCRIPTION"			lookup="longdesc"				longdescreadonly="true"		readonly="true"/>
				<psdi:textinput label="Belongs To:"					gridrow="2" gridcol="2"  	title="Belongs To"					mbosetid="resident"		mboattribute="parent"								displaytype="DEFAULT"							readonly="true"/>
				<psdi:textinput 									gridrow="2" gridcol="3" 	title="Description"					mbosetid="resident"  	mboattribute="parent.description"					displaytype="DESCRIPTION"				lookup="longdesc"				longdescreadonly="true"		readonly="true"/>

				<psdi:grid id="TblButtons3"  buttons="2" form="mainForm" top="50">
					<psdi:tablebutton text="OK" 		buttontype="close"/>
					<psdi:tablebutton text="Delete"		buttontype="delete"/>				
				</psdi:grid>
			</psdi:grid>
		</psdi:tabledetails>
	</psdi:table>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!--end jsp\app\location\resident.jsp  -->

