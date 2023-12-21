<%-- 
    Document    : ViewFunctions.jsp
    Created     : Feb 8, 2012, 10:46:05 AM
    Author      : Harvy Torres
    History     : 

    Date           User        Comments
    15/05/2012      HT         Configure the web address to enable 
                                the development and production switching
    09.12.2014      HT         Updates for the viewing of the users to implement
                               the table search
--%>

<%@ include file="websession.jsp"%>

<%    StatFuncVO statFuncSubTypeVO = (StatFuncVO) request.getAttribute(StaticConstant.RESULT);

    if (!sessionUtil.checkIsAdministrator(true)) {
        return;
    }

    String functype = !StringUtils.isEmpty(request.getParameter("functype")) ? request.getParameter("functype") : "";

    FunctionTypeCode searchCode = new FunctionTypeCode();
    String reportKey = ((FunctionTypeCode) searchCode.findByValue("report listing")).getKey();
    reportKey = !StringUtils.isEmpty(reportKey) ? reportKey : "";
%>

<html>
    <head>
        <title>View Functions</title>
        <link rel="StyleSheet" HREF="css/stat.css" TYPE="text/css"/>
        <script type="text/javascript" src="js/jquery.searcher.js"></script>
        <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>


        <%@ include file="webspecifics.jsp"%>

        <script language="javascript">
            function deleteFunction(form)
            {
                if (confirm('Are you sure you want to delete this function ?'))
                {
                    var functionid = '';
                    for (i = 0; i < form.functionid.length; i++)
                    {
                        if (form.functionid[i].checked)
                        {
                            functionid = form.functionid[i].value
                        }
                    }
                    if (functionid == '')
                    {
                        if (form.functionid.checked)
                        {
                            functionid = form.functionid.value;
                        }
                        else
                        {
                            alert('Please select the radio button!');
                            return false;
                        }
                    }

                    form.action = '<%=STATweb%>deletefunction?functype=<%= functype%>&pg=<%= !StringUtils.isEmpty(request.getParameter("pg")) ? request.getParameter("pg") : ""%>&id=' + functionid;
                    form.submit();
                    return true;
                }
                return false;
            }

            function editFunction(form)
            {
                var functionid = '';
                for (i = 0; i < form.functionid.length; i++)
                {
                    if (form.functionid[i].checked)
                    {
                        functionid = form.functionid[i].value
                    }
                }
                if (functionid == '')
                {
                    if (form.functionid.checked)
                    {
                        functionid = form.functionid.value;
                    }
                    else
                    {
                        alert('Please select the radio button!');
                        return false;
                    }
                }
                location.href = '<%=STATweb%>modifyfunction?functype=<%= functype%>&pg=<%= !StringUtils.isEmpty(request.getParameter("pg")) ? request.getParameter("pg") : ""%>&id=' + functionid;
                return true;
            }
        </script>
    </head>

    <body>

        <div align="center" class="container">

            <div align="center" style="width: 1024px;">

                <%
                    String errorMessage = (String) request.getAttribute(StaticConstant.ERROR_MESSAGE);
                    if (errorMessage != null) {
                        out.println("<br><font color='#2e4057'><ol>");
                        out.println("<li>" + errorMessage + "</li>");
                        out.println("</ol></font><br>");
                    }
                %>

                <b><font color="#2e4057" size="3"><img border="0" src="images/view.JPG" width="68" height="98">&nbsp;View Functions</font></b>
                <br><br>

                <form name="filterForm" method="get">
                    <% if (functype.equalsIgnoreCase(reportKey)) {
                            List funcSubTypeList = statFuncSubTypeVO.getFuncSubTypeHTML();
                            String funcsubtype = statFuncSubTypeVO.getFuncSubType() != null ? statFuncSubTypeVO.getFuncSubType().toString() : "";
                    %>

                    <b>Function Subtype:</b> 
                    <select name="funcsubtype" id="funcsubtype" style="width:300px;">
                        <option value=""></option>
                        <%
                            for (Iterator itr = funcSubTypeList.iterator(); itr.hasNext();) {
                                StatReportTypeVO statReportTypeVO = (StatReportTypeVO) itr.next();
                        %>
                        <option value="<%= statReportTypeVO.getReportTypeId()%>" <%= (funcsubtype != null) && funcsubtype.equals(statReportTypeVO.getReportTypeId().toString()) ? "selected" : ""%>><%= statReportTypeVO.getReportTypeId() + " - " + statReportTypeVO.getReportTypeDesc()%></option>
                        <%
                            }
                        %>
                    </select>
                    <input type="button" name="Filter" value="Filter" onclick="location.href = '<%=STATweb%>viewfunctions?functype=<%=functype%>&funcsubtype=' + document.filterForm.funcsubtype.options[document.filterForm.funcsubtype.selectedIndex].value;">
                    <br>
                    <% }%>
                </form>


                <form name="viewfunctions" action="<%=STATweb%>viewfunctions" method="POST">

                    <table id="tabledata" width="90%" border="1" cellspacing="0" cellpadding="3" style="border-style:1px ridge #2e4057">

                        <tr align="center"> 
                            <td width="30" height="25"><b>No</b></td>
                            <td><b>Function Name</b></td>
                            <td><b>Function Detail</b></td>
                            <td><b>Function Type</b></td>
                            <% if (functype.equalsIgnoreCase(reportKey)) { %>
                            <td><b>Function Subtype</b></td>
                            <% } %>
                            <td width="10">&nbsp;</td>
                        </tr>
                        <%
                            NavigatorPage navigatorPage = (NavigatorPage) request.getAttribute(StaticConstant.PAGINATED_LIST);
                            int startIndex = (navigatorPage != null) ? navigatorPage.getStartIndex() + 1 : 0;
                            String paginatedList = (navigatorPage != null) ? navigatorPage.generate() : "";
                            ResultList resultList = (ResultList) request.getAttribute(StaticConstant.RESULT_LIST);
                            if (resultList != null && resultList.getTotal() > 0) {
                                FunctionTypeCode searchFuncTypeCode = new FunctionTypeCode();
                                for (Iterator itr = resultList.getResults().iterator(); itr.hasNext();) {
                                    StatFuncVO statFuncVO = (StatFuncVO) itr.next();

                                    String funcTypeKey = (statFuncVO.getFuncType() != null) ? statFuncVO.getFuncType().toString() : "";
                                    FunctionTypeCode funcTypeCode = (FunctionTypeCode) searchFuncTypeCode.findByKey(funcTypeKey);
                        %>
                        <tr> 
                            <td width="30" align="center">&nbsp;<%= startIndex++%></td>
                            <td align="center"><%= !StringUtils.isEmpty(statFuncVO.getFuncName()) ? statFuncVO.getFuncName() : "&nbsp;"%></td>
                            <td align="center"><%= !StringUtils.isEmpty(statFuncVO.getFuncDetail()) ? statFuncVO.getFuncDetail() : "&nbsp;"%></td>
                            <td align="center"><%= (funcTypeCode != null) ? funcTypeCode.getDescription() : "&nbsp;"%></td>
                            <% if (functype.equalsIgnoreCase(reportKey)) {%>
                            <td align="center"><%= (statFuncVO.getFuncSubType() != null && statFuncVO.getStatReportType() != null) ? statFuncVO.getStatReportType().getReportTypeDesc() : "&nbsp;"%></td>
                            <% }%>

                            <td align="center"><input type="radio" name="functionid" value="<%= statFuncVO.getFuncId()%>"></td>
                        </tr>
                        <%
                                }
                            }

                            if (paginatedList.length() > 1) {
                        %>
                        <tr>
                            <td colspan="10" height="30" align="right">
                                <%= paginatedList%>
                            </td>
                        </tr>
                        <%  }%>
                    </table>

                    <br><p align="center">

                        <input type="button" name="newfunction" value="Create" id="jButton" onclick="location.href = '<%=STATweb%>newfunction?functype=<%= functype%>'" target="main" style="font-size: 8pt;">

                        <input type="button" name="editfunction" value="Modify" id="jButton2" onclick="return editFunction(document.viewfunctions)" target="main" style="font-size: 8pt;">

                        <input type="button" name="deletefunction" value="Delete" id="jButton3" onclick="return deleteFunction(document.viewfunctions)" target="main" style="font-size: 8pt;">

                        <input type="button" name="back" value="Back to View Function Type" id="jButton4" onclick="location.href = '<%=STATweb%>viewfunctions'" target="main" style="font-size: 8pt;">
                    </p>

                </form>

            </div>

        </div>

    </body>

</html>
