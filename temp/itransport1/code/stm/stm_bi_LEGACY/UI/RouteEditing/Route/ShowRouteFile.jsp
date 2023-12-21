<%-- 
    Document    : ShowRouteFile.jsp
    History     : 

    Date           User        Comments
    15/05/2012      HT         Modified the page
--%>


<%@ include file="../../websession.jsp"%>

<% String routeGroup= (request.getParameter("SelRouteGroup") != null) ? request.getParameter("SelRouteGroup") : ""; %>

<html>
    
    <head>
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <title>Route Files Listing </title>
        <%@ include file="../../webspecifics.jsp"%>
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
    </head>

    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

    <script language="javascript">
        function editRoute(routegroup, routefile, routever){
            document.location = "<%=RouteEditDir%>EditRphVer.jsp?RouteFile=" + routefile + "&RouteVer=" + routever + "&SelRouteGroup=" + routegroup;
        }

        function deleteRoute(routegroup, routefile, routever){
            if(confirm('Confirm to delete routefile: ' + routefile + '- version: ' + routever) == true)
            {
                document.location="<%=RouteEditDir%>DelRouteFile.jsp?RouteFile=" + routefile + "&RouteVer=" + routever + "&RouteGroup=" + routegroup;
            }
            else{
                var url= "<%=RouteEditDir%>ShowRouteFile.jsp?SelRouteGroup=" + routegroup;
            }
        }
        
        function loadPrevPage(){
            document.location =  "<%=RouteEditDir%>ConfigRoute.jsp?";
        }
    </script>

    <body>
        
        <div align="center">

            <div align="center" style="width: 1024px;">

            <br>
            <p><b><font color="#000000" size="3" face="Arial">Traffic Management - Edit Route File : Group <%=routeGroup%></font></b></p><br><br>

            <form name="EditRouteFrm">
                
                <table border="1" cellpadding="0" cellspacing="0" width="80%" style="border-style:1px ridge #2e4057">
                    <tr>
                        <td align="center" height="20">
                            <b><font face="Times New Roman" size="3" color="#2e4057">Route File</font></b>
                        </td>
                        
                        <td align="center" height="20">
                            <p><b><font face="Times New Roman" size="3" color="#2e4057">Version - Description</font></b></p>
                        </td>
                        
                        <font face="Times New Roman" size="5">
                        <td align="center" height="20">&nbsp;</td>
                        <td align="center" height="20">&nbsp;</td>
                    </tr>
                        <%	
                                String filename="";
                                String strVer="";
                                String strDes="";
                                int i, totalRouteFile=0, row=1;
                                String sql = "";
                                String routefile[];

                                routefile = new String[100];

                                for(i=0; i<100; i++){
                                        routefile[i] = "";
                                }

                                sql = "SELECT distinct FILENAME FROM ROUTE_LINK_MAPPING where ROUTE_GROUP='" + routeGroup + "' order by FILENAME ASC";

                                i = 0;
                                MYdboBean.setSQLQuery(sql);	
                                try{
                                        MYdboBean.makeConnection();												
                                        if(MYdboBean.checkStatement()){											
                                                if(MYdboBean.RunQuery()){											
                                                        while(MYdboBean.getNextRec()){									
                                                                filename= MYdboBean.getStrColumn("FILENAME");
                                                                routefile[i++] = filename;
                                                        }
                                                        totalRouteFile = i;
                                                }
                                        }
                                }catch(Exception e){
                                        MYdboBean.takeDown();
                                        %>
                                                <script>alert('Access database error !!')</script>
                                        <%
                                }
                                MYdboBean.takeDown();
                                
                                for(i=0; i<totalRouteFile; i++){
   
                                %>
                                        <tr>
                                            <td align="center" height="30" style="font-family: Arial; font-size: 10pt"><%=routefile[i]%></font></td>
                                            <td height="30" align="left">
                                                &nbsp;<select size="1" name="RouteVer<%=i%>" style="width:auto">
                                            <%
                                                    sql = "SELECT VERSION,ROUTE_DESC FROM ROUTE_LINK_MAPPING where FILENAME='";
                                                    sql = sql.concat(routefile[i]);
                                                    sql = sql.concat("' order by VERSION");

                                                    MYdboBean.setSQLQuery(sql);	
                                                    try{
                                                            MYdboBean.makeConnection();												
                                                            if(MYdboBean.checkStatement()){											
                                                                    if(MYdboBean.RunQuery()){											
                                                                            while(MYdboBean.getNextRec()){									
                                                                                    strVer= MYdboBean.getStrColumn("VERSION");
                                                                                    strDes= MYdboBean.getStrColumn("ROUTE_DESC");
                                                                                    %>
                                                                            <option value="<%=strVer%>"><%=strVer%> - <%=strDes%></option>
                                                                            <%
                                                                            }
                                            %>
                                                </select>
                                            </td>
                                            <td align="center" height="30">
                                                <p><input type="button" id="jButton<%=row = row + 1%>" style="font-size: 8pt" value="Edit" name="B3"  onclick="javascript: return editRoute('<%=routeGroup%>', '<%=routefile[i]%>', EditRouteFrm.RouteVer<%=i%>.value);"></p>
                                            </td>
                                            <td align="center" height="30">
                                                <input type="button" id="jButton<%=row = row + 1%>" style="font-size: 8pt" value="Delete" name="B4" onclick="javascript: return deleteRoute('<%=routeGroup%>', '<%=routefile[i]%>', EditRouteFrm.RouteVer<%=i%>.value);">
                                            </td>
                                        </tr>
                                            <%

                                                                }// if
                                                        }// if
                                                }catch(Exception e){
                                                    MYdboBean.takeDown();
                                                    e.printStackTrace();
                                                }
                                                MYdboBean.takeDown();	
                                            }
                                        %>
                </table>
                    
                <p align="center">
                    <input type="button" value="Return" id="jButton<%=row = row + 1%>" tabindex="3" name="B1" style="font-size: 8pt" onClick="javascript: return loadPrevPage();">
                </p>
                
            </form>
                    
            </div>
                
        </div>

    </body>
    
</html>
