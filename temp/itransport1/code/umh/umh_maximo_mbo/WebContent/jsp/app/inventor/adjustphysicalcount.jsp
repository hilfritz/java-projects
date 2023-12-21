<!-- begin jsp\app\inventor\adjustphysicalcount.jsp. -->
<%--
*********************************************************************************************************
Name: adjustphysicalcount.jsp


Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.inventor.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* , psdi.jsp.util.Util"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:usembosetbean id="virtualset" 	parentmbo="rec" 	relationship="INVADJUSTMENT" actionset="true"	classname="psdi.jsp.app.inventor.PhysCntRec"/>

<psdi:handlerequest classname="psdi.jsp.app.inventor.PhysCntHandler" />

<html>
<head>
	<title>MAXIMO - Inventory - Physical Count Adjustment</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
<body>

<%-- Menu Bar --%>
<psdi:dialogtitle title="Physical Count Adjustment" />

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post" action="adjustphysicalcount.jsp">
<psdi:grid id="grid1"  border="true" left="15" vspacing="-10">
	<psdi:grid id="grid2" colwidths="200,150,160,150,100,150" gridpadding="1" form="mainForm" left="14">
		<psdi:textinput label="Bin:"						gridrow="1" gridcol="2"	mboattribute="binnum"		  title="Bin"					mbosetid="virtualset"	displaytype="DEFAULT"   readonly="true"/>

		<psdi:textinput label="Lot:"						gridrow="1" gridcol="4"	mboattribute="lotnum"		  title="Lot"					mbosetid="virtualset"	displaytype="DEFAULT"   readonly="true"/>

		<psdi:textinput label="Current Physical Count:"	 	gridrow="2" gridcol="2"	mboattribute="oldphyscnt"  		title="Physical Count"		mbosetid="virtualset"  	displaytype="DEFAULT"   />

		<psdi:textinput label="New Physical Count:"			gridrow="2" gridcol="4"	mboattribute="quantity"  		title="New Physical Count"	mbosetid="virtualset"	displaytype="DEFAULT"   defaultfocus="true"/>

		<psdi:textinput label="Count Date:"					gridrow="2" gridcol="6"	mboattribute="adjustmentdate"  	title="Count Date"			mbosetid="virtualset"	displaytype="DATETIME"   lookup="datelookup"/>

	</psdi:grid>

	<psdi:grid id="grid3" buttons="2" form="mainForm">
		<psdi:button text="OK" 		name="ok" default="true" clickmessage="Physical Count has been adjusted."/>
	 	<psdi:button text="Cancel" 	name="cancel" />
	</psdi:grid>
</psdi:grid>

</form>
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\inventor\adjustphysicalcount.jsp. -->