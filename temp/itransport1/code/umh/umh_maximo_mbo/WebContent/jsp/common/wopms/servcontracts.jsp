<!-- begin jsp\common\wopms\servcontracts.jsp. -->

<%--
*********************************************************************************************************
Name: servcontracts.jsp

This is the include for the View Work Orders and PM's page, Service Contracts tab.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>
<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm5" method="post" action="viewwoandpms.jsp">

<!--  PM LOCATIONS Table -->

<psdi:grid id="ViewWOandPMsTableGridContract" vspacing="0"  border="true" form="mainForm5" left="17">
<br>
	<psdi:table id="services_table"
		mbosetid="serv_contract"
		rowsperpage="20"
		form="mainForm5"
		tabletype="dataonly">

		<psdi:tablebody norowmsg="No service contracts found." enablefilter="open">

			<psdi:columndefinition description="Contract" 	 dataattribute="contract" width="150"/>
			<psdi:columndefinition description="Description" dataattribute="description" sortable="false"/>

		</psdi:tablebody>

	<psdi:grid id="ViewWOandPMsbuttons" buttons="1" form="mainForm5" >
		<psdi:button text="OK" name="viewwopmok" default="true" />
	</psdi:grid>
	<br>
	</psdi:table>

</psdi:grid>
</form>

<!-- end jsp\common\wopms\servcontracts.jsp -->