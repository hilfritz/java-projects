<%-- --------------------------------------------------------------------------
	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.

	Description:	
		Run an existing query
-------------------------------------------------------------------------- --%>
<%@ page contentType="text/html; charset=utf-8" %>
<%@ page import="org.apache.struts.util.RequestUtils,
	org.apache.struts.action.Action,
	com.actuate.reportcast.utils.StaticFuncs,
	javax.servlet.jsp.*" %>


<%-- TAG LIBRARIES ------------------------------------------------------- --%>
<%@ taglib uri="/struts-bean" prefix="bean" %>
<%@ taglib uri="/struts-template" prefix="template" %>
<%@ taglib uri="/struts-logic" prefix="logic" %>



<%-- --------------------------------------------------------------------------
	Expected JavaBeans:
-------------------------------------------------------------------------- --%>
<jsp:useBean id="createQueryBean" class="com.actuate.activeportal.beans.CreateQueryBean"
	scope="session"/>

<%
	String whichTitle = "query.title";
	String pageTitle = (String)request.getAttribute("TITLE");
%>
	
<template:insert template="/private/templates/querytemplate.jsp">
	<template:put name="title" direct="true">
		<bean:message key="<%=whichTitle%>" arg0="<%=pageTitle%>" />
	</template:put>
	<template:put name="banner" content="/private/query/banner.jsp" />
	<template:put name="content" content="/private/query/runpage.jsp" />
</template:insert>




<jsp:include page="/private/common/errors/error.jsp" flush="true"/>