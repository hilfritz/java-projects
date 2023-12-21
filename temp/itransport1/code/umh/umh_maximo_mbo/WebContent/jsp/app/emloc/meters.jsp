<!-- begin jsp\app\equipmnt\meters.jsp.   -->
<%--
*********************************************************************************************************
Name: meters.jsp

Equipment Meters Form.

Copyright 2000 MRO.com, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.equipmnt.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />


<html>

<head>
<title>MAXIMO - Equipment - Meters</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>


<form name="mainForm" method="post" action="meters.jsp?delayedValidation=mainForm">

	<!--Main Meters Section-->
		<psdi:grid id="grid2" colwidths="150,110,719" form="mainForm" border="true" left="15" vspacing="-10">
			<psdi:textinput label="Equipment:"		gridrow="1" gridcol="2"		title="Equipment"		mboattribute="eqnum"		mbosetid="rec"	displaytype="DEFAULT"		 />
			<psdi:textinput 				gridrow="1" gridcol="3"		title="Equipment Description"	mboattribute="description"	mbosetid="rec"	displaytype="DESCRIPTION"	lookup="longdesc"  />
		</psdi:grid>

	<!-- Meter 1 Section-->
		<psdi:grid id="grid3"  colwidths="230,164" form="mainForm" title="Meter 1 Details"	height="161" top="134" left="15" border="true">
			<psdi:textinput label="Label:" 				gridrow="1" gridcol="2"		title="Meter 1 Label"				mbosetid="rec"	mboattribute="METERLABEL1"			displaytype="DEFAULT"	/>
			<psdi:textinput label="Units:"  			gridrow="2" gridcol="2" 	title="Meter 1 Units"				mbosetid="rec"	mboattribute="METERUNIT1" 			displaytype="DEFAULT"	/>
			<psdi:textinput label="Reading Weight %:" 		gridrow="3" gridcol="2" 	title="Reading Weight %"			mbosetid="rec"	mboattribute="METER1WEIGHTPRCNT"	displaytype="DEFAULT"	/>
			<psdi:checkbox label="Accept Rolldown from Parent?" 	gridrow="4" gridcol="2"   	title="Accept Rolldown from Parent"	mbosetid="rec"	mboattribute="INHERITMETER1CHANG"		/>
		</psdi:grid>

	<!-- Meter 2 Section-->
		 <psdi:grid id="grid4"   colwidths="135,152,135,165" form="mainForm" title="Meter 1 Reading" 	height="152"   top="134"	border="true"	left="407">
		 	<psdi:textinput label="New Reading Date:"  	gridrow="1" gridcol="2" 	title="New Reading Date"	mbosetid="rec"	displaytype="DATETIME"	mboattribute="NEWREADINGDATE" 	lookup="datelookup"	/>
		 	<psdi:checkbox  label="Rollover?"		gridrow="2" gridcol="2" 	title="Do Rollover for Meter 1"	mbosetid="rec"				mboattribute="DOROLLOVER1"		/>
		 	<psdi:textinput label="New Reading:" 		gridrow="3" gridcol="2"  	title="New Reading"		mbosetid="rec"	displaytype="DEFAULT"	mboattribute="NEWMETERREADING"						/>
		 	<psdi:textinput label="Reading Delta:"   	gridrow="4" gridcol="2" 	title="Reading Delta"		mbosetid="rec"	displaytype="DEFAULT"	mboattribute="READINGDELTA" 						/>
		 	<psdi:textinput label="Last Reading Date:" 	gridrow="1" gridcol="4" 	title="Last Reading Date"	mbosetid="rec"	displaytype="DATETIME"  mboattribute="READINGDATE"		lookup="datelookup"	/>
		 	<psdi:textinput label="Meter Rollover:" 	gridrow="2" gridcol="4" 	title="Meter 1 Rollover Value "	mbosetid="rec"	displaytype="DEFAULT"	mboattribute="ROLLOVER1" 	/>
			<psdi:textinput label="Avg. Units/Day:" 	gridrow="3" gridcol="4" 	title="Avg. Units/Day"		mbosetid="rec"	displaytype="DEFAULT"	mboattribute="AVGMETERUNIT" 						/>
			<psdi:textinput label="Last Reading:"  		gridrow="4" gridcol="4"		title="Last Reading"		mbosetid="rec"	displaytype="DEFAULT"  	mboattribute="METERREADING" 						/>

			<psdi:grid id="grid5" buttons="1"   form="mainForm" top="90">
				<psdi:button text="Adjust" name="adjust1" action="adjmeter&adjustmeter=adjust1"/>
	  		</psdi:grid>
		</psdi:grid>

	<!-- Meter 3 Section-->
 		<psdi:grid id="grid7" colwidths="230,164" form="mainForm"  title="Meter 2 Details"	border="true" left="15" height="161" top="294">
			<psdi:textinput label="Label:" 				gridrow="1" gridcol="2"		title="Meter 2 label"			mbosetid="rec"	mboattribute="METERLABEL2"			displaytype="DEFAULT"	/>
			<psdi:textinput label="Units:"  			gridrow="2" gridcol="2" 	title="Meter 2 Units"			mbosetid="rec"	mboattribute="METERUNIT2"			displaytype="DEFAULT"	/>
			<psdi:textinput label="Reading Weight %:" 		gridrow="3" gridcol="2" 	title="Reading Weight % 2"	mbosetid="rec"	mboattribute="METER2WEIGHTPRCNT"	displaytype="DEFAULT"	/>
			<psdi:checkbox  label="Accept Rolldown from Parent?"	gridrow="4" gridcol="2" 	title="Accept Rolldown from Parent 2"	mbosetid="rec"	mboattribute="INHERITMETER2CHANG"		/>
		</psdi:grid>

	<!-- Meter 4 Section-->
		<psdi:grid id="grid8"  colwidths="135,152,135,165" form="mainForm" title="Meter 2 Reading" border="true" height="151"	left="407"	top="294">
		 	<psdi:textinput label="New Reading Date:"  	gridrow="1" gridcol="2" 	title="New Reading Date 2"		mbosetid="rec"	displaytype="DATETIME"	  	mboattribute="NEWREADINGDATE2" 	lookup="datelookup"	/>
		 	<psdi:checkbox  label="Rollover?"		gridrow="2" gridcol="2" 	title="Do Rollover for Meter 2"	mbosetid="rec"								mboattribute="DOROLLOVER2"	/>
			<psdi:textinput label="New Reading:" 		gridrow="3" gridcol="2" 	title="New Reading 2"			mbosetid="rec"	displaytype="DEFAULT" 		mboattribute="NEWMETERREADING2"						/>
		 	<psdi:textinput label="Reading Delta:"   	gridrow="4" gridcol="2" 	title="Reading Delta 2"			mbosetid="rec"	displaytype="DEFAULT" 		mboattribute="READINGDELTA2"						/>
			<psdi:textinput label="Last Reading Date:" 	gridrow="1" gridcol="4" 	title="Last Reading Date 2"		mbosetid="rec"	displaytype="DATETIME"	  	mboattribute="READINGDATE2"	  	lookup="datelookup" />
	 		<psdi:textinput label="Meter Rollover:" 	gridrow="2" gridcol="4" 	title="Meter 2 Rollover Value"	mbosetid="rec"	displaytype="DEFAULT"		mboattribute="ROLLOVER2" 	/>
		 	<psdi:textinput label="Avg. Units/Day:"		gridrow="3" gridcol="4" 	title="Avg. Units/Day 2"		mbosetid="rec"	displaytype="DEFAULT" 		mboattribute="AVGMETERUNIT2" 						/>
			<psdi:textinput label="Last Reading:"  		gridrow="4" gridcol="4"		title="Last Reading 2"			mbosetid="rec"	displaytype="DEFAULT" 		mboattribute="METERREADING2"						/>

				<psdi:grid id="grid9" buttons="1"   top="90" 	form="mainForm" >
			 		<psdi:button text="Adjust" name="adjust2"  action="adjmeter&adjustmeter=adjust2"/>
				</psdi:grid>
		</psdi:grid>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!--end jsp\app\equipmnt\meters.jsp  -->

