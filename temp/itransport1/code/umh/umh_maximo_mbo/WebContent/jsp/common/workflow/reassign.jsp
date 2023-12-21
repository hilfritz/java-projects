<!-- Begin jsp/common/workflow/reassign.jsp -->

<%--
*************************************************************************************

Name	:	reassign

This page reassign the workflow action

*************************************************************************************
Copyright 2001 MRO Software, Inc. and MRO.com, Inc.
*************************************************************************************
--%>
<%@ page buffer="128kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.wotrack.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:handlerequest classname="psdi.jsp.common.workflow.Workflow" />

<psdi:usembosetbean id="reassignwf" parentmbo="rec" relationship="REASSIGNWF"/>

<html>
<head>
	<title>MAXIMO - Workflow - Reassign</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<psdi:dialogtitle title="Reassign" />

<%@ include file="../../common/system/menubar.jsp" %>
<br/>
<psdi:helpgrid id="help" cssclass="helpgrid">
	<table width="100%" align="center">
		<tr>
			<td width="3%" valign="top">
			<IMG border="0" SRC="../../images/icon_details.gif">
			</td>
			<td class="help">
                            You have chosen to reassign this assignment to another person.
                            <li>Please choose the appropriate labor code below and enter an optional memo.</li>
                            <li>To send a notification that this assignment has been reassigned, enter one or more rows in the notfications table window below.</li>
                            <li>Click <b>Cancel</b> to return to your original assignment.</li>
			</td>
		</tr>
	</table>
</psdi:helpgrid>

<BR>
<form name="mainForm" method="post" action="../../common/workflow/reassign.jsp">

<psdi:grid id="grid1" left="14" border="true" colwidths="980">
	<!--Main Work Order Section-->
	<psdi:grid id="wfgrid1" border="true" height="80" form="mainForm" vspacing="10" >

		<div class="tabletitle" style="position:relative; top:1; width:958;height:15; ">
		<B><FONT size=2>Reassign to:<BR></font></B>
		</div>
		<psdi:grid id="wfgrid2" left ="0" colwidths="120,100,300" form="mainForm" >
			<psdi:textinput label="Labor:"			gridrow="1" gridcol="2" mbosetid="reassignwf" mboattribute="ASSIGNEE"	displaytype="DEFAULT"		lookup="labor" menutype="normal" applink="labor"		defaultfocus="true"/>
			<psdi:textinput  gridrow="1" gridcol="3"	mbosetid="reassignwf" mboattribute="labor.name" displaytype="DESCRIPTION" />
		</psdi:grid>
		<psdi:grid id="wfgrid7" left ="0" colwidths="120,300" form="mainForm" >
			<psdi:textinput  label="Memo:" gridrow="1" gridcol="2"	mbosetid="reassignwf" mboattribute="MEMO" displaytype="DESCRIPTION" />
		</psdi:grid>
                <br/>
	</psdi:grid>

	<BR>
	<BR>
	<BR>

	<psdi:table
		id="notifiy"
		mbosetid="notifiactions"
		parentmbo="reassignwf"
		relationship="NOTIFICATIONS"
		actionset="true"
		orderby="laborcode"
		rowsperpage="10"
		tabletype="editable"
		form="mainForm"
		title="Notifications">

		<psdi:tablebody norowmsg="No notifications">
			<psdi:columndefinition description="Labor Code" dataattribute="laborcode" width="120"/>
			<psdi:columndefinition description="Name" dataattribute="labor.name" width="330"/>
			<psdi:columndefinition description="E-mail Subject" dataattribute="SUBJECT" width="424"/>
		</psdi:tablebody>

		<psdi:grid id="Tblbuttons1" buttons="1">
			<psdi:tablebutton text="New Row" buttontype="new"/>
		</psdi:grid>

		<psdi:tabledetails >

			<psdi:grid id="wfgrid3" colwidths="120,100,740" left="9" form="mainForm" gridpadding="10" border="true">
				<psdi:textinput label="Labor:"			gridrow="1" gridcol="2" mboattribute="laborcode"			mbosetid="notifiactions"								displaytype="DEFAULT"		lookup="labor" menutype="normal" applink="labor"		/>
				<psdi:textinput  gridrow="1" gridcol="3"	mbosetid="notifiactions" mboattribute="labor.name" displaytype="DESCRIPTION" />
				<psdi:textinput label="E-mail Subject:" gridrow="2" gridcol="2"	mbosetid="notifiactions" mboattribute="SUBJECT" displaytype="DESCRIPTION" />
				<psdi:textinput label="E-mail Message:" gridrow="3" gridcol="2"	mbosetid="notifiactions" mboattribute="MESSAGE" displaytype="DESCRIPTION" />

				<psdi:grid id="TblButtons2" left="0" buttons="3" top="70"  form="mainForm">
							<psdi:tablebutton text="New Row" buttontype="new" default="true"/>
							<psdi:tablebutton text="Done" buttontype="close"/>
							<psdi:tablebutton text="Delete"		buttontype="delete"/>
				</psdi:grid>
			</psdi:grid>
		</psdi:tabledetails>

	</psdi:table>

	<BR>
	<BR>

	<psdi:grid id="wfgrid4" buttons="2" left="0"  colwidths="980" form="mainForm" >
		<psdi:button text="OK" name="reassign" default="true"/>
		<psdi:button text="Cancel" name="cancel"/>
	</psdi:grid>

</psdi:grid>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- End jsp/common/workflow/reassign.jsp -->