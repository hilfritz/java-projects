<%-- 
    Document    : EMAS_Arterial_Network_Performance_Analysis.jsp
    Created     : Feb 8, 2012, 10:46:05 AM

    History     : 

    Date           User        Comments
    31.05.2012      HT         Modified 
--%>

<%@ include file="../../websession.jsp"%>

<html>

    <head>

    <title>Edit Route Version Page</title>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <%@ include file="../../webspecifics2.jsp"%>
    </head>



    <frameset cols="300,*">

    <frame name="routeinfo" src="<%=EMASDir%>ArtNetPACfg.jsp<%=paramStr%>">

    <frame name="gisroute" src="http://stmmap.itransport/website/ISMRoute/">

    <noframes>

    <body>

        <p>This page uses frames, but your browser doesn't support them.</p>

            src="http://stmmap.itransport/website/ISMRoute/"

    </body>

    </noframes>

    </frameset>


</html>

