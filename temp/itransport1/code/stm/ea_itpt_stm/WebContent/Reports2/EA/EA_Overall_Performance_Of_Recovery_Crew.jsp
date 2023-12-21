<%-- 
    Document    : EA806_CrewCfg.jsp
    Created     : Feb 8, 2012, 10:46:05 AM
    Author      : Harvy Torres
    Description : Report for the Overall Performance Crew
    History     : 
    
    Date           User        Comments
    15.05.2012      HT         Modified. 
    21.05.2012      HT         * Remove the validating of the date as this will cause to generate error.
                               * Remove the checking of function access as it it is no longer needed
--%>

<%@ include file="../../websession.jsp"%>

<html>
    
    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <title>EMAS Arterial - Overall Performance Of Recovery Crew</title>
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
    </head>
    
    <%@ include file="../../webspecifics.jsp"%>
    
    <script language="javascript">
        function validateForm(form,button)
        {
            var response= '';
            var clearance = '';
            var result = true;
            var msg1 = '';

            response = eval('form.res.value');
            if (isNaN(response) || response.length>2)
            {
                msg1 = msg1+'Please enter Response in number (2 digits)\n';
                result = false;
            }

            clearance = eval('form.clr.value');
            
            if (isNaN(clearance) || clearance.length>2)
            {
                msg1 = msg1+'Please enter Clearance in number (2 digits)\n';
                result = false;
            }

            if (result)
            { 
				disableButtonForDownload(button);

				var getNewDate = new Date();		  

				var getSetDate = new Date(form.SelYear.value, form.SelMonth.value-1, getNewDate.getDate());

				document.EwyCrewRepCfgFrm.SetKey.value = setKeyDB(getNewDate, getSetDate);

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

            <div align="center" style="width: 1024px;">

                <br>
                <p><b><font color="#000000" size="3" face="Arial">EMAS Arterial - Overall Performance Of Recovery Crew</font></b></p>
                <br>
                <table>
                    <tr>
                        <td align="left">
                        <ol>
                            <font face="Bookman Old Style" size="2" color="#000000"><li>Select the month of the report to be generated.</li></font>
                            <font face="Bookman Old Style" size="2" color="#000000"><li>Select Report Format:.</li></font>
                            <font face="Bookman Old Style" size="2" color="#000000"><li>Click "Submit" button to generate report.</li></font>
                        </ol>
                        </td>
                    </tr>
                </table>
                <br>

                <form name="EwyCrewRepCfgFrm" method="POST" action="<%=EMASArterialDir%>RepGenEMASArterial.jsp?Sel=6" target="_self">

                    <table border="1" cellpadding="0" cellspacing="0" width="75%" style="border-style:1px ridge #2e4057">

                        <tr>
                        <td width="100%" height="30" align="center">
                        <b><font face="Bookman Old Style" size="2" color="#2e4057">Year&nbsp;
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
                            <option value=<%=year%> selected><%=year%></option>
                    <%
                                    }
                                    else
                                    {
                    %>
                            <option value=<%=year%>><%=year%></option>
                    <%
                                    }
                            }
                    %>
                            </select>&nbsp;Month&nbsp;<select size="1" name="SelMonth">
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
                            <option value=<%=mon%> selected><%=mon%></option>
                    <%
                                    }
                                    else
                                    {
                    %>
                            <option value=<%=mon%>><%=mon%></option>
                    <%
                                    }
                            }
                    %>
                            </select></font></b>
                        </td>
                        </tr>
                        <tr>
                            <td width="100%" height="30" align="center">

                                            <font face="Bookman Old Style" size="2" color="#2e4057"><b>Response threshold:</b></font>&nbsp;&nbsp;&nbsp;
                                            <input type="text" name="res" id="res" size="3" maxlength="2" onkeyup="onInsertNumber(res.value, document.EwyCrewRepCfgFrm.res)"/>
                                            <font face="Bookman Old Style" size="2" color="#2e4057">mins</font>
                                            &nbsp;&nbsp;&nbsp;
                                            <font face="Bookman Old Style" size="2" color="#2e4057"><b>Clearance threshold:</b></font>&nbsp;&nbsp;&nbsp;
                                            <input type="text" name="clr" id="clr" size="3" maxlength="2" onkeyup="onInsertNumber(clr.value, document.EwyCrewRepCfgFrm.clr)"/>    		
                                            <font face="Bookman Old Style" size="2" color="#2e4057">mins</font>

                            </td>
                        <tr>
                        <td width="100%" height="30">
                            <p align="center"><font color="#2e4057" face="Bookman Old Style" size="2">&nbsp;<b>Report
                            Format:&nbsp;</b>&nbsp;
                                    <input type="radio" value="PDF" name="DisplayType" checked>PDF&nbsp;&nbsp; 
                                    <input type="radio" value="HTMLCSS" name="DisplayType">HTML&nbsp;&nbsp; 
                                    <input type="radio" value="CSV" name="DisplayType">CSV</font>
                                    </p>
                            </td>
                        </tr>

                    </table>

                    <input type="hidden" name="SetKey" value="">
					<input type="hidden" name="token" value="">					

                </form>

                <p align="center">
                    <input type="button" value="Submit" id="jButton" tabindex="3" onClick="return validateForm(document.EwyCrewRepCfgFrm,this.id);">
                </p>

            </div>

        </div>

    </body>
    
</html>
