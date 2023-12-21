<%-- 
    Document    : ViewAdminFunctions.jsp
    History     : 

    Date           User        Comments
    07.06.2012      HT         Modified
--%>

<%@ include file="websession.jsp"%>

<%    if (!sessionUtil.checkIsAdministrator(true)) {
        return;
    }

    if (!sessionUtil.hasFunctionAccess(null, "view admin functions", null, false) && !sessionUtil.hasFunctionAccess(null, "admin function management", null, false)) {
        sessionUtil.accessRightError();
        return;
    }
%>

<html>
    <head>
        <title>View Admin Functions</title>
        <LINK REL="StyleSheet" HREF="css/stat.css" TYPE="text/css"/>
        <%@ include file="webspecifics.jsp"%>

        <script type="text/javascript" src="js/jquery.searcher.js"></script>
        <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>
        
            <script language="javascript">
                function deleteFunction(form)
                {
                    if (confirm('Are you sure you want to delete this function ?'))
                    {
                        var functionid = '';
                        for (i = 0; i < form.functionid.length; i++)
                        {
                            if (form.functionid[i].checked)
                            {
                                functionid = form.functionid[i].value
                            }
                        }
                        if (functionid == '')
                        {
                            if (form.functionid.checked)
                            {
                                functionid = form.functionid.value;
                            }
                            else
                            {
                                alert('Please select the radio button!');
                                return false;
                            }
                        }

                        form.action = '<%=STATweb%>deleteadminfunction?pg=<%= !StringUtils.isEmpty(request.getParameter("pg")) ? request.getParameter("pg") : ""%>&id=' + functionid;
                        form.submit();
                        return true;
                    }
                    return false;
                }

                function editFunction(form)
                {
                    var functionid = '';
                    for (i = 0; i < form.functionid.length; i++)
                    {
                        if (form.functionid[i].checked)
                        {
                            functionid = form.functionid[i].value
                        }
                    }
                    if (functionid == '')
                    {
                        if (form.functionid.checked)
                        {
                            functionid = form.functionid.value;
                        }
                        else
                        {
                            alert('Please select the radio button!');
                            return false;
                        }
                    }
                    location.href = '<%=STATweb%>modifyadminfunction?pg=<%= !StringUtils.isEmpty(request.getParameter("pg")) ? request.getParameter("pg") : ""%>&id=' + functionid;
                    return true;
                }
        </script>
    </head>

    <body>

        <div align="center" class="container">

            <div align="center" style="width: 1024px;">
                <%
                    //display error messages
                    String errorMessage = (String) request.getAttribute(StaticConstant.ERROR_MESSAGE);
                    if (errorMessage != null) {
                        out.println("<br><font color='#FF0000'><ol>");
                        out.println("<li>" + errorMessage + "</li>");
                        out.println("</ol></font><br>");
                    }
                %>

                <b><font color="#2e4057" size="3"><img border="0" src="images/view.JPG" width="68" height="98">&nbsp;View Admin Functions</font></b>
                <br><br>

                <form name="viewfunctions" action="<%=STATweb%>viewadminfunctions" method="POST">
                    
                    <table id="tabledata" width="90%" border="1" cellspacing="0" cellpadding="3" style="border-style:1px ridge #2e4057">

                        <thead>
                            <tr align="rigth"><label width="150px"><b>Search: <input id="tablesearchinput" type="text" /></label>                                
                            </tr>
                            <tr align="center"> 
                                <td width="30" height="25"><b>No</b></td>
                                <td><b>Function Name</b></td>
                                <td><b>Function Detail</b></td>
                                <td width="10">&nbsp;</td>
                            </tr>
                        </thead>
                        
                        <tbody>

                            <%
                                int serial_no = 1;

                                MYdboBean.setSQLQuery("SELECT * FROM STAT_ADMIN_FUNC ORDER BY 2 ASC");

                                try {
                                    MYdboBean.makeConnection();
                                    if (MYdboBean.checkStatement()) {
                                        if (MYdboBean.RunQuery()) {
                                            while (MYdboBean.getNextRec()) {

                            %>
                                            <tr> 
                                                <td width="30" align="center">&nbsp;<%=serial_no++%></td>
                                                <td align="center"><%=MYdboBean.getStrColumn("FUNC_NAME")%></td>
                                                <td align="center"><%=MYdboBean.getStrColumn("FUNC_DETAIL")%></td>
                                                <td align="center"><input type="radio" name="functionid" value="<%=MYdboBean.getStrColumn("FUNC_ID")%>"></td>
                                            </tr>

                            <%

                                            }
                                        }
                                    }
                                } catch (Exception e) {
                                    MYdboBean.takeDown();
                                    e.printStackTrace();
                                }
                                MYdboBean.takeDown();
                            %>

                        </tbody>
                        
                        <tfoot>
                            <tr> 
                                <td colspan="5" height="30" align="right"></td>
                            </tr>
                        </tfoot>
                    </table>
                    <script>
                        $("#tabledata").searcher({
                            inputSelector: "#tablesearchinput"
                        });
                    </script>
                    <br>

                    <input type="button" id="jButton" name="newfunction" value="Create" onclick="location.href = '<%=STATweb%>newadminfunction'" target="main" style="font-size: 8pt;">
                    
                    <input type="button" id="jButton2" name="editfunction" value="Modify" onclick="return editFunction(document.viewfunctions)" target="main" style="font-size: 8pt;">

                    <input type="button" id="jButton3" name="deletefunction" value="Delete" onclick="return deleteFunction(document.viewfunctions)" target="main" style="font-size: 8pt;">

                </form>
            </div>
        </div>
    </body>
</html>
