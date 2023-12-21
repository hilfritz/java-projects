<%--
	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.

	Description: Displays the job details / job notice details.
	
	PARAMETERS :
	userID = The username as specified in the login page or returned by the security manager
	volume = The volume name to which the user is connected to
	authID = An authentication ID that is internally obtained
	serverURL = <string>
	locale = <string>
	timezone = <string>
	
	jobid = Id of the job.
	channelname = channel Name 	( only for job notice )
	username = user name		( only for job notice )
	
--%>

<%@ page import="com.actuate.reportcast.utils.AcRequestHandlerBean" %>

<%
	AcRequestHandlerBean reqParaHandler = new AcRequestHandlerBean();
	reqParaHandler.setRequest(request);
	
	String forwardPage="";
	if ( reqParaHandler.getParameterFromHttpRequest( "channelname", null )!= null || reqParaHandler.getParameterFromHttpRequest( "username", null ) != null )
		forwardPage = "/getnoticejobdetails.do";
	else
		forwardPage = "/getjobdetails.do";
%>
<jsp:forward page="<%=forwardPage%>" />