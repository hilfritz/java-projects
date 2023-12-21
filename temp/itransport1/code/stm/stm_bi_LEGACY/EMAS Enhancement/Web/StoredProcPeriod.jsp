<%
   String title = request.getParameter("title");
%>
<html>
    
    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <link type="text/css" href="css/jspPages.css" rel="Stylesheet"/>
        <title><%=title%></title>
    </head>
    
    <%@ include file="webspecifics.jsp"%>
    
    <script language="javascript">
        function validateForm(form)
        {
                if (form.startDate.value=="" || form.startDate.value=="dd/mm/yyyy")
                {
                        alert("Start Date must be entered.");
                        return false;
                }

                if (form.endDate.value=="" || form.endDate.value=="dd/mm/yyyy")
                {
                        alert("End Date must be entered.");
                        return false;
                }

                return true;
        }
        
        function setReturn(){
            document.location = "<%=STATweb%>StoredProcMain.jsp";
        }
    </script>

    <body>
        
        <div align="center">

            <div align="center" style="width: 1024px;">

            <br><br><b><font color="#2e4057" size="3" face="Arial"><%=title%></font></b><br><br>
            
            <table>
                <tr>
                    <td align="left">
                        <ol>
                            <font face="Bookman Old Style" size="2" color="#000000"><li>Select a date.</li></font>
                            <font face="Bookman Old Style" size="2" color="#000000"><li>Click "Submit" button to generate report.</li></font>
                        </ol>
                    </td>
                </tr>
            </table> <br>
            
            <form name="form" method="POST" action="<%=STATweb%>execute">
                
                <table border="0" cellpadding="0" cellspacing="0" width="500" style="border-style:1px ridge #2e4057">
                    <tr>
                        <td width="500" height="20">
                            <p align="center"><b><font face="Bookman Old Style" size="2" color="#2e4057">Report Date&nbsp;</font></b>
                        </td>
                    </tr>
                    <tr><td>&nbsp;</td></tr>
                    <tr>
                        <td align="center">
                            <p align="center"><font face="Bookman Old Style" size="2" color="#2e4057"><b>Start&nbsp;</b></font>
                                <input type="text" name="startDate" id="jDatepicker" size="10" maxlength="10" value="dd/mm/yyyy" readonly="readonly" onclick="this.value=''"
                                        onFocus="if(this.value == this.defaultValue) this.value = ''">
                                    &nbsp;
                                    <font face="Bookman Old Style" size="2" color="#2e4057"><b>End&nbsp;</b></font>
                                    <input type="text" name="endDate" id="jDatepicker2" size="10" maxlength="10" value="dd/mm/yyyy" readonly="readonly" onclick="this.value=''"
                                        onFocus="if(this.value == this.defaultValue) this.value = ''">

                            </p>
                        </td><br>
                    </tr>
                    
                    <input type="hidden" name="reptType" value="<%=request.getParameter("type")%>">
                    <input type="hidden" name="title" value="<%=title%>">
                    <input type="hidden" name="returnPage" value="StoredProcPeriod.jsp">
                    
                </table><br>

                <p align="center">
                    <input type="submit" value="Submit" id="jButton" tabindex="3" name="B1" onclick="return validateForm(document.form);" style="font-size: 10px">
                    <input type="button" value="Return" id="jButton2" tabindex="3" name="B1" onClick="setReturn()" style="font-size: 10px">
                </p>

            </form>
                    
        </div>
        </div>
            
    </body>

</html>
