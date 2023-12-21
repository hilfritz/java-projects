<%-- 
    Document    : EditGroup.jsp
    History     : 

    Date           User        Comments
    17/05/2012      HT         Modified the page
--%>

<%@ page buffer="64kb" %>

<%@ include file="websession.jsp"%>

<%
   StatUserVO statUserVO = (StatUserVO) request.getAttribute(StaticConstant.RESULT);
%>

<html>
    
    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <title>Change password</title>
        <link rel="stylesheet" href="css/stat.css" type="text/css">
    </head>
    
    <%@ include file="webspecifics.jsp"%>
    
    <script language="javascript">
        function validateForm(form){
            if (form.oldpassword.value == '')
            {
                alert("Old password must be entered.");
                form.oldpassword.focus();
                return false;
            }

            if (form.newpassword.value == '')
            {
                alert("New Password must be entered.");
                form.newpassword.focus();
                return false;
            }

        if (form.newpassword.value.length < 8)
            {
                alert("New Password minimum length is 8 characters.");
                form.newpassword.focus();
                return false;
            }

            /*if (!analyzeString(form.newpassword.value))
            {
                alert("New Password must start with letter and have at least one letter, one digit and one special characters (#,$,_).");
                form.newpassword.focus();
                return false;
            }*/

            if (form.confirmnewpassword.value == '')
            {
                alert("Confirm New Password must be entered.");
                form.confirmnewpassword.focus();
                return false;
            }

        if (form.confirmnewpassword.value.length < 8)
            {
                alert("Confirm New Password minimum length is 8 characters.");
                form.confirmnewpassword.focus();
                return false;
            }

            /*if (!analyzeString(form.confirmnewpassword.value))
            {
                alert("Confirm New Password must start with letter and have at least one letter, one digit and one special characters (#,$,_).");
                form.confirmnewpassword.focus();
                return false;
            }*/

            if (form.newpassword.value != form.confirmnewpassword.value)
            {
                alert("New Password and Confirm Password are not the same.");
                form.newpassword.focus();
                return false;
            }

            return true;
        }
    </script>
    
    <body>
        
        <div align="center">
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

            <b><font color="#2e4057" size="3"><img border="0" src="images/view.JPG" width="68" height="98">Change Password</font></b>
            <br><br>

            <form name="form" action="<%=STATweb%>changepass" method="POST" onsubmit="return validateForm(document.form);">

                <table border="0" cellpadding="0" cellspacing="0" >

                    <tr height="30">
                        <td>
                        <p align="left"><font color="#2e4057"><b>Username</b>&nbsp;</font></td>
                        <td>&nbsp;<%= statUserVO.getUsername() %></td>
                    </tr>
                    <tr height="30">
                        <td>
                        <p align="left"><font color="#2e4057"><b>Old Password</b>&nbsp;</font>
                        </td>
                        <td>
                            <input type="password" name="oldpassword" size="20" maxlength="30" value="<%= !StringUtils.isEmpty(statUserVO.getOldPassword()) ? statUserVO.getOldPassword() : "" %>">
                        </td>
                    </tr>
                    <tr height="30">
                        <td>
                        <p align="left"><font color="#2e4057"><b>New Password</b>&nbsp;</font>
                            </td>
                        <td>
                            <input type="password" name="newpassword" size="20" maxlength="30" value="<%= !StringUtils.isEmpty(statUserVO.getPassword()) ? statUserVO.getPassword() : "" %>">
                        </td>
                    </tr>
                    <tr height="30">
                        <td>
                        <p align="left"><font color="#2e4057"><b>Retype New Password</b>&nbsp;</font>
                            </td>
                        <td>
                            <input type="password" name="confirmnewpassword" size="20" maxlength="30" value="<%= !StringUtils.isEmpty(statUserVO.getConfirmPassword()) ? statUserVO.getConfirmPassword() : "" %>">
                        </td>
                    </tr>

                    <tr>
                        <td>&nbsp;</td>
                        <td align="right"><br>
                            <input type="hidden" name="counter" value="<%= statUserVO.getCounter() %>">
                            <input type="hidden" name="userid" value="<%= statUserVO.getUserId() %>">
                            <input type="hidden" name="username" value="<%= statUserVO.getUsername() %>">
                            <input type="hidden" name="checksum" value="<%= statUserVO.getChecksum() %>">
                            <input type="submit" id="jButton" value="Submit" name="submit" onclick="return validateForm(document.form);" style="font-size: 8pt;">
                        </td>
                    </tr>
                </table>

            </form>
                    
        </div>
                    
    </body>

</html>
