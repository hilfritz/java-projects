<!-- begin jsp\app\wotrack\selpltools.jsp.   -->
<%--
*********************************************************************************************************
Name: selpllabor.jsp

Work Order Tracking's Select Planned Tools page.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp" %>
<%@ include file="../../common/system/header.jsp" %>

<psdi:handlerequest classname="psdi.jsp.app.wotrack.SelPlToolsHandler" />

<html>

<head>
<title>MAXIMO - Work Order Tracking - Select Planned Tools</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<psdi:dialogtitle title="Select Planned Tools" />

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post" action="selpltools.jsp">

<%@ include file="../../common/lookup/searchmultihelp.jsp" %>

		<psdi:table id="select_table"
			mbosetid="WPTool"
			parentmbo="rec"
			relationship="WPTOOL"
			scope="sacontext"
			rowsperpage="20"
			tabletype="multiselect"
			form="mainForm">


			<psdi:tablebody norowmsg="No planned tools found." enablefilter="open"  >
				<psdi:columndefinition description="Task ID" 		dataattribute="taskid" sortable="false"/>
		   		<psdi:columndefinition description="Tool" 			dataattribute="toolnum" />
				<psdi:columndefinition description="Description" 		dataattribute="tool.description" sortable="false"/>
		   		<psdi:columndefinition description="Hours"			dataattribute="toolhrs" />
				<psdi:columndefinition description="Rate" 			dataattribute="rate" />
			</psdi:tablebody>

			<psdi:grid id="Tblbuttons3" buttons="2" form="mainForm" >
				<psdi:button text="OK" name="ok" default="true" />
			 	<psdi:button text="Cancel" name="cancel" />
			</psdi:grid>

		</psdi:table>



</form>
</body>
</html>
<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\app\wotrack\selpltools.jsp.   -->