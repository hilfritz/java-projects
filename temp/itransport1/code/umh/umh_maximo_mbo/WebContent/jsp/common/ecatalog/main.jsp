<!-- begin jsp\common\ecatalog\main.jsp-->
<%--
*************************************************************************************
Name	:	main.jsp

Main entry point into the external catalog integration. Page should be called with
a parameter of catalog=ctlgname, where the ctlgname must be one of the catalog
registry entries in MXServer.properties.	

Copyright 2001 MRO Software, Inc.
*************************************************************************************
--%>
<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import= "java.util.* , psdi.jsp.common.ecatalog.* , psdi.jsp.beans.* , psdi.jsp.common.* , psdi.jsp.util.* , psdi.mbo.* , psdi.util.* " %>

<%@ include file="../../common/ecatalog/header.jsp" %>

<% session.setMaxInactiveInterval(7200);%>

<html>
	<head>
		<title>eCatalog</title>
		<link rel=stylesheet type="text/css" href="../../css/power.css">
	</head>

	<frameset rows="40, *" cols="*" frameborder="0">
		<frame name="top" src="navbar.jsp" marginwidth="0" marginheight="0" scrolling="no" FRAMEBORDER="true">
		<frame name="bottom" src="initiateframe.jsp?catalog=<%=request.getParameter("catalog")%>&databean=<%=request.getParameter("databean")%>&carturl=<%=request.getParameter("carturl")%>" 
				marginwidth="0" marginheight="0" scrolling="Auto" FRAMEBORDER="No">
	</frameset>


</html>

<%@ include file="../../common/ecatalog/footer.jsp" %>


<!-- end jsp\common\ecatalog\main.jsp-->
