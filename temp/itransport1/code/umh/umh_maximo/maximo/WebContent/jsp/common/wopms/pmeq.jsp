<!-- begin jsp\common\wopms\pmeq.jsp. -->

<%--
*********************************************************************************************************
Name: pmeq.jsp

This is the include for the View Work Orders and PM's page, PM's tab for Equipment.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>
<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm1" method="post" action="viewwoandpms.jsp">

<!--  Hazards Table -->

<psdi:grid id="ViewWOandPMsTableGrideq" vspacing="0" gridpadding="15" border="true" form="mainForm1" left="17">
<br>
	<psdi:table id="ViewPM"
		mbosetid="pmviaroute_eq"
		rowsperpage="20"
		form="mainForm1"
		width="960"
		tabletype="dataonly">

		<psdi:tablebody norowmsg="No PMs found.">
                  <psdi:columndefinition description="Preventive Maintenance" dataattribute="pmnum" sortable="false" width="230" />
                  <psdi:columndefinition description="Route" dataattribute="route" sortable="false" width="230" />
                  <psdi:columndefinition description="Job Plan" dataattribute="jpnum" sortable="false" width="230" />
                  <psdi:columndefinition description="Next Due Date" dataattribute="nextdate" sortable="false" width="230" />
		</psdi:tablebody>

		<psdi:grid id="ViewWOandPMsbuttons" buttons="1" form="mainForm1" >
				<psdi:button text="OK" name="viewwopmok" default="true" />
		</psdi:grid>
		<br>
	</psdi:table>
</psdi:grid>
</form>

<!-- end jsp\common\wopms\pmeq.jsp -->