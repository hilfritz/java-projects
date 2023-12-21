
<%@ include file="websession.jsp"%>

<html>
    
    <head>
        <title>I-Transport Stat Module Welcome</title>
        <%@ include file="webaddress.jsp"%>
    </head>
    
    <frameset cols="320,*">
        <frame name="contents" target="mainPage" src="ReportListing.jsp" frameborder="0" scrolling="yes">
        <frame name="mainPage" src="Welcome.jsp" scrolling="auto" frameborder="0" >

        <noframes>

            <body topmargin="0">
                <p>This page uses frames, but your browser doesn't support them.</p>
            </body>

        </noframes>
    </frameset>

</html>
