
<%--
	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.
	This is a global redirect entry point. It is exptected that the TargetURL has been set in the request scope. 

	PARAMETERS :
	targeturl: the target URL to redirect to.

--%>
<%@ page contentType="text/html; charset=utf-8" %>
<% 
	String targeturl = (String) request.getAttribute("targeturl");
	String isforward = (String) request.getAttribute("isforward");
	if ( isforward == "true")
	{%>
		<jsp:forward page="<%=targeturl%>" />
	<%}
	else	
	{
		response.sendRedirect(targeturl); 		
	}
		
%>

	
