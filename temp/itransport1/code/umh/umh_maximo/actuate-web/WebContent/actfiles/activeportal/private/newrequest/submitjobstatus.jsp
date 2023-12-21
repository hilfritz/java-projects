<%-- --------------------------------------------------------------------------
	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.
	
	Description:	
		included by submitjobstatus.jsp
		
	Accessed URL parameters:
		none
-------------------------------------------------------------------------- --%>
<%@ page contentType="text/html; charset=utf-8" %>
<%@ page import="org.apache.struts.util.RequestUtils,
	org.apache.struts.action.Action, com.actuate.reportcast.utils.StaticFuncs" %>



<%-- TAG LIBRARIES ------------------------------------------------------- --%>
<%@ taglib uri="/struts-bean" prefix="bean" %>
<%@ taglib uri="/struts-template" prefix="template" %>

<% 
	String whichTitle = StaticFuncs.getBrowserTitle( pageContext ); 
	String pageTitle = RequestUtils.message(pageContext, Action.MESSAGES_KEY, Action.LOCALE_KEY, "TBAR_ACTION_STATUS",  null); %>

<template:insert template="/private/templates/template.jsp">
	<template:put name="title" direct="true">
		<bean:message key="<%=whichTitle%>" arg0="<%=pageTitle%>"/>
	</template:put>
	<template:put name="banner" content="/private/common/banner.jsp" />
	<template:put name="sidebar" content="/private/common/sidebar.jsp" />
	<template:put name="content" content="/private/newrequest/submitjobstatuspage.jsp" />
</template:insert>
