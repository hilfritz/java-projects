<!-- begin jsp\common\ecatalog\initiaterequest.jsp-->
<%--
*************************************************************************************
Name	:	initiaterequest.jsp
	
Make the request to the server to initaite the catalog session.

Copyright 2001 MRO Software, Inc.
*************************************************************************************
--%>
<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* , psdi.jsp.common.ecatalog.*" %>
<%@ include file="../../common/ecatalog/header.jsp" %>

<html>
	<head>
		<title>eCatalog</title>
		<link rel=stylesheet type="text/css" href="../../css/power.css">
	</head>
	<body>

		<%InitiateRequest.handleRequest(pageContext);%>

		<script language="javascript">

			function redirect()
			{
<% System.out.println("getURL = " + InitiateRequest.getURL(pageContext)); %>
				window.parent.location.replace("<%=InitiateRequest.getURL(pageContext)%>");
			}

			window.onload = redirect;

		</script>

	</body>
</html>

<%@ include file="../../common/ecatalog/footer.jsp" %>
<!-- end jsp\common\ecatalog\initiaterequest.jsp-->
