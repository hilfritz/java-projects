<%-- 
    Document    : ShowCfgRoute.jsp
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
%>
<%
    //modified by suharman 10/6/2011
    String ReportName= (request.getParameter("ReportName") != null) ? request.getParameter("ReportName") : "";
    String ReportVer = (request.getParameter("ReportVer") != null) ? request.getParameter("ReportVer") : "-1";
    String ReportS_No= (request.getParameter("ReportS_No") != null) ? request.getParameter("ReportS_No") : "0";
%>

<html>

    <head>
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <title>Edit Route Files Of Selected Config. File</title>
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
    </head>
    
    <%@ include file="../../webspecifics.jsp"%>
   
    <script language="javascript">
        function deleteRouteVer(reportname, reportver, latestver, routefile, routever){
            if(confirm('Confirm to delete routefile: ' + routefile + '- version: ' + routever) == true)
            {
                document.location="<%=ReportConfigDir%>DelCfgRouteFile.jsp?ReportName=" + reportname + "&ReportVer=" + reportver + "&LatestVer=" + latestver + "&DelRouteFile=" + routefile + "&DelRouteVer=" + routever;
            }
        }

        function SaveCfg(reportname, reportver, latestver){
            if(confirm('Save the route files into Report: ' + reportname + ' version: ' + latestver + ' (latest version)') == true)
            {
                document.SaveCfgRoutefrm.action="<%=ReportConfigDir%>SaveCfgRoute.jsp";
                document.SaveCfgRoutefrm.submit();
            }
        }

        function AddCfgRoute(reportname, reportver, latestver){
            if(confirm('Add new route file will generate Report: ' + reportname + ' version: ' + latestver + ' (latest version)') == true)
            {
                document.SaveCfgRoutefrm.action="<%=ReportConfigDir%>SelNewCfgRouteFile.jsp";
                document.SaveCfgRoutefrm.submit();
            }
        }
    </script>
    
    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

    <body>
        
        <%
            int i, row=1, totalCfgRouteFile=0;
            String routeFile[];
            String routeVer[];
            String bgcolor="";
            String filename="", filever="";
            String strVer="", strDes="";

            String myver="";
            String latestver="";

            routeFile = new String[100];
            routeVer = new String[100];

            for(i=0; i<100; i++){
                    routeFile[i] = "";
                    routeVer[i] = "";
            }

            i = 0;

            MYdboBean.setSQLQuery("SELECT DISTINCT p.file_ver, p.filename "
                    + "FROM TM_CONFIG_DATA t, table(t.ROUTE_FILE) p "
                    + "where REPORTNAME='" + ReportName + "' AND VERSION="
                    + ReportVer + " order by filename");	
            try{
                    MYdboBean.makeConnection();												
                    if(MYdboBean.checkStatement()){											
                            if(MYdboBean.RunQuery()){											
                                    while(MYdboBean.getNextRec()){									
                                            filename= MYdboBean.getStrColumn("filename");
                                            filever= MYdboBean.getStrColumn("file_ver");
                                            routeFile[i] = filename;
                                            routeVer[i++] = filever;
                                    }
                                    totalCfgRouteFile = i;
                            }
                    }
            }catch(Exception e){
                    MYdboBean.takeDown();
                    e.printStackTrace();
            }
            MYdboBean.takeDown();

            // ********************* get latest version of configure file ************************** //

            try{	
                MYdboBean.setSQLQuery("SELECT VERSION FROM TM_CONFIG_DATA "
                        + "where reportname='" + ReportName + "' order by VERSION");
                MYdboBean.makeConnection();
                if(MYdboBean.checkStatement()){											
                    if(MYdboBean.RunQuery()){											
                        while(MYdboBean.getNextRec()){
                            myver = MYdboBean.getStrColumn("VERSION");
                        }					
                    }
                }
            }catch(Exception e){
                MYdboBean.takeDown();
                e.printStackTrace();
            }

            MYdboBean.takeDown();
            latestver = "" + ((myver != null && myver.trim().length()>0) ? (Integer.parseInt(myver) + 1) : 1);
            /************************************************************************/
        %>

    <div align="center">

        <div align="center" style="width: 1024px;">

        
        <br><p><b><font color="#000000" size="3" face="Arial">Traffic Management - Edit Config File : <%=ReportName%> - Version: <%=ReportVer%> </font></b></p>

        <form name="SaveCfgRoutefrm" method="GET" action="<%=ReportConfigDir%>SaveCfgRoute.jsp?ReportName=<%=ReportName%>&ReportVer=<%=ReportVer%>" target="_self">

        <br>

        <table border="1" cellpadding="0" cellspacing="0" width="80%"  style="border-style:1px ridge #2e4057">
            <tr>
            <td width="20%" align="center" height="20"><font face="Times New Roman" size="5"><b><font face="Times New Roman" size="3" color="#2e4057">Route File</font></b></font></td>
            <td width="70%" align="center" height="20">
                <p><b><font face="Times New Roman" size="3" color="#2e4057">Version - Description</font></b></td>
            <font face="Times New Roman" size="5">
            <td width="10%" align="center" height="20"><b><font face="Times New Roman" size="3" color="#2e4057">Delete</font></b></td>
            </tr>
                <%	
                        for(i=0; i<totalCfgRouteFile; i++){
                %>
                <tr>
                    <td width="20%" align="center" height="30" style="font-family: Arial; font-size: 10pt"><%=routeFile[i]%></font></td>
                    <td width="70%" height="30" align="center" >
                        <select size="1" name="<%=routeFile[i]%>" style="width: 380px">
                                <%
                                        MYdboBean.setSQLQuery("SELECT VERSION,ROUTE_DESC "
                                                + "FROM ROUTE_LINK_MAPPING "
                                                + "where FILENAME='" + routeFile[i]
                                                + "' order by FILENAME");	
                                        try{
                                                MYdboBean.makeConnection();												
                                                if(MYdboBean.checkStatement()){											
                                                    if(MYdboBean.RunQuery()){											
                                                        while(MYdboBean.getNextRec()){									
                                                            strVer= MYdboBean.getStrColumn("VERSION");
                                                            strDes= MYdboBean.getStrColumn("ROUTE_DESC");
                                                            if(strVer.equals(routeVer[i])){
                                                                %>
                                                                <option selected value="<%=strVer%>"><%=strVer%> - <%=strDes%></option>
                                                                <%
                                                            }
                                                            else{
                                                                %>
                                                                <option value="<%=strVer%>"><%=strVer%> - <%=strDes%></option>
                                                                <%
                                                            }
                                                        }
                        %>
                        </select>
                    </td>


                                <td width="10%" align="center" height="30">
                    <input type="checkbox" name="Del<%=routeFile[i]%>" value="ON">
                    </td></tr>
                        <%
                                                        }// if(MYdboBean.RunQuery()){
                                                }// if(MYdboBean.checkStatement()){
                                }catch(Exception e){
                                        MYdboBean.takeDown();
                                        e.printStackTrace();
                                }
                                MYdboBean.takeDown();
                                }// for(i=0; i<totalCfgRouteFile; i++){

                %>

        </table>

        <input type="hidden" value="<%=ReportName%>" name="ReportName">
        <input type="hidden" value="<%=ReportVer%>" name="ReportVer">
        <input type="hidden" value="<%=latestver%>" name="LatestVer">
        <input type="hidden" value="<%=ReportS_No%>" name="ReportS_No">
                    
        <p align="center">
            <input type="button" value="Add New Route File" id="jButton" style="font-size: 8pt" name="B6" onclick="javascript:AddCfgRoute('<%=ReportName%>', '<%=ReportVer%>', '<%=latestver%>');">
            <input type="button" value="Save Config File" id="jButton2" style="font-size: 8pt" name="B5" onclick="javascript:SaveCfg('<%=ReportName%>', '<%=ReportVer%>', '<%=latestver%>');">
            <input type="button" value="Return" id="jButton3" tabindex="3" name="B1" style="font-size: 8pt" name="B5" onClick="javascript:history.back()">
        </p>
        
        </form>
        
        </div>
            
    </div>

    </body>
    
</html>

