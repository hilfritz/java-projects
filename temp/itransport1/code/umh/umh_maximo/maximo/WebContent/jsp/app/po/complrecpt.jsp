<!-- begin jsp\app\po\complrecpt.jsp. -->
<%--
*********************************************************************************************************
Name: complrecpt.jsp


This page is used to  complete receipts for a poline. This is an action  in the PO app.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>



<%@ page buffer="256kb" autoFlush="true" errorPage="../../common/system/error.jsp"
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>


<%-- copyias  bean --%>
<psdi:usembosetbean scope="sacontext" id="virtualset" parentmbo="rec" relationship="COMPPOLINE" actionset="true" />
<psdi:usembosetbean scope="sacontext" id="polineset" parentmbo="rec" relationship="POLINE" actionset="true" />

<psdi:handlerequest classname="psdi.jsp.app.po.CompleteReceiptsHandler" />

<html>
<head>
<title>MAXIMO - Purchase Orders - Complete Receipts </title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<psdi:dialogtitle title="Complete Receipts" />

<%@ include file="../../common/system/menubar.jsp" %>
<br>
<%@ include file="../../common/lookup/searchselectallhelp.jsp" %>

<form name="mainForm" method="post" action="complrecpt.jsp">
	 <psdi:table id="virtualset1"
		mbosetid="virtualset"
		tabletype="multiselect"
		form="mainForm"
		rowsperpage="200">
		
		<psdi:grid id="grid3" buttons="2" form="mainForm" >
			<psdi:button text="OK" 				name="ok" />
			<psdi:button text="Cancel"			name="cancel" />
		</psdi:grid>

		  <psdi:tablebody norowmsg="No PO lines found." pageselectall="true" enablefilter="open" >
				 <psdi:columndefinition description="PO Line" dataattribute="polinenum"/>
				 <psdi:columndefinition description="Item" dataattribute="itemnum"/>
				 <psdi:columndefinition description="Description" dataattribute="description"/>
				 <psdi:columndefinition description="Quantity Ordered" dataattribute="orderqty"/>
				 <psdi:columndefinition description="Quantity Received" dataattribute="receivedqty"/>
				 <psdi:columndefinition description="Unit Cost" dataattribute="unitcost"/>
				 <psdi:columndefinition description="Line Cost" dataattribute="linecost"/>
		  </psdi:tablebody>


		<psdi:grid id="grid5" buttons="2"   form="mainForm" >
			<psdi:button text="OK" 		name="ok" default="true" />
			<psdi:button text="Cancel" 	name="cancel" />
		</psdi:grid>
</psdi:table>

</form>

</body>

</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\po\complrecpt.jsp. -->