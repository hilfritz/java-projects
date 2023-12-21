
<%@ include file="websession.jsp"%>

<%
   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "TM-005", rptType, true))
      return;

   String junctionname = request.getParameter("txtjunction");
%>

<html>
    
    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <title>Traffic Plan - Network Information Junction </title>
        <%@ include file="webaddress.jsp"%>
        <link type="text/css" href="css/jspPages.css" rel="Stylesheet"/>
    </head>

    <script language="javascript">
        function checkLocOptions()
        {
            if (document.NetInfoJuncRepCfgFrm.SelJuncID.value == null || document.NetInfoJuncRepCfgFrm.SelJuncID.value == "")
            {
                alert('Unable to get record for the Junction ID.');
                history.back();
                return false;
            }
        }
    </script>

    <jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>


    <body><br>

        <div align="center">

            <br><p><b><font color="#000000" size="3" face="Arial">Network Information Link</font></b></p><br>
            <table>
                <tr>
                    <td align="left">
                    <ol>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select a junction ID from the list box.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Click "Submit" button to generate report.</li></font>
                    </ol>
                    </td>
                </tr>
            </table>
            <br>


            <form name="NetInfoJuncRepCfgFrm" method="POST" action="DispatchTML2.jsp?Sel=12" target="_self">

                <table border="1" width="75%" style="border-style:1px ridge GRAY" cellspacing="0" cellpadding="0" bgcolor="#F2F2F2">
                    <tr>
                        <td align="center"  height="20"><font face="Bookman Old Style" color="#2e4057" size="2"><b>Select a
                        junction ID</b></font></td>
                    </tr>
                    <tr>
                        <td valign="middle" align="center"  height="30">

                            <select size="1" name="SelJuncID" >
                                <%	
                                        String loc="";
                                        String locdec="";
                                        String siteid="";
                                        String sql="";
                                        junctionname = junctionname.toUpperCase();

                                        sql=" SELECT a.SITE_ID, substr(b.LOC_DESC,1,70) LOC_DESC  FROM GIS_GLIDE_SITE a, GIS_INTERSECTION b ";
                                                    sql=sql+" WHERE a.node_id = b.node_id and upper(b.LOC_DESC) like '%";
                                                    sql=sql+junctionname+"%' order by LOC_DESC";

                                        MYdboBean.setSQLQuery(sql);
                                        try{
                                            MYdboBean.makeConnection();												
                                            if(MYdboBean.checkStatement()){											
                                                if(MYdboBean.RunQuery()){											
                                                    while(MYdboBean.getNextRec()){	
                                                            siteid = MYdboBean.getStrColumn("SITE_ID");
                                                            loc = MYdboBean.getStrColumn("LOC_DESC");
                                                            locdec = loc;
                                                    %>									
                                                            <option value="<%=siteid%>"><%=siteid%> - <%=locdec%></option>
                                                    <%
                                                    }
                                                }
                                            }
                                        }catch(Exception e){
                                            MYdboBean.takeDown();
                                            %>
                                            <script>popMsg("error in access database")</script>
                                            <%
                                        }
                                        MYdboBean.takeDown();	
                                %>
                                <script> checkLocOptions()</script>
                            </select>
                        </td>

                    </tr>

                </table>

                    <p align="center">
                        <input type="submit" value="Submit" id="jButton" name="B1" onclick="javascript:checkLocOptions()">
                        <input type="button" value="Return" id="jButton2" name="B2" onClick="javascript:history.back()">
                    </p>

            </form>

        </div>

    </body>

</html>
