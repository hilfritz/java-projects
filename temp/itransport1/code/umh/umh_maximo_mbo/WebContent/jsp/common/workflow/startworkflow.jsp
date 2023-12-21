<!-- begin jsp\app\wotrack\startworkflow.jsp -->

<%--
*************************************************************************************
Name: startworkflow.jsp

This page allows the user to start the workflow proces.

Copyright 2001 MRO Software, Inc. and MRO.com, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="128kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.wotrack.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:handlerequest classname="psdi.jsp.common.workflow.Workflow" />

<psdi:usembosetbean id="startwf" parentmbo="rec" relationship="STARTWF" actionset="true" classname="psdi.jsp.beans.StartWFMboSetBean"/>

<html>
<head>
	<title>MAXIMO - Workflow - Start Workflow</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<psdi:dialogtitle title="Start Workflow" />

<%@ include file="../../common/system/menubar.jsp" %>

<br>
<psdi:grid id="helpgrid" colwidths="980" left="15" border="true">
	<table width="100%" align="center">
		<tr>
			<td width="3%" valign="top">
			<IMG border="0" SRC="../../images/icon_details.gif">
			</td>
			<td class="help">
			    To start workflow for this record, enter an optional value for the Memo and select <b>OK</b>
			</td>
		</tr>
	</table>
</psdi:grid>
<br>

<form name="mainForm" method="post" action="../../common/workflow/startworkflow.jsp">

<psdi:grid id="grid1" left="14" border="true" height="50" >

	<psdi:grid id="grid2" colwidths="100,630" vspacing="20" form="mainForm" >
		<psdi:textinput label="Memo:" gridrow="1" gridcol="2"	mbosetid="startwf" mboattribute="MEMO" size="150" defaultfocus="true"/>
	</psdi:grid>

	<br>

	<psdi:grid id="grid3" buttons="2" colwidths="980" form="mainForm" >
		<psdi:button text="OK" name="initiate" default="true" />
		<psdi:button text="Cancel" name="cancel" />
	</psdi:grid>

</psdi:grid>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\wotrack\startworkflow.jsp -->