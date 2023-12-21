<!-- begin jsp\app\routeusr\main.jsp. -->

<%--
*************************************************************************************
Name	:	main.jsp

This page allows the user to review an existing work request with an option to edit the work request.

Copyright 2000-2001 MRO Software, Inc.
*************************************************************************************
--%>

<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.routeusr.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.*, psdi.workflow.* , psdi.jsp.app.inbox.*"%>

<%@ include file="../../common/system/header.jsp" %>

<%--  Result set, Workorder, query, bookmark, userprefs beans --%>
<psdi:standardappsets mboname="MAXUSERGROUPS" recordclass="psdi.jsp.beans.WFMboSetBean"/>


<psdi:handlerequest classname="psdi.jsp.app.routeusr.RouteUserHandler"/>

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<%-- Call the generic workflow handler --%>

<psdi:handlerequest classname="psdi.jsp.common.workflow.Workflow" />



<html>
<head>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
	<title>MAXIMO - User Routing</title>
</head>

<body>



<%@ include file="../../common/system/ssnavbar.jsp" %>

<form name="mainForm" method="post" action="main.jsp" >

<div style='position:absolute; z-index:50; top:40; left:860'>
	<table>
		<tr>
			<td	align="right">
				<a href="main.jsp?actions=wfhelp" >
				<IMG border="0" SRC="../../images/btn_help.gif" >&nbsp;Show Workflow Help</a>
			</td>
		</tr>
	</table>
</div>

      <psdi:tabgroup id="routeusr" tabcount="3" type="table" param="tabletab" left="15">
              <psdi:tab
                    default="true"
                    tabid="userdetails"
                    text="Details"
                    href="main.jsp?tabletab=userdetails" />

              <psdi:tab
                    tabid="History"
                    text="History"
                    href="main.jsp?tabletab=History" />

              <psdi:tab
                    tabid="Map"
                    text="Map"
                    href="main.jsp?tabletab=Map"/>
      </psdi:tabgroup>

	<psdi:tabbody tabgroup="routeusr" tabid="userdetails" include="userdetails.jsp" />

	<psdi:tabbody tabgroup="routeusr" tabid="History" >
		<psdi:grid id="historydiv1" vspacing="0" border="true" left="17" colwidths="980">
                  <br>
			<psdi:table id="maxuserStatustbl"
				mbosetid="maxuserStatus"
				parentmbo="rec"
				relationship="MAXUSERSTATUS"
				scope="sacontext"
				rowsperpage="10"
				title="Status History"
				form="mainForm"
				width="960"
				left="8">

					<psdi:tablebody norowmsg="No Status History records found.">
						<psdi:columndefinition description="Status" 		dataattribute="status" 		width="130"/>
						<psdi:columndefinition description="Date" 			dataattribute="changedate"	width="120"/>
						<psdi:columndefinition description="Modified By"	dataattribute="changeby" 	width="200"/>
						<psdi:columndefinition description="Memo" 			dataattribute="memo" 		width="*"/>
					</psdi:tablebody>
			</psdi:table>
			<BR>
			<%@ include file="../../common/workflow/history.jsp" %>
			<BR>

		</psdi:grid>
	</psdi:tabbody>

	<psdi:tabbody tabgroup="routeusr" tabid="Map">
		<psdi:grid id="historydiv2" vspacing="0" border="true" left="17" colwidths="980">
			<BR>
			<psdi:wfdiagram beanid="rec" />

			<BR>
			<BR>

			<%@ include file="../../common/workflow/currentassignees.jsp" %>

		<BR>
		</psdi:grid>
	</psdi:tabbody>



</form>
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\routeusr\main.jsp -->
