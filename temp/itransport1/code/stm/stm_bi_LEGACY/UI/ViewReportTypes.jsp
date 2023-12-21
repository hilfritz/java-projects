<%-- 
    Document    : ViewReportTypes.jsp
    History     : 

    Date           User        Comments
    07.06.2012      HT         Modified
--%>

<%@ include file="websession.jsp"%>

<%
   if (!sessionUtil.checkIsAdministrator(true))
	 return;

   if (!sessionUtil.hasFunctionAccess(null, "view report types", null, false) && !sessionUtil.hasFunctionAccess(null, "report type management", null, false))
   {
     sessionUtil.accessRightError();
	 return;
   }
%>

<html>
    <head>
    <title>View Report Types</title>
    <LINK REL="StyleSheet" HREF="css/stat.css" TYPE="text/css"/>
    <%@ include file="webspecifics.jsp"%>
    <script language="javascript">
    function deleteReportType(form)
    {
            if (confirm('Are you sure you want to delete this report type ?'))
            {
                    var reportTypeId='';
                for (i=0; i<form.reportTypeId.length; i++)
                {
                    if(form.reportTypeId[i].checked) 
                    {
                            reportTypeId = form.reportTypeId[i].value
                    }
                }
                if (reportTypeId == '')
                {
                            if (form.reportTypeId.checked)
                            {
                            reportTypeId = form.reportTypeId.value;
                            }
                            else
                            {
                                    alert('Please select the radio button!');
                                    return false;
                            }
                }

                    form.action='<%=STATweb%>deletereporttype?pg=<%= !StringUtils.isEmpty(request.getParameter("pg")) ? request.getParameter("pg") : "" %>&id='+reportTypeId;
                    form.submit();
                    return true;
            }
            return false;
    }

    function editReportType(form)
    {
            var reportTypeId='';
            for (i=0; i<form.reportTypeId.length; i++)
            {
                    if(form.reportTypeId[i].checked) 
                    {
                            reportTypeId = form.reportTypeId[i].value
                    }
            }
            if (reportTypeId == '')
            {
                    if (form.reportTypeId.checked)
                    {
                    reportTypeId = form.reportTypeId.value;
                    }
                    else
                    {
                            alert('Please select the radio button!');
                            return false;
                    }
            }
            location.href='<%=STATweb%>modifyreporttype?pg=<%= !StringUtils.isEmpty(request.getParameter("pg")) ? request.getParameter("pg") : "" %>&id='+reportTypeId;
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

            <b><font color="#2e4057" size="3"><img border="0" src="images/view.JPG" width="68" height="98">&nbsp;View Report Types</font></b>
            <br><br>

            <form name="viewreporttypes" action="<%=STATweb%>viewreporttypes" method="POST">
                <table width="40%" border="1" cellspacing="0" cellpadding="3" style="border-style:1px ridge #2e4057">

                    <tr align="center"> 
                            <td width="30" height="25"><b>No</b></td>
                            <td><b>ID</b></td>
                            <td><b>Description</b></td>
                            <td width="10">&nbsp;</td>
                    </tr>
                    <%
                        NavigatorPage navigatorPage = (NavigatorPage) request.getAttribute(StaticConstant.PAGINATED_LIST);
                            int startIndex = (navigatorPage != null) ? navigatorPage.getStartIndex() + 1 : 0;
                            String paginatedList = (navigatorPage != null) ? navigatorPage.generate() : "";
                        ResultList resultList = (ResultList) request.getAttribute(StaticConstant.RESULT_LIST);
                            if (resultList != null && resultList.getTotal() > 0)
                            {
                                    for(Iterator itr = resultList.getResults().iterator(); itr.hasNext(); )
                                    {
                                            StatReportTypeVO statReportTypeVO = (StatReportTypeVO) itr.next();
                    %>
                    <tr> 
                            <td width="30" align="center">&nbsp;<%= startIndex++ %></td>
                            <td align="center"><%= (statReportTypeVO.getReportTypeId() != null) ? statReportTypeVO.getReportTypeId().toString() : "&nbsp;"  %></td>
                            <td align="center"><%= !StringUtils.isEmpty(statReportTypeVO.getReportTypeDesc()) ? statReportTypeVO.getReportTypeDesc() : "&nbsp;"  %></td>
                            <td align="center"><input type="radio" name="reportTypeId" value="<%= statReportTypeVO.getReportTypeId() %>"></td>
                    </tr>
                    <%
                                }
                        }
                    %>
                    <tr> 
                        <td colspan="5" height="30" align="right">
                                <%= paginatedList %>
                            </td>
                    </tr>
                </table>
                <br>

                    <input type="button" id="jButton" name="newreporttype" value="Create" onclick="location.href='<%=STATweb%>newreporttype'" target="main" style="font-size: 8pt;">

                    <input type="button" id="jButton2" name="editreporttype" value="Modify" onclick="return editReportType(document.viewreporttypes)" target="main" style="font-size: 8pt;">

                    <input type="button" id="jButton3" name="deletereporttype" value="Delete" onclick="return deleteReportType(document.viewreporttypes)" target="main" style="font-size: 8pt;">

            </form>
        </div>
        </div>
    </body>
</html>
