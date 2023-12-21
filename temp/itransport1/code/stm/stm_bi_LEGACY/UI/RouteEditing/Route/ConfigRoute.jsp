<%-- 
    Document    : MainPage.jsp
    Author      : Harvy Torres
    Description : Configuration for the Routing
    History     : 

    Date           User        Comments
    15/05/2012      HT         Modified the page
--%>

<%@ include file="../../websession.jsp"%>

<html>
    
    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
        <title>Traffic Management - Edit / New Route</title>
        <%@ include file="../../webspecifics.jsp"%>
    </head>


    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

    <script language="javascript">
        function checkRouteGroup(form){

          if(form.SelRouteGroup.value == ""){
              alert("There is nothing to Edit!")
              return false;
          }   
          return true;
        }
        
        function createRoute(){
            document.location="<%=RouteEditDir%>CreateNewRoute.jsp";
        }
    </script>

    <body>
        
        <div align="center">

            <div align="center" style="width: 700px; margin-top: 2%">

            <br>
            <p><b><font color="#000000" size="3" face="Arial">Traffic Management - Edit / New Route</font></b></p><br><br>
            <p><font face="Times New Roman" size="5">Route Group Listing</font></p>
            <br>
            <table>
                <tr>
                    <td align="left">
                    <ol>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select one Expressway Corridor name.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select the month or week of current month of the report to be generated</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Set the threshold                         values for response and clearance in segments by km.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Click "Submit" button to generate report.</li></font>
                    </ol>
                    </td>
                </tr>
            </table>
            <br>
            
            <form name="ConfigRouteFrm" method="POST" target="_self" action="<%=RouteEditDir%>ShowRouteFile.jsp">
                
                <table border="1" cellpadding="0" cellspacing="0" width="300" style="border-style:1px ridge #2e4057">

                    <tr>
                        <td colspan="2" width="150" height="20">
                            <p align="center"><b><font color="#2e4057" face="Bookman Old Style" size="2">Route Group</font></b></p>
                        </td>
                    </tr>
                    
                    <tr>
                        <td bgcolor="#FFFFFF" width="150" align="center">

                            <select size="1" name="SelRouteGroup">
                            <%	
                                MYdboBean.setSQLQuery("SELECT DISTINCT ROUTE_GROUP FROM dbo.ROUTE_LINK_MAPPING");	// prepare sql
                                try{
                                    MYdboBean.makeConnection();												// connect
                                    if(MYdboBean.checkStatement()){											// create stmt
                                        if(MYdboBean.RunQuery()){											// exe. query, get rs
                                            while(MYdboBean.getNextRec()){									// while get net rec
                                                %>
                                                <option value="<%=MYdboBean.getStrColumn("ROUTE_GROUP")%>">
                                                    <%=MYdboBean.getStrColumn("ROUTE_GROUP")%>
                                                </option>
                                                <%
                                            }
                                        }
                                    }
                                }catch(Exception e){
                                    MYdboBean.takeDown();
                                    e.printStackTrace();
                                }
                                MYdboBean.takeDown();
                            %>
                            </select>

                        </td>

                        <td bgcolor="#FFFFFF" width="150" height="30" align="center"><font color="#0000FF">&nbsp;
                            <input type="submit" value="Edit" id="jButton" tabindex="3" name="B1" style="font-size: 8pt" onclick="javascript:checkRouteGroup(document.ConfigRouteFrm);"></font>
                        </td>
                    </tr>

                </table>
                            
            </form>
                            
            <p align="center">
                <input type="button" value="Create New Route" id="jButton2" name="B1" tabindex="3" onclick="javascript:createRoute();">
            </p>    

            </div>
                            
        </div>  
        
    </body>

</html>
