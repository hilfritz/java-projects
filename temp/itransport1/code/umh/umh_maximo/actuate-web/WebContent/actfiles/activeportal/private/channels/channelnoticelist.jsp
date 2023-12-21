<%--	
	@author 	Actuate Corporation
				Copyright (C) 2003 Actuate Corporation. All rights reserved.
	@version	1.0
	$Revision:: $
	
	Description: Displays list of job notices for the user specified channel name. 
	If the channel name is specified as "__personal", then the job notices 
	for that user is obtained.
		
	Supported URL parameters:
		__channel 	= 	< name of the channel >
		clearFilter = 	< clear the filter >
		Filter		=	< filter to be used for job name >
		HomeFolder		
		
	Expected JavaBeans:
		

--%>

<%@ page contentType="text/html; charset=utf-8" %>
<%@ page import="org.apache.struts.util.RequestUtils,
	org.apache.struts.action.Action, com.actuate.reportcast.utils.StaticFuncs, javax.servlet.jsp.*" %>
<%@ taglib uri="/struts-template" prefix="template" %>
<%@ taglib uri="/struts-bean" prefix="bean" %>
<%	
	String whichTitle = StaticFuncs.getBrowserTitle( pageContext ); 
	String pageTitle = RequestUtils.message(pageContext, Action.MESSAGES_KEY, Action.LOCALE_KEY, "TBAR_CHANNELS",  null); %>

<template:insert template="/private/templates/template.jsp">
	<template:put name="title" direct="true">
		<bean:message key="<%=whichTitle%>" arg0="<%=pageTitle%>" />
	</template:put>
	<template:put name="banner" content="/private/common/banner.jsp" />
	<template:put name="sidebar" content="/private/common/sidebar.jsp" />
	<template:put name="content" content="/private/channels/channelnoticelistcontent.jsp" />
</template:insert>