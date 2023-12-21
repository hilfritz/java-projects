
<%--
	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.
	
	PATH     : index.jsp
	
	PARAMETERS :
	homeFolder = <string> ; required for random access to 'My Documents'
	userID = The username as specified in the login page or returned by the security manager
	volume = The volume name to which the user is connected to
	authID = An authentication ID that is internally obtained
	serverURL = <string>
	locale = <string>
	timezone = <string>

	subpage = Displays the list of jobs in the specified state.
		< values could be: _completed, _pending, _running, _scheduled >
	
	applyFilter = specify whether or not to applyfilter.
	cbsuccess   =
	cbfail	    =
	
--%>

<jsp:forward page="/selectjobs.do" />