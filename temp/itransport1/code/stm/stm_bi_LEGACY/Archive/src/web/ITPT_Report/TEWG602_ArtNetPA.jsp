
<%@ include file="../websession.jsp"%>

<%
   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "EMAS-019", rptType, true))
      return;
%>
<html>

<head>

<title>Edit Route Version Page</title>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
</head>



<frameset cols="31%,*">

  <frame name="routeinfo" src="ArtNetPACfg.jsp<%=paramStr%>">

  <frame name="gisroute" src="http://136.10.1.232/website/STMRoute/">

  <noframes>

  <body>



  <p>This page uses frames, but your browser doesn't support them.</p>

 src="http://10.66.8.168/website/STMRoute/"



  </body>

  </noframes>

</frameset>



</html>

