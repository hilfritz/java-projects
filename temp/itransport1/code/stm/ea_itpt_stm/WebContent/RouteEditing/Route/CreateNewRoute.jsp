<%@ page language="java" import="itpt.stm.utils.SessionUtil"%>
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
        <frame name="gisroute" src="http://stmmap.itransport/website/ISMRoute/">

        <noframes>
            <body>
                <p>This page uses frames, but your browser doesn't support them.</p>
                //src="http://stmmap.itransport/website/STMRoute/"
	 	  src="http://stmmap.itransport/website/ISMRoute/"
            </body>
        </noframes>

    </frameset>

</html>

