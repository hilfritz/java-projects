<%-- 
    Document    : DelRouteFile.jsp
    History     : 
    
    Date           User        Comments
    15.05.2012      HT         Modified. 
--%>

<%@ include file="../../websession.jsp"%>

<%
    String routeFile = request.getParameter("RouteFile");
    String routeVer  = request.getParameter("RouteVer");
    String routeGroup= request.getParameter("RouteGroup");
%>

<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <title>Store Configured Performance Analysis Information Page</title>
    </head>
    
    <%@ include file="../../webspecifics.jsp"%>

    <script language="javascript">
    function popMsg(msg){
        alert(msg);
        document.location = "<%=RouteEditDir%>ShowRouteFile.jsp?SelRouteGroup=<%=routeGroup%>";
    }
    </script>
    
    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

    <body>
        <%
            String sql="";

            sql = "delete From dbo.ROUTE_LINK_MAPPING where FILENAME='";
            if (routeFile != null)
            {
                    sql = sql.concat(routeFile);
            }
            sql = sql.concat("' AND VERSION=");
            if (routeVer != null)
            {
                    sql = sql.concat(routeVer);
            }
            else
            {
                    //modified by suharman 5/10/2011
                    sql = sql.concat("-1");
            }

            MYdboBean.setSQLQuery(sql);	
            try{
                    MYdboBean.makeConnection();												
                    if(MYdboBean.checkStatement()){											
                            MYdboBean.RunUpdate();
                    }
            }catch(Exception e){
                MYdboBean.takeDown();
                e.printStackTrace();
            }
            MYdboBean.takeDown();
        %>
        <script>popMsg('Route file deleted!!')</script>

    </body>

</html>

