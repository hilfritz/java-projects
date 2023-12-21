<!-- begin jsp\app\scconfig\selectportlet.jsp   -->
<%--
*********************************************************************************************************
Name: selectportlet.jsp

Select portlets/ content to display in the selected column

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp" %>
<%@ include file="../../common/system/header.jsp" %>

<psdi:usembosetbean scope="sacontext" id="selectmultiple" mboname="PORTLET" classname="psdi.jsp.beans.MboSetBean" />

<psdi:handlerequest classname="psdi.jsp.app.scconfig.SelectPortletHandler" />

<html>

<head>
<title>MAXIMO - Start Center Configuration - Select Portlets</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<psdi:dialogtitle title="Select Portlet" />

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post" action="selectportlet.jsp">

		<psdi:table id="select_table"
			mbosetid="selectmultiple"
			rowsperpage="10"
			tabletype="multiselect"
			form="mainForm"
			title="Available Portlets">

			<psdi:tablebody norowmsg="No portlets found." enablefilter="false">
		   		<psdi:columndefinition width="50%" description="Portlet" 	dataattribute="description"/>
		   		<psdi:columndefinition width="50%" description="Format" 	dataattribute="format" />		   		
			</psdi:tablebody>
			
			<psdi:grid id="Tblbuttons1" buttons="2" form="mainForm" left="14">
				<psdi:button text="OK" name="ok" default="true" />
			 	<psdi:button text="Cancel" name="cancel" />
			</psdi:grid>
		</psdi:table>

</form>
</body>
</html>
<%@ include file="../../common/system/footer.jsp" %>
<!-- begin jsp\app\scconfig\selectportlet.jsp   -->