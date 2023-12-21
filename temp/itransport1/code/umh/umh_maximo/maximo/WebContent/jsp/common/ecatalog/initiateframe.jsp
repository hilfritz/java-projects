<!-- begin jsp\common\ecatalog\initiateframe.jsp-->
<%--
*************************************************************************************
Name	:	initframe.jsp
	
Frameset used for the ecatalog request setup. Frameset is used so the user gets a message
while the processing is done.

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

	<frameset rows="100%, *" cols="*" frameborder="0">
		<frame name="a" src="initiaterequestmessage.jsp?catalog=<%=request.getParameter("catalog")%>" marginwidth="0" marginheight="0" scrolling="Auto" FRAMEBORDER="No">
		<frame name="b" src="initiaterequest.jsp?catalog=<%=request.getParameter("catalog")%>&databean=<%=request.getParameter("databean")%>&carturl=<%=request.getParameter("carturl")%>"
			marginwidth="0" marginheight="0" scrolling="Auto" FRAMEBORDER="No">
	</frameset>

</html>

<%@ include file="../../common/ecatalog/footer.jsp" %>

<!-- end jsp\common\ecatalog\initiateframe.jsp-->
