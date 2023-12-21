<!-- begin jsp\common\ecatalog\getcartframe.jsp-->
<%--
*************************************************************************************
Name	:	getcartframe.jsp

Frameset used to diaply the getting cart message and invoking the getcart page.
This is done as two separate frames so the user gets a message while it is 
processing.	

Copyright 2001 MRO Software, Inc.
*************************************************************************************
--%>
<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.common.ecatalog.*" %>
<%@ include file="../../common/ecatalog/header.jsp" %>

<%
	if (GetCartFrame.handleRequest(pageContext))
		return;
%>

<html>
	<head>
		<title>eCatalog</title>
		<link rel=stylesheet type="text/css" href="../../css/maximo.css">
	</head>

	<frameset rows="100%, *" cols="*" frameborder="0">
		<frame name="a" src="getcartmessage.jsp" marginwidth="0" marginheight="0" scrolling="Auto" FRAMEBORDER="No">
		<frame name="b" src="getcart.jsp" marginwidth="0" marginheight="0" scrolling="Auto" FRAMEBORDER="No">
	</frameset>
</html>

<%@ include file="../../common/ecatalog/footer.jsp" %>
<!-- end jsp\common\ecatalog\getcartframe.jsp-->
