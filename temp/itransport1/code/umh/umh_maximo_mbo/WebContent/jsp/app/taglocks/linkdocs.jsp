<!-- begin jsp\app\taglocks\linkdocs.jsp.   -->
<%--
*********************************************************************************************************
Name: linkdocs.jsp

Work Order Main Form.
This page is used to create a new piece of location, view existing location information, and edit also to edit a location.

Copyright 2000 PSDI and MRO.com, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.location.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<html>

<head>
<title>MAXIMO - Lock Out / Tag Out - Attached Documents</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<%@ include file="../../common/linkdocs/linkdocsheader.jsp" %>

<%--  DOCLinks bean --%>
<psdi:usembosetbean scope="sacontext" id="linkdoctree" mboname="DOCLINKS"  parentmbo="rec" relationship="DOCLINKS" classname="psdi.jsp.common.linkdocs.LinkDocsTreeBean" />

<%-- DOCTYPES bean --%>
<psdi:usembosetbean scope="sacontext" id="doctypes" mboname="DOCTYPES" classname="psdi.jsp.common.linkdocs.DocTypesBean" />


<body>
<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="../../app/taglocks/tabbar.jsp" %>
<%@ include file="../../common/linkdocs/linkdocshelp.jsp" %>
<script language='JavaScript1.2' src='../../javascript/DrillDownCode.js'></SCRIPT>
<psdi:handlerequest classname="psdi.jsp.common.linkdocs.LinkDocsTreeHandler"/>
</body>
</html>
<%@ include file="../../common/system/footer.jsp" %>
<%@ include file="../../common/linkdocs/linkdocsfooter.jsp" %>
<!-- end jsp\app\taglocks\linkdocs.jsp.   -->

