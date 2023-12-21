<%-- 
    Document    : EditFunction.jsp
    Description : This page is used to display the page where the user
                   can create/modify/delete Admin Functions Group
    History     : 

    Date           User        Comments
    17/05/2012      HT         Modified the page
--%>

<%@ include file="websession.jsp"%>

<%
   StatFuncVO statFuncVO = (StatFuncVO) request.getAttribute(StaticConstant.RESULT);

   if (!sessionUtil.checkIsAdministrator(true))
	 return;

   FunctionTypeCode searchCode = new FunctionTypeCode();
   String reportKey = ((FunctionTypeCode) searchCode.findByValue("report listing")).getKey();
   reportKey = !StringUtils.isEmpty(reportKey) ? reportKey : "";
%>

<html>
    
    <head>
        <meta http-equiv="Pragma" content="No-cache">
        <meta http-equiv="Cache-Control" content="no-cache">
        <meta http-equiv="Expires" content="-1">
        <title>Modify Function</title>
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

            if (form.functype.value == '<%= reportKey %>' && form.funcsubtype.value == '')
                {
                        alert("Function sub type must be entered.");
                        form.funcsubtype.focus();
                        return false;
                }

                return true;
        }
    </script>

    <body onload="document.form.funcname.focus();" >
        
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

            <script language="javascript">
            <%
            List functionTypeList = FunctionTypeCode.sortedList(); 
            for(Iterator itr1 = functionTypeList.iterator(); itr1.hasNext();)
            {
            FunctionTypeCode functionTypeCode = (FunctionTypeCode) itr1.next();
            %>
            var funcType<%=functionTypeCode.getKey()%>Array = new Array ( 
            <% 
            if (functionTypeCode.getKey().equalsIgnoreCase(reportKey))
            {
                    ResultList resultList = statFuncVO.getResultList();
                    if (resultList != null && resultList.getResults() != null)
                    {
                    int i = 0;
                    for(Iterator itr = resultList.getResults().iterator(); itr.hasNext();)
                    {
                            StatReportTypeVO statReportTypeVO = (StatReportTypeVO) itr.next();
                            if (i > 0)
                            {
                            out.print(",");
                            }
            %>
            Array('<%= statReportTypeVO.getReportTypeId()+" - "+statReportTypeVO.getReportTypeDesc() %>','<%= statReportTypeVO.getReportTypeId() %>') 
            <%
                            i++;
                    }
                    }
            }
            %>
            );
            <%
            }
            %>
            </script>

            <b><font color="#2e4057" size="3"><img border="0" src="images/view.JPG" width="68" height="98">&nbsp;Modify Function</font></b>
            <br><br>


            <form name="form" action="<%=STATweb%>modifyfunction" method="POST" onsubmit="return validateForm(document.form);">

                <table border="0" width="75%" cellpadding="0" cellspacing="0" >

                <tr height="30">
                    <td>
                        <p align="right"><font color="#000000"><b>Function Name :</b>&nbsp;</font></p>
                    </td>
                    <td>
                        <input name="funcname" size="30" maxlength="50" value="<%= !StringUtils.isEmpty(statFuncVO.getFuncName()) ? statFuncVO.getFuncName() : "" %>"> &nbsp;<font color="#ff0000">*</font>
                    </td>
                </tr>

                <tr height="30">
                    <td>
                        <p align="right"><font color="#000000"><b>Function Detail :</b>&nbsp;</p>
                    </td>
                    <td>
                        <input name="funcdetail" size="30" maxlength="100" value="<%= !StringUtils.isEmpty(statFuncVO.getFuncDetail()) ? statFuncVO.getFuncDetail() : "" %>">
                    </td>
                </tr>

                <tr height="30">
                    <td>
                    <p align="right"><font color="#000000"><b>Function Path :</b>&nbsp;</font></p>
                        </td>
                    <td>
                        <input name="funcpath" size="30" maxlength="50" value="<%= !StringUtils.isEmpty(statFuncVO.getFuncPath()) ? statFuncVO.getFuncPath() : "" %>">
                                &nbsp;<font color="#ff0000">*</font>
                    </td>
                </tr>

                <tr height="30">
                    <td>
                        <p align="right"><font color="#000000"><b>Function Type :</b>&nbsp;</font></p>
                    </td>

                    <td>
                            <% 
                            for(Iterator itr = functionTypeList.iterator(); itr.hasNext();)
                            {
                                    FunctionTypeCode functionTypeCode = (FunctionTypeCode) itr.next();

                                    if (statFuncVO.getFuncType() != null && functionTypeCode.getKey().equalsIgnoreCase(statFuncVO.getFuncType().toString()))
                                    {
                            %>

                                            <%= functionTypeCode.getKey() + " - " + functionTypeCode.getDescription() %>
                                            <input type="hidden" name="functype" value="<%= functionTypeCode.getKey() %>">
                            <%
                                    }
                            %>
                            <% } %>
                    </td>
                </tr>
                <% 
                List funcSubTypeList = statFuncVO.getFuncSubTypeHTML();
                if (funcSubTypeList != null)
                {
                %>
                    <tr height="30">
                        <td>
                        <p align="right"><font color="#000000"><b>Function SubType :</b>&nbsp;</font></p>
                            </td>
                        <td>
                            <select name="funcsubtype"  style="width:300px;">
                            <% 
                                    for(Iterator itr = funcSubTypeList.iterator(); itr.hasNext();)
                                    {
                                        StatReportTypeVO statReportTypeVO = (StatReportTypeVO) itr.next();
                            %>
                                        <option value="<%= statReportTypeVO.getReportTypeId() %>" <%= (statFuncVO.getFuncSubType() != null) && statFuncVO.getFuncSubType().toString().equals(statReportTypeVO.getReportTypeId().toString()) ? "selected" : "" %>><%= statReportTypeVO.getReportTypeId()+" - "+statReportTypeVO.getReportTypeDesc() %></option>
                            <%
                                    }
                            %>
                            </select> <br>
                            To modify, create or delete Function SubType, please go to "Admin Function" - "Report Type Management"
                        </td>
                    </tr>
                <%  } %>

                <tr height="30">
                    <td>
                        <p align="right"><font color="#000000"><b>Display in the menu :</b>&nbsp;</p>
                    </td>
                    <td>
                        <input type="checkbox" name="menudisplayable" value="Y" <%= !StringUtils.isEmpty(statFuncVO.getIsMenuDisplayable()) && "Y".equalsIgnoreCase(statFuncVO.getIsMenuDisplayable()) ? "checked" : "" %>> Yes
                    </td>
                </tr>

                <input type="hidden" name="funcid" value="<%= statFuncVO.getFuncId() %>">
                <input type="hidden" name="checksum" value="<%= statFuncVO.getChecksum() %>">
                <input type="hidden" name="pg" value="<%= request.getAttribute(StaticConstant.CURRENT_PAGE) %>">
                <input type="hidden" name="ordBy" value="<%= request.getAttribute(StaticConstant.ORDER_BY) %>">

                </table>

                <p align="center">
                    <input type="submit" value="Save" id="jButton" name="Submit" onclick="return validateForm(document.form);" style="font-size: 8pt;"> 
                    <input type="button" value="Return" id="jButton3" name="Cancel" onclick="javascript:window.history.go(<%= (errorMessages != null && errorMessages.size() > 0) ? -2 : -1 %>);" style="font-size: 8pt;">
                </p>

            </form>

        </div>
        </div>
    
    </body>
    
</html>
