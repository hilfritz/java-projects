<!-- begin jsp\app\buyer\chargeinfo.jsp. -->
<%--
*********************************************************************************************************
Name: chargeinfo.jsp

This page is the charge information step in the create requisition wizard

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.util.* , psdi.mbo.* , psdi.util.* , psdi.jsp.app.inbox.* "%>

<%@ include file="../../common/system/header.jsp" %>
<%@ include file="getbeans.jsp" %>


<psdi:grid id="cinfo_grid1" border="true" colwidths="980" left="15" vspacing="0" gridpadding="10">

	<psdi:grid id="cinfo_grid2" colwidths="110,120,270,185,150,50" height="200" gridpadding="10" form="mainForm" border="false">

		<psdi:textinput label="GL Account:"		gridrow="1" gridcol="2"	mboattribute="gldebitacct" 		mbosetid="req"	lookup="glnavigator"	displaytype="GLACCOUNT"/>
		<psdi:textinput label="Work Order:"		gridrow="2" gridcol="2"	mboattribute="wonum" 			mbosetid="req"	lookup="workorderistask" menutype="normal"  applink="wotrack" />
		<psdi:textinput title="Workorder Description"	gridrow="2" gridcol="3"	mboattribute="workorder.description"	mbosetid="req"	readonly="true"	lookup="longdesc"	displaytype="DESCRIPTION"/>
		<psdi:textinput label="Location:"		gridrow="3" gridcol="2"	mboattribute="location" 		mbosetid="req"	lookup="locations" menutype="eqloc"	applink="location"  />
		<psdi:textinput title="Location Description"	gridrow="3" gridcol="3"	mboattribute="locations.description"	mbosetid="req"	readonly="true"	lookup="longdesc"	displaytype="DESCRIPTION"/>
		<psdi:textinput label="Equipment:"		gridrow="4" gridcol="2"	mboattribute="eqnum"			mbosetid="req"	lookup="equipment" menutype="eqloc"	applink="equipmnt"  />
		<psdi:textinput title="Equipment Description"	gridrow="4" gridcol="3"	mboattribute="equipment.description"	mbosetid="req"	readonly="true"	lookup="longdesc"	displaytype="DESCRIPTION"/>
		<psdi:combobox	label="PCard Type:"		gridrow="1" gridcol="5"	mboattribute="pcardtype" 		mbosetid="req" width="155"/>
		<psdi:textinput label="PCard #:"		gridrow="2" gridcol="5"	mboattribute="pcardnum" 			mbosetid="req"	displaytype="DESCRIPTION"/>
		<psdi:textinput label="PCard Verification:"	gridrow="3" gridcol="5"	mboattribute="pcardverification" 	mbosetid="req"	displaytype="DESCRIPTION"/>
		<psdi:textinput label="PCard Expiration Date:"	gridrow="4" gridcol="5"	mboattribute="pcardexpdate" 		mbosetid="req"/>
	</psdi:grid>

	<psdi:grid id="cinfo_buttongrid" buttonwidth="125,125,125,80" form="mainForm">
		<psdi:button 	text="Previous Step" 	name="wizardprev" image="../../images/btn_calendar_previous.gif"/>
		<psdi:button 	text="Next Step" 		name="wizardnext" image="../../images/btn_calendar_next.gif"	default="true"/>
		<psdi:button 	text="Save as Draft"		 		name="savedraft"/>
		<psdi:button 	text="Cancel" 			name="cancel"/>
	</psdi:grid>


</psdi:grid>

<!-- end jsp\app\buyer\chargeinfo.jsp. -->