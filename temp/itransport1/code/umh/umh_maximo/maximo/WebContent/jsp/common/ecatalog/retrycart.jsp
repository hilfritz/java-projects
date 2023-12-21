<!-- begin jsp\common\ecatalog\retrycart.jsp-->
<%--
*************************************************************************************
Name	:	retrycart.jsp
	
Page displayed to user if they want to retry or cancel the shopping cart retieval

Copyright 2001 MRO Software, Inc.
*************************************************************************************
--%>
<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.common.ecatalog.*" %>
<%@ include file="../../common/ecatalog/header.jsp" %>

<html>
	<head>
		<title>eCatalog</title>
		<link rel=stylesheet type="text/css" href="../../css/maximo.css">
	</head>
	<body>
		<BR>
		<BR>
		<BR>
		<BR>
		<BR>
		<BR>
		<center>
			The system was unable to retrieve the shopping cart from the catalog provider.
			<BR>
			<BR>
			Error: <%=GetCart.getErrorMessage(pageContext)%>
			<BR>
			<BR>Would you like to <a href="getcartframe.jsp">retry</a>
			or
			<a href="getcart.jsp?exit=true" target="_top">cancel</a>.
		</center>
		<BR>
	</body>
</html>

<%@ include file="../../common/ecatalog/footer.jsp" %>
<!-- end jsp\common\ecatalog\retrycart.jsp-->
