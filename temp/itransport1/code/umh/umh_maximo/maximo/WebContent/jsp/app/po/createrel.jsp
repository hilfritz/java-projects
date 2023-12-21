<!-- begin jsp\app\po\createrel.jsp. -->
<%--
*********************************************************************************************************
Name: createrel.jsp

Correct comment needed here.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="true" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.po.*, psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>


<!--  POLines bean -->
<psdi:usembosetbean scope="sacontext" id="polines" 		mboname="POLINE"	parentmbo="rec"   relationship="POLINE"  	classname="psdi.jsp.beans.MboSetBean" />


<psdi:handlerequest classname="psdi.jsp.app.po.CreateBlkRelHandler" />

<html>
<head>
	<title>MAXIMO - Purchase Orders - Select Agreement Lines for Release</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
<psdi:dialogtitle title="Select Agreement Lines for Release" />
<%@ include file="../../common/system/menubar.jsp" %>
<br>
<%@ include file="../../common/lookup/searchselectallhelp.jsp" %>


<form name="mainForm" method="post" action="createrel.jsp">
	<psdi:table id="polinestable"
		mbosetid="polines"
		scope="sacontext"
		tabletype="multiselect"
		rowsperpage="200"
     	form="mainForm"
		vspacing="10">

		<psdi:grid id="grid3" buttons="2" form="mainForm" >
			<psdi:button text="OK" 				name="ok" />
			<psdi:button text="Cancel"			name="cancel" />
		</psdi:grid>

			
		<psdi:tablebody norowmsg="No PO lines found." pageselectall="true" enablefilter="open">
			<psdi:columndefinition description="PO Line" 			dataattribute="polinenum" />
			<psdi:columndefinition description="Item" 				dataattribute="itemnum" />
			<psdi:columndefinition description="Description"		dataattribute="description" />
			<psdi:columndefinition description="Manufacturer"		dataattribute="manufacturer" />
			<psdi:columndefinition description="Model"				dataattribute="modelnum" />
			<psdi:columndefinition description="Catalog #"			dataattribute="catalogcode" />
		</psdi:tablebody>
            <psdi:grid id="grid2a" buttons="2" form="mainForm">
                  <psdi:button text="OK" name="ok" default="true" />
                  <psdi:button text="Cancel" name="cancel" />
            </psdi:grid>

	</psdi:table>
</form>
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\app\po\copyprlnpo.jsp. -->