<!-- begin jsp\app\inventor\reorderdialog.jsp. -->
<%--
*********************************************************************************************************
Name: reorderdialog.jsp


Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.inventor.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* , psdi.jsp.util.Util"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:usembosetbean id="virtualset" 	parentmbo="set" 	relationship="REORDERITEMS" actionset="true"	classname="psdi.jsp.app.inventor.ReorderBean"/>

<psdi:handlerequest classname="psdi.jsp.app.inventor.ReorderDialog" />


<html>

<head>
	<title>MAXIMO - Inventory - Reorder Items</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<%-- Menu Bar --%>
<psdi:dialogtitle title="Reorder Items" />

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post" action="reorderdialog.jsp">

	<psdi:grid id="grid2" colwidths="360,120,500" title="Reorder Range" titlealign="center" form="mainForm" left="15" vspacing="-10" border="true">
		<psdi:textinput label="Storeroom:"		   		gridrow="2" gridcol="2"	title="Storeroom Location"		mboattribute="storeloc"					mbosetid="virtualset"		displaytype="DEFAULT"					lookup="storeroom"	menutype="normal"	applink="storeroom"/>
		<psdi:textinput 								gridrow="2" gridcol="3"	title="Storeroom Description"	mboattribute="location.description"		mbosetid="virtualset"		displaytype="DESCRIPTION"	lookup="longdesc"  />
		<psdi:textinput label="Additional Lead Time in Days:"	   	gridrow="3" gridcol="2"	title="Allowance for Extra Lead Time In Days"						mboattribute="leadtime"								mbosetid="virtualset"		displaytype="DEFAULT"				/>
	</psdi:grid>

	<psdi:grid id="grid3" colwidths="440,100,200,240" title="Reorder Options" titlealign="center" form="mainForm" left="15" vspacing="-10" border="true">
		<psdi:checkbox	label="Ignore Reorder Point" 				gridrow="2" gridcol="2"	title="Ignore Reorder Point"										mboattribute="ignorepoint"  			mbosetid="virtualset"  />
		<psdi:checkbox	label="Reorder Direct Issue Items" 			gridrow="2" gridcol="4"	title="Reorder Direct Issue Items on all Work Orders"				mboattribute="directissue"  			mbosetid="virtualset"  />
		<psdi:checkbox	label="Consider Agreement Purchase Orders" 	gridrow="3" gridcol="2"	title="Consider Agreement Purchase Orders when creating PRs/POs"	mboattribute="agreementpo"  			mbosetid="virtualset"  />
		<psdi:checkbox	label="All Items In Storeroom" 				gridrow="3" gridcol="4"	title="Reorder All Items "		mboattribute="allitems"  				mbosetid="virtualset"  />
	</psdi:grid>

	<psdi:grid id="grid4" colwidths="280,100,200,400" title="Reorder Runtime Option" titlealign="center" form="mainForm" left="15" vspacing="-10" border="true">
		<psdi:checkbox	label="Run in background mode" 				gridrow="2" gridcol="2"	title="Run in the background" mboattribute="async"  	    mbosetid="virtualset"  />
		<psdi:textinput label="E-mail Address Notification:"			gridrow="2" gridcol="4"	title="Notify E-mail Address"  mboattribute="toemailaddr"	mbosetid="virtualset" displaytype="description" />


	<psdi:grid id="grid11" buttons="3" form="mainForm" buttonwidth="110,110,80"	top="40">
		<psdi:button text="Run Reorder" 	name="run" default="true" />
	 	<psdi:button text="Preview Reorder"	name="preview" />
	 	<psdi:button text="Cancel" 			name="cancel" />
	</psdi:grid>
</psdi:grid>

</form>
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\inventor\reorderdialog.jsp. -->