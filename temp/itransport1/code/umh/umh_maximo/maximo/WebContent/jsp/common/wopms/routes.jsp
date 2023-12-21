<!-- begin jsp\common\wopms\routes.jsp. -->

<%--
*********************************************************************************************************
Name: routes.jsp

This is the include for the View Work Orders and PM's page, Routes tab.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>
<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm4" method="post" action="viewwoandpms.jsp">

<!--  Routes Table -->

<psdi:grid id="ViewWOandPMsTableGridroute" vspacing="0"  border="true" form="mainForm4" left="17">
<br>
	<psdi:table id="ViewRoutes"
		mbosetid="Routes_mboSet"
		rowsperpage="20"
		form="mainForm4"
		width="960"
		tabletype="dataonly">

		<psdi:tablebody norowmsg="No routes found." enablefilter="open">
              <psdi:columndefinition description="Route" dataattribute="route" width="150" />
              <psdi:columndefinition description="Description" dataattribute="routes.description" sortable="false"/>
	          <psdi:columndefinition description="Route Stop Description" dataattribute="description" />
	          <psdi:columndefinition description="Job Plan" dataattribute="jpnum" />
		</psdi:tablebody>

		<psdi:grid id="ViewWOandPMsbuttons" buttons="1" form="mainForm4" >
				<psdi:button text="OK" name="viewwopmok" default="true" />
		</psdi:grid>
		<br>
	</psdi:table>

</psdi:grid>

</form>

<!-- end jsp\common\wopms\routes.jsp -->