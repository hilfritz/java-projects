
<%@ include file="../websession.jsp"%>

<%
   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "EA-002", rptType, true))
      return;
%>

<html>
    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <link type="text/css" href="css/jspPages.css" rel="Stylesheet"/>
        <title>EMAS Arterial - Towing Services</title>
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
    }

    function popDisable(){
            alert('Please use the date icon to select a date');
            document.location = "<%=EAReport%>EA802_TowServCfg.jsp";
    }

    </script>

<body>
    
    <div align="center">

        <br>
        <p><b><font color="#000000" size="3" face="Arial">EMAS Arterial -Towing Services</font></b></p>
        <br>
        <table>
            <tr>
                <td align="left">
                <ol>
                    <li><font face="Bookman Old Style" size="2" color="#000000">Select a date.</font></li>
                    <li><font face="Bookman Old Style" size="2" color="#000000">Select Report Display Format</font></li>
                    <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit button to confirm.</font></li>
                </ol>
                </td>
            </tr>
        </table>
        <br>
    </div>

    <div align="center">

    <form name="TowServRepCfgFrm" method="POST" action="<%=EAReport%>DispatchEAL2.jsp?Sel=2" target="main">
        <table border="1" cellpadding="0" cellspacing="0" width="900" style="border-style:1px ridge GRAY" bgcolor="#F2F2F2">

            <tr>
                <td width="100%" height="30" >
                    <p align="center"><b><font face="Bookman Old Style" size="2" color="#2e4057">Report Date:&nbsp;</font></b>
                      <input type="text" id="jDatepicker" name="datebox1" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">
                            
                    </p>
                </td>
            </tr>
            <tr>
                <td width="100%" height="30" bgcolor="#F2F2F2">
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
