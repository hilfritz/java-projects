<!-- begin jsp\common\ecatalog\carterror.jsp-->
<%--
*************************************************************************************
Name	:	carterror.jsp
	
Displays an error that is encountered when process the shopping cart reply from the 
mro marketplace.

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
			An error was encountered while processing the shopping cart transaction.
			<BR>
			Error: <%=GetCart.getErrorMessage(pageContext)%>
			<BR>
			<BR>
			Please report this problem to your system administrator.
			<BR>
			Click <a href="getcart.jsp?exit=true" target="_top">here</a> to return to the requisition process.
		</center>
	</body>
</html>

<%@ include file="../../common/ecatalog/footer.jsp" %>
<!-- end jsp\common\ecatalog\carterror.jsp-->
