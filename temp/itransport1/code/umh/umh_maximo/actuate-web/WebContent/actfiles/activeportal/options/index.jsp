
<%--
	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.
	
	This page represents the outermost shell that holds
	all components of the JSP RC User Interface. This page
	forms the root for the "Options" feature.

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
	String selectedTab = "general";
	String subPage = request.getParameter( "__subpage" );
	if ( subPage != null ) {
		selectedTab = subPage;
	}	
%>

<jsp:forward page="/options.do">

	<jsp:param name="selectedTab" value="<%= selectedTab %>"/>

</jsp:forward>
