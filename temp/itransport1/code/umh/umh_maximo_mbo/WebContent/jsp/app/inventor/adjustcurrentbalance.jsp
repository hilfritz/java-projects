
<!-- begin jsp\app\inventor\adjustcurrentbalance.jsp. -->
<%--
*********************************************************************************************************
Name: adjustcurrentbalance.jsp


Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.inventor.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* , psdi.jsp.util.Util"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:usembosetbean id="virtualset" 	parentmbo="rec" 	relationship="INVADJUSTMENT" actionset="true"	classname="psdi.jsp.app.inventor.CurrentBalance"/>

<psdi:handlerequest classname="psdi.jsp.app.inventor.CurBalAdjHandler" />

<html>
<head>
	<title>MAXIMO - Inventory - Current Balance Adjustment</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
<body>

<%-- Menu Bar --%>
<psdi:dialogtitle title="Current Balance Adjustment" />

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post" action="adjustcurrentbalance.jsp">
<psdi:grid id="grid1"  border="true" left="15" vspacing="-10">
	<psdi:grid id="grid2" colwidths="180,150,160,150" form="mainForm" >
		<psdi:textinput label="Bin:"				gridrow="1" gridcol="2"	mboattribute="binnum"		  title="Bin"					mbosetid="virtualset"	displaytype="DEFAULT"   readonly="true"/>
		<psdi:textinput label="Lot:"				gridrow="1" gridcol="4"	mboattribute="lotnum"		  title="Lot"					mbosetid="virtualset"	displaytype="DEFAULT"   readonly="true"/>

		<psdi:textinput label="Current Balance:"	gridrow="2" gridcol="2"	mboattribute="oldcurbal"	  title="Current Balance"		mbosetid="virtualset"	displaytype="DEFAULT"		/>
		<psdi:textinput label="New Balance:"		gridrow="2" gridcol="4"	mboattribute="quantity"		  title="New Balance"			mbosetid="virtualset"	displaytype="DEFAULT"	defaultfocus="true"	/>

		<psdi:textinput label="Control Account:"  	gridrow="3" gridcol="2"	mboattribute="controlacc"  	  title="Control Account"		mbosetid="virtualset"	displaytype="GLACCOUNT" lookup="glnavigator"  />
		<psdi:textinput label="Shrinkage Account:" 	gridrow="3" gridcol="4"	mboattribute="shrinkageacc"   title="Shrinkage Account"		mbosetid="virtualset"	displaytype="GLACCOUNT" lookup="glnavigator"  />
	</psdi:grid>

	<psdi:grid id="grid3" buttons="2" form="mainForm">
		<psdi:button text="OK" name="ok" default="true" clickmessage="Current Balance has been adjusted."/>
	 	<psdi:button text="Cancel" name="cancel" />
	</psdi:grid>
</psdi:grid>
</form>
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\inventor\adjustcurrentbalance.jsp. -->