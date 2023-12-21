<%@ include file="websession.jsp"%>

<%    if (!sessionUtil.checkIsAdministrator(true)) {
        return;
    }

    if (!sessionUtil.hasFunctionAccess(null, "view oracle users", null, false) && !sessionUtil.hasFunctionAccess(null, "oracle user management", null, false)) {
        sessionUtil.accessRightError();
        return;
    }
%>
<html>

    <head>
        <title>View Users</title>
        <LINK REL="StyleSheet" HREF="css/stat.css" TYPE="text/css"/>
        <%@ include file="webspecifics.jsp"%>

        <script type="text/javascript" src="js/jquery.searcher.js"></script>
        <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>
            <script language="javascript">
            <%
                if (sessionUtil.hasFunctionAccess(null, "delete user", null, false)) {
            %>
                function deleteUser(form)
                {
                    var userid = '';
                    for (i = 0; i < form.userid.length; i++)
                    {
                        if (form.userid[i].checked)
                        {
                            userid = form.userid[i].value;
                        }
                    }
                    if (userid == '')
                    {
                        if (form.userid.checked)
                        {
                            userid = form.userid.value;
                        }
                        else
                        {
                            alert('Please select the radio button!');
                            return false;
                        }
                    }

                    if (confirm('Are you sure you want to delete this user ?'))
                    {
                        form.action = '<%=STATweb%>deleteoracleuser?pg=<%= !StringUtils.isEmpty(request.getParameter("pg")) ? request.getParameter("pg") : ""%>&id=' + userid;
                        form.submit();
                        return true;
                    }
                    return false;
                }
            <% } %>

            <%
                if (sessionUtil.hasFunctionAccess(null, "lock/unlock user", null, false)) {
            %>
                function lockUnlockUser(form)
                {
                    var userid = '';
                    for (i = 0; i < form.userid.length; i++)
                    {
                        if (form.userid[i].checked)
                        {
                            userid = form.userid[i].value;
                        }
                    }
                    if (userid == '')
                    {
                        if (form.userid.checked)
                        {
                            userid = form.userid.value;
                        }
                        else
                        {
                            alert('Please select the radio button!');
                            return false;
                        }
                    }

                    var str = '';
                    if (eval('form.lock_' + userid + '.value').toUpperCase() == 'Y')
                    {
                        str = 'unlock';
                    }
                    else
                    {
                        str = 'lock';
                    }

                    if (confirm('Are you sure you want to ' + str + ' this user ?'))
                    {
                        form.action = '<%=STATweb%>lockunlockoracleuser?pg=<%= !StringUtils.isEmpty(request.getParameter("pg")) ? request.getParameter("pg") : ""%>&id=' + userid;
                        form.submit();
                        return true;
                    }
                    return false;
                }
            <% } %>

            <%
                if (sessionUtil.hasFunctionAccess(null, "grant discoverer access", null, false)) {
            %>
                function grantDiscovererAccess(form)
                {
                    var userid = '';
                    for (i = 0; i < form.userid.length; i++)
                    {
                        if (form.userid[i].checked)
                        {
                            userid = form.userid[i].value;
                        }
                    }
                    if (userid == '')
                    {
                        if (form.userid.checked)
                        {
                            userid = form.userid.value;
                        }
                        else
                        {
                            alert('Please select the radio button!');
                            return false;
                        }
                    }

                    var str = '';
                    if (eval('form.grant_' + userid + '.value').toUpperCase() == 'Y')
                    {
                        str = 'ungrant';
                    }
                    else
                    {
                        str = 'grant';
                    }

                    if (confirm('Are you sure you want to ' + str + ' oracle discoverer access to this user ?'))
                    {
                        form.action = '<%=STATweb%>grantdiscovereraccess?pg=<%= !StringUtils.isEmpty(request.getParameter("pg")) ? request.getParameter("pg") : ""%>&id=' + userid;
                        form.submit();
                        return true;
                    }
                    return false;
                }
            <% }%>

                function editUser(form)
                {
                    var userid = '';
                    for (i = 0; i < form.userid.length; i++)
                    {
                        if (form.userid[i].checked)
                        {
                            userid = form.userid[i].value
                        }
                    }
                    if (userid == '')
                    {
                        if (form.userid.checked)
                        {
                            userid = form.userid.value;
                        }
                        else
                        {
                            alert('Please select the radio button!');
                            return false;
                        }
                    }
                    location.href = '<%=STATweb%>modifyoracleuser?pg=<%= !StringUtils.isEmpty(request.getParameter("pg")) ? request.getParameter("pg") : ""%>&id=' + userid;
                    return true;
                }
        </script>
    </head>

    <body>
        <%
            //display error messages
            String errorMessage = (String) request.getAttribute(StaticConstant.ERROR_MESSAGE);
            if (errorMessage != null) {
                out.println("<br><font color='#FF0000'><ol>");
                out.println("<li>" + errorMessage + "</li>");
                out.println("</ol></font><br>");
            }
        %>

        <div align="center" class="container">

            <div align="center" style="width: 1024px;">

                <b><font color="#2e4057" size="3"><img border="0" src="images/view.JPG" width="68" height="98">&nbsp;View Oracle User</font></b>
                <br><br>

                <form id="tabledata" name="viewusers" action="<%=STATweb%>vieworacleusers" method="POST">
                    <table width="98%" border="1" cellspacing="0" cellpadding="3" style="border-style:1px ridge #2e4057">

                        <thead>
                            <tr align="rigth"><label width="150px"><b>Search: <input id="tablesearchinput" type="text" /></label>                                
                        </tr>
                        <tr align="center"> 
                            <td width="30" height="25"><b>No</b></td>
                            <td><b>Real Name</b></td>
                            <td><b>Username</b></td>
                            <td><b>Oracle<br>Discovery</b></td>
                            <td><b>Disabled</b></td>
                            <td width="10">&nbsp;</td>
                        </tr>
                        </thead>

                        <tbody>

                            <%
                                int serial_no = 1;
                                String realName = "";
                                String userName = "";
                                String userId = "";
                                String disabled = "";
                                String statusDisable = "";
                                String disabledRaw = "";
                                String statusDisableRaw = "";


                                MYdboBean.setSQLQuery("SELECT REAL_NAME, USERNAME, "
                                        + "CASE  WHEN STATUS_DIS LIKE 'Y' THEN 'Granted'  "
                                        + "WHEN STATUS_DIS LIKE 'N' THEN 'UnGranted' "
                                        + "END AS STATUS_DIS_CON,STATUS_DIS,USER_ID, "
                                        + "CASE WHEN DISABLED LIKE 'Y' THEN 'Yes'  "
                                        + "WHEN DISABLED LIKE 'N' THEN 'No' END AS DISABLED_CON,DISABLED "
                                        + " FROM STM_ORACLE_USER A ORDER BY 2 ASC");

                                try {
                                    MYdboBean.makeConnection();
                                    if (MYdboBean.checkStatement()) {
                                        if (MYdboBean.RunQuery()) {
                                            while (MYdboBean.getNextRec()) {
                                                realName = MYdboBean.getStrColumn("REAL_NAME");
                                                userName = MYdboBean.getStrColumn("USERNAME");
                                                userId = MYdboBean.getStrColumn("USER_ID");
                                                disabled = MYdboBean.getStrColumn("DISABLED_CON");
                                                statusDisable = MYdboBean.getStrColumn("STATUS_DIS_CON");
                                                disabledRaw = MYdboBean.getStrColumn("DISABLED");
                                                statusDisableRaw = MYdboBean.getStrColumn("STATUS_DIS");

                            %>

                            <tr> 
                                <td width="30" align="center">&nbsp;<%=serial_no++%></td>
                                <td align="center"><%=realName%></td>
                                <td align="center"><%=userName%></td>
                                <td align="center"><%=disabled%></td>
                                <td align="center"><%=statusDisable%></td>
                                <td align="center">
                                    <input type="radio" name="userid" value="<%=userId%>">
                                    <input type="hidden" name="lock_<%=userId%>" value="<%=disabledRaw%>">
                                    <input type="hidden" name="grant_<%=userId%>" value="<%=statusDisableRaw%>">
                                </td>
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
                                <td colspan="10" height="30" align="right">
                                </td>
                            </tr>
                        </tfoot>

                    </table>
                    <script>
                        $("#tabledata").searcher({
                            inputSelector: "#tablesearchinput"
                        });
                    </script>
                    
                    <p>
                        <input type="button" name="newuser" id="jButton" style="font-size: 8pt;" value="Create" onclick="location.href = '<%=STATweb%>neworacleuser'" target="main">

                        <input type="button" name="edituser" id="jButton2" style="font-size: 8pt;" value="Modify" onclick="return editUser(document.viewusers)" target="main">

                        <input type="button" name="deleteuser" id="jButton3" style="font-size: 8pt;" value="Delete" onclick="return deleteUser(document.viewusers)" target="main">

                        <input type="button" name="lockunlockuser" id="jButton4" style="font-size: 8pt;" value="Lock/Unlock" onclick="return lockUnlockUser(document.viewusers)" target="main">

                        <input type="button" name="grantdiscoverer" id="jButton5" style="font-size: 8pt;" value="Grant/UnGrant Discoverer Access" onclick="return grantDiscovererAccess(document.viewusers)" target="main">

                    </p>

                </form>

            </div>

        </div>

    </body>

</html>
