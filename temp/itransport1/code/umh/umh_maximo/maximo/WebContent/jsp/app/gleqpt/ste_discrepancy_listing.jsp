
<!-- begin jsp\app\gleqpt\main.jsp.   -->
<%--
*********************************************************************************************************
Name: main.jsp

Equipment Main Form.
This page is used to create a new piece of equipment, view an existing equipment, and edit also to edit an equipment.

Copyright 2000 MRO.com, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.equipmnt.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<%-- Main App Beans --%>
<%--  set, rec, query, bookmarks, tempforkey, & prefs beans --%>
<psdi:standardappsets mboname="EQUIPMENT" actionclass="psdi.jsp.app.equipmnt.Actions" />


<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<html>

<head>
<title>MAXIMO - Equipment Discrepancy Listing </title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
<body>
<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>

<psdi:grid id="grid1" left="15" border="true" height="701" colwidths="980" vspacing="20">
	<!--Main Equipment Section-->
	<psdi:grid id="grid2" border="true" colwidths="980" left="0" top="0" height="698" >
<iframe name="ste_frame" id="ste_frame" width="100%" height="698" src="ste_discrepancy_list.jsp" 
  frameborder="0" scrolling="no" ></iframe>
	</psdi:grid>
</psdi:grid>
</body></html>



<%@ include file="../../common/system/footer.jsp" %>
<!--end jsp\app\gleqpt\ste_discrepancy_listing.jsp  -->

