<%@ include file="websession.jsp"%>

<%
   if (!sessionUtil.checkIsAdministrator(true))
	 return;

   if (!sessionUtil.hasFunctionAccess(null, "view oracle users", null, false) && !sessionUtil.hasFunctionAccess(null, "oracle user management", null, false))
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

            if (confirm('Are you sure you want to delete this user ?'))
            {
                    form.action='<%=STATweb%>deleteoracleuser?pg=<%= !StringUtils.isEmpty(request.getParameter("pg")) ? request.getParameter("pg") : "" %>&id='+userid;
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
                    form.action='<%=STATweb%>lockunlockoracleuser?pg=<%= !StringUtils.isEmpty(request.getParameter("pg")) ? request.getParameter("pg") : "" %>&id='+userid;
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
        if (eval('form.grant_'+userid+'.value').toUpperCase() == 'Y')
        {
        str = 'ungrant';
        }
            else
            {
        str = 'grant';
            }

            if (confirm('Are you sure you want to '+str+' oracle discoverer access to this user ?'))
            {
                    form.action='<%=STATweb%>grantdiscovereraccess?pg=<%= !StringUtils.isEmpty(request.getParameter("pg")) ? request.getParameter("pg") : "" %>&id='+userid;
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
            location.href='<%=STATweb%>modifyoracleuser?pg=<%= !StringUtils.isEmpty(request.getParameter("pg")) ? request.getParameter("pg") : "" %>&id='+userid;
            return true;
    }
    </script>
    </head>

    <body>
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
        
        <div align="center">

            <div align="center" style="width: 1024px;">


                <b><font color="#2e4057" size="3"><img border="0" src="images/view.JPG" width="68" height="98">&nbsp;View Oracle User</font></b>
                <br><br>

                <form name="viewusers" action="<%=STATweb%>vieworacleusers" method="POST">
                <table width="98%" border="1" cellspacing="0" cellpadding="3" style="border-style:1px ridge #2e4057">
                <tr align="center"> 
                        <td width="30" height="25"><b>No</b></td>
                        <td><b>Real Name</b></td>
                        <td><b>Username</b></td>
                        <td><b>Oracle<br>Discovery</b></td>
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
                                UserDisabledCode useDisabledSearchCode = new UserDisabledCode();
                                for(Iterator itr = resultList.getResults().iterator(); itr.hasNext(); )
                                {
                                        StatOracleUserVO statOracleUserVO = (StatOracleUserVO) itr.next();

                                        String activateKey = (statOracleUserVO.getDisabled() != null) ? statOracleUserVO.getDisabled().toString() : "";
                                        UserDisabledCode userdisabledCode = (UserDisabledCode) useDisabledSearchCode.findByKey(activateKey);
                %>
                <tr> 
                        <td width="30" align="center">&nbsp;<%= startIndex++ %></td>
                        <td align="center"><%= !StringUtils.isEmpty(statOracleUserVO.getRealName()) ? statOracleUserVO.getRealName() : "&nbsp;"  %></td>
                        <td align="center"><%= !StringUtils.isEmpty(statOracleUserVO.getUsername()) ? statOracleUserVO.getUsername() : "&nbsp;" %></td>
                        <td align="center"><%= (statOracleUserVO.getStatusDiscoverer()!=null && StaticConstant.ORACLE_DISCOVERY_CREATED.equalsIgnoreCase(statOracleUserVO.getStatusDiscoverer())) ? "Granted" : "UnGranted" %></td>
                        <td align="center"><%= (userdisabledCode != null) ? userdisabledCode.getDescription() : "&nbsp;" %></td>
                        <td align="center">
                        <input type="radio" name="userid" value="<%= statOracleUserVO.getUserId() %>">
                        <input type="hidden" name="lock_<%= statOracleUserVO.getUserId() %>" value="<%= (userdisabledCode != null) ? userdisabledCode.getKey() : "" %>">
                        <input type="hidden" name="grant_<%= statOracleUserVO.getUserId() %>" value="<%= (statOracleUserVO.getStatusDiscoverer()!=null && StaticConstant.ORACLE_DISCOVERY_CREATED.equalsIgnoreCase(statOracleUserVO.getStatusDiscoverer())) ? "Y" : "N" %>">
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
                <tr>
                    <td colspan="10" align="left">

                        <input type="button" name="newuser" id="jButton" style="font-size: 8pt;" value="Create" onclick="location.href='<%=STATweb%>neworacleuser'" target="main">

                        <input type="button" name="edituser" id="jButton2" style="font-size: 8pt;" value="Modify" onclick="return editUser(document.viewusers)" target="main">

                        <input type="button" name="deleteuser" id="jButton3" style="font-size: 8pt;" value="Delete" onclick="return deleteUser(document.viewusers)" target="main">

                        <input type="button" name="lockunlockuser" id="jButton4" style="font-size: 8pt;" value="Lock/Unlock" onclick="return lockUnlockUser(document.viewusers)" target="main">

                        <input type="button" name="grantdiscoverer" id="jButton5" style="font-size: 8pt;" value="Grant/UnGrant Discoverer Access" onclick="return grantDiscovererAccess(document.viewusers)" target="main">

                        </td>
                </tr>
                </table>
                </form>
                    
            </div>
                    
        </div>
                    
    </body>
    
</html>
