<!-- begin jsp\app\inventor\reorderdirect.jsp. -->
<%--
*********************************************************************************************************
Name: reorderdirect.jsp


Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.inventor.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* , psdi.jsp.util.Util"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:usembosetbean id="virtualset" 	parentmbo="rec" 	relationship="REORDERITEMS" 	classname="psdi.jsp.app.inventor.ReorderBean"	actionset="true"/>

<psdi:handlerequest classname="psdi.jsp.app.inventor.ReorderDirect" />

<html>
<head>
	<title>MAXIMO - Inventory - Reorder Direct Issue Items</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
<body>

<%-- Menu Bar --%>
<psdi:dialogtitle title="Reorder Direct Issue Items" />

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post" action="reorderdirect.jsp">

	<psdi:grid id="grid1" colwidths="470,120,390" title="PR/PO Details" titlealign="center" form="mainForm" left="15" border="true"	vspacing="-10">
		<psdi:checkbox	label="Consider Agreement Purchase Orders" 	gridrow="2" gridcol="2"	title="Consider Agreement Purchase Orders when creating PRs/POs"	mboattribute="agreementpo"  			mbosetid="virtualset"  />
		<psdi:textinput label="Additional Lead Time in Days:"	   				gridrow="3" gridcol="2"	title="Allowance for Extra Lead Time In Days"						mboattribute="leadtime"								mbosetid="virtualset"		displaytype="DEFAULT"				/>
	</psdi:grid>


	<psdi:grid id="grid2" colwidths="470,120,390" title="Reorder Runtime Option" titlealign="center" form="mainForm" left="15" border="true"	vspacing="-10"	>
		<psdi:checkbox	label="Run in background mode" 				gridrow="2" gridcol="2"	title="Run in the background" mboattribute="async"  	    mbosetid="virtualset"  />
		<psdi:textinput label="E-mail Address Notification:"			gridrow="3" gridcol="2"	title="Notify E-mail Address"  mboattribute="toemailaddr"	mbosetid="virtualset" displaytype="description" />


	<psdi:grid id="grid3" buttons="3" form="mainForm" buttonwidth="110,110,80"	top="67">
		<psdi:button text="Run Reorder" 	name="run" default="true" />
		<psdi:button text="Preview Reorder"	name="preview" />
		<psdi:button text="Cancel" 			name="cancel" />
	</psdi:grid>
</psdi:grid>
</form>
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\inventor\reorderdirect.jsp. -->