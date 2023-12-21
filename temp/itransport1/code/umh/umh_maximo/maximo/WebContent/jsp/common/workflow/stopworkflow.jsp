<!-- Begin jsp/common.workflow/stopworkflow.jsp -->

<%--
*************************************************************************************

Name:	stopworkflow

This page stops the workflow process

*************************************************************************************
Copyright 2001 MRO Software, Inc. and MRO.com, Inc.
*************************************************************************************
--%>

<%@ page buffer="128kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.wotrack.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:handlerequest classname="psdi.jsp.common.workflow.Workflow" />

<psdi:usembosetbean id="stopwf" parentmbo="rec" relationship="STOPWF" actionset="true" />

<html>
<head>
	<title>MAXIMO - Workflow - Stop Workflow</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<psdi:dialogtitle title="Stop Workflow" />

<%@ include file="../../common/system/menubar.jsp" %>
<br>
<psdi:grid id="helpgrid" colwidths="980" left="15" border="true">
	<table width="100%" align="center">
		<tr>
			<td width="3%" valign="top">
			<IMG border="0" SRC="../../images/icon_details.gif">
			</td>
			<td class="help">
                            You have chosen to stop the active workflow process for this record.
			    <li>Choose one or both of the 'Send e-mail' options below to notify users that this workflow process has been stopped.</li>
                            <li>Optionally enter an e-mail message and transaction memo below.</li>
                            <li>Click Ok to Stop the workflow process for this record.</li>
                            <li>Click Cancel to return to the record.</li>
			</td>
		</tr>
	</table>
</psdi:grid>
<br>

    <psdi:table
	id="assignees"
 	mbosetid="wfassignees"
	parentmbo="rec"
	relationship="NONE"
	actionset="true"
	classname="psdi.jsp.beans.AssigneesWFMboSetBean"
	rowsperpage="10"
	title="Current Assignees"
	form="mainForm">

	<psdi:tablebody norowmsg="There Are No Current Assignees.">
		<psdi:columndefinition description="Assign Code" dataattribute="ASSIGNCODE" width="100"/>
		<psdi:columndefinition description="Name" dataattribute="labor.name" width="440"/>
		<psdi:columndefinition description="Description" dataattribute="description" width="440"/>
	</psdi:tablebody>
    </psdi:table>
<BR>
<BR>

<form name="mainForm" method="post" action="../../common/workflow/stopworkflow.jsp">

<psdi:grid id="wfgrid1" left="14" border="true" vspacing="-18" height="120" colwidths="980">

	<psdi:grid id="wfgrid2" vspacing="20" left ="144" colwidths="240,40" title="Send e-mail to:" border="true" height="90" form="mainForm">
			<psdi:label text="People with active assignments?" gridrow="1" gridcol="1"  style="bold" align="right"/>
			<psdi:checkbox	gridrow="1" gridcol="2" mbosetid="stopwf" mboattribute="EMAILOPEN" />
			<psdi:label text="People with completed  assignments?" gridrow="2" gridcol="1"  style="bold" align="right"/>
			<psdi:checkbox	gridrow="2" gridcol="2" mbosetid="stopwf" mboattribute="EMAILCOMPLETE" />
	</psdi:grid>
	<BR>
	<psdi:grid id="wfgrid3" left ="14" colwidths="130,300," vspacing="20" form="mainForm" >
		<psdi:textinput label="E-mail Message:" gridrow="1" gridcol="2"	mbosetid="stopwf" mboattribute="MESSAGE" displaytype="DESCRIPTION" />
		<psdi:textinput label="Transaction Memo:" gridrow="2" gridcol="2"	mbosetid="stopwf" mboattribute="MEMO" displaytype="DESCRIPTION" />
	</psdi:grid>
	<br>
	<br><br>

	<psdi:grid id="wfgrid4" buttons="2" colwidths="980" form="mainForm" >
		<psdi:button text="OK" name="stop" default="true" />
		<psdi:button text="Cancel" name="cancel" />
	</psdi:grid>

</psdi:grid>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- End jsp/common.workflow/stopworkflow.jsp -->