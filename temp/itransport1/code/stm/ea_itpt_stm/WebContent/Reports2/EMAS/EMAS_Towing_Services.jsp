<%-- 
    Document    : EMAS_Towing_Services.jsp
    Created     : Feb 8, 2012, 10:46:05 AM

    History     : 

    Date           User        Comments
    24.05.2012      HT         Modified 
--%>

<%@ include file="../../websession.jsp"%>

<html>
    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
        <title>EXPRESSWAY - Towing Services</title>
    </head>

    <%@ include file="../../webspecifics2.jsp"%>

    <script language="javascript">
        function validateForm(form,button)
        {
            var splitDt1 = null;
            var getSetDate = null;
            var getNewDate = new Date();

            if (form.datebox1.value == "" || form.datebox1.value == "dd/mm/yyyy")
            {
                    alert("Start date error: Please select a date in dd/mm/yyyy format");
                    form.datebox1.focus();
                    return false;
            }
             //if($("input[name='DisplayType']:checked").val() == 'CSV')
				 disableButtonForDownload(button);
            splitDt1 = form.datebox1.value.split("/");

            getSetDate = new Date(splitDt1[2], (splitDt1[1]-1), splitDt1[0]);

            document.TowServRepCfgFrm.SetKey.value = setKeyDB(getNewDate, getSetDate);

            form.submit();

            return true;
        }
    </script>

    <body>

        <div align="center">

            <div align="center" style="width: 1024px;">
                
            <br>
            <p><b><font color="#000000" size="3" face="Arial">Expressway - Towing Services</font></b></p>
            <br>
            <table>
                <tr>
                    <td align="left">
                    <ol>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select a date by clicking on the icon.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Click "Submit" button to generate report.</li></font>
                    </ol>
                    </td>
                </tr>
            </table>
            <br>

            <form name="TowServRepCfgFrm" method="POST" action="<%=EMASDir%>RepGenEMAS.jsp?Sel=2" onsubmit="return validateForm()" target="_self">

                <table border="1" cellpadding="0" cellspacing="0" width="75%" style="border-style:1px GRAY">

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
                        Format:&nbsp;</b>
                                &nbsp;<input type="radio" value="PDF" name="DisplayType" checked>PDF&nbsp;&nbsp; 
                                <input type="radio" value="HTMLCSS" name="DisplayType">HTML&nbsp;&nbsp; 
                                <input type="radio" value="CSV" name="DisplayType">EXCEL</font>
                                </p>
                        </td>
                    </tr>

                </table>
		<input type="hidden" name="token" value="">
                <input type="hidden" name="SetKey" value="">
                <input type="hidden" name="stmRequestor" value="<%=sessionUtil.getUser().getRealName()%>">

            </form>

            <p align="center">
                <input type="button" value="Submit" id="jButton" tabindex="3" onClick="javascript: return validateForm(TowServRepCfgFrm,this.id);">
            </p>

            </div>

        </div>

    </body>

</html>
