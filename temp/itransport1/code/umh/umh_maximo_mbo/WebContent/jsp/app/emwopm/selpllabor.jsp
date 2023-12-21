<!-- begin jsp\app\wotrack\selpllabor.jsp.   -->
<%--
*********************************************************************************************************
Name: selpllabor.jsp

Work Order Tracking's Select Planned Labor page.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp" %>
<%@ include file="../../common/system/header.jsp" %>

<psdi:handlerequest classname="psdi.jsp.app.wotrack.SelPlLaborHandler" />

<html>

<head>
<title>MAXIMO - Work Order Tracking - Select Planned Labor</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<psdi:dialogtitle title="Select Planned Labor" />

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post" action="selpllabor.jsp">

<psdi:helpgrid id="help" cssclass="helpgrid">
	<table width="100%" align="center">
		<tr>    
			<td width="3%" valign="top">
			<IMG border="0" SRC="../../images/icon_details.gif">
			</td>
			<td class="help">
			<li>To select one or more values, select the check box next to the row(s) containing the value(s).</li>
			<li>To return with value(s), click <b>OK</b>.</li>
			</td>
		</tr>
	</table>			
</psdi:helpgrid>
<br>


		<psdi:table id="select_table"
			mbosetid="PlannedLabor"
			parentmbo="rec"
			relationship="SHOWASSIGNMENT"
			scope="sacontext"
			rowsperpage="20"
			tabletype="multiselect"
			form="mainForm">


			<psdi:tablebody norowmsg="No planned labor found." enablefilter="false" >
				<psdi:columndefinition description="Task ID" 		dataattribute="taskid" sortable="false"/>
		   		<psdi:columndefinition description="Labor Code" 	dataattribute="labor" sortable="false"/>
				<psdi:columndefinition description="Name" 			dataattribute="name" sortable="false"/>
		   		<psdi:columndefinition description="Hours"		 	dataattribute="laborhrs" />
				<psdi:columndefinition description="Rate" 			dataattribute="rate" sortable="false"/>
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
<!-- end jsp\app\wotrack\selpllabor.jsp.   -->