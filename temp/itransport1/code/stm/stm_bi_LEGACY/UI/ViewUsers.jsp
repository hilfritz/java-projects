<%-- 
    Document    : ViewUsers.jsp
    Author      : Harvy Torres
    History     : 

    Date           User        Comments
    07.06.2012      HT         Modified the page
--%>

<%@ include file="websession.jsp"%>

<%
   if (!sessionUtil.checkIsAdministrator(true))
	 return;

   if (!sessionUtil.hasFunctionAccess(null, "view users", null, false) && !sessionUtil.hasFunctionAccess(null, "user management", null, false))
   {
     sessionUtil.accessRightError();
	 return;
   }
%>

<html>
    <head>
    <title>View Users</title>
    <LINK REL="StyleSheet" HREF="css/stat.css" TYPE="text/css"/>
    <%@ include file="webspecifics.jsp"%>
    <script language="javascript">
    <%    
    if (sessionUtil.hasFunctionAccess(null, "delete user", null, false)) { 
    %>
    function deleteUser(form)
    {
            if (confirm('Are you sure you want to delete this user ?'))
            {
                    var userid='';
                for (i=0; i<form.userid.length; i++)
                {
                    if(form.userid[i].checked) 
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

                    form.action='<%=STATweb%>deleteuser?pg=<%= !StringUtils.isEmpty(request.getParameter("pg")) ? request.getParameter("pg") : "" %>&id='+userid;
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
            var userid='';
            for (i=0; i<form.userid.length; i++)
            {
            if(form.userid[i].checked) 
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
        if (eval('form.lock_'+userid+'.value').toUpperCase() == 'Y')
        {
        str = 'unlock';
        }
            else
            {
        str = 'lock';
            }

            if (confirm('Are you sure you want to '+str+' this user ?'))
            {
                    form.action='<%=STATweb%>lockunlockuser?pg=<%= !StringUtils.isEmpty(request.getParameter("pg")) ? request.getParameter("pg") : "" %>&id='+userid;
                    form.submit();
                    return true;
            }
            return false;
    }
    <% } %>

    function editUser(form)
    {
            var userid='';
            for (i=0; i<form.userid.length; i++)
            {
                    if(form.userid[i].checked) 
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
            location.href='<%=STATweb%>modifyuser?pg=<%= !StringUtils.isEmpty(request.getParameter("pg")) ? request.getParameter("pg") : "" %>&id='+userid;
            return true;
    }
    </script>
    </head>

    <body>
        
        <div align="center">

            <div align="center" style="width: 1024px;">
                
            <%
            //display error messages
            String errorMessage = (String) request.getAttribute(StaticConstant.ERROR_MESSAGE);
            if (errorMessage != null)
            {
                out.println("<br><font color='#FF0000'><ol>");
                out.println("<li>"+errorMessage+"</li>");
                out.println("</ol></font><br>");
            }
            %>

            <b><font color="#2e4057" size="3"><img border="0" src="images/view.JPG" width="68" height="98">&nbsp;View STM Users</font></b>
            <br><br>

            <form name="viewusers" action="<%=STATweb%>viewusers" method="POST">
                <table width="98%" border="1" cellspacing="0" cellpadding="3" style="border-style:1px ridge #2e4057">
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
                            <td width="10">&nbsp;</td>
                    </tr>
                    <%
                        NavigatorPage navigatorPage = (NavigatorPage) request.getAttribute(StaticConstant.PAGINATED_LIST);
                            int startIndex = (navigatorPage != null) ? navigatorPage.getStartIndex() + 1 : 0;
                            String paginatedList = (navigatorPage != null) ? navigatorPage.generate() : "";
                        ResultList resultList = (ResultList) request.getAttribute(StaticConstant.RESULT_LIST);
                            if (resultList != null && resultList.getTotal() > 0)
                            {
                                    AccessLevelCode searchCode = new AccessLevelCode();
                                    UserStatusCode userSearchCode = new UserStatusCode();
                                    UserDisabledCode useDisabledSearchCode = new UserDisabledCode();
                                    for(Iterator itr = resultList.getResults().iterator(); itr.hasNext(); )
                                    {
                                            StatUserVO statUserVO = (StatUserVO) itr.next();
                                String acessLevelKey = (statUserVO.getAccessLevel() != null) ? statUserVO.getAccessLevel().toString() : "";
                                            AccessLevelCode accessLevelCode = (AccessLevelCode) searchCode.findByKey(acessLevelKey);

                                String statusKey = (statUserVO.getStatus() != null) ? statUserVO.getStatus().toString() : "";
                                            UserStatusCode userStatusCode = (UserStatusCode) userSearchCode.findByKey(statusKey);

                                            String activateKey = (statUserVO.getDisabled() != null) ? statUserVO.getDisabled().toString() : "";
                                            UserDisabledCode userdisabledCode = (UserDisabledCode) useDisabledSearchCode.findByKey(activateKey);
                    %>
                    <tr> 
                            <td width="30" align="center">&nbsp;<%= startIndex++ %></td>
                            <td align="center"><%= !StringUtils.isEmpty(statUserVO.getRealName()) ? statUserVO.getRealName() : "&nbsp;"  %></td>
                            <td align="center"><%= !StringUtils.isEmpty(statUserVO.getUsername()) ? statUserVO.getUsername() : "&nbsp;" %></td>
                            <td align="center"><%= (accessLevelCode != null) ? accessLevelCode.getDescription() : "&nbsp;" %></td>
                            <td align="center">
                            <% 
                                if (statUserVO.getGroups() != null && statUserVO.getGroups().size() > 0) 
                                { 
                                    for(Iterator itr1 = statUserVO.getGroups().iterator(); itr1.hasNext(); )
                                    {
                                                    StatGroupUserAssoc statGroupUserAssoc = (StatGroupUserAssoc) itr1.next();
                                                    StatGroup statGroup = statGroupUserAssoc.getStatGroup();
                                                    if (statGroup != null)
                                                    {
                                        out.print(statGroup.getGroupName()+"<br>");
                                                    }
                                                    else
                                                    {
                                                            out.print("&nbsp;");
                                                    }
                                    }
                            }
                                    else
                                {
                                        out.print("&nbsp;");
                            }
                            %>
                            </td>
                            <td align="center"><%= (userStatusCode != null) ? userStatusCode.getDescription() : "&nbsp;" %></td>
                            <td align="center"><%= (statUserVO.getAttempt() != null) ? statUserVO.getAttempt().toString() : "&nbsp;" %></td>
                            <td align="center"><%= (statUserVO.getStatusDiscoverer() != null && "Y".equalsIgnoreCase(statUserVO.getStatusDiscoverer())) ? "Y" : "N" %></td>
                            <td align="center"><%= (userdisabledCode != null) ? userdisabledCode.getDescription() : "&nbsp;" %></td>
                            <td align="center">
                            <input type="radio" name="userid" value="<%= statUserVO.getUserId() %>">
                            <input type="hidden" name="lock_<%= statUserVO.getUserId() %>" value="<%= (userdisabledCode != null) ? userdisabledCode.getKey() : "" %>">
                            </td>
                    </tr>
                    <%
                                }
                        }
                    %>
                    <tr> 
                        <td colspan="10" height="30" align="right">
                                <%= paginatedList %>
                            </td>
                    </tr>
                </table>
                             
                <p>

                    <input type="button" id="jButton" name="newuser" value="Create" style="font-size: 8pt;" onclick="location.href='<%=STATweb%>newuser'" target="main">

                    <input type="button" id="jButton2" name="edituser" value="Modify" style="font-size: 8pt;" onclick="return editUser(document.viewusers)" target="main">

                    <input type="button" id="jButton3" name="deleteuser" value="Delete" style="font-size: 8pt;" onclick="return deleteUser(document.viewusers)" target="main">

                    <input type="button" id="jButton4" name="lockunlockuser" value="Lock/Unlock" style="font-size: 8pt;" onclick="return lockUnlockUser(document.viewusers)" target="main">

                </p>
            </form>
            </div>
        </div>
    </body>
</html>
