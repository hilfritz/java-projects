<%-- 
    Document    : ViewUsers.jsp
    Author      : Harvy Torres
    History     : 

    Date           User        Comments
    07.06.2012      HT         Modified the page
    09.12.2014      HT         Updates for the viewing of the users to implement
                               the table search
--%>

<%@ include file="websession.jsp"%>

<%    if (!sessionUtil.checkIsAdministrator(true)) {
        return;
    }

    if (!sessionUtil.hasFunctionAccess(null, "view users", null, false) && !sessionUtil.hasFunctionAccess(null, "user management", null, false)) {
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

                function deleteUser(form)
                {
                    if (confirm('Are you sure you want to delete this user ?'))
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

                        form.action = '<%=STATweb%>deleteuser?pg=<%= !StringUtils.isEmpty(request.getParameter("pg")) ? request.getParameter("pg") : ""%>&id=' + userid;
                        form.submit();
                        return true;
                    }
                    return false;
                }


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
                        form.action = '<%=STATweb%>lockunlockuser?pg=<%= !StringUtils.isEmpty(request.getParameter("pg")) ? request.getParameter("pg") : ""%>&id=' + userid;
                        form.submit();
                        return true;
                    }
                    return false;
                }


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
                    location.href = '<%=STATweb%>modifyuser?pg=<%= !StringUtils.isEmpty(request.getParameter("pg")) ? request.getParameter("pg") : ""%>&id=' + userid;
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

                <b><font color="#2e4057" size="3"><img border="0" src="images/view.JPG" width="68" height="98">&nbsp;View STM Users</font></b>
                <br><br>


                <form name="viewusers" action="<%=STATweb%>viewusers" method="POST">
                    
                    <table id="tabledata" width="98%" border="1" cellspacing="0" cellpadding="3" style="border-style:1px ridge #2e4057">

                        <thead>
                            <tr align="rigth"><label width="150px"><b>Search: <input id="tablesearchinput" type="text" /></label>                                
                            </tr>
                            <tr align="center"> 
                                <td width="30" height="25"><b>No</b></td>
                                <td><b>Real Name</b></td>
                                <td><b>Username</b></td>
                                <td><b>Access Level</b></td>
                                <td><b>Groups</b></td>
                                <td><b>Login Status</b></td>
                                <td><b>Attempt</b></td>
                                <td><b>Oracle<br>Discoverer</b></td>
                                <td><b>Disabled</b></td>
                            </tr>
                        </thead>

                        <tbody>

                            <%
                                int serial_no = 1;
                                String realName = "";
                                String userName = "";
                                String accessLevel = "";
                                String userId = "";
                                String groups = "";
                                String status = "";
                                String attempt = "";
                                String statusDisable = "";

                                MYdboBean.setSQLQuery("SELECT REAL_NAME, USERNAME, "
                                        + "CASE  WHEN ACCESS_LEVEL=1 THEN 'ADMINISTRATOR'  "
                                        + "WHEN ACCESS_LEVEL=2 THEN 'NORMAL USER' "
                                        + "END AS ACCESS_LEVEL,USER_ID, "
                                        + "(SELECT WM_CONCAT(GROUP_NAME) FROM STAT_GROUP "
                                        + "WHERE GROUP_ID IN (SELECT GROUP_ID FROM "
                                        + "DBO.STAT_GROUP_USER_ASSOC  WHERE "
                                        + "USER_ID = A.USER_ID)) AS GROUPS, CASE "
                                        + "WHEN STATUS=0 THEN 'RELEASED'  "
                                        + "WHEN STATUS=1 THEN 'LOCKED'END AS STATUS, "
                                        + "ATTEMPT, NVL(STATUS_DIS,'N') AS STATUS_DIS, "
                                        + "DISABLED FROM STM_USER A ORDER BY 2 ASC");

                                try {
                                    MYdboBean.makeConnection();
                                    if (MYdboBean.checkStatement()) {
                                        if (MYdboBean.RunQuery()) {
                                            while (MYdboBean.getNextRec()) {
                                                realName = MYdboBean.getStrColumn("REAL_NAME");
                                                userName = MYdboBean.getStrColumn("USERNAME");
                                                accessLevel = MYdboBean.getStrColumn("ACCESS_LEVEL");
                                                userId = MYdboBean.getStrColumn("USER_ID");
                                                groups = MYdboBean.getStrColumn("GROUPS");
                                                status = MYdboBean.getStrColumn("STATUS");
                                                attempt = MYdboBean.getStrColumn("ATTEMPT");
                                                statusDisable = MYdboBean.getStrColumn("STATUS_DIS");
                                                
                                                %>
                                                
                                                <tr> 
                                                    <td width="30" align="center">&nbsp;<%=serial_no++%></td>
                                                    <td align="center"><%=realName%></td>
                                                    <td align="center"><%=userName%></td>
                                                    <td align="center"><%=accessLevel%></td>
                                                    <td align="center"><%=groups%></td>
                                                    <td align="center"><%=status%></td>
                                                    <td align="center"><%=attempt%></td>
                                                    <td align="center"><%=statusDisable%></td>
                                                    <td align="center">
                                                        <input type="radio" name="userid" value="<%=userId%>">
                                                        <input type="hidden" name="lock_<%=userId%>" value="<%=statusDisable%>">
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
                                <td colspan="9" height="30" align="right"></td>
                            </tr>
                        </tfoot>

                    </table>
                    <script>
                        $("#tabledata").searcher({
                            inputSelector: "#tablesearchinput"
                        });
                    </script>

                    <p>

                        <input type="button" id="jButton" name="newuser" value="Create" style="font-size: 8pt;" onclick="location.href = '<%=STATweb%>newuser'" target="main">

                        <input type="button" id="jButton2" name="edituser" value="Modify" style="font-size: 8pt;" onclick="return editUser(document.viewusers)" target="main">

                        <input type="button" id="jButton3" name="deleteuser" value="Delete" style="font-size: 8pt;" onclick="return deleteUser(document.viewusers)" target="main">

                        <input type="button" id="jButton4" name="lockunlockuser" value="Lock/Unlock" style="font-size: 8pt;" onclick="return lockUnlockUser(document.viewusers)" target="main">

                    </p>
                </form>
            </div>
        </div>
    </body>
</html>
