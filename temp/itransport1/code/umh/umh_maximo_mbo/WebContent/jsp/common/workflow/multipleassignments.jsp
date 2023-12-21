<!-- Begin jsp/common/workflow/multipleassignments.jsp -->

<%--
*************************************************************************************

Name	:	multipleassignments.jsp

This page is displayed if the user has more then one assignment on a record
and the assignid has not yet been set.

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
	<title>MAXIMO - Workflow - Multiple Assignments</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<psdi:dialogtitle title="Multiple Assignments" />

<%@ include file="../../common/system/menubar.jsp" %>
<br>
<psdi:helpgrid id="help" cssclass="helpgrid">
	<table width="100%" align="center">
		<tr>
			<td width="3%" valign="top">
			<IMG border="0" SRC="../../images/icon_details.gif">
			</td>
			<td class="help">
                            You have more than one assignment for this record.
                            <li>Please select one of the choices below.</li>
			</td>
		</tr>
	</table>
</psdi:helpgrid>
<br>
<form name="mainForm" method="post" action="../../common/workflow/multipleassignments.jsp">
    <psdi:table
	id="multiassign"
 	mbosetid="wfmultiassign"
	parentmbo="rec"
	relationship="NONE"
	actionset="true"
	classname="psdi.jsp.beans.MultiAssignWFMboSetBean"
	rowsperpage="20"
        left = "14"
	width="980"
	form="mainForm" >

	<psdi:tablebody >
		<psdi:columndefinition columntype="link"  parameters="assignment,assignid" returnvalues="{1},assignid" image="../../images/lookup_select.gif" imagealttextkey="selectrecord" width="17" sortable="false"/>
		<psdi:columndefinition description="Assignment" dataattribute="description" width="700"/>
		<psdi:columndefinition description="Due Date" dataattribute="duedate" width="263"/>
	</psdi:tablebody>

	<psdi:grid id="buttons" buttons="1" vspacing="-10" form="mainForm" >
		<psdi:button text="Cancel" name="cancel" default="true"/>
	</psdi:grid>
   </psdi:table>
</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- End jsp/common/workflow/multipleassignments.jsp -->