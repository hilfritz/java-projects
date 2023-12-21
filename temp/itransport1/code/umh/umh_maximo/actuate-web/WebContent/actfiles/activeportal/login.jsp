
<%--
	@author 	Actuate Corporation
			Copyright (C) 2003 Actuate Corporation. All rights reserved.
	@version	1.0
	
	This page represents the main JSP ReportCast entry page.
	It provides an interface to login by specifying properties
	such as the User Authentication Credentials, TimeZone and
	the Locale.

	PATH     : login.jsp
	LEVEL    : 0 (root page)
	LOCATION : full

	PARAMETERS :
	userID = The username as specified in the login page or returned by the security manager
	volume = The volume name to which the user is connected to
	authID = An authentication ID that is internally obtained
	server = <string>
	serverURL = <string>
	locale = <string>
	timezone = <string>
	targetPage =
	
--%>


<jsp:forward page="/login.do" />