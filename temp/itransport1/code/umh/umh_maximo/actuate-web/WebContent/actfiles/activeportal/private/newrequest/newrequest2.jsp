<%-- --------------------------------------------------------------------------
	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.

	Description:
		This same with newrequest.jsp, but this is used in management console,
		when we publish form ErdPro.

	Accessed URL parameters:
		none
-------------------------------------------------------------------------- --%>
<%@ page contentType="text/html; charset=utf-8" %>
<%@ page import="org.apache.struts.util.RequestUtils, org.apache.struts.action.Action, com.actuate.reportcast.utils.StaticFuncs" %>



<%-- TAG LIBRARIES ------------------------------------------------------- --%>
<%@ taglib uri="/struts-bean" prefix="bean" %>
<%@ taglib uri="/struts-logic" prefix="logic" %>
<%@ taglib uri="/struts-template" prefix="template" %>
<%
	String whichTitle = StaticFuncs.getBrowserTitle( pageContext ); 
	String pageTitle = RequestUtils.message(pageContext, Action.MESSAGES_KEY, Action.LOCALE_KEY, "TBAR_NEW_REQUEST",  null);
%>


<template:insert template="/private/templates/simpletemplate.jsp">
	<template:put name="title" direct="true">
		<bean:message key="<%=whichTitle%>" arg0="<%=pageTitle%>" />
	</template:put>
	<template:put name="banner" content="/private/common/simplebanner.jsp" />
	<template:put name="bodyAttribute" direct="true">
		bgColor="#ffffff" style="margin: 0"
	</template:put>
	<template:put name="content" content="/private/newrequest/newrequestpage.jsp" />
</template:insert>

<logic:present name="javaScriptCommands">
	<%= request.getAttribute("javaScriptCommands") %>
</logic:present>




