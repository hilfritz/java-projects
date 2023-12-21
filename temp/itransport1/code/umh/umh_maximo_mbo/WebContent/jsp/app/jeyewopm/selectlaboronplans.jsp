<!-- begin jsp\app\wotrack\selectlaboronplans.jsp.   -->
<%--
*********************************************************************************************************
Name: selectlaboronplans.jsp

Work Order Tracking's Select Labor on Plans tab.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp" %>
<%@ include file="../../common/system/header.jsp" %>

<psdi:usembosetbean scope="sacontext" id="selectmultiple" mboname="LABOR" classname="psdi.jsp.beans.MboSetBean" actionset="true"/>

<psdi:handlerequest classname="psdi.jsp.app.wotrack.SelectLaborOnPlansHandler" />

<html>

<head>
<title>MAXIMO - Work Orders - Select Labor</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<psdi:dialogtitle title="Select Labor" />

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post" action="selectlaboronplans.jsp">

<%@ include file="../../common/lookup/searchmultihelp.jsp" %>

		<psdi:table id="select_table"
			mbosetid="selectmultiple"
			rowsperpage="20"
			tabletype="multiselect"
			form="mainForm">

			<psdi:tablebody norowmsg="No labor found." enablefilter="open">
		   		<psdi:columndefinition description="Labor Code" 	dataattribute="laborcode"	/>
				<psdi:columndefinition description="Name" 			dataattribute="name" width="400" />
				<psdi:columndefinition description="Craft" 	dataattribute="craft"	/>
				<psdi:columndefinition description="Is Craft?" 	dataattribute="iscraft" width="75"	/>
				<psdi:columndefinition description="Outside?" 	dataattribute="outside"	width="75"/>
				<psdi:columndefinition description="Vendor" 	dataattribute="vendor"	/>
				<psdi:columndefinition description="Rate" 			dataattribute="payrate"		/>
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
<!-- end jsp\app\wotrack\selectlaboronplans.jsp.   -->