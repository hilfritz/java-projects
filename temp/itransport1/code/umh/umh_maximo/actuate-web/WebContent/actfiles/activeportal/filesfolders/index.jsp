
<%--
	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.
	
	This page represents the outermost This page
	forms the root for the "Files & Folders" feature.

	PATH     : index.jsp
	LEVEL    : 0 (root page)
	LOCATION : N/A

	PARAMETERS :
	homeFolder = <string> ; required for random access to 'My Documents'
	userID = The username as specified in the login page or returned by the security manager
	volume = The volume name to which the user is connected to
	authID = An authentication ID that is internally obtained
	serverURL = <string>
	locale = <string>
	timezone = <string>
--%>
<%
	String subPage = request.getParameter( "subpage" );
	String forwardToAction = "/getfolderitems.do";
	if ( subPage!= null && subPage.equalsIgnoreCase("_detail") )
		forwardToAction = "/getfiledetails.do";
%>

<jsp:forward page="<%=forwardToAction%>" />

