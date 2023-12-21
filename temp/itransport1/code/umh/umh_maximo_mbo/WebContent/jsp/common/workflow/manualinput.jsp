<!-- Begin jsp/common/workflow/manualinput.jsp -->

<%--
*************************************************************************************

Name	:	manualinput.jsp

Displays a list of actions from which the user may select one.

*************************************************************************************
Copyright 2001 MRO Software, Inc. and MRO.com, Inc.
*************************************************************************************
--%>

<%@ page buffer="128kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.wotrack.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:handlerequest classname="psdi.jsp.common.workflow.Workflow" />

<html>
<head>
	<title>MAXIMO - Workflow - Manual Input</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<psdi:dialogtitle title="Manual Input" />

<%@ include file="../../common/system/menubar.jsp" %>
<br>
<psdi:helpgrid id="help" cssclass="helpgrid">
	<table width="100%" align="center">
		<tr>
			<td width="3%" valign="top">
			<IMG border="0" SRC="../../images/icon_details.gif">
			</td>
			<td class="help">
                            This assignment requires manual input.
                            <li>Please select one of the choices below.</li>
			</td>
		</tr>
	</table>
</psdi:helpgrid>

<br>
<form name="mainForm" method="post" action="../../common/workflow/manualinput.jsp">

    <psdi:table
	id="manualinput"
 	mbosetid="wfmanualinput"
	parentmbo="rec"
	relationship="NONE"
	actionset="true"
	classname="psdi.jsp.beans.ManualInputWFMboSetBean"
	form="mainFOrm"
        left="14"
	width="980"
	rowsperpage="20">

	<psdi:tablebody >
		<psdi:columndefinition columntype="link"  parameters="action,actionid" returnvalues="{1},actionid" image="../../images/lookup_select.gif" imagealttextkey="selectrecord" width="17" sortable="false"/>
		<psdi:columndefinition description="Instruction" dataattribute="instruction" width="963"/>
	</psdi:tablebody>

	<psdi:grid id="buttons" buttons="1" vspacing="-10" form="mainForm" >
		<psdi:button text="Cancel" name="cancel" default="true"/>
	</psdi:grid>
    </psdi:table>
</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- End jsp/common/workflow/manualinput.jsp -->