
<%@ include file="../websession.jsp"%>

<%
   String hr="", mi="", temp="";
   int	i=0;

   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "EMAS-012", rptType, true))
     return;
%>

<html>
    
    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <title>EXPRESSWAY - Operator Command Log</title>
        <link type="text/css" href="css/jspPages.css" rel="Stylesheet"/>
        <%@ include file="../webaddress.jsp"%>
    </head>

    <script language="javascript">
        function validateForm(form)
        {
            if (!validateDate(form.datebox1.value))
            {
                    alert("Start date error: Please select a date in dd/mm/yyyy format");
                    form.datebox1.focus();
                    return false;
            }

            if (!validateDate(form.datebox2.value))
            {
                    alert("End date error: Please select a date in dd/mm/yyyy format");
                    form.datebox2.focus();
                    return false;
            }

            form.submit();

            return true;	
        }

        function popDisable()
        {
            alert('Please use the date icon to select a date');
            document.location = "<%=EMASReport%>EMAS215_OpLogCfg.jsp";
        }
    </script>

    <body>

        <div align="center">

            <br>
            <p><b><font color="#000000" size="3" face="Arial">Operator Command Log (Expressway & Tunnel)</font></b></p>
            <br>
            <table>
                <tr>
                    <td align="left">
                    <ol>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select a command type.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select date, and time for the starting and ending period.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select the report display format.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Click Submit button to confirm.</font>
                    </ol>
                    </td>
                </tr>
            </table>
            <br>
        </div>

        <div align="center">

            <form name="OpLogRepCfgFrm" method="POST" action="<%=EMASReport%>DispatchEML2.jsp?Sel=15" target="_self"> 
                <table border="1" cellpadding="0" cellspacing="0" width="80%" style="border-style:1px ridge GRAY" bgcolor="#F2F2F2">
                    
                    <tr>
                        <td width="17%" height="60" align="center">
                            <b><font face="Bookman Old Style" size="2" color="#2e4057">Command Type</font></b><br>
                            <select size="1" name="SelType">
                            <option value="1">All</option>
                            <option value="2">System Admin</option>
                            <option value="3">Equipment</option>
                            <option value="4">Incident Record</option>
                            <option value="5">Predefined Plan</option>
                            <option value="6">Inference Plan</option>
                            </select>
                        </td>
                        <td width="42%" height="60" align="center" bgcolor="#F2F2F2">
                            <font face="Bookman Old Style" size="2" color="#2e4057"><b>Start Date&nbsp;
                            <input type="text" id="jDatepicker" name="datebox1" size="10" maxlength="10" value="dd/mm/yyyy" 
                                   onchange="diffStartDate(dateStartInMonths(datebox1.value),datebox1.value,datebox2.value, document.OpLogRepCfgFrm.datebox1,'a month')">
                            &nbsp;Hour&nbsp; 
                                    <select size="1" name="StartHr">
                            <%
                                    for(i=0; i<24; i++){
                                            hr = "";
                                            if(i < 10)	hr="0";
                                            temp = "" + i;
                                            hr = hr.concat(temp);
                                            %>
                                                    <option><%=hr%></option>
                                            <%

                                    }
                            %>
                            </select>

                            &nbsp;Mins</b></font>
                                    <select size="1" name="StartMi">
                            <%
                                    for(i=0; i<60; i++){
                                            mi = "";
                                            if(i < 10)	mi="0";
                                            temp = "" + i;
                                            mi = mi.concat(temp);
                                            %>
                                                    <option><%=mi%></option>
                                            <%

                                    }
                            %>
                            </select>
                        </td>
                        <td width="41%" align="center" height="60" bgcolor="#F2F2F2">
                            <font face="Bookman Old Style" size="2" color="#2e4057"><b>End Date&nbsp;
                            <input type="text" id="jDatepicker2" name="datebox2" size="10" maxlength="10" value="dd/mm/yyyy" 
                                   onchange="diffEndDate(dateEndInMonths(datebox1.value),datebox1.value,datebox2.value, document.OpLogRepCfgFrm.datebox2,'a month')">
                            &nbsp;Hour&nbsp; 
                                    <select size="1" name="EndHr">
                            <%
                                    for(i=0; i<24; i++){
                                            hr = "";
                                            if(i < 10)	hr="0";
                                            temp = "" + i;
                                            hr = hr.concat(temp);
                                            %>
                                                    <option><%=hr%></option>
                                            <%

                                    }
                            %>
                            </select>

                            &nbsp;Mins</b></font>
                            <select size="1" name="EndMi">
                            <%
                                    for(i=0; i<60; i++){
                                            mi = "";
                                            if(i < 10)	mi="0";
                                            temp = "" + i;
                                            mi = mi.concat(temp);
                                            %>
                                                    <option><%=mi%></option>
                                            <%

                                    }
                            %>
                            </select>
                        </td>
                    </tr>
                    <tr>
                        <td width="100%" colspan="3" height="30" bgcolor="#F2F2F2">
                            <p align="center">
                                <font color="#2e4057" face="Bookman Old Style" size="2">&nbsp;<b>Report Display Format:&nbsp;</b>
                                &nbsp;<input type="radio" value="PDF" name="DisplayType" checked>PDF&nbsp;&nbsp; 
                                <input type="radio" value="HTMLCSS" name="DisplayType">HTML&nbsp;&nbsp; 
                                <input type="radio" value="CSV" name="DisplayType">EXCEL</font>
                            </p>
                        </td>
                    </tr>

                </table>
                            
            </form>

        </div>

        <p align="center">
            <input type="button" value="Submit" id="jButton" tabindex="3" onClick="javascript: return validateForm(OpLogRepCfgFrm);">
        </p>

    </body>

</html>
