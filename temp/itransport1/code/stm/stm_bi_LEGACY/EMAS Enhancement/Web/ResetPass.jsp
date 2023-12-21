<%-- 
    Document    : ViewReportTypes.jsp
    History     : 

    Date           User        Comments
    07.06.2012      HT         Modified
--%>

<%@ include file="websession.jsp"%>

<%
   StatUserVO statUserVO = (StatUserVO) request.getAttribute(StaticConstant.RESULT);

   if (!sessionUtil.checkIsAdministrator(true))
	 return;
%>

<html>

    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <title>Reset Password</title>
        <link rel="stylesheet" href="css/stat.css" type="text/css">
    </head>

    <%@ include file="webspecifics.jsp"%>
    
    <script language="javascript">
    function validateForm(form)
    {
            if (form.username.value == '')
            {
                    alert("User Name must be entered.");
                    document.form.username.focus();
                    return false;
            }

            if (form.newpassword.value == '')
            {
                    alert("New Password must be entered.");
                    document.form.newpassword.focus();
                    return false;
            }

        if (form.newpassword.value.length < 8)
            {
                    alert("New Password minimum length is 8 characters.");
                    form.newpassword.focus();
                    return false;
            }

        if (!analyzeString(form.newpassword.value))
            {
                    alert("New Password must start with letter and have at least one letter, one digit and one special characters (#,$,_).");
                    form.newpassword.focus();
                    return false;
            }

            if (form.confirmnewpassword.value == '')
            {
                    alert("Confirm New Password must be entered.");
                    document.form.confirmnewpassword.focus();
                    return false;
            }

        if (form.confirmnewpassword.value.length < 8)
            {
                    alert("Confirm Password minimum length is 8 characters.");
                    form.confirmnewpassword.focus();
                    return false;
            }

            if (!analyzeString(form.confirmnewpassword.value))
            {
                    alert("Confirm New Password must start with letter and have at least one letter, one digit and one special characters (#,$,_).");
                    form.confirmnewpassword.focus();
                    return false;
            }

            return true;
    }
    </script>
    
    <body onload="document.form.username.focus();">
        
        <div align="center">

            <div align="center" style="width: 1024px;">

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
            <form name="form" action="<%=STATweb%>resetpass" method="POST" onsubmit="return validateForm(document.form);">
                
                <table border="0" width="400" cellpadding="0" cellspacing="0">


                    <br><b><font color="#2e4057"><img border="0" src="images/view.JPG" width="68" height="98">Reset Password</font></b>
                    <br><br>
                    <tr>
                        <td>
                        <p align="left"><font color="#2e4057"><b>User Name: </b></font>
                            </td>
                        <td>
                            <input name="username" size="20" maxlength="20" value="<%= !StringUtils.isEmpty(statUserVO.getUsername()) ? statUserVO.getUsername() : "" %>"> &nbsp;<font color="#ff0000">*</font>
                            </td>
                    </tr>
                    <tr>
                        <td>
                        <p align="left"><font color="#2e4057"><b>New Password: </b></font>
                            </td>
                        <td>
                            <input type="password" name="newpassword" size="20" maxlength="30" value="<%= !StringUtils.isEmpty(statUserVO.getPassword()) ? statUserVO.getPassword() : "" %>"> &nbsp;<font color="#ff0000">*</font>
                            </td>
                    </tr>
                    <tr>
                        <td>
                        <p align="left"><font color="#2e4057"><b>Confirm New Password: </b></font>
                            </td>
                        <td>
                            <input type="password" name="confirmpassword" size="20" maxlength="30" value="<%= !StringUtils.isEmpty(statUserVO.getConfirmPassword()) ? statUserVO.getConfirmPassword() : "" %>"> &nbsp;<font color="#ff0000">*</font>
                            </td>
                    </tr>

                </table>
                    
                <p align="center">
                    <input type="hidden" name="counter" value="<%= statUserVO.getCounter() %>">
                    <input type="submit" id="jButton" value="Submit" name="submit" onclick="return validateForm(document.form);" style="font-size: 8pt;">
                </p>
                
            </form>
        </div>
        </div>
    </body>

</html>
