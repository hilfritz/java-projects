<!-- begin jsp\app\wotrack\selectmaterialsonplans.jsp.   -->
<%--
*********************************************************************************************************
Name: selectmaterialsonplans.jsp

Work Order Tracking's Select Materials on Plans tab.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp" %>
<%@ include file="../../common/system/header.jsp" %>

<psdi:usembosetbean scope="sacontext" id="selectmultiple" mboname="ITEM" classname="psdi.jsp.beans.MboSetBean" actionset="true"/>

<psdi:handlerequest classname="psdi.jsp.app.wotrack.SelectMaterialsOnPlansHandler" />

<html>

<head>
<title>MAXIMO - Work Orders - Select Materials</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<psdi:dialogtitle title="Select Materials" />

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post" action="selectmaterialsonplans.jsp">

<%@ include file="../../common/lookup/searchmultihelp.jsp" %>


		<psdi:table id="select_table"
			mbosetid="selectmultiple"
			rowsperpage="20"
			tabletype="multiselect"
			form="mainForm">

			<psdi:tablebody norowmsg="No materials found." enablefilter="open">
		   		<psdi:columndefinition description="Item" 			dataattribute="itemnum"	/>
				<psdi:columndefinition description="Description"	dataattribute="description" width="792"/>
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
<!-- end jsp\app\wotrack\selectmaterialsonplans.jsp.   -->