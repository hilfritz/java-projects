<%-- 
    Document    : SetViewGISMap.jsp
    History     : 

    Date           User        Comments
    08.06.2012      HT         Modified the page
--%>

<%@ include file="websession.jsp"%>

<html>
    
    <head>
        <meta http-equiv="PRAGMA" content="NO-CACHE">
        <title>STM GIS Map</title>
        <base target="main">
    </head>

    <%@ include file="webspecifics.jsp"%>

    <frameset ROWS="0,*" FRAMEBORDER="No" FRAMESPACING="0">
        
        <FRAME NAME="TopFrame" SRC="CheckSession.jsp" MARGINWIDTH="5" MARGINHEIGHT="0" SCROLLING="No" FRAMEBORDER="0" NORESIZE>	
            
        <FRAME NAME="MainFrame" SRC="http://stmmap.itransport/website/ISMMap/" MARGINWIDTH="5" MARGINHEIGHT="0" SCROLLING="No" FRAMEBORDER="0" NORESIZE>	

    </frameset>

    <noframes>
        <body>
            <p>This page required frames
        </body>
    </noframes>

</html>




