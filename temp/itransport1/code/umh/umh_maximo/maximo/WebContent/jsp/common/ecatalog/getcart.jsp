<!-- begin jsp\common\ecatalog\getcart.jsp-->
<%--
*************************************************************************************
Name	:	getcart.jsp

Handles the processing of the shopping cart transaction from mro marketplace.	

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

		<%GetCart.handleRequest(pageContext);%>

			<script language="javascript">

				function redirect()
				{
				<%
				if (GetCart.wasError(pageContext))
				{
				%>
					window.parent.location.replace("<%=GetCart.getURL(pageContext)%>");
				<%
				}
				else
				{
				%>
					window.parent.parent.location.replace("<%=GetCart.getURL(pageContext)%>");
				<%
				}
				%>
				}

				window.onload = redirect;

		</script>

	</body>
</html>

<%@ include file="../../common/ecatalog/footer.jsp" %>
<!-- end jsp\common\ecatalog\getcart.jsp-->
