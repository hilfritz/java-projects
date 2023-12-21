<!-- begin jsp\common\wopms\pmloc.jsp. -->

<%--
*********************************************************************************************************
Name: pmloc.jsp

This is the include for the View Work Orders and PM's page, PM's tab for Location.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>
<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm3" method="post" action="viewwoandpms.jsp">

<!--  PM LOCATIONS Table -->

<psdi:grid id="ViewWOandPMsTableGridloc" vspacing="0"  border="true" form="mainForm3" left="17">
<br>
	<psdi:table id="ViewPM"
		mbosetid="pmviaroute_loc"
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

		<psdi:grid id="ViewWOandPMsbuttons" buttons="1" form="mainForm3" >
				<psdi:button text="OK" name="viewwopmok" default="true" />
		</psdi:grid>
		<br>
	</psdi:table>
</psdi:grid>
</form>

<!-- end jsp\common\wopms\pmloc.jsp -->