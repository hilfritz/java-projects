<!-- begin jsp\app\receipts\itemsreturn.jsp. -->
<%--
*********************************************************************************************************
Name: itemsreturn.jsp

Allows the selection of items for return.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="true" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.receipts.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>


<%--  Matrectrans bean --%>
<psdi:usembosetbean scope="sacontext" id="itemsreturn" parentmbo="rec" relationship="RETURNRECEIPTINPUT"	classname="psdi.jsp.beans.MboSetBean" />

<psdi:handlerequest classname="psdi.jsp.app.receipts.ItemsReturnHandler" />

<html>
<head>
<title>MAXIMO - Receiving - Select Items for Return</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<psdi:dialogtitle title="Select Items for Return" />

<%@ include file="../../common/system/menubar.jsp" %>
<br>
<%@ include file="../../common/lookup/searchselectallhelp.jsp" %>


<form name="mainForm" method="post" action="itemsreturn.jsp?">
<psdi:table id="itemsreturn_table"
	mbosetid="itemsreturn"
	scope="sacontext"
	form="mainForm"
	tabletype="multiselect"
	rowsperpage="200">
	
		<psdi:grid id="buttongrid2" buttons="2" form="mainForm" >
			<psdi:button text="OK" 				name="ok" />
			<psdi:button text="Cancel"			name="cancel" />
		</psdi:grid>

	
		<psdi:tablebody norowmsg="No items found." pageselectall="true">
			<psdi:columntextinput description="Item" 			 			mboattribute="itemnum" readonly="true" sortable="false" width="90"  size="12"/>
			<psdi:columntextinput description="Description" 			 	mboattribute="description" readonly="true" sortable="false" width="300"  size="100"/>
			<psdi:columntextinput description="Quantity Received" 			mboattribute="qtyrequested" readonly="true" sortable="false" width="90"  size="12"/>
			<psdi:columntextinput description="GL Debit Account" 			mboattribute="gldebitacct" readonly="true" sortable="false" width="90" size="10"/>
			<psdi:columntextinput description="Transaction Date" 			mboattribute="transdate" readonly="true" sortable="false" width="90"  size="12"/>
		</psdi:tablebody>

	<psdi:grid id="buttongrid1" buttons="2" form="mainForm">
		<psdi:button text="OK" name="ok" default="true"/>
		<psdi:button text="Cancel" name="cancel"/>
	</psdi:grid>
</psdi:table>
</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\app\receipts\itemsreturn.jsp -->