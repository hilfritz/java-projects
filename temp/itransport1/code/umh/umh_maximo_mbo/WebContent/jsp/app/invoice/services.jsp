<!-- begin jsp\app\invoice\services.jsp. -->

<%--
*********************************************************************************************************
Name: services.jsp

This is the include for the copy lines dialog.

Copyright 2000 PSDI and MRO.com, Inc.
*********************************************************************************************************
--%>
<%@ include file="../../common/system/header.jsp" %>


<psdi:grid id="grid4" left="17" vspacing="0" border="true" vspacing="-15">

	<psdi:table id="servicestable"
		mbosetid="services"
		scope="sacontext"
		rowsperpage="200"
		tabletype="multiselect"
		form="mainForm"
		vspacing="10">
		
		<psdi:grid id="buttongrid1" buttons="2" form="mainForm" >
			<psdi:button text="OK" 				name="ok" />
			<psdi:button text="Cancel"			name="cancel" />
		</psdi:grid>


		<psdi:tablebody norowmsg="No service receipts found." enablefilter="open" pageselectall="true">
			<psdi:columndefinition description="Description"		dataattribute="description" />
			<psdi:columndefinition description="Quantity"			dataattribute="quantity" />
			<psdi:columndefinition description="Uninvoiced Qty"		dataattribute="uninvoicedquantity" showfilterfield="true" sortable="false"/>
			<psdi:columndefinition description="Unit Cost"			dataattribute="currencyunitcost" sortable="false" />
			<psdi:columndefinition description="Line Cost"			dataattribute="currencylinecost" />
			<psdi:columndefinition description="Uninvoiced Cost"	dataattribute="uninvoicedcost" sortable="false"  />
			<psdi:columndefinition description="PO" 				dataattribute="ponum" />
			<psdi:columndefinition description="PO Line"			dataattribute="polinenum" />
		</psdi:tablebody>

	<psdi:grid id="buttongrid2" buttons="2" form="mainForm" >
			<psdi:button text="OK" name="ok" default="true" />
			<psdi:button text="Cancel" name="cancel" />
	</psdi:grid>
</psdi:table>
<br>
</psdi:grid>

<!-- end jsp\app\invoice\services.jsp. -->
