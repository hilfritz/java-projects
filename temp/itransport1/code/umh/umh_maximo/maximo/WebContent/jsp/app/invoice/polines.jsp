<!-- begin jsp\app\invoice\polines.jsp. -->

<%--
*********************************************************************************************************
Name: polines.jsp

This is the include for the copy lines dialog.

Copyright 2000 PSDI and MRO.com, Inc.
*********************************************************************************************************
--%>
<%@ include file="../../common/system/header.jsp" %>


<psdi:grid id="grid1" left="17" border="true" vspacing="-15">

	<psdi:table id="polinestable"
		mbosetid="polines"
		scope="sacontext"
		rowsperpage="200"
		tabletype="multiselect"
		form="mainForm"
		vspacing="10">
		
		<psdi:grid id="buttongrid1" buttons="2" form="mainForm" >
			<psdi:button text="OK" 				name="ok" />
			<psdi:button text="Cancel"			name="cancel" />
		</psdi:grid>

		<psdi:tablebody norowmsg="No PO lines found." enablefilter="open" pageselectall="true">
			<psdi:columndefinition description="PO" 				dataattribute="ponum" />
			<psdi:columndefinition description="PO Line" 			dataattribute="polinenum" />
			<psdi:columndefinition description="Description"		dataattribute="description" />
			<psdi:columndefinition description="Quantity"			dataattribute="orderqty" />
			<psdi:columndefinition description="Uninvoiced Qty"		dataattribute="uninvoicedquantity" showfilterfield="true" sortable="false"/>
			<psdi:columndefinition description="Line Cost"			dataattribute="linecost" />
			<psdi:columndefinition description="Uninvoiced Cost"	dataattribute="uninvoicedcost" sortable="false"/>
		</psdi:tablebody>

	<psdi:grid id="buttongrid2" buttons="2" form="mainForm">
			<psdi:button text="OK" name="ok" default="true" />
			<psdi:button text="Cancel" name="cancel" />
	</psdi:grid>

</psdi:table>
<br>
</psdi:grid>

<!-- end jsp\app\invoice\polines.jsp. -->
