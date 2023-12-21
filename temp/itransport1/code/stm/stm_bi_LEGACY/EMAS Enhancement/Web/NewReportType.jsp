<%-- 
    Document    : NewReportType.jsp
    History     : 

    Date           User        Comments
    07.06.2012      HT         Modified the page
--%>

<%@ include file="websession.jsp"%>

<%
   StatReportTypeVO statReportTypeVO = (StatReportTypeVO) request.getAttribute(StaticConstant.RESULT);

   if (!sessionUtil.checkIsAdministrator(true))
	 return;

   //if (!sessionUtil.hasFunctionAccess(null, "create report type", null, true))
   //	 return;
%>

<html>
    
    <head>
        <meta http-equiv="Pragma" content="No-cache">
        <meta http-equiv="Cache-Control" content="no-cache">
        <meta http-equiv="Expires" content="-1">
        <title>Create New Report Type</title>
        <link rel="stylesheet" href="css/stat.css" type="text/css">
    </head>
    
    <%@ include file="webspecifics.jsp"%>
    
    <script language="javascript">


    function validateForm(form)
    {
            if (form.reporttypeid.value == '')
            {
                    alert("Report type ID must be entered.");
                    document.form.reporttypeid.focus();
                    return false;
            }

        var reg = new RegExp("^[0-9]+$");
        if (!reg.test(form.reporttypeid.value))
            {
                    alert('Report type id must be a number.');
                    form.reporttypeid.focus();
                    return false;
            }

            if (form.reporttypedesc.value == '')
            {
                    alert("Report type description must be entered.");
                    document.form.reporttypedesc.focus();
                    return false;
            }

            return true;
    }
    </script>
    
    <body onload="document.form.focus();">
        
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

            <form name="form" action="<%=STATweb%>newreporttype" method="POST" onsubmit="return validateForm(document.form);">

                <table border="0" cellpadding="0" cellspacing="0">

                    <b><font color="#2e4057" size="3"><img border="0" src="images/view.JPG" width="68" height="98">&nbsp;Create New Report Type</font></b>
                    <br><br>
                    <tr height="30">
                        <td>
                        <p align="right"><font color="#2e4057"><b>ID:</b>&nbsp;</font></p>
                            </td>
                        <td>
                            <input name="reporttypeid" size="5" maxlength="5" value="<%= (statReportTypeVO.getReportTypeId() != null) ? statReportTypeVO.getReportTypeId().toString() : "" %>"> &nbsp;<font color="#ff0000">*</font>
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
                    <input type="hidden" name="counter" value="<%= statReportTypeVO.getCounter() %>">
                    <input type="submit" value="Save" id="jButton" name="Submit" onclick="return validateForm(document.form);" style="font-size: 8pt;">
                    <input type="button" value="Return" id="jButton2" name="Cancel" onclick="javascript:window.history.go(-<%= statReportTypeVO.getCounter()+1 %>);" style="font-size: 8pt;">
                </p>
                
            </form>
                
        </div>
        </div>
                
    </body>
    
</html>
