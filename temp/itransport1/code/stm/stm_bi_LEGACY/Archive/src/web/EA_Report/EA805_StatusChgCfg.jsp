
<%@ include file="../websession.jsp"%>

<%
   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "EA-005", rptType, true))
      return;
%>

<html>
    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <title>EMAS Arterial - Status Change Log</title>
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

        function popDisable(){
                alert('Please use the date icon to select a date');
                document.location = "<%=EAReport%>EMAS209_StatusChgCfg.jsp";
        }
    </script>


    <body>
        
        <div align="center">
            <br>
            <p><b><font color="#000000" size="3" face="Arial">EMAS Arterial - Status Change Log</font></b></p>
            <br>
            <table>
                <tr>
                    <td align="left">
                    <ol>
                        <li><font face="Bookman Old Style" size="2" color="#000000">Select date, and time for the starting and ending of the log</font></li>
                        <li><font face="Bookman Old Style" size="2" color="#000000">Select report display format</font></li>
                        <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit button to confirm.</font></li>
                    </ol>
                    </td>
                </tr>
            </table>
            <br>
        </div>
        
        <div align="center">

            <form name="StatusChgRepCfgFrm" method="POST" action="DispatchEAL2.jsp?Sel=5" target="main">
                <table border="1" cellpadding="0" cellspacing="0" width="75%" style="border-style:1px ridge GRAY" bgcolor="#F2F2F2">
                    <tr>
                    <td width="50%" height="30" align="center">
                        <font face="Bookman Old Style" size="2" color="#2e4057"><b>Start Date - Time</b>&nbsp;
                        <input type="text" id="jDatepicker" name="datebox1" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">&nbsp;&nbsp;  
                        <select size="1" name="StartHour">
                        <% 
                            for(int i = 0; i<24; i++){
                                if((i == 0) || (i <= 9)){
                        %>
                                    <option>0<%=i%></option>
                        <%       
                                }else if(i > 9){
                        %>
                                    <option><%=i%></option>
                        <%   
                                }
                            }
                        %>
                        </select>&nbsp;Hour</font>
                    </td>
                    <td width="50%" height="30" align="center" bgcolor="#F2F2F2">
                        <font face="Bookman Old Style" size="2" color="#2e4057"><b>End Date - Time</b>&nbsp;
                        <input type="text" id="jDatepicker2" name="datebox2" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">&nbsp;&nbsp;  
                        <select size="1" name="EndHour">
                        <% 
                            for(int i = 0; i<24; i++){
                                if((i == 0) || (i <= 9)){
                        %>
                                    <option>0<%=i%></option>
                        <%       
                                }else if(i > 9){
                        %>
                                    <option><%=i%></option>
                        <%   
                                }
                            }
                        %>
                        </select>&nbsp;Hour</font>
                    </td>
                    </tr>

                    <tr>
                    <td width="100%" colspan="2" height="30" bgcolor="#F2F2F2">
                        <p align="center"><font color="#2e4057" face="Bookman Old Style" size="2">&nbsp;<b>Report
                            Display Format:&nbsp;</b>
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
            <input type="button" value="Submit" id="jButton" tabindex="3" onClick="javascript: return validateForm(StatusChgRepCfgFrm);">
        </p>
        
    </body>

</html>
