<!-- begin jsp\app\inventor\applyias.jsp. -->
<%--
*********************************************************************************************************
Name: applyias.jsp


Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.inventor.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* , psdi.jsp.util.Util"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:usembosetbean id="virtualset" 	parentmbo="rec" 	relationship="INVADJUSTMENT" actionset="true"	classname="psdi.jsp.app.inventor.ReconcileBalance"/>

<psdi:handlerequest classname="psdi.jsp.common.ActionPageHandler" />

<html>
<head>
	<title>MAXIMO - Inventory - Reconcile Balances</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
<body>

<%-- Menu Bar --%>
<psdi:dialogtitle title="Reconcile Balances" />

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post" action="reconcilebalances.jsp">

<psdi:helpgrid id="help" cssclass="helpgrid">
	<table width="100%" align="center">
		<tr>
			<td width="3%" valign="top">
			<IMG border="0" SRC="../../images/icon_details.gif">
			</td>
			<td class="help">
			<li>Select a different GL control account or GL shrinkage Account if required.</li>
			<li>To reconcile the balance for the item in the displayed storeroom, click <b>OK</b></li>
			</td>
		</tr>
	</table>
</psdi:helpgrid>

<psdi:grid id="grid1"  border="true"  left="15" vspacing="10">
	<psdi:grid id="grid2" colwidths="270,150,150,150" form="mainForm" >
		<psdi:textinput label="Item:"				gridrow="1" gridcol="2"	title="Item"					mboattribute="itemnum"				  		mbosetid="rec"	displaytype="DEFAULT"				readonly="true"/>
		<psdi:textinput 						gridrow="1" gridcol="3"	title="Item Description"		mboattribute="item.description"	 			mbosetid="rec"	displaytype="DESCRIPTION"	lookup="longdesc"  readonly="true" longdescreadonly="true"/>

		<psdi:textinput label="Storeroom:"			gridrow="2" gridcol="2"	mboattribute="location"			title="Storeroom"				mbosetid="virtualset"	displaytype="DEFAULT"		/>
		<psdi:textinput label="Control GL Account:"		gridrow="3" gridcol="2"	mboattribute="controlacc"		title="Control Account"			mbosetid="virtualset"	displaytype="GLACCOUNT"	 lookup="glnavigator" defaultfocus="true"	/>
		<psdi:textinput label="Shrinkage GL Account:"	gridrow="4" gridcol="2"	mboattribute="shrinkageacc"		title="Shrinkage GL Account"	mbosetid="virtualset"	displaytype="GLACCOUNT"	 lookup="glnavigator" />
	</psdi:grid>

	<psdi:grid id="grid4" buttons="2" form="mainForm">
		<psdi:button text="OK" 		name="ok" default="true" clickmessage="Balances have been reconciled for current record."/>
	 	<psdi:button text="Cancel" 	name="cancel" />
	</psdi:grid>
</psdi:grid>
</form>
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\inventor\applyias.jsp. -->