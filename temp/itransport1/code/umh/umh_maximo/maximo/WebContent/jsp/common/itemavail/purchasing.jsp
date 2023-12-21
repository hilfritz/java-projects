<!-- begin jsp\common\purchasing.jsp.   -->
<%--
*********************************************************************************************************
Name: purchasing.jsp


Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm" method="post" action="viewitemavailability.jsp?tabletab=purchasing" >

<psdi:grid id="grid3" left="17" border="true" colwidths="980" vspacing="-19"	>

		<psdi:table id="purchasing_table"
			mbosetid="purchasing"
			scope="sacontext"
			rowsperpage="8"
			title="Purchase Orders"
			form="mainForm"
			tabletype="dataonly"
			width="962"
			vspacing="10">

			<psdi:tablebody norowmsg="No PO information found."		enablefilter="open">
                              <psdi:columntextinput description="PO" mboattribute="ponum" displaytype="DEFAULT" readonly="true" sortable="true"/>
                              <psdi:columntextinput description="Storeroom" mboattribute="storeloc" displaytype="DEFAULT" readonly="true" sortable="true"/>
                              <psdi:columncheckbox description="Internal?"  mboattribute="po.internal" readonly="true" sortable="false"/>
                              <psdi:columntextinput description="Status" mboattribute="po.status" displaytype="DEFAULT" readonly="true" sortable="false"/>
			            <psdi:columntextinput description="Currency" mboattribute="po.currencycode" displaytype="DEFAULT" readonly="true" sortable="false"/>
			            <psdi:columntextinput description="Order Price" mboattribute="unitcost" displaytype="DEFAULT" readonly="true" sortable="true"/>
                              <psdi:columntextinput description="Qty Ordered" mboattribute="orderqty" displaytype="DEFAULT" readonly="true" sortable="true"/>
                              <psdi:columntextinput description="Qty Received" mboattribute="receivedqty" displaytype="DEFAULT" readonly="true" sortable="true"/>
			</psdi:tablebody>

		</psdi:table>

		<psdi:table id="purchasing2_table"
			mbosetid="purchasing2"
			scope="sacontext"
			rowsperpage="8"
			title="Purchase Requisitions"
			form="mainForm"
			width="962"
			vspacing="20">

			<psdi:tablebody norowmsg="No PR information found."		enablefilter="true">
                              <psdi:columntextinput description="PR" mboattribute="prnum" displaytype="DEFAULT" readonly="true" sortable="true"/>
					<psdi:columndefinition description="Storeroom"	 			 	dataattribute="storeloc" 		sortable="true" />
                              <psdi:columncheckbox description="Internal?" mboattribute="pr.internal" readonly="true" sortable="false"/>
                              <psdi:columntextinput description="Status" mboattribute="pr.status" displaytype="DEFAULT" readonly="true" sortable="false"/>
                              <psdi:columntextinput description="Currency" mboattribute="pr.currencycode" displaytype="DEFAULT" readonly="true" sortable="false"/>
                              <psdi:columntextinput description="Order Price" mboattribute="unitcost" displaytype="DEFAULT" readonly="true" sortable="true"/>
                              <psdi:columntextinput description="Qty Ordered" mboattribute="orderqty" displaytype="DEFAULT" readonly="true" sortable="true"/>
			</psdi:tablebody>

		</psdi:table>


		<psdi:grid id="grid5" buttons="1" top="30"	form="mainForm">
			<psdi:button text="OK" name="ok" default="true" />
		</psdi:grid>

</psdi:grid>


</form>
<!-- end jsp\common\alllocations.jsp.   -->
