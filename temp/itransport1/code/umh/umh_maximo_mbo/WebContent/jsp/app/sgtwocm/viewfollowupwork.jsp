<!-- begin jsp\app\sgtwocm\viewfollupwork.jsp. -->
<%--
*********************************************************************************************************
Name: viewfollowupwork.jsp

See a list of follow-up work orders for the originating work order.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.wotrack.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>

<%@ include file="../../common/system/header.jsp" %>


<psdi:handlerequest classname="psdi.jsp.app.wotrack.ViewFollowUpWorkHandler" />

<html>

<head>
      <title>MAXIMO - Work Order Tracking -  View Follow Up Work</title>
      <link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<psdi:dialogtitle title="View Follow Up Work" />

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post" action="viewfollowupwork.jsp">
<psdi:helpgrid id="help" cssclass="helpgrid">
	<table width="100%" align="center">
		<tr>    
			<td width="3%" valign="top">
			<IMG border="0" SRC="../../images/icon_details.gif">
			</td>
			<td class="help">
				This table lists the Follow Up Work Order(s) generated from the current Work Order.
			</td>
		</tr>
	</table>			
</psdi:helpgrid>
<br>
	
	<psdi:table id="showlist_table"
			mbosetid="followup"
			parentmbo="rec"
			relationship="FOLLOWUPWOS"
			scope="sacontext"
			startrow="0"
			rowsperpage="6"
			form="mainForm"
			tabletype="dataonly">
	
		<psdi:tablebody norowmsg="No follow up work orders found." enablefilter="open">
			<psdi:columndefinition description="Work Order"		 dataattribute="wonum"/>
			<psdi:columndefinition description="Description"	 dataattribute="description"/>
			<psdi:columndefinition description="Status"			 dataattribute="status"/>
		</psdi:tablebody>
		
		<psdi:grid id="grid3" buttons="1" form="mainForm">
		      <psdi:button text="OK" name="ok" default="true" />
		</psdi:grid>
	</psdi:table>
	
	
</form>
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\sgtwocm\viewfollupwork.jsp. -->