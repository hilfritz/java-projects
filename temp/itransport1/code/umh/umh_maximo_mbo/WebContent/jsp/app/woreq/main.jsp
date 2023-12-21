<!-- begin jsp\app\woreq\main.jsp. -->

<%--
*************************************************************************************
Name	:	main.jsp

This page allows the user to review an existing work request with an option to edit the work request.

Copyright 2000-2001 MRO Software, Inc.
*************************************************************************************
--%>

<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.wotrack.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.*, psdi.workflow.* , psdi.jsp.app.inbox.*, psdi.jsp.common.linkdocs.*" %>

<%@ include file="../../common/system/header.jsp" %>

<%--  Result set, Workorder, query, bookmark, userprefs beans --%>
<psdi:standardappsets mboname="WORKORDER" recordclass="psdi.jsp.beans.WFMboSetBean" actionclass="psdi.jsp.app.woreq.Actions"/>

<%--  DOCLinks bean --%>
<psdi:usembosetbean scope="sacontext" id="linkdoctree" mboname="DOCLINKS"  parentmbo="rec" relationship="DOCLINKS" classname="psdi.jsp.common.linkdocs.LinkDocsTreeBean" orderby="document"/>

<%-- DOCTYPES bean --%>
<psdi:usembosetbean scope="sacontext" id="doctypes" mboname="DOCTYPES" classname="psdi.jsp.common.linkdocs.DocTypesBean" />

<%-- MAXAPPS bean --%>
<psdi:usembosetbean scope="session" id="linkdocsmaxapps" mboname="MAXAPPS" classname="psdi.jsp.common.linkdocs.MaxAppsBean" />

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<%-- Call the generic workflow handler --%>
<psdi:handlerequest classname="psdi.jsp.common.workflow.Workflow" />

<psdi:handlerequest classname="psdi.jsp.app.woreq.WoReqHandler" />

<html>
<head>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
	<title>MAXIMO - Work Requests - Review Work Request</title>
</head>

<body>

<%
	// Put the previous page in the saContext to be used to return to prev. page later
	if (Util.isNull((String)saContext.getValue("worev_prevPage")) )
		saContext.putValue("worev_prevPage", (String)session.getValue("previousPage"));
%>

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post" action="main.jsp">

	<div style='position:absolute; z-index:50; top:60; left:910'>
		<table>
			<tr>
				<td	align="right">
					<a class="viewreport"	href="main.jsp?actions=detailrep">
					<IMG border="0" SRC="../../images/img_woreq_viewdetails.gif" style="margin-right:5">View Report</a>
				</td>
			</tr>
		</table>
	</div>

	<psdi:tabgroup id="woreq" tabcount="4" type="table" param="tabletab" width ="480" left="15" >

		<psdi:tab
			default="true"
			tabid="Details"
			text="Details"
			href="main.jsp?tabletab=Details" />

		<psdi:tab
			tabid="History"
			text="History"
			href="main.jsp?tabletab=History" />

		<psdi:tab
			tabid="Map"
			text="Map"
			href="main.jsp?tabletab=Map"/>

		<psdi:tab
			tabid="Documents"
			text="Attachments"
			href="main.jsp?tabletab=Documents" />

	</psdi:tabgroup>


	<psdi:tabbody tabgroup="woreq" tabid="Details" include="reviewdetails.jsp" />

	<psdi:tabbody tabgroup="woreq" tabid="Documents">
		<psdi:grid id="linkdocs" left="17" vspacing="0" colwidths="980" form="mainForm" border="true">
			<psdi:table id="linkdocs_table"
				mbosetid="linkdoctree"
				tabletype="editablenodetails"
				rowsperpage="15"
				title = "Attachments"
				form="mainForm">

				<psdi:tablebody norowmsg="No Data Found.">
				<psdi:columndefinition description="Document Name"	dataattribute="document"	width="200" columntype="openurl" href="weburl" />
				<psdi:columndefinition description="Description"	dataattribute="description"	width="780" />
				</psdi:tablebody>
			</psdi:table>
			<psdi:grid id="grid6" buttons="2" form="mainForm" buttonwidth="80,150">
				<psdi:button 		text="OK"				name="saveedit"	default="true"/>
				<psdi:button		text="Attach a Document"	name="attach" image="../../images/txtbtn_paperclip.gif" />
			</psdi:grid>
			</psdi:grid>
	</psdi:tabbody>

	<psdi:tabbody tabgroup="woreq" tabid="History" >
		<psdi:grid id="historydiv1" vspacing="0" border="true" left="17" colwidths="980">
			<psdi:table id="woStatustbl"
				mbosetid="woStatus"
				parentmbo="rec"
				relationship="WOSTATUS"
				scope="sacontext"
				rowsperpage="10"
				title="Status History"
				form="mainForm"
				width="960"
				left="8">

					<psdi:tablebody norowmsg="No status history records found." enablefilter="true">
						<psdi:columndefinition description="Status" 		dataattribute="status" 		width="80"/>
						<psdi:columndefinition description="Date" 			dataattribute="changedate"	width="120"/>
						<psdi:columndefinition description="Modified By"	dataattribute="changeby" 	width="250"/>
						<psdi:columndefinition description="Memo" 			dataattribute="memo" 		width="350"/>
						<psdi:columndefinition description="GL Account" 	dataattribute="glaccount" 	width="*"/>
					</psdi:tablebody>
			</psdi:table>

			<%@ include file="../../common/workflow/history.jsp" %>

			<psdi:grid id="grid7" colwidths="970" buttons="3" buttonwidth="100,80,80" form="mainForm">
				<psdi:button 		text="Change Status" 	name="chstatus"	action="status" />
				<psdi:button 		text="OK"				name="saveedit"	default="true"/>
				<psdi:button 		text="Cancel" 			name="canceledit"/>
			</psdi:grid>
		</psdi:grid>
	</psdi:tabbody>

	<psdi:tabbody tabgroup="woreq" tabid="Map">
		<psdi:grid id="historydiv2" vspacing="0" border="true" left="17" colwidths="980">
			<psdi:wfdiagram beanid="rec" />
			<%@ include file="../../common/workflow/currentassignees.jsp" %>
			<psdi:grid id="grid7" colwidths="970" buttons="2" form="mainForm">
				<psdi:button 		text="OK"				name="saveedit"	default="true"/>
				<psdi:button 		text="Cancel" 			name="canceledit"/>
			</psdi:grid>
		</psdi:grid>
	</psdi:tabbody>

</form>
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\woreq\main.jsp -->
