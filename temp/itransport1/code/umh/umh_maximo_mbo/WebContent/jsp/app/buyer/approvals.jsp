<!-- begin jsp\app\buyer\approvals.jsp-->

<%--
*************************************************************************************
Name	:	approvals.jsp

This page is an include to view the desktop req status history info.

Copyright 2000 PSDI and MRO.COM
*************************************************************************************
--%>
<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp"
	import= "psdi.jsp.beans.* , psdi.jsp.common.* , psdi.jsp.util.* , psdi.mbo.* , psdi.app.mr.*, psdi.workflow.*, psdi.util.* , psdi.jsp.app.inbox.* " %>

<%@ include file="../../common/system/header.jsp" %>

<%@ include file="getbeans.jsp" %>

<psdi:usembosetbean id="wfassignees" parentmbo="req" relationship="NONE" classname="psdi.jsp.beans.AssigneesWFMboSetBean"/>

<psdi:grid id="historydiv2" border="true"  vspacing="0" left="17">

	<psdi:grid id="grid2" border="true" height="42" colwidths="100,100,280,120,360" gridpadding="10">
		<psdi:label	text="Requisition:"		gridrow="1" gridcol="1" />
		<psdi:value 					gridrow="1" gridcol="2"	mboattribute="mrnum"		mbosetid="req" />
		<psdi:value 					gridrow="1" gridcol="3"	mboattribute="description"	mbosetid="req" />
		<psdi:label text="Status:"		gridrow="1" gridcol="4" />
		<psdi:value 					gridrow="1" gridcol="5"	mboattribute="status" 		mbosetid="req" />
	</psdi:grid>

	<br>
	<br>

	<psdi:wfdiagram beanid="req" />

	<br>
	<br>

	<psdi:table
		id="assignees"
		mbosetid="wfassignees"
		rowsperpage="10"
		title="Current Assignees"
		width="960"
		left="8"
		form="mainForm">

		<psdi:tablebody norowmsg="There are no current assignees.">
			<psdi:columndefinition description="Assign Code" dataattribute="ASSIGNCODE" width="100"/>
			<psdi:columndefinition description="Name" dataattribute="labor.name" width="400"/>
			<psdi:columndefinition description="Description" dataattribute="description" width="460"/>
		</psdi:tablebody>

	</psdi:table>

	<br>
	<psdi:grid id="buttongrid1" buttons="1" buttonwidth="100" form="mainForm">
		<psdi:button 	text="Cancel" 	name="cancel"	default="true"/>
	</psdi:grid>
</psdi:grid>




<!-- end jsp\app\buyer\approvals.jsp-->




