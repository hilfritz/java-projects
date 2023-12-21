<!-- begin jsp\common\system\login.jsp -->

<%--
*********************************************************************************************************
Name: wflogin.jsp

This page displays the log in form for users when launched from email attachments.  It is automatically launched from main.jsp.

Copyright 2001 MRO Software, Inc
*********************************************************************************************************
--%>


<%@ page import= "psdi.jsp.beans.* , psdi.jsp.common.* , psdi.jsp.util.* " %>

<jsp:useBean scope="session" id="Authenticator" class="psdi.jsp.beans.Authenticator"/>

<%
Login.handleRequest(pageContext, Authenticator);
if ( !Login.IsConnect(Authenticator,request))
{
%>
	<jsp:forward page="../../common/system/login.jsp" />
<%
	return;
}
%>

<html>

<head>
<title>Login</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
<body background="../../images/loginbackgrd.jpg" style="background-repeat:no-repeat; backgroundattachment: fixed; background-position:top left" >

<form name="login" method="post" action="../../common/system/login.jsp">

	<center>
		<div id="warning" text-align='center' width='100%' >
			<p><B>MAXIMO</B> Is already running in another browser!!</p>
			<p>Please close the other browser session before launching <B>MAXIMO</B> from your e-mail attachment.<br>
		</div>
	</center>


</form>
</body>
</html>


<!-- end jsp\common\system\login.jsp -->

