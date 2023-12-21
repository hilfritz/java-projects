<!-- begin jsp\app\wotrack\alreadyreported.jsp.  -->

<%--
*************************************************************************************
Name:alreadyreported.jsp

This page will display a set of similar workorders that have been reported, and allow
the user to continue submitting the current request, or cancel it

Copyright 2000 MRO Software, Inc.
*************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.wotrack.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>

<%@ include file="../../common/system/header.jsp" %>


<psdi:usembosetbean scope="sacontext" id="dupWo" mboname="WORKORDER" classname="psdi.jsp.beans.MboSetBean" />

<psdi:handlerequest classname="ste.glide.jsp.app.wotrack.STEAlreadyRepHandler" />

<html>

<head>
	<title>Work Orders -  Problem Already Reported</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>


<psdi:dialogtitle title="Problem Already Reported" />

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post" action="alreadyreported.jsp">

<psdi:grid id="grid1" left="15" border="true">

		<br><br>

	<psdi:grid id="grid2" colwidths="660,290" form="mainForm" gridpadding="1" left="15" border="true">
		<psdi:label  style="promptleft" adjleft="15"	gridrow="1" gridcol="1" text="This problem code has already been reported on the following work orders for this location/equipment." adjtop="-5" />
		<psdi:label  style="promptleft" adjleft="15"	gridrow="2" gridcol="1" text="If you would like to save your current work order, click Continue." adjtop="-5"/>
		<psdi:label  style="promptleft" adjleft="15"	gridrow="3" gridcol="1" text=" Click Cancel to return; your work order will not be saved." adjtop="-5" />
	</psdi:grid>

	<br><br>

	<psdi:table id="duplicates"
		mbosetid="dupWo"
		scope="sacontext"
		rowsperpage="15"
		form="mainForm"
		title="Similar Work Requests Found">

		<psdi:tablebody norowmsg="No similar work requests found." enablefilter="true">
				<psdi:columndefinition description="Work Order" 		dataattribute="wonum" width="9%"/>
				<psdi:columndefinition description="Description" 		dataattribute="description" />
		   		<psdi:columndefinition description="Reported By" 		dataattribute="reportedby" />
				<psdi:columndefinition description="Work Order Status" 	dataattribute="status" />
				<psdi:columndefinition description="Supervisor" 		dataattribute="supervisor" />
				<psdi:columndefinition description="Lead Craft" 		dataattribute="leadcraft" />
				<psdi:columndefinition description="Equipment" 			dataattribute="eqnum" />
				<psdi:columndefinition description="Location" 			dataattribute="location" />
				<psdi:columndefinition description="Problem Code" 		dataattribute="failurecode" />
		</psdi:tablebody>


	</psdi:table>

	<br><br>

	<psdi:grid id="grid6" buttons="2" form="mainForm" left="0"  >
		<psdi:button text="Continue" name="continue" default="true" />
	 	<psdi:button text="Cancel" name="cancel" />
	</psdi:grid>

</psdi:grid>

</form>
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\wotrack\alreadyreported.jsp.  -->