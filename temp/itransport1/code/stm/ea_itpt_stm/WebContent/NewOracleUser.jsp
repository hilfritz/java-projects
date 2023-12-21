<%@ include file="websession.jsp"%>

<%
   StatOracleUserVO statOracleUserVO = (StatOracleUserVO) request.getAttribute(StaticConstant.RESULT);

   if (!sessionUtil.checkIsAdministrator(true))
	 return;

   //if (!sessionUtil.hasFunctionAccess(null, "create oracle user", null, true))
   //	 return;
%>

<html>
    <head>
    <meta http-equiv="Pragma" content="No-cache">
    <meta http-equiv="Cache-Control" content="no-cache">
    <meta http-equiv="Expires" content="-1">
    <title>Create New User</title>
    <link rel="stylesheet" href="css/stat.css" type="text/css">
    <%@ include file="webspecifics.jsp"%>
    <script language="javascript">

    function validateForm(form)
    {
            if (form.username.value == '')
            {
                    alert("User Name must be entered.");
                    form.username.focus();
                    return false;
            }

        var regex=/^[0-9A-Za-z_]+$/;
        if(!regex.test(form.username.value))
            {
                    alert("User name must be contains alphanumeric or '_'.");
                    form.username.focus();
                    return false;
            }

            if (form.newpassword.value == '')
            {
                    alert("New Password must be entered.");
                    form.newpassword.focus();
                    return false;
            }

        if (form.newpassword.value.length < 3)
            {
                    alert("New Password minimum length is 3 characters.");
                    form.newpassword.focus();
                    return false;
            }

            if (form.confirmnewpassword.value == '')
            {
                    alert("Confirm New Password must be entered.");
                    form.confirmnewpassword.focus();
                    return false;
            }

        if (form.confirmnewpassword.value.length < 3)
            {
                    alert("Confirm New Password minimum length is 3 characters.");
                    form.confirmnewpassword.focus();
                    return false;
            }

            return true;
    }
    </script>
    </head>

    <body onload="document.form.username.focus();">
            <%
            //display error messages
            List errorMessages = (List) request.getAttribute(StaticConstant.ERROR_MESSAGE);
            if (errorMessages != null && errorMessages.size() > 0)
            {
                    out.println("<br><font color='#FF0000'><ol>");
                    for(Iterator itr = errorMessages.iterator(); itr.hasNext(); )
                    {
                            String errorMessage = (String) itr.next();
                            out.println("<li>"+errorMessage+"</li>");
                    }
                out.println("</ol></font><br>");
            }
            %>
        
        <div align="center">

            <div align="center" style="width: 1024px;">
            
            <b><font color="#2e4057" size="3"><img border="0" src="images/view.JPG" width="68" height="98">&nbsp;Create New Oracle User</font></b>
            <br><br>
            
            <table border="0" width="80%" cellpadding="0" cellspacing="0" align="left" >

            <form name="form" action="<%=STATweb%>neworacleuser" method="POST" onsubmit="return validateForm(document.form);">

            <tr height="30">
                <td>
                <p align="right"><font color="#000000"><b>User Name :</b>&nbsp;</font></p>
                    </td>
                <td>
                    <input name="username" size="20" maxlength="20" value="<%= !StringUtils.isEmpty(statOracleUserVO.getUsername()) ? statOracleUserVO.getUsername() : "" %>"> &nbsp;<font color="#ff0000">*</font>
                    </td>
            </tr>
            <tr height="30">
                <td>
                <p align="right"><font color="#000000"><b>Real Name :</b>&nbsp;</p>
                    </td>
                <td>
                    <input name="realname" size="20" maxlength="50" value="<%= !StringUtils.isEmpty(statOracleUserVO.getRealName()) ? statOracleUserVO.getRealName() : "" %>">
                    </td>
            </tr>
            <tr height="30">
                <td>
                <p align="right"><font color="#000000"><b>New Password :</b>&nbsp;</font></p>
                    </td>
                <td>
                    <input type="password" name="newpassword" size="20" maxlength="30" value="<%= !StringUtils.isEmpty(statOracleUserVO.getPassword()) ? statOracleUserVO.getPassword() : "" %>"> &nbsp;<font color="#ff0000">*</font>
                    </td>
            </tr>
            <tr height="30">
                <td>
                <p align="right"><font color="#000000"><b>Confirm New Password :</b>&nbsp;</font></p>
                    </td>
                <td>
                    <input type="password" name="confirmpassword" size="20" maxlength="30" value="<%= !StringUtils.isEmpty(statOracleUserVO.getConfirmPassword()) ? statOracleUserVO.getConfirmPassword() : "" %>"> &nbsp;<font color="#ff0000">*</font>
                    </td>
            </tr>
            <tr height="30">
                <td>&nbsp;</td>
                <td align="left">
                    <input type="hidden" name="counter" value="<%= statOracleUserVO.getCounter() %>">
                    <input type="submit" value="Save" name="Submit" id="jButton" style="font-size: 8pt;" onclick="return validateForm(document.form);">
                    <input type="button" value="Cancel" name="Cancel" id="jButton2" style="font-size: 8pt;" onclick="javascript:window.history.go(-<%= statOracleUserVO.getCounter()+1 %>);">
                </td>
            </tr>
            </form>
            </table>
            </div>
        </div>
    </body>
</html>
