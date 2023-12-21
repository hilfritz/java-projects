<!-- begin jsp\app\wotrack\selecttoolsonplans.jsp.   -->
<%--
*********************************************************************************************************
Name: selecttoolsonplans.jsp

Work Order Tracking's Select Tools on Plans tab.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp" %>
<%@ include file="../../common/system/header.jsp" %>

<psdi:usembosetbean scope="sacontext" id="selectmultiple" mboname="TOOL" classname="psdi.jsp.beans.MboSetBean" actionset="true"/>

<psdi:handlerequest classname="psdi.jsp.app.wotrack.SelectToolsOnPlansHandler" />

<html>

<head>
<title>MAXIMO - Work Orders - Select Tools</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<psdi:dialogtitle title="Select Tools" />

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post" action="selecttoolsonplans.jsp" >

<%@ include file="../../common/lookup/searchmultihelp.jsp" %>


		<psdi:table id="select_table"
			mbosetid="selectmultiple"
			rowsperpage="20"
			tabletype="multiselect"
			form="mainForm">

			<psdi:tablebody norowmsg="No tools found." enablefilter="open" >
		   		<psdi:columndefinition description="Tool" 			dataattribute="toolnum"	/>
				<psdi:columndefinition description="Description"	dataattribute="description" />
				<psdi:columndefinition description="Outside?" 			dataattribute="outside"	/>
				<psdi:columndefinition description="Vendor" 			dataattribute="vendor"	/>
			</psdi:tablebody>
			
		<psdi:grid id="Tblbuttons3" buttons="2" form="mainForm" left="14">
			<psdi:button text="OK" name="ok" default="true" />
		 	<psdi:button text="Cancel" name="cancel" />
		</psdi:grid>

		</psdi:table>
</form>
</body>
</html>
<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\app\wotrack\selecttoolsonplans.jsp.   -->