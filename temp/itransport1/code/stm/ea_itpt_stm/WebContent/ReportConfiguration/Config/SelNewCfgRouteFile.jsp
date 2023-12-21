<%-- 
    Document    : SelNewCfgRouteFile.jsp
    History     : 

    Date           User        Comments
    15/05/2012      HT         Modified the script.
--%>

<%@ include file="../../websession.jsp"%>

<%
   List accessLevelList = new ArrayList();
   accessLevelList.add(AccessLevelCode.ADMINISTRATOR.getKey());
   accessLevelList.add(AccessLevelCode.NORMAL_USER.getKey());
   if (!sessionUtil.checkAccessLevel(accessLevelList, true))
     return;

    String ReportName= (request.getParameter("ReportName") != null)?request.getParameter("ReportName"): "";
    String ReportVer = (request.getParameter("ReportVer") !=null)? request.getParameter("ReportVer") : "-1";
    String LatestVer = request.getParameter("LatestVer");
    String ReportS_No= request.getParameter("ReportS_No");
%>

<html>
    
    <head>
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <title>Show Available Route Files For Config. File Editing</title>
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>  
    </head>
    
    <%@ include file="../../webspecifics.jsp"%>
    
    <script language="javascript">
        function popCfgSaved(AlertMsg){
            alert(AlertMsg);
            document.location="<%=ReportConfigDir%>EditCfg.jsp?ReportName=<%=ReportName%>&ReportS_No=<%=ReportS_No%>";
        }
    </script>

    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

    <body>
        
        <div align="center">

            <div align="center" style="width: 700px; margin-top: 2%">
            
            <br><p><b><font color="#2e4057" size="3" face="Arial">Traffic Management - Edit Configuration File : <%=ReportName%> - Version: <%=ReportVer%></font></b></p>

        <%
                int i, j, found;
                int totalCfgRouteFile=0, totalAllRouteFile=0;
                int listBoxSize=0;

                String routeFile;
                String CfgRouteFile[];
                String AllRouteFile[];
                String AllRouteDesc[];

                CfgRouteFile = new String[150];
                AllRouteFile = new String[150];
                AllRouteDesc = new String[150];

                for(i=0; i<50; i++){
                        CfgRouteFile[i] = "";
                        AllRouteFile[i] = "";
                        AllRouteDesc[i] = "";
                }

                /************** Get route group information from configure file ********************/

                i = 0;

                MYdboBean.setSQLQuery("SELECT DISTINCT filename FROM dbo.TM_CONFIG_DATA t, "
                        + " table(t.ROUTE_FILE) p where REPORTNAME = '" + ReportName.trim()
                        + "' AND VERSION = " + ReportVer);	
                try{
                    MYdboBean.makeConnection();												
                    if(MYdboBean.checkStatement()){											
                        if(MYdboBean.RunQuery()){											
                            while(MYdboBean.getNextRec()){									
                                CfgRouteFile[i++] = MYdboBean.getStrColumn("filename");
                            }
                            totalCfgRouteFile = i;
                        }
                    }
                }catch(Exception e){
                    MYdboBean.takeDown();
                    e.printStackTrace();
                }

                MYdboBean.takeDown();

                /**************************************************************************************/

                /************** Get All route group information ********************/

                i = 0;

                MYdboBean.setSQLQuery("SELECT DISTINCT filename, Route_Desc from dbo.ROUTE_LINK_MAPPING order by filename");

                try{
                    MYdboBean.makeConnection();												
                    if(MYdboBean.checkStatement()){											
                        if(MYdboBean.RunQuery()){											
                            while(MYdboBean.getNextRec()){									
                                AllRouteFile[i] = MYdboBean.getStrColumn("filename");
                                AllRouteDesc[i++] = MYdboBean.getStrColumn("Route_Desc");
                            }
                            totalAllRouteFile = i;
                        }
                    }
                }catch(Exception e){
                    MYdboBean.takeDown();
                    e.printStackTrace();
                }

                MYdboBean.takeDown();

                /**************************************************************************************/

                listBoxSize = totalAllRouteFile - totalCfgRouteFile;

                %>

                <form method="GET" action="<%=ReportConfigDir%>SelNewCfgRouteVer.jsp">

                    <p><b><font color="#2e4057" size="2" face="Arial">Select Route File (s)</font></b><br> <select size="<%=listBoxSize%>" name="SelRouteFile" multiple>
                    <%
                    for(i=0; i<totalAllRouteFile; i++){
                            found = 0;
                            for(j=0; j<totalCfgRouteFile; j++){
                                    if(AllRouteFile[i].equals(CfgRouteFile[j]))	found = 1;
                            }
                            if(found == 0){
                            %>
                                    <option value="<%=AllRouteFile[i]%>"><%=AllRouteFile[i]%> - <%=AllRouteDesc[i]%></option>
                            <%
                            }
                    }
                            %>
                    </select>	<br>	
                    
                    <input type="hidden" value="<%=ReportName%>" name="ReportName">
                    <input type="hidden" value="<%=ReportVer%>" name="ReportVer">
                    <input type="hidden" value="<%=LatestVer%>" name="LatestVer">
                    <input type="hidden" value="<%=ReportS_No%>" name="ReportS_No">

                    <p align="center">
                        <input type="submit" value="Submit" id="jButton" style="font-size: 8pt" name="B1">
                        <input type="button" value="Return" id="jButton2" tabindex="3" name="B1" style="font-size: 8pt" name="B5" onClick="javascript:history.back()">
                    </p>

                </form>

            </div>
                    
        </div>

    </body>
    
</html>