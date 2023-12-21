<!-- begin jsp\app\invissue\linkdocs.jsp.   -->
<%-- 
*********************************************************************************************************
Name: linkdocs.jsp

Linked documents page for Issues and Transfers.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.invissue.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* , psdi.jsp.util.Util"%>
		 
<%@ include file="../../common/system/header.jsp" %>

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<html>

<head>
<title>MAXIMO - Linked Documents - Issues and Transfers</title>
<link rel=stylesheet type="text/css" href="../../css/power.css"> 
</head>

<%@ include file="../../common/linkdocs/linkdocsheader.jsp" %>

<%--  DOCLinks bean --%>
<psdi:usembosetbean scope="sacontext" id="linkdoctree" mboname="DOCLINKS"  parentmbo="rec" relationship="DOCLINKS" classname="psdi.jsp.common.linkdocs.LinkDocsTreeBean" />

<%-- DOCTYPES bean --%>
<psdi:usembosetbean scope="sacontext" id="doctypes" mboname="DOCTYPES" classname="psdi.jsp.common.linkdocs.DocTypesBean" />


<body>	
<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="../../app/invissue/tabbar.jsp" %>
<script language='JavaScript1.2' src='../../javascript/DrillDownCode.js'></SCRIPT>
<psdi:handlerequest classname="psdi.jsp.common.linkdocs.LinkDocsTreeHandler"/> 
</body>		
</html>
<%@ include file="../../common/system/footer.jsp" %>
<%@ include file="../../common/linkdocs/linkdocsfooter.jsp" %>
<!--end jsp\app\invissue\linkdocs.jsp  -->
				
