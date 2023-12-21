<!-- begin jsp\app\buyer\reqdesc.jsp. -->
<%--
*********************************************************************************************************
Name: reqdesc.jsp

This page is the requisition description step in the create requisition wizard

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.util.* , psdi.mbo.* , psdi.util.* , psdi.jsp.app.inbox.* "%>

<%@ include file="../../common/system/header.jsp" %>
<%@ include file="getbeans.jsp" %>



<psdi:grid id="desc_grid1" border="true" left="15" colwidths="980" vspacing="0" gridpadding="10">

	<psdi:grid id="desc_grid2" colwidths="150,120,150,200,200" height="100" gridpadding="10" form="mainForm" border="false">

		<psdi:textinput label="Requisition:"	gridrow="1" gridcol="2"	mboattribute="mrnum"		mbosetid="req" />
		<psdi:textinput title="Description"		gridrow="1" gridcol="3"	mboattribute="description"	mbosetid="req"		displaytype="DESCRIPTION"	lookup="longdesc"  defaultfocus="true"/>
		<psdi:textinput label="Date Needed:"	gridrow="2" gridcol="2"	mboattribute="requireddate" 	mbosetid="req"		displaytype="DATETIME"		lookup="datelookup"/>
		<psdi:textinput label="Requested By:"	gridrow="3" gridcol="2"	mboattribute="requestedby" 	mbosetid="req"		lookup="laboronly"/>
		<psdi:textinput label="Priority:"	gridrow="4" gridcol="2"	mboattribute="priority" 	mbosetid="req" displaytype="PRIORITYOP"/>

	</psdi:grid>


	<psdi:grid id="desc_buttongrid"  buttonwidth="125,125,80" form="mainForm">
		<psdi:button 	text="Next Step" 		name="wizardnext" image="../../images/btn_calendar_next.gif"	default="true"/>
		<psdi:button 	text="Save as Draft"			 	name="savedraft"/>
		<psdi:button 	text="Cancel" 			name="cancel"/>
	</psdi:grid>

</psdi:grid>


<!-- end jsp\app\buyer\reqdesc.jsp. -->
