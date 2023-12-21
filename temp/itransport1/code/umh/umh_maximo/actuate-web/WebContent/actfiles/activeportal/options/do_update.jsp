
<%--
	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.

	This page handles the action of updating a user's properties.
	It uses the updateUser tag to update the user.

	PATH     : do_update.jsp
	LEVEL    : 0
	LOCATION : N/A

	PARAMETERS :

	email					E-mail address to be set for the user.
	oldKey					The existing password for the user.
	newKey					The password to be set for the user.
	confirmKey				The password to be set for the user.

	docChanFilters 			true|false|on|off			Browser settings to enable/disable filters for Document/Channel pages
	requestFilters			true|false|on|off 			Browser settings to enable/disable the filters for Request pages.
	viewNewBrowserWindow	true|false|on|off	Browser settings to enable/disable the option for Document Viewing.
	newLocale				The locale to be set for the user.
	newTimeZone				The timezone to be set for the user.

	succEmail		Generation of email notification for successful requsts.
	succComp		Generation of completed request notice for successful requsts.
	failEmail		Generation of email notification for failed requsts.
	failComp		Generation of completed request notice for failed requsts.
	channels		Channel name to which a user must be subscribed.
	subscribeById[n]Channel id to which a user must be subscribed.
	
	For example:
		http://localhost:8700/acweb/options/do_update.jsp?email=user@actuate.com&viewNewBrowserWindow=true&newLocale=en_US&newTimeZone=PST&subscribeById[0]=1&subscribeById[1]=3
		http://localhost:8700/acweb/options/do_update.jsp?channels=actuate&channels=disney
		

--%>

<%@ page import="com.actuate.reportcast.utils.StaticFuncs" %>
<% StaticFuncs.sendRedirectURL( request, response, "/options/save.do", null); %>

