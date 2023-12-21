
<%@ include file="../websession.jsp"%>

<%
   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "EMAS-002", rptType, true))
     return;
%>

<html>
    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <link type="text/css" href="css/jspPages.css" rel="Stylesheet"/>
        <title>EXPRESSWAY - Towing Services</title>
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

            form.submit();

            return true;
            //document.location.href = "<%=EMASReport%>EMAS202_TowServCfg.jsp";
    }

    </script>

    <body>

        <div align="center">
            <br>
            <p><b><font color="#000000" size="3" face="Arial">EXPRESSWAY - Towing Services</font></b></p>
            <br>
            <table>
                <tr>
                    <td align="left">
                    <ol>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select a date by clicking on the icon.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Click Submit button to confirm.</li></font>
                    </ol>
                    </td>
                </tr>
            </table>
            <br>
        </div>

        <div align="center">

        <form name="TowServRepCfgFrm" method="POST" action="<%=EMASReport%>DispatchEML2.jsp?Sel=2" onsubmit="return validateForm()" target="_self">

        <table border="1" cellpadding="0" cellspacing="0" width="75%" style="border-style:1px GRAY" bgcolor="#F2F2F2">

            <tr>
            <td width="100%" height="30" align="center">
                <font face="Bookman Old Style" size="2" color="#2e4057"><b>Report Date:</b></font>&nbsp;
                <input type="text" name="datebox1" id="jDatepicker" size="10" maxlength="10" value="dd/mm/yyyy" 
                    onFocus="if(this.value == this.defaultValue) this.value = ''">

            </td>
            </tr>
            <tr>
            <td width="100%" height="30">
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
            <input type="button" value="Submit" id="jButton" tabindex="3" onClick="javascript: return validateForm(TowServRepCfgFrm);">
        </p>

    </body>

</html>
