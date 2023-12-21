<%-- 
    Document    : EditReportType.jsp
    History     : 

    Date           User        Comments
    07.06.2012      HT         Modified
--%>

<%@ include file="websession.jsp"%>

<%
   StatReportTypeVO statReportTypeVO = (StatReportTypeVO) request.getAttribute(StaticConstant.RESULT);

   if (!sessionUtil.checkIsAdministrator(true))
	 return;

   //if (!sessionUtil.hasFunctionAccess(null, "modify report type", null, true))
   //	 return;
%>

<html>
        
    <head>
        <meta http-equiv="Pragma" content="No-cache">
        <meta http-equiv="Cache-Control" content="no-cache">
        <meta http-equiv="Expires" content="-1">
        <title>Modify Report Type</title>
        <link rel="stylesheet" href="css/stat.css" type="text/css">
    </head>
    
    <%@ include file="webspecifics.jsp"%>
    
    <script language="javascript">
        function validateForm(form)
        {
                if (form.reporttypedesc.value == '')
                {
                        alert("Report type description must be entered.");
                        document.form.reporttypedesc.focus();
                        return false;
                }

                return true;
        }
    </script>
    
    <body onload="document.form.reporttypedesc.focus();">
        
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
            <b><font color="#2e4057" size="3"><img border="0" src="images/view.JPG" width="68" height="98">&nbsp;Modify Report Type</font></b>
            <br><br>

            <form name="form" action="<%=STATweb%>modifyreporttype" method="POST" onsubmit="return validateForm(document.form);">
                <table border="0" width="400" cellpadding="0" cellspacing="0">

                    <tr height="30">
                        <td>
                        <p align="right"><font color="#2e4057"><b>ID:</b>&nbsp;</font></p>
                            </td>
                        <td>
                            <%= (statReportTypeVO.getReportTypeId() != null) ? statReportTypeVO.getReportTypeId().toString() : "" %>
                            </td>
                    </tr>
                    <tr height="30">
                        <td>
                        <p align="right"><font color="#2e4057"><b>Description :</b>&nbsp;</p>
                            </td>
                        <td>
                            <input name="reporttypedesc" size="50" maxlength="100" value="<%= !StringUtils.isEmpty(statReportTypeVO.getReportTypeDesc()) ? statReportTypeVO.getReportTypeDesc() : "" %>">
                            </td>
                    </tr>

                </table>
                            
                <p align="center">
                    <input type="hidden" name="reporttypeid" value="<%= statReportTypeVO.getReportTypeId() %>">
                    <input type="hidden" name="checksum" value="<%= statReportTypeVO.getChecksum() %>">
                    <input type="hidden" name="pg" value="<%= request.getAttribute(StaticConstant.CURRENT_PAGE) %>">
                    <input type="hidden" name="counter" value="<%= statReportTypeVO.getCounter() %>">
                    <input type="hidden" name="ordBy" value="<%= request.getAttribute(StaticConstant.ORDER_BY) %>">
                    <input type="submit" id="jButton" value="Save" name="Submit" onclick="return validateForm(document.form);" style="font-size: 8pt;">
                    <input type="button" id="jButton2" value="Return" name="Cancel" onclick="javascript:window.history.go(-<%= statReportTypeVO.getCounter()+1 %>);" style="font-size: 8pt;">
                </p>
                
            </form>
        </div>
        </div>
    </body>
</html>
