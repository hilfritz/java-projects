<%--	

	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.


	Description:		This page is to list the available documents for viewing, run. It will also list
				the actuate query the login user can access.

	Supported URL		name 	= <String>
	parameters:		version = <integer>
				id 		= <String>
	(Note: in addition to the General ones )

	Expected JavaBeans:	userinfobean.

--%>

<%@ page contentType="text/html; charset=utf-8" %>
<%-- Tag libraries include	 --%>
<%@ taglib uri="/struts-template" prefix="template" %>
<%@ taglib uri="/struts-bean" prefix="bean" %>
<%@ taglib uri="/i18n" prefix="i18n" %>

<template:insert template="/private/templates/template.jsp">
	<template:put name="title" direct="true">
		<bean:message key="MSGT_DOCS" />
	</template:put>
	
	<template:put name="banner" content="/private/common/banner.jsp" />
	<template:put name="sidebar" content="/private/common/sidebar.jsp" />
	<template:put name="content" direct="true">
		<table border="0" width="100%" cellspacing="0" cellpadding="10">
			<tr>
				<td>
					<font id="fntStatus">
						<bean:message key="STATUS_INDICATOR" />
					</font>
				</td>
				
			</tr>
		</table>
		<table width="100%" border="0" cellspacing="0" cellpadding="5">
			<table width="100%" border="0" cellspacing="5" cellpadding="5">
				<tr>
					<td>
						<font id="fntStatus">
							<bean:message key="STATUS_SUCCESSFUL_DELETION" />
						</font>
					</td>
				</tr>
			</table>
		</table>
				
	</template:put>
</template:insert>

