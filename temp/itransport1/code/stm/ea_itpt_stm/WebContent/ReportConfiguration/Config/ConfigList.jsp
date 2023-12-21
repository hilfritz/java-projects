<%-- 
    Document    : ConfigList.jsp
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
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <title>Traffic Management - Edit Configuration File</title>
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
    </head>
    
    <%@ include file="../../webspecifics.jsp"%>
    
    <script language="javascript">
        function editConfigFile(rpname, rps_no){
                var url= "<%=ReportConfigDir%>EditCfg.jsp?ReportName=" + rpname + "&ReportS_No=" + rps_no;

                document.location=url;
        }
    </script>
    
    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

    <body>
        
        <div align="center">

            <div align="center" style="width: 700px; margin-top: 2%">

            <br>
            
            <p><b><font color="#000000" size="3" face="Arial">Traffic Management - Edit Configuration File : Report Name Listing</font></b></p>

            <form>
                <table border="1" cellpadding="2" cellspacing="0" width="600"  style="border-style:1px ridge #2e4057">
                <tr>
                    <td  width="100%" height="20" colspan="2">
                    <p align="center"><b><font color="#2e4057" face="Times New Roman" size="3" align="center">Report Name</font></b></p>
                    </td>

                </tr>
                <%	
                    int i=1;
                    
                    MYdboBean.setSQLQuery("SELECT DISTINCT REPORTNAME, S_NO FROM dbo.TM_CONFIG_DATA order by S_NO");
                    
                    try{
                        MYdboBean.makeConnection();								
                        if(MYdboBean.checkStatement()){
                            if(MYdboBean.RunQuery()){
                                while(MYdboBean.getNextRec()){
                                    %>
                                        <tr>
                                            <td width="80%" align="left">
                                                <font color="#2e4057" align="center" size="2" ><%=MYdboBean.getStrColumn("S_NO")%>. <%=MYdboBean.getStrColumn("REPORTNAME")%></font>
                                            </td>

                                            <td width="20%" align="center">
                                                <input type="button" value="Edit" name="B3" id="jButton<%=i%>" style="font-size: 8pt" 
                                                       onclick="javascript:editConfigFile('<%=MYdboBean.getStrColumn("REPORTNAME")%>', '<%=MYdboBean.getStrColumn("S_NO")%>');">
                                            </td>
                                        </tr>
                                    <%
                                    i++;
                                }
                            }
                        }
                    }catch(Exception e){
                        MYdboBean.takeDown();
                        e.printStackTrace();
                    }
                    MYdboBean.takeDown();
                %>
                </table>
            </form>

            </div>
                
        </div>

    </body>

</html>

