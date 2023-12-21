<!-- begin jsp\app\equipmnt/updavunits.jsp.   -->
<%--
*********************************************************************************************************
Name: updavunits.jsp

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>


<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.equipmnt.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:usembosetbean id="virtualset" 	parentmbo="rec" 	relationship="UPDATEAVGUNITS" actionset="true"/>

<psdi:handlerequest classname="psdi.jsp.common.ActionPageHandler" />

<html>

<head>
<title>MAXIMO - Equipment - Update Average Units Per Day</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<%-- Menu Bar --%>
<psdi:dialogtitle title="Update Average Units Per Day" />

<%@ include file="../../common/system/menubar.jsp" %>


<form name="mainForm" method="post" action="updavunits.jsp">

	<psdi:grid id="grid2" left="15" border="true"	vspacing="-10"	height="100">
		<psdi:grid id="grid5" buttons="2" form="mainForm" left="0" top="100"	colwidths="980">
			<psdi:button text="OK" name="ok" default="true" />
			<psdi:button text="Cancel" name="cancel" />
		</psdi:grid>
		
		<psdi:grid id="grid3" colwidths="200,200"  title="Meter 1"	form="mainForm" left="90"	top="5">
			<psdi:textinput label="Current Average Units/Day:" 	gridrow="2" gridcol="2" 	title="Current Average Units/Day"		mboattribute="AVGMETERUNIT" 			mbosetid="rec"			displaytype="DEFAULT"/>
			<psdi:textinput label="New Average Units/Day:"		gridrow="3" gridcol="2"	   	title="New Average Units/Day"		mboattribute="meter1avgnew" 			mbosetid="virtualset"	displaytype="DEFAULT"/>
		</psdi:grid>

		<psdi:grid id="grid4" colwidths="200,200"  title="Meter 2"	form="mainForm" left="520"	top="5">
			<psdi:textinput label="Current Average Units/Day:"		gridrow="2" gridcol="2" title="Current Average Units/Day 2"	mboattribute="AVGMETERUNIT2"	 	 	mbosetid="rec"			displaytype="DEFAULT"/>
			<psdi:textinput label="New Average Units/Day:" 			gridrow="3" gridcol="2"	title="New Average Units/Day 2"		mboattribute="meter2avgnew" 			mbosetid="virtualset"	displaytype="DEFAULT"/>
		</psdi:grid>

		

	</psdi:grid>

</form>
</body>
</html>
<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\app\equipmnt\updavunits.jsp.   -->