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

    String ReportName= request.getParameter("ReportName");
    String ReportVer = request.getParameter("ReportVer");
    String LatestVer = request.getParameter("LatestVer");
    String ReportS_No= request.getParameter("ReportS_No");
	
%>

<html>

    <head>
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <title>Choose The Selected Route Files Version</title>
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>  
    </head>
    
    <%@ include file="../../webspecifics.jsp"%>

    <script language="javascript">
        function SaveCfgFile(reportname, reportver, latestver){
                if(confirm('Save the route files into Report: ' + reportname + ' version: ' + latestver + '(latest version)') == true)
                {
                    document.SaveCfgRouteFilefrm.action="<%=ReportConfigDir%>SaveCfgFile.jsp";
                    document.SaveCfgRouteFilefrm.submit();
                }
        }
    </script>

    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

        <body>
        
        <div align="center">

            <div align="center" style="width: 700px; margin-top: 2%">

            <%
                int i, row=1, totalfile=0;
                String routeFile[];
                String routeVer[];
                String bgcolor="";
                String strVer="", strDes="";
                String strtemp="", strChar="";
                int starti=0, endi=0;
                String strName="";

                int ReadName=0;

                String strq = request.getQueryString();

                routeFile = new String[100];
                routeVer = new String[100];

                for(i=0; i<100; i++){
                        routeFile[i] = "";
                        routeVer[i] = "";
                }

                for(i=0; strq != null && i<strq.length(); i++){
                    strtemp = strq.substring(i, i+1);
                    if((ReadName == 1)&& !(strtemp.equals("&"))){
                            strChar = strChar.concat(strtemp);	
                    }

                    if(strtemp.equals("&")){
                            starti = i+1;
                            if(ReadName == 1){
                                    if(strName.equals("SelRouteFile")){
                                            routeFile[totalfile++] = strChar;
                                    }
                                    ReadName = 0;
                                    strChar = "";
                            }
                    }
                    else if(strtemp.equals("=")){
                            endi = i;	
                            strName = strq.substring(starti, endi);
                            //out.println("Var: " + strName + "<br>");
                            ReadName=1;
                    }
                }
            %>

            <br><p><b><font face="Times New Roman" size="3" color="#2e4057">Traffic Management - </font><font face="Times New Roman" size="3" color="#2e4057"> Edit Config File: <%=ReportName%> - Version: <%=ReportVer%> </font></b></p>

            <form name="SaveCfgRouteFilefrm" method="GET" action="<%=ReportConfigDir%>SaveCfgFile.jsp?ReportName=<%=ReportName%>&ReportVer=<%=ReportVer%>" target="_self">

                <br><font face="Arial" size="2" color="#2e4057">Add New Route Files</font><br>

                <table border="1" cellpadding="0" cellspacing="0" width="80%" style="border-style:1px ridge #2e4057">
                    
                    <tr>
                        <td width="20%" align="center" height="20"><font face="Times New Roman" size="5"><b><font face="Times New Roman" size="3" color="#2e4057">Route File</font></b></font></td>
                        <td width="80%" align="center" height="20">
                            <p><b><font face="Times New Roman" size="3" color="#2e4057">Version - Description</font></b></td>
                        <font face="Times New Roman" size="5">
                    </tr>
                    
                        <%	
                                for(i=0; i<totalfile; i++){
                                        if(row == 1){
                                                bgcolor="#FFFFFF";
                                                row = 2;
                                        }
                                        else{
                                                bgcolor = "#FFE8E8";
                                                row = 1;
                                        }

                                %>
                                        <tr><td width="20%" align="center" height="30"><%=routeFile[i]%></font></td>
                                        <td width="80%" height="30">
                                        &nbsp;<select size="1" name="SelRouteFiles">
                                        <%

                                                MYdboBean.setSQLQuery("SELECT * FROM dbo.ROUTE_LINK_MAPPING "
                                                        + "where FILENAME='"+routeFile[i]+"' order by FILENAME");	
                                                try{
                                                    MYdboBean.makeConnection();												
                                                    if(MYdboBean.checkStatement()){											
                                                        if(MYdboBean.RunQuery()){											
                                                            while(MYdboBean.getNextRec()){									
                                                                strVer= MYdboBean.getStrColumn("VERSION");
                                                                strDes= MYdboBean.getStrColumn("ROUTE_DESC");
                                                                %>
                                                                <option value="<%=routeFile[i]%>*<%=strVer%>"><%=strVer%> - <%=strDes%></option>
                                                                <%

                                                            }
                        %>
                                        </select>
                                    </td>
                                </tr>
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
                <input type="hidden" value="<%=LatestVer%>" name="LatestVer">
                <input type="hidden" value="<%=ReportS_No%>" name="ReportS_No">

                <p align="center">
                    <input type="button" value="Save" id="jButton" name="B5" style="font-size: 8pt" onclick="javascript:SaveCfgFile('<%=ReportName%>', '<%=ReportVer%>', '<%=LatestVer%>');">
                    <input type="button" value="Return" id="jButton2" tabindex="3" name="B1" style="font-size: 8pt" name="B5" onClick="javascript:history.back()">
                </p>

            </form>
                    
            </div>
                    
        </div>
    </body>
    
</html>

