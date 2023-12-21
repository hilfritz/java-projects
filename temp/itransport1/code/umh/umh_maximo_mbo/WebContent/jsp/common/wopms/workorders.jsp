<!-- begin jsp\common\wopms\workorders.jsp. -->

<%--
*********************************************************************************************************
Name: workorders.jsp

This is the include for the View Work Orders and PM's page, Work Order tab.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>
<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm2" method="post" action="viewwoandpms.jsp">

<!--  Work Orders Table -->

<psdi:grid id="ViewWOandPMsTableGrid" vspacing="0"  border="true" form="mainForm2" left="17">
<br>
	<psdi:table id="ViewWO"
  		mbosetid="WO_mboSet"
		scope="sacontext"
		rowsperpage="20"
		form="mainForm2"
		tabletype="dataonly">

		<psdi:tablebody norowmsg="No work orders found." enablefilter="open">
			<psdi:columndefinition description="Work Order" dataattribute="displaywonum" sortable="false" showfilterfield="true"/>
			<psdi:columndefinition description="Task ID" dataattribute="displaytaskid" sortable="false" showfilterfield="true"/>
			<psdi:columndefinition description="Is Task?" dataattribute="istask"/>
			<psdi:columndefinition description="Description" dataattribute="description"  width="300"/>
			<psdi:columndefinition description="Location" dataattribute="location"/>
			<psdi:columndefinition description="Equipment" dataattribute="eqnum"/>
			<psdi:columndefinition description="Status" dataattribute="status" />
			<psdi:columndefinition description="Priority" dataattribute="wopriority" />
			<psdi:columndefinition description="Target Start Date" dataattribute="targstartdate" />
			<psdi:columndefinition description="History?" dataattribute="historyflag"/>
		</psdi:tablebody>

		<psdi:grid id="ViewWOandPMsbuttons" buttons="1" form="mainForm" >
			<psdi:button text="OK" name="viewwopmok" default="true" />
		</psdi:grid>
		<br>
	</psdi:table>
</psdi:grid>
</form>

<!-- end jsp\common\wopms\workorders.jsp -->