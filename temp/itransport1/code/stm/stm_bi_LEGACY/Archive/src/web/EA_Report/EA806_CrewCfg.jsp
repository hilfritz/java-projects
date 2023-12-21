
<%@ include file="../websession.jsp"%>

<%
   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "EA-006", rptType, true))
      return;
%>

<html>
    
    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <title>EMAS Arterial - Overall Performance Of Recovery Crew</title>
        <link type="text/css" href="css/jspPages.css" rel="Stylesheet"/>
        <%@ include file="../webaddress.jsp"%>
    </head>

    <script language="javascript">
        function validateForm(form)
        {
        var response= '';
        var clearance = '';
        var result = true;
        var msg1 = '';

                response = eval('form.res.value');
                if (!checkNumber(response) || response.length>2)
                {
                    //alert("Please entered the number on response"+i+".");
                        msg1 = msg1+'Please enter Response in number (2 digits)\n';
                        result = false;
                }

                clearance = eval('form.clr.value');
                if (!checkNumber(clearance) || clearance.length>2)
                {
                    //alert("Please entered the number on clearance"+i+".");
                        msg1 = msg1+'Please enter Clearance in number (2 digits)\n';
                        result = false;
                }

        if (result)
        { 
                form.submit();
        }
        else 
        {
                alert(msg1);
        }
        return result;
        }
    </script>

    <body>

        <div align="center">
            <br>
            <p><b><font color="#000000" size="3" face="Arial">EMAS Arterial - Overall Performance Of Recovery Crew</font></b></p>
            <br>
            <table>
                <tr>
                    <td align="left">
                    <ol>
                        <li><font face="Bookman Old Style" size="2" color="#000000">Select the month of the report to be generated.</font></li>
                        <li><font face="Bookman Old Style" size="2" color="#000000">Select report display format.</font></li>
                        <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit button to confirm.</font></li>
                    </ol>
                    </td>
                </tr>
            </table>
            <br>
        </div>

        <div align="center">

            <form name="EwyCrewRepCfgFrm" method="POST" action="<%=EAReport%>DispatchEAL2.jsp?Sel=6" target="main">
                
                <table border="1" cellpadding="0" cellspacing="0" width="75%" style="border-style:1px ridge GRAY" bgcolor="#F2F2F2">

                    <tr>
                    <td width="100%" height="30" align="center">
                    <b><font face="Bookman Old Style" size="2" color="#2e4057">
                        <select size="1" name="SelYear">
                <%
                        Calendar cal = Calendar.getInstance();
                        int currYear = cal.get(Calendar.YEAR); 
                        int currMon = cal.get(Calendar.MONTH)+1;
                        int year =0; 
                        String mon = null;  
                        for (int i=4;i>=0;i--)
                        {
                                year = currYear - i;
                                if (year==currYear)
                                {
                %>      
                        <option selected><%=year%></option>
                <%
                                }
                                else
                                {
                %>
                        <option><%=year%></option>
                <%
                                }
                        }
                %>
                        </select>&nbsp;year&nbsp;<select size="1" name="SelMonth">
                <%	
                        for (int i=1;i<=12;i++)
                        {
                                if (i>=10)
                                        mon = ""+i;
                                else
                                        mon = "0"+i;
                                if (i==currMon)
                                {
                %>	  
                        <option selected><%=mon%></option>
                <%
                                }
                                else
                                {
                %>
                        <option><%=mon%></option>
                <%
                                }
                        }
                %>
                        </select>&nbsp;month</font></b>
                    </td>
                    </tr>
                    <tr>
                        <td width="100%" height="30" align="center" bgcolor="#F2F2F2">

                                        <font face="Bookman Old Style" size="2" color="#2e4057"><b>Response threshold:</b></font>&nbsp;&nbsp;&nbsp;
                                        <input type="text" name="res" id="res" size="3"/>
                                        <font face="Bookman Old Style" size="2" color="#2e4057">mins</font>
                                        &nbsp;&nbsp;&nbsp;
                                        <font face="Bookman Old Style" size="2" color="#2e4057"><b>Clearance threshold:</b></font>&nbsp;&nbsp;&nbsp;
                                        <input type="text" name="clr" id="clr" size="3"/>    		
                                        <font face="Bookman Old Style" size="2" color="#2e4057">mins</font>

                        </td>
                    <tr>
                    <td width="100%" height="30" bgcolor="#F2F2F2">
                        <p align="center"><font color="#2e4057" face="Bookman Old Style" size="2">&nbsp;<b>Report
                        Display Format:&nbsp;</b>&nbsp;
                                <input type="radio" value="PDF" name="DisplayType" checked>PDF&nbsp;&nbsp; 
                                <input type="radio" value="HTMLCSS" name="DisplayType">HTML&nbsp;&nbsp; 
                                <input type="radio" value="CSV" name="DisplayType">EXCEL</font>
                                </p>
                        </td>
                    </tr>
                    
                </table>
                        
            </form>

        </div>

        <p align="center">
            <input type="button" value="Submit" id="jButton" tabindex="3" onClick="return validateForm(document.EwyCrewRepCfgFrm);">
        </p>
        
    </body>
    
</html>
