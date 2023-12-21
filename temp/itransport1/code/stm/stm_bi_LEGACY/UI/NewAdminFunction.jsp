<%-- 
    Document    : NewAdminFunction.jsp
    History     : 

    Date           User        Comments
    07.06.2012      HT         Modified
--%>

<%@ include file="websession.jsp"%>


<%
   StatAdminFuncVO statAdminFuncVO = (StatAdminFuncVO) request.getAttribute(StaticConstant.RESULT);

   if (!sessionUtil.checkIsAdministrator(true))
	 return;

   //if (!sessionUtil.hasFunctionAccess(null, "create admin function", null, true))
   //	 return;

%>

<html>

    <head>
        <meta http-equiv="Pragma" content="No-cache">
        <meta http-equiv="Cache-Control" content="no-cache">
        <meta http-equiv="Expires" content="-1">
        <title>Create New Admin Function</title>
        <link rel="stylesheet" href="css/stat.css" type="text/css">
    </head>
    
    <%@ include file="webspecifics.jsp"%>
    
    <script language="javascript">
    function validateForm(form)
    {
            if (form.funcname.value == '')
            {
                    alert("Function Name must be entered.");
                    form.funcname.focus();
                    return false;
            }

            if (form.funcpath.value == '')
            {
                    alert("Function Path must be entered.");
                    form.funcpath.focus();
                    return false;
            }

        for(i=0; i < form.dbobjectlist.length; i++)
            {
                    form.dbobjectlist.options[i].selected = true;
            }

            return true;
    }
    </script>
    
    <body onload="document.form.funcname.focus();">
        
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
            <b><font color="#2e4057" size="3"><img border="0" src="images/view.JPG" width="68" height="98">&nbsp;Create New Admin Function</font></b>
            <br><br>
                
            <form name="form" action="<%=STATweb%>newadminfunction" method="POST" onsubmit="return validateForm(document.form);">
                
                <table border="0" width="70%" cellpadding="0" cellspacing="0">

                    <tr height="30">
                        <td>
                            <p align="right"><font color="#000000"><b>Function Name :</b>&nbsp;</font></p>
                        </td>
                        <td>
                            <input type="text" name="funcname" size="30" maxlength="50" value="<%= !StringUtils.isEmpty(statAdminFuncVO.getFuncName()) ? statAdminFuncVO.getFuncName() : "" %>"> &nbsp;<font color="#ff0000">*</font>
                        </td>
                    </tr>
                    <tr height="30">
                        <td>
                        <p align="right"><font color="#000000"><b>Function Detail :</b>&nbsp;</p>
                            </td>
                        <td>
                            <input type="text" name="funcdetail" size="30" maxlength="100" value="<%= !StringUtils.isEmpty(statAdminFuncVO.getFuncDetail()) ? statAdminFuncVO.getFuncDetail() : "" %>">
                            </td>
                    </tr>
                    <tr height="30">
                        <td>
                        <p align="right"><font color="#000000"><b>Function Path :</b>&nbsp;</font></p>
                            </td>
                        <td>
                            <input type="text" name="funcpath" size="30" maxlength="50" value="<%= !StringUtils.isEmpty(statAdminFuncVO.getFuncPath()) ? statAdminFuncVO.getFuncPath() : "" %>">
                                    &nbsp;<font color="#ff0000">*</font>
                        </td>
                    </tr>

                    <tr height="30">
                        <td>
                            <p align="right"><font color="#000000"><b>Display in the menu :</b>&nbsp;</p>
                        </td>
                        <td>
                            <input type="checkbox" name="menudisplayable" value="Y" <%= !StringUtils.isEmpty(statAdminFuncVO.getIsMenuDisplayable()) && "Y".equalsIgnoreCase(statAdminFuncVO.getIsMenuDisplayable()) ? "checked" : "" %>> Yes
                        </td>
                    </tr>

                </table>
                
                <input type="hidden" name="counter" value="<%= statAdminFuncVO.getCounter() %>">
                    
                <p align="center">
                    <input type="submit" id="jButton" value="Save" name="Submit" onclick="return validateForm(document.form);" style="font-size: 8pt;">
                    <input type="button" id="jButton2" value="Return" name="Cancel" onclick="javascript:window.history.go(-<%= statAdminFuncVO.getCounter()+1 %>);" style="font-size: 8pt;">
                </p>
                
            </form>
                            
        </div>
        </div>
                            
    </body>
    
</html>
