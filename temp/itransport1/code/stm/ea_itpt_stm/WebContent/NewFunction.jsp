<%-- 
    Document    : ViewGroups.jsp
    Created     : Feb 8, 2012, 10:46:05 AM
    Author      : Harvy Torres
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
        <title>Create New Function</title>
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

            for(i=0; i < form.dbobjectlist.length; i++)
                {
                        form.dbobjectlist.options[i].selected = true;
                }

                return true;
        }
    </script>

    <body onload="document.form.funcname.focus();" valign="top">
        
        <div align="center">

            <div align="center" style="width: 1024px;">

            <%
            //display error messages
            List errorMessages = (List) request.getAttribute(StaticConstant.ERROR_MESSAGE);
            if (errorMessages != null && errorMessages.size() > 0)
            {
                    out.println("<br><font color='#2e4057'><ol>");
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

            <b><font color="#2e4057" size="3"><img border="0" src="images/view.JPG" width="68" height="98">&nbsp;Create New Function</font></b>
            <br>
            
            <font color="#2e4057">*Note: To modify, create or delete Function SubType, please go to "Admin Function" - "Report Type Management"</font>
            
            <br><br>
            
            <form name="form" action="<%=STATweb%>newfunction" method="POST" onsubmit="return validateForm(document.form);">
                
                <table border="0" cellpadding="0" cellspacing="0">

                    <tr height="30">
                        <td>
                        <p align="right"><font color="#2e4057"><b>Function Name :</b>&nbsp;</font></p>
                            </td>
                        <td>
                            <input type="text" name="funcname" size="30" maxlength="50" value="<%= !StringUtils.isEmpty(statFuncVO.getFuncName()) ? statFuncVO.getFuncName() : "" %>"> &nbsp;<font color="#2e4057">*</font>
                            </td>
                    </tr>
                    <tr height="30">
                        <td>
                        <p align="right"><font color="#2e4057"><b>Function Detail :</b>&nbsp;</p>
                            </td>
                        <td>
                            <input type="text" name="funcdetail" size="30" maxlength="100" value="<%= !StringUtils.isEmpty(statFuncVO.getFuncDetail()) ? statFuncVO.getFuncDetail() : "" %>">
                            </td>
                    </tr>
                    <tr height="30">
                        <td>
                        <p align="right"><font color="#2e4057"><b>Function Path :</b>&nbsp;</font></p>
                            </td>
                        <td>
                            <input type="text" name="funcpath" size="30" maxlength="50" value="<%= !StringUtils.isEmpty(statFuncVO.getFuncPath()) ? statFuncVO.getFuncPath() : "" %>">
                                    &nbsp;<font color="#2e4057">*</font>
                        </td>
                    </tr>
                    <tr height="30">
                        <td>
                        <p align="right"><font color="#2e4057"><b>Function Type :</b>&nbsp;</font></p>
                            </td>
                        <td>
                                <!--<select size="1" name="functype" onchange="return changeDropDown('form', 'funcType', 'Array', 'functype', 'funcsubtype', new Array('funcsubtype'));">
                                    <option value="none">-Please Select-</option>-->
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
                                    &nbsp;
                            </td>
                    </tr>
                    <% 
                    List funcSubTypeList = statFuncVO.getFuncSubTypeHTML();
                    if (funcSubTypeList != null)
                    {
                    %>
                    <tr height="30">
                        <td>
                        <p align="right"><font color="#2e4057"><b>Function SubType :</b>&nbsp;</font></p>
                            </td>
                        <td>
                            <select name="funcsubtype" style="width:230px;">
                            <% 
                                            for(Iterator itr = funcSubTypeList.iterator(); itr.hasNext();)
                                            {
                                                    StatReportTypeVO statReportTypeVO = (StatReportTypeVO) itr.next();
                            %>
                                            <option value="<%= statReportTypeVO.getReportTypeId() %>" <%= (statFuncVO.getFuncSubType() != null) && statFuncVO.getFuncSubType().equals(statReportTypeVO.getReportTypeId()) ? "selected" : "" %>><%= statReportTypeVO.getReportTypeId()+" - "+statReportTypeVO.getReportTypeDesc() %></option>
                                    <%
                                            }
                                    %>
                            </select> <br>
                            
                            </td>
                    </tr>
                    <%  } %>

                    <tr height="30">
                        <td>
                        <p align="right"><font color="#2e4057"><b>Display in the menu :</b>&nbsp;</p>
                            </td>
                        <td>
                            <input type="checkbox" name="menudisplayable" value="Y" <%= !StringUtils.isEmpty(statFuncVO.getIsMenuDisplayable()) && "Y".equalsIgnoreCase(statFuncVO.getIsMenuDisplayable()) ? "checked" : "" %> Yes
                            </td>
                    </tr>

                    <input type="hidden" name="counter" value="<%= statFuncVO.getCounter() %>">

                </table>
                    
            <p align="center">
                <input type="submit" value="Save" name="Submit" id="jButton" onclick="return validateForm(document.form);" style="font-size: 8pt;">
                <input type="button" value="Return" name="Cancel" id="jButton2" onclick="javascript:window.history.go(-<%= statFuncVO.getCounter()+1 %>);" style="font-size: 8pt;">
            </p>   
            
            </form>
            
        </div>
        </div>
            
    </body>
    
</html>
