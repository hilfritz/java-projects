<%-- 
    Document    : DelCfgRouteFile.jsp
    History     : 

    Date           User        Comments
    15/05/2012      HT         Modified the script.
--%>

<%@ include file="../../websession.jsp"%>

<%
	String ReportName = (request.getParameter("ReportName") != null)?request.getParameter("ReportName"): "";
	String ReportVer  = (request.getParameter("ReportVer") !=null)? request.getParameter("ReportVer") : "-1";
	String LatestVer= request.getParameter("LatestVer");
	String DelRouteFile = (request.getParameter("DelRouteFile")!=null) ? request.getParameter("DelRouteFile"): "";
	String DelRouteVer= (request.getParameter("DelRouteVer") != null)?request.getParameter("DelRouteVer"):"-1";
%>

    <html>

        <head>
            <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
            <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
            <meta name="ProgId" content="FrontPage.Editor.Document">
            <title>Store Configured Performance Analysis Information Page</title>
            <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
        </head>
    
        <script>
            function popCfgDeleted(msg){
                alert(msg);
                document.location="<%=ReportConfigDir%>ShowCfgRoute.jsp?ReportName=<%=ReportName%>&ReportVer=<%=ReportVer%>";
            }
        </script>
        
        <%@ include file="../../webspecifics.jsp"%>

        <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>


        <body>

            <%
                    MYdboBean.setSQLQuery("delete from table(select route_file "
                            + "from dbo.TM_CONFIG_DATA where reportname='" + ReportName
                            + "' AND VERSION=" + ReportVer + ") where filename='"
                            + DelRouteFile + "' and file_ver=" + DelRouteVer);	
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
            
            <script>popCfgDeleted('Route file deleted!!')</script>

        </body>

</html>

