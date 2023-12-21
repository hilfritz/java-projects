<%--	

	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.

	Description:	This page is to list the available documents for viewing, run. It will also list
					the actuate query the login user can access.

	Supported URL	name 	 	= <String>	file name + version.
	parameters:		version 	= <integer>	 
					objectID 	= <String>  
					Id		 	= <String>		

	(Note: in addition to the common parameters )

	Expected JavaBeans:
					userinfobean 	class="com.actuate.activeportal.beans.UserInfoBean" 	scope="session" 
					fileDetails  	class="com.actuate.schemas.File 					scope="request"
					archiveRule	 	class="com.actuate.schemas.ArchiveRule" 			scope="request"
					fileTypeList	class="com.actuate.reportcast.utils.FileTypes"		scope="request"
--%>
<%@ page contentType="text/html; charset=utf-8" %>
<%@ page import="org.apache.struts.util.RequestUtils, org.apache.struts.action.Action, com.actuate.reportcast.utils.StaticFuncs" %>

<%@ taglib uri="/struts-template" prefix="template" %>
<%@ taglib uri="/struts-bean" prefix="bean" %>
<%	
	String whichTitle = StaticFuncs.getBrowserTitle( pageContext ); 
	String pageTitle = RequestUtils.message(pageContext, Action.MESSAGES_KEY, Action.LOCALE_KEY, "TBAR_DOCUMENTS",  null); 
%>

<template:insert template="/private/templates/template.jsp">
	<template:put name="title" direct="true">
		<bean:message key="<%=whichTitle%>" arg0="<%=pageTitle%>" />
	</template:put>
	<template:put name="banner" content="/private/common/banner.jsp" />
	<template:put name="sidebar" content="/private/common/sidebar.jsp" />
	<template:put name="content" content="/private/filesfolders/filedetailcontent.jsp" />
</template:insert>





