<%@ include file="websession.jsp"%>

<%
   StatOracleUserVO statOracleUserVO = (StatOracleUserVO) request.getAttribute(StaticConstant.RESULT);

   if (!sessionUtil.checkIsAdministrator(true))
	 return;

  // if (!sessionUtil.hasFunctionAccess(null, "modify oracle user", null, true))
  //	 return;
%>

<html>
    <head>
    <meta http-equiv="Pragma" content="No-cache">
    <meta http-equiv="Cache-Control" content="no-cache">
    <meta http-equiv="Expires" content="-1">
    <title>Modify User</title>
    <link rel="stylesheet" href="css/stat.css" type="text/css">
    <%@ include file="webspecifics.jsp"%>
    <script language="javascript">

    function validateForm(form)
    {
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

            if (form.confirmpassword.value == '')
            {
                    alert("Confirm New Password must be entered.");
                    form.confirmpassword.focus();
                    return false;
            }

        if (form.confirmpassword.value.length < 3)
            {
                    alert("Confirm Password minimum length is 3 characters.");
                    form.confirmpassword.focus();
                    return false;
            }

            if (form.disabled.value == '')
            {
                    alert('Disabled status must be entered.');
                    form.disabled.focus();
                    return false;
            }

            return true;
    }
    </script>
    </head>

    <body onload="document.form.realname.focus();">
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
            
            <b><font color="#2e4057" size="3"><img border="0" src="images/view.JPG" width="68" height="98">&nbsp;Modify Oracle User</font></b>
            <br><br>
            
            <table border="0" width="80%" cellpadding="0" cellspacing="0" >
            <form name="form" action="<%=STATweb%>modifyoracleuser" method="POST" onsubmit="return validateForm(document.form);">

            <tr height="30">
                <td>
                <p align="right"><font color="#000000"><b>User Name :</b>&nbsp;</font></p>
                    </td>
                <td>
                    &nbsp;<%= statOracleUserVO.getUsername() %>
                    </td>
            </tr>
            <tr height="30">
                <td>
                <p align="right"><font color="#000000"><b>Real Name :</b>&nbsp;</p>
                    </td>
                <td>
                    <input name="realname" size="20" maxlength="50" value="<%= statOracleUserVO.getRealName() %>">
                    </td>
            </tr>
            <tr height="30">
                <td>
                <p align="right"><font color="#000000"><b>New Password :</b>&nbsp;</font></p>
                    </td>
                <td>
                    <input type="password" name="newpassword" size="20" maxlength="30" value="<%= statOracleUserVO.getPassword() %>"> &nbsp;<font color="#ff0000">*</font>
                    </td>
            </tr>
            <tr height="30">
                <td>
                <p align="right"><font color="#000000"><b>Confirm New Password :</b>&nbsp;</font></p>
                    </td>
                <td>
                    <input type="password" name="confirmpassword" size="20" maxlength="30" value="<%= statOracleUserVO.getPassword() %>"> &nbsp;<font color="#ff0000">*</font>
                    </td>
            </tr>
            <tr height="30">
                <td>
                <p align="right"><font color="#000000"><b>Disabled :</b>&nbsp;</font></p>
                    </td>
                <td>
                    <input type="radio" name="disabled" value="<%= UserDisabledCode.YES.getKey() %>" <%= (UserDisabledCode.YES.getKey().equalsIgnoreCase(statOracleUserVO.getDisabled()))?"checked":"" %>>Yes
                    &nbsp;<input type="radio" name="disabled" value="<%= UserDisabledCode.NO.getKey() %>" <%= (UserDisabledCode.NO.getKey().equalsIgnoreCase(statOracleUserVO.getDisabled()))?"checked":"" %>>No
                    &nbsp;<font color="#ff0000">*</font>
                    </td>
            </tr>
            <tr height="30">
                <td>&nbsp;</td>
                <td align="left">
                            <input type="hidden" name="userid" value="<%= statOracleUserVO.getUserId() %>">
                        <input type="hidden" name="username" value="<%= statOracleUserVO.getUsername() %>">
                            <input type="hidden" name="counter" value="<%= statOracleUserVO.getCounter() %>">
                        <input type="hidden" name="checksum" value="<%= statOracleUserVO.getChecksum() %>">
                        <input type="hidden" name="pg" value="<%= request.getAttribute(StaticConstant.CURRENT_PAGE) %>">
                        <input type="hidden" name="ordBy" value="<%= request.getAttribute(StaticConstant.ORDER_BY) %>">
                        <input type="submit" value="Save" name="Submit" id="jButton" style="font-size: 8pt;" onclick="return validateForm(document.form);">
                        <input type="button" value="Cancel" name="Cancel" id="jButton2" style="font-size: 8pt;" onclick="javascript:window.history.go(-<%= statOracleUserVO.getCounter()+1%>);">
                </td>
            </tr>
            </form>
            </table>
            </div>
        </div>
    </body>
</html>
