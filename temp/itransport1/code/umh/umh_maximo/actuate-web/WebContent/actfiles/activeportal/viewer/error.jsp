<%--
	This JSP is the error page for all the JSPs of JSP Admin. It gets the error message
	from the exception or from the request and displays it.

	@author 	Actuate Corporation
				Copyright (C) 2003 Actuate Corporation. All rights reserved.
	@version	1.0
--%>

<%@ page language="java" isErrorPage="true"%>

<%
	String message ="";
	if ( exception == null )
	{
		message = request.getParameter("error");
	}
	else
	{
		exception.printStackTrace () ;

	}
%>

<html>

	<head>
		<title>Error</title>
	</head>
	<body leftMargin="5" text="black" topMargin="5">
	<%
		if( exception != null )
		{
	%>
		<%= ((ServletException)exception).getRootCause () %>
	<%
		}
	%>
	</body>
</html>
