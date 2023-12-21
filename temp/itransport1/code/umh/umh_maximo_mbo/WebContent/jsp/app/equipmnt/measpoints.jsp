<!-- begin jsp\app\equipmnt\measpoints.jsp.   -->
<%--
*********************************************************************************************************
Name: measpoints.jsp

Equipment Measurement Points Form.
This page is used to show equipment Measurement.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.equipmnt.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<html>

<head>
<title>MAXIMO - Equipment - Measurement</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>

<form name="mainForm" method="post" action="measpoints.jsp?delayedValidation=mainForm">

	<!--Main Meters Section-->

<psdi:grid id="grid1" colwidths="140,110,730" border="true"  form="mainForm" left="15" vspacing="-10">
	<psdi:textinput label="Equipment:"		gridrow="1" gridcol="2"			title="Equipment"					mbosetid="rec"	mboattribute="eqnum"			displaytype="DEFAULT"		/>
	<psdi:textinput 						gridrow="1" gridcol="3"			title="Equipment Description"		mbosetid="rec"	mboattribute="description"		displaytype="DESCRIPTION"	lookup="longdesc"  />
</psdi:grid>

<psdi:table id="meas_table"
	mbosetid="meas"
	parentmbo="rec"
	relationship="MEASUREPOINT"
	rowsperpage="6"
	title="Measurement Points"
	form="mainForm"
	tabletype="EDITABLE">
	<psdi:tablebody norowmsg="No measurement points found."		noactioncolumn="true"	enablefilter="true">
		<psdi:columndefinition description="Point" 				dataattribute="pointnum"/>
		<psdi:columndefinition description="Description" 			dataattribute="description"/>
		<psdi:columndefinition description="Lower Action Limit" 		dataattribute="loweraction"/>
		<psdi:columndefinition description="Lower Warning Limit" 		dataattribute="lowerwarning"/>
		<psdi:columndefinition description="Upper Action Limit"		dataattribute="upperaction"/>
		<psdi:columndefinition description="Upper Warning Limit" 		dataattribute="upperwarning"/>
		<psdi:columndefinition description="Last Reading" 			dataattribute="measurementrecent.measurementvalue" 	   	sortable="false"/>
		<psdi:columndefinition description="Last Reading Date" 		dataattribute="measurementrecent.measuredate"			sortable="false"/>
	</psdi:tablebody>
	<psdi:tabledetails >
	  	<psdi:grid id="grid2" colwidths="980" form="mainForm"  gridpadding="15"	border="true">
	  		<psdi:grid id="grid3" colwidths="140,110,300,410" form="mainForm"  	>
				<psdi:textinput label="Point:"			gridrow="1" gridcol="2" 	mbosetid="meas"		mboattribute="pointnum"		displaytype="DEFAULT"		applink="cond"		menutype="NORMAL"		defaultfocus="true" applinkquery="pointnum"/>
				<psdi:textinput title="Point Description:"	gridrow="1" gridcol="3"  	mbosetid="meas"		mboattribute="description"	displaytype="DESCRIPTION"	readonly="true"/>
			</psdi:grid>
			<psdi:grid id="grid4" colwidths="140,100,140,100,140,100,140,100" form="mainForm"  	>
			  	<psdi:textinput label="Lower Action Limit:"	gridrow="1" gridcol="2" 	mbosetid="meas"  	mboattribute="loweraction"				displaytype="DEFAULT"		readonly="true"/>
			  	<psdi:textinput label="Lower Warning Limit:"	gridrow="1" gridcol="4" 	mbosetid="meas"		mboattribute="lowerwarning"				displaytype="DEFAULT"		readonly="true"/>
			  	<psdi:textinput label="Upper Action Limit:"	gridrow="1" gridcol="6" 	mbosetid="meas"		mboattribute="upperaction"				displaytype="DEFAULT"		readonly="true"/>
			  	<psdi:textinput label="Upper Warning Limit:"	gridrow="1" gridcol="8" 	mbosetid="meas"		mboattribute="upperwarning"				displaytype="DEFAULT"		readonly="true"/>
			  	<psdi:textinput label="Last Reading:"		gridrow="2" gridcol="2" 	mbosetid="meas"  	mboattribute="measurementrecent.measurementvalue"	displaytype="DEFAULT"		readonly="true"/>
			  	<psdi:textinput label="Last Reading Date:"	gridrow="2" gridcol="4" 	mbosetid="meas"		mboattribute="measurementrecent.measuredate"		displaytype="DATETIME"	lookup="datelookup"/>
			  	<psdi:textinput label="Point Name:"		gridrow="2" gridcol="6" 	mbosetid="meas"		mboattribute="pointname"				displaytype="DEFAULT"		readonly="true"/>
  			</psdi:grid>
			<psdi:grid id="TblButtons2"   buttons="1" >
				<psdi:tablebutton text="Done" buttontype="close"/>
			</psdi:grid>
		</psdi:grid>
	 </psdi:tabledetails>
</psdi:table>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!--end jsp\app\equipmnt\measpoints.jsp  -->

