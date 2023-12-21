<!-- begin jsp\app\quickrep\selpllabor.jsp.   -->
<%--
*********************************************************************************************************
Name: selpllabor.jsp

Quickrep's Select Planned Labor page.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp" %>
<%@ include file="../../common/system/header.jsp" %>

<psdi:handlerequest classname="psdi.jsp.app.quickrep.SelPlLaborHandler" />

<html>

<head>
<title>MAXIMO - Quick Reporting - Select Planned Labor</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<psdi:dialogtitle title="Select Planned Labor" />

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post" action="selpllabor.jsp">

<%@ include file="../../common/lookup/searchmultihelp.jsp" %>


		<psdi:table id="select_table"
			mbosetid="PlannedLabor"
			parentmbo="rec"
			relationship="PLANNEDLABOR"
			scope="sacontext"
			rowsperpage="16"
			tabletype="multiselect"
			form="mainForm">

			<psdi:tablebody norowmsg="No planned labor found." enablefilter="open" >
				<psdi:columndefinition description="Task ID" 		dataattribute="taskid" sortable="false"/>
		   		<psdi:columndefinition description="Labor Code" 	dataattribute="labor" />
				<psdi:columndefinition description="Name" 			dataattribute="name" sortable="false"/>
		   		<psdi:columndefinition description="Hours"		 	dataattribute="laborhrs" />
				<psdi:columndefinition description="Rate" 			dataattribute="rate" />
			</psdi:tablebody>


			<psdi:grid id="Tblbuttons3" buttons="2" form="mainForm">
				<psdi:button text="OK" name="ok" default="true" />
			 	<psdi:button text="Cancel" name="cancel" />
			</psdi:grid>

		</psdi:table>

</form>
</body>
</html>
<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\app\quickrep\selpllabor.jsp.   -->