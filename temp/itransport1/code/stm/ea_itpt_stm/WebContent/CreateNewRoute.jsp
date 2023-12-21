<%@ page language="java" import="itransport.stm.utils.SessionUtil"%>
<%
   SessionUtil sessionUtil = SessionUtil.getInstance();
   sessionUtil.setHttpResponse(response);
   sessionUtil.setHttpRequest(request);
   if (!sessionUtil.checkValidSession() || !sessionUtil.checkIsAdministrator(true))
     return;
%>

<html>
<head>
<title>Edit Route Version Page</title>
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
</head>

<frameset cols="31%,*">
  <frame name="routeinfo" src="NewRoute.jsp">
  <frame name="gisroute" src="http://136.10.1.232/website/STMRoute/">
  <noframes>
  <body>

  <p>This page uses frames, but your browser doesn't support them.</p>
  src="http://10.66.8.168/website/STMRoute/"

  </body>
  </noframes>
</frameset>

</html>
