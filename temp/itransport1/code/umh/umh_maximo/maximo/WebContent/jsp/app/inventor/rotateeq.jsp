<!-- begin jsp\app\inventor\rotateeq.jsp.   -->
<%--
*********************************************************************************************************
Name: rotateeq.jsp

inventor rotating equipment Form.
This page is used to display and create inventor Items, view existing inventor, and edit also to edit inventor items.

Copyright 2000 MRO.com, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.inventor.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* , psdi.jsp.util.Util"%>

<%@ include file="../../common/system/header.jsp" %>
<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<html>

<head>
<title>MAXIMO - Inventory - Rotating Equipment</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>

<form name="mainForm" method="post" action="rotateeq.jsp?delayedValidation=mainForm">

	<!--Main Inventory Section-->
      <psdi:grid id="grid3" colwidths="130,100,300,450" form="mainForm"  border="true" left="15" vspacing="-10">
            <psdi:textinput label="Item:"			gridrow="1" gridcol="2"	title="Item"					mboattribute="itemnum"				  		mbosetid="rec"	displaytype="DEFAULT"		defaultfocus="true"	menutype="item"/>
            <psdi:textinput 						gridrow="1" gridcol="3"	title="Item Description"		mboattribute="item.description"	 			mbosetid="rec"	displaytype="DESCRIPTION"	lookup="longdesc"  readonly="true"/>
      </psdi:grid>

      <psdi:table id="roteq"
            mbosetid="rotequip"
            scope="sacontext"
            startrow="0"
            rowsperpage="14"
            title="Associated Equipment"
            form="mainForm"
            mboname="ITEM"
            parentmbo="rec"
            relationship="EQUIPMENT">

      <psdi:tablebody norowmsg="No associated equipment found."	enablefilter="true">
            <psdi:columndefinition description="Equipment"   			dataattribute="eqnum"/>
            <psdi:columndefinition description="Location"  	 			dataattribute="location"/>
            <psdi:columndefinition description="Location Description"  	dataattribute="location.description"	sortable="false"/>
            <psdi:columndefinition description="Locations Type"  		dataattribute="location.type"			sortable="false"/>
            <psdi:columndefinition description="Bin"  					dataattribute="binnum"/>
            <psdi:columndefinition description="Inventory Cost"  		dataattribute="invcost"/>
      </psdi:tablebody>

      </psdi:table>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!--end jsp\app\inventor\rotateeq.jsp  -->

