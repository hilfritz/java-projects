<%-- --------------------------------------------------------------------------
	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.
		
	Description:	
		included by optionsPage.jsp
		
	Accessed URL parameters:

		Server settings:
			email
			oldKey
			newKey
			confirmKey
			succEmail=on
			succComp=on
			failEmail=on
			failComp=on
			subscribeById[n]=<Integer>, the channel id

		Client cookies settings:
			docChanFilters=on
			requestFilters=on
			viewNewBrowserWindow=on
			newLocale=sq_AL,...,en_US,... (java locale)
			newTimeZone=PST,... see timezonemap.xml for available timezone IDS

		For example the following URL will directly save a user options.
			http://localhost:8700/acweb/options.do?save=true&email=user@actuate.com&succEmail=on&succComp=on&failEmail=off&failComp=off&subscribeById[0]=1
		or like this instead of using save=true
			http://localhost:8700/acweb/options/save.do?email=this.request@request.scope.only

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



<template:insert template="/private/templates/template.jsp">
	<%
		String whichTitle = StaticFuncs.getBrowserTitle( pageContext ); 
		String pageTitle = RequestUtils.message(pageContext, Action.MESSAGES_KEY,
                                       Action.LOCALE_KEY, 
                                       "TBAR_OPTIONS",
                                       null);
	 %>
	<template:put name="title" direct="true">
		<bean:message key="<%=whichTitle%>" arg0="<%= pageTitle %>"/>
	</template:put>
	<template:put name="banner" content="/private/common/banner.jsp" />
	<template:put name="sidebar" content="/private/common/sidebar.jsp" />
	<template:put name="content" content="/private/options/optionspage.jsp" />
</template:insert>



<jsp:include page="/private/common/errors/error.jsp" flush="true"/>


