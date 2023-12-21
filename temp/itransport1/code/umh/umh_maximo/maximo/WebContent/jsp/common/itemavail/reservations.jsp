<!-- begin jsp\common\reservations.jsp.   -->
<%--
*********************************************************************************************************
Name: reservations.jsp

Move Modify Equipment.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm" method="post" action="viewitemavailability.jsp?tabletab=reservations" >



<psdi:grid id="grid3" left="17" border="true" colwidths="980" vspacing="-19">

			<psdi:table id="reservations_table"
				mbosetid="reservations"
				scope="sacontext"
				rowsperpage="18"
				startrow="0"
				tabletype="dataonly"
				form="mainForm"
				width="962"
				vspacing="10">

				<psdi:tablebody norowmsg="No reservations found."		enablefilter="open">
                              <psdi:columntextinput description="Request #" mboattribute="requestnum" displaytype="DEFAULT" readonly="true" sortable="true"/>
                              <psdi:columntextinput description="Work Order" mboattribute="wonum" displaytype="DEFAULT" readonly="true" sortable="true"/>
                              <psdi:columntextinput description="Qty Reserved" mboattribute="reservedqty" displaytype="DEFAULT" readonly="true" sortable="true"/>
                              <psdi:columntextinput description="Storeroom" mboattribute="location" displaytype="DEFAULT" readonly="true" sortable="true"/>
                              <psdi:columntextinput description="Actual Quantity" mboattribute="actualqty" displaytype="DEFAULT" readonly="true" sortable="true"/>
				</psdi:tablebody>

			</psdi:table>

		<psdi:grid id="grid5" buttons="1" form="mainForm">
			<psdi:button text="OK" name="ok" default="true" />
		</psdi:grid>

</psdi:grid>

</form>
<!-- end jsp\common\reservations.jsp.   -->
