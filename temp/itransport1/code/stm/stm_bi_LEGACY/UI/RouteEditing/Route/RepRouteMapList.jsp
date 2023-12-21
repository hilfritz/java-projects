<%-- 
    Document    : RepRouteMapList.jsp
    History     : 
    
    Date           User        Comments
    15.05.2012      HT         Modified. 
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
        <title>Traffic Management - Repoprt Route Mapping Configuration Page</title>
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
        <%@ include file="../../webspecifics.jsp"%>
    </head>

    <script langugate="javascript">
        function setEditButton(reportName){
            document.location = "<%=RouteEditDir%>RouteMapping.jsp?ReportName="+reportName;
            document.target = "_self";
        }
    </script>
    
    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

    <body>
        
        <div align="center">

            <div align="center" style="width: 1024px;">

            <br><p><b><font face="Arial" size="3" color="#2e4057">Traffic Management -</font><font face="Arial" size="3" color="#2e4057"> Report Route Mapping Configuration</font></b></p>
            <p><font face="Arial" size="3" color="#2e4057">Report Route Mapping List</font></p>
            <table border="1" cellpadding="0" cellspacing="0" width="600" style="border-style:1px ridge #2e4057">
                    <%	
                            String rpname="";
                            int i=1;

                            MYdboBean.setSQLQuery("SELECT DISTINCT REPORTNAME, S_NO FROM dbo.TM_CONFIG_DATA order by S_NO");	// prepare sql
                            try{
                                    MYdboBean.makeConnection();												// connect
                                    if(MYdboBean.checkStatement()){											// create stmt
                                            if(MYdboBean.RunQuery()){											// exe. query, get rs
                                                    while(MYdboBean.getNextRec()){									// while get net rec
                                                            rpname = MYdboBean.getStrColumn("REPORTNAME");
                                                    %>
                                                            <tr><td width="80%"><font face="Arial" size="2"><%=i++%>. <%=rpname%></font> </td>
                                                            <td width="20%" align="center">
                                                                <input type="button" id="jButton<%=i%>" style="font-size: 8pt" value="Edit" name="B4" onclick="setEditButton('<%=rpname%>');">
                                                            </td></tr>	
                                                    <%
                                                    }
                                            }
                                    }
                            }
                            catch(Exception e){
                                MYdboBean.takeDown();
                                e.printStackTrace();
                            }
                            MYdboBean.takeDown();		
                    %>
            </table>
        </div>
        </div>

    </body>

</html>
