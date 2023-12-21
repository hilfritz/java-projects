<%--	
	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.

	
	Description:
		
	Supported URL parameters:
		
	Expected JavaBeans:
	

--%>

<%@ page contentType="text/html; charset=utf-8" %>
<%@ page import="org.apache.struts.util.RequestUtils,
				 org.apache.struts.action.Action, com.actuate.reportcast.utils.StaticFuncs, javax.servlet.jsp.*" %>

<%@ taglib uri="/struts-template" prefix="template" %>
<%@ taglib uri="/struts-bean" prefix="bean" %>
<%	
	String whichTitle = StaticFuncs.getBrowserTitle( pageContext ); 
	String pageTitle = RequestUtils.message(pageContext, Action.MESSAGES_KEY, Action.LOCALE_KEY, "TBAR_EXISTING_REQUESTS",  null); %>


<template:insert template="/private/templates/template.jsp">
	<template:put name="title" direct="true">
		<bean:message key="<%=whichTitle%>" arg0="<%=pageTitle%>" />
	</template:put>
	<template:put name="banner" content="/private/common/banner.jsp" />
	<template:put name="sidebar" content="/private/common/sidebar.jsp" />
	<template:put name="content" content="/private/jobs/getjobdetailscontent.jsp" />
</template:insert>
