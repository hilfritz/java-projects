<%-- 
    Document    : EditCfg.jsp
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

<html>
    
    <head>
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <title>Select Configuration File Version </title>
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
    </head>
    
    <%@ include file="../../webspecifics.jsp"%>
            
    <script language="javascript">
        function editConfigFileVer(rpname, rps_no, rpver){
            var url= "<%=ReportConfigDir%>ShowCfgRoute.jsp?ReportName=" + rpname + "&ReportS_No=" + rps_no + "&ReportVer=" + rpver;
            document.location=url;
        }

        function DelCfgVer(reportname, s_no, reportver, update){
            if(confirm('Confirm to delete: ' + reportname + ' version: ' + reportver) == true)
            {
                document.location="<%=ReportConfigDir%>DelCfgVer.jsp?ReportName=" + reportname + "&ReportVer=" + reportver + "&ReportS_No=" + s_no + "&UpDate=" + update;
            }
        }
    </script>
    
    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

    <body>
    <%
        String ReportName= request.getParameter("ReportName");
        String ReportS_No= request.getParameter("ReportS_No");
    %>
        
        
        <div align="center">

            <div align="center" style="width: 700px; margin-top: 2%">

            <br><p><b><font color="#000000" size="3" face="Arial">Traffic Management - Edit Configuration File : <%=ReportName%></font></b></p><br>

            <table border="1" cellpadding="0" cellspacing="0" width="600" style="border-style:1px ridge #2e4057">
                
                <tr>
                    <td width="100" align="center"><font face="Times New Roman" size="3" color="#2e4057"><b>Version</b></font></td>
                    <td width="200" align="center"><font face="Times New Roman" size="3" color="#2e4057"><b>Date</b></font></td>
                    <td width="150" align="center">&nbsp;</td>
                    <td width="150" align="center">&nbsp;</td>
                </tr>
                
                <%	
                    String rpname="", update="", rpver="";
                    String deldate="";
                    int i=1;

                    MYdboBean.setSQLQuery("SELECT REPORTNAME, VERSION, "
                            + "to_char(UPDATE_DATE, 'DD/MM/YYYY') UPDATE_DATE1, "
                            + "to_char(DELETED_DATE, 'DD/MM/YYYY') DELETED_DATE1 "
                            + "FROM dbo.TM_CONFIG_DATA order by VERSION");	// prepare sql
                    try{
                            MYdboBean.makeConnection();												// connect
                            if(MYdboBean.checkStatement()){											// create stmt
                                    if(MYdboBean.RunQuery()){											// exe. query, get rs
                                            while(MYdboBean.getNextRec()){									// while get net rec
                                                    rpname = MYdboBean.getStrColumn("REPORTNAME");
                                                    if(rpname.equals(ReportName)){
                                                        update = MYdboBean.getStrColumn("UPDATE_DATE1");
                                                        rpver = MYdboBean.getStrColumn("VERSION");
                                                        deldate = MYdboBean.getStrColumn("DELETED_DATE1");
                                                    %>
                                                        <tr>
                                                        <td width="100" align="center"><font face="Arial" size="2" color="#2e4057"><%=rpver%></font></td>
                                                        <td width="200" align="center"><font face="Arial" size="2" color="#2e4057"><%=update%></font></td>
                                                        <td width="150" align="center">
                                                        <%
                                                                if(deldate == null){
                                                        %>

                                                                <input type="button" value="Edit" name="B3" id="jButton<%=i%>" style="font-size: 8pt" onclick="javascript:editConfigFileVer('<%=ReportName%>', '<%=ReportS_No%>', '<%=rpver%>');">
                                                        <%
                                                                }
                                                                else{
                                                        %>
                                                                <font face="Arial" size="2" color="#2e4057">Deleted</font>
                                                        <%
                                                                }
                                                        %>
                                                        </td>
                                                        <%
                                                                if(deldate != null){
                                                        %>
                                                                        <td width="150" align="center"><font face="Arial" size="2" color="#2e4057"><%=deldate%></font></td>
                                                        <%
                                                                }
                                                                else{
                                                        %>
                                                                        <td width="150" align="center">
                                                                        <input type="button" value="Delete" name="B6" id="jButton<%=(i=i+1)%>" style="font-size: 8pt" onclick="javascript:DelCfgVer('<%=ReportName%>', '<%=ReportS_No%>', '<%=rpver%>', '<%=update%>');">
                                                                        </td>
                                                        <%
                                                                }
                                                        %>
                                                        </tr>
                                                    <%
                                                    }// if 
                                                    i++;
                                            }// while
                                    }// if
                            }// if
                    }catch(Exception e){
                        MYdboBean.takeDown();
                        e.printStackTrace();
                    }
                    MYdboBean.takeDown();

                %>

            </table>

            <p align="center">
                <input type="button" value="Return" id="jButton<%=i=i+1%>" tabindex="3" name="B1" onClick="javascript:history.back()">
            </p>
            
            </div>
            
        </div>

    </body>
</html>
