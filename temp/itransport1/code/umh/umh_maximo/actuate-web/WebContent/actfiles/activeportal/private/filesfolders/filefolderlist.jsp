<%--	
	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.
	
	Description:
	
	This page is to list the available documents for viewing, run. It will also list
	the actuate query the login user can access.
	
	Supported URL parameters:
	
	
	Expected JavaBeans:
	

--%>
<%@ page contentType="text/html; charset=utf-8" %>


<%@ taglib uri="/struts-template" prefix="template" %>
<%@ taglib uri="/struts-bean" prefix="bean" %>


<template:insert template="/private/templates/template.jsp">
	<template:put name="title" direct="true">
		Active Portal - [<bean:message key="TBAR_DOCUMENTS"/>]
	</template:put>
	<template:put name="banner" content="/private/common/banner.jsp" />
	<template:put name="sidebar" content="/private/common/sidebar.jsp" />
	<template:put name="content" content="/private/filesfolders/filefolderlistcontent.jsp" />
</template:insert>


