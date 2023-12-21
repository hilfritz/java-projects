<%-- 
    Document   : Template.jsp
    Modified on : Feb 8, 2012, 10:46:05 AM
    Author     : HLT
--%>

<%@page import="java.util.Collections,
                java.util.List, 
                java.util.Iterator,
                java.util.ArrayList,
                itransport.stm.*,
                itransport.stm.constants.StaticConstant,
                itransport.stm.dao.entity.StatFunc,
                itransport.stm.dao.entity.StatAdminFunc,
                itransport.stm.dao.vo.StatUserVO,
                itransport.stm.constants.basecode.FunctionTypeCode,
                itransport.stm.utils.SessionUtil,
                org.apache.commons.lang.StringUtils" %>

<%!
    String[] arrLinkTitle = {"Report Listing", "Upload/Download", "Report Configuration", 
                             "View GIS Map", "Route Editing", "Admin Function", "Discoverer Plus",
                             "Change Password", "Logout"};
    
    String[] arrLinkHref = {"ReportListingMain.jsp", "UploadDownloadMain.jsp", "ReportConfigurationMain.jsp", 
                            "ViewGISMap.jsp", "RouteEditingMain.jsp", "AdminFunctionsMain.jsp"};
        
%>

<%

   SessionUtil sessionUtil = SessionUtil.getInstance();
   sessionUtil.setHttpResponse(response);
   sessionUtil.setHttpRequest(request);
   if (!sessionUtil.checkValidSession())
	 return;
   
   List reportList = sessionUtil.getFunctionType(FunctionTypeCode.REPORT.getKey());
   
   List uploadDownloadList = sessionUtil.getFunctionType(FunctionTypeCode.UPLOAD_DOWNLOAD.getKey());
   
   List reportConfigList = sessionUtil.getFunctionType(FunctionTypeCode.REPORT_CONFIG.getKey());
   
   List gisMapList = sessionUtil.getFunctionType(FunctionTypeCode.VIEW_GIS_MAP.getKey());
   
   List routeEditingList = sessionUtil.getFunctionType(FunctionTypeCode.ROUTE_EDITING.getKey());
   
   List adminFuncList = sessionUtil.getAdminFunction();
   
   boolean hasDiscovererAccess = sessionUtil.checkIsDiscovererUser();
   
%>

<html>

    <head>
        <title>i-Transport Statistical Module</title>
        <link rel="stylesheet" href="css/head.css" type="text/css">
    </head>

    <%@ include file="webaddress.jsp" %>
    
    <script language="javascript">
        
        function popMsg(Msg){
            alert(Msg);
            top.document.location = "<%=STATweb%>Template.jsp";
        }
        
        function LogOut(msg)
        {
            var isLogOff = confirm(msg);

            if(isLogOff == true)
            {
                top.document.location = "<%=STATweb%>logoff";
            }
        }
    </script>
    
<body topmargin="0">
    
    <div>
        <table width="100%" bgcolor="#ffffff" >
            <tr>
                <td width="88%" align="center"><img src="images/stm logo small.jpg" align="center"></td>
            </tr>
        </table>
        <table width="100%" bgcolor="#ffffff" >
            <tr>
                <td align="right" valign="bottom" class="username_attr">Welcome to STM "<b><%= sessionUtil.getUser().getUsername() %></b>"</td>
            </tr>
        </table>
    </div>
    
    <div id="header">

        <ul>  

            <%
            if (!sessionUtil.checkIsSpecialUser()) 
            {
            %>  
                    <%

                    if (reportList != null && reportList.size() > 0)
                    {
                    %>
                        <li><a href="<%=STATweb%><%=arrLinkHref[0]%>" class="current" target="main"><%=arrLinkTitle[0]%></a></li>
                    <% } %>

                    <%
                    if (uploadDownloadList != null && uploadDownloadList.size() > 0)
                    {
                    %>
                        <li><a href="<%=STATweb%><%=arrLinkHref[1]%>" target="main"><%=arrLinkTitle[1]%></a></li>
                    <% } %>

                    <%
                    for (Iterator itr = reportConfigList.iterator(); itr.hasNext(); )
                    {
                            StatFunc statFunc = (StatFunc) itr.next();
                            if (StringUtils.isEmpty(statFunc.getFuncPath()))
                                    continue;
                    %>
                        <li><a href="<%=STATweb%><%=arrLinkHref[2]%>" target="main"><%=arrLinkTitle[2]%></a></li>
                    <% } %>

                    <%
                    if (gisMapList != null && gisMapList.size() > 0)
                    {
                    %>
                        <li><a href="<%=STATweb%><%=arrLinkHref[3]%>" target="main"><%=arrLinkTitle[3]%></a></li>
                    <% } %>

                    <%
                    if (routeEditingList != null && routeEditingList.size() > 0)
                    {
                    %>
                        <li><a href="<%=STATweb%><%=arrLinkHref[4]%>" target="main"><%=arrLinkTitle[4]%></a></li>
                    <% } 
                    
            }else if (sessionUtil != null && sessionUtil.checkIsAdministrator()) { 

                if (sessionUtil.checkIsSpecialUser()) 
                {
                %>
                    <li><a href="<%=STATweb%><%=arrLinkHref[0]%>" class="current" target="main"><%=arrLinkTitle[0]%></a></li>
                    <li><a href="<%=STATweb%><%=arrLinkHref[1]%>" target="main"><%=arrLinkTitle[1]%></a></li>
                    <li><a href="<%=STATweb%><%=arrLinkHref[2]%>" target="main"><%=arrLinkTitle[2]%></a></li>
                    <li><a href="<%=STATweb%><%=arrLinkHref[3]%>" target="main"><%=arrLinkTitle[3]%></a></li>
                    <li><a href="<%=STATweb%><%=arrLinkHref[4]%>" target="main"><%=arrLinkTitle[4]%></a></li>
            <%  
                    } 
            %>

            <%
                if (sessionUtil.checkIsSpecialUser() || adminFuncList != null && adminFuncList.size() > 0)
                {
            %>
                <li><a href="<%=STATweb%><%=arrLinkHref[5]%>" target="main"><%=arrLinkTitle[5]%></a></li>
            <%       } %>
            <% } %>

            <%
                if (sessionUtil.checkIsSpecialUser() || hasDiscovererAccess)
                {
            %>
                <li><a href="<%=DISCOVERweb%>" target="main"><%=arrLinkTitle[6]%></a></li>
            <%   }  %>
            
            <li><a href="<%=STATweb%>changepass" target="main"><%=arrLinkTitle[7]%></a></li>
            
            <li><a href="javascript:void()" onclick="LogOut('Do you really want to logout?');" target="main"><%=arrLinkTitle[8]%></a></li>
            
        </ul>    

    </div> 
           
            
    <div id="body_type">
       <iframe width="100%" height="660" name="main" src="ReportListingMain.jsp" scrolling="auto" frameborder="0">
            <p>This page uses frames, but your browser doesn't support them.</p>
       </iframe>
    </div>
            
    <hr>
            
    <div id="footer" align="center">
        <table>
            <tr>
                <td><img src="images/lta logo.jpg"></td>
                <!--<td>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</td>
                <td align="center"><img src="images/steria.jpg"></td>-->
            </tr>
        </table>
    </div>    
            
            
</body>    


</html>


