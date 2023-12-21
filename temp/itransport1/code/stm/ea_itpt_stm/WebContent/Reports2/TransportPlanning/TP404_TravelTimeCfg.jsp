<%-- 
    Document    : TP404_TravelTimeCfg.jsp
    Created     : Feb 8, 2012, 10:46:05 AM

    History     : 

    Date           User        Comments
    31.05.2012      HT         Modified 
--%>

<%@ include file="../../websession.jsp"%>

<html>

    <head>
        <title>Edit Route Version Page</title>
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
    </head>

    <%@ include file="../../webspecifics2.jsp"%>

    <frameset cols="400,*">

        <frame name="routeinfo" src="<%=TransportPlanningDir%>TravelTimeRepList.jsp<%=paramStr%>" >

        <!--<frame name="gisroute" src="http://stmmap.itransport/website/STMRoute/">-->
        <frame name="gisroute" src="http://stmmap.itransport/website/ISMRoute/">

        <noframes>

            <body>

            <p>This page uses frames, but your browser doesn't support them.</p>

                src="http://stmmap.itransport/website/ISMRoute/"

            </body>

        </noframes>

    </frameset>



</html>

