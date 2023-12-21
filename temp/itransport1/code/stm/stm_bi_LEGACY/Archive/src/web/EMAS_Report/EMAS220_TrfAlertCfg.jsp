
<%@ include file="../websession.jsp"%>

<%
   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "EMAS-017", rptType, true))
     return;
%>

<html>
    
    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <title>EXPRESSWAY - Traffic Alert Log</title>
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
            //document.location = "<%=EMASReport%>EMAS220_TrfAlertCfg.jsp";
        }
    </script>
    
    <jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>


    <body>

        <div align="center">
            <br>
            <p><b><font color="#000000" size="3" face="Arial">EXPRESSWAY - Towing Services</font></b></p>
            <br>
            <table>
                <tr>
                    <td align="left">
                    <ol>
                        <li><font face="Bookman Old Style" size="2" color="#000000">Select a traffic alert type.</font></li>
                        <li><font face="Bookman Old Style" size="2" color="#000000">Select date, and time for the starting and ending period.</font></li>
                        <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit button to confirm.</font></li>
                    </ol>
                    </td>
                </tr>
            </table>
            <br>
        </div>

        <div align="center">

            <form name="TrfAlertCfgFrm" method="POST" action="<%=EMASReport%>DispatchEML2.jsp?Sel=20" target="main">

                <table border="1" cellpadding="0" cellspacing="0" width="75%" style="border-style:1px ridge GRAY" bgcolor="#F2F2F2">

                    <tr>
                        <td width="17%" height="60" align="center">
                            <b><font face="Bookman Old Style" size="2" color="#2e4057">Traffic Alert Type</font></b><br>
                            <select size="1" name="SelSource">
                            <option value="0">EMAS - ALL</option>
                            <option value="1">EMAS - SOS</option>
                            <option value="2">EMAS - CLAID</option>
                            <option value="3">EMAS - TRAFFIC</option>
                            <option value="4">i-transport - AID</option>
                            <option value="5">GLIDE - UCD</option>
                            </select>
                        </td>
                        <td width="42%" height="30" align="center" bgcolor="#F2F2F2">
                            <font face="Bookman Old Style" size="2" color="#2e4057"><b>Start Date&nbsp;
                            <input type="text" id="jDatepicker" name="datebox1" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">&nbsp;
                            Hour&nbsp;
                                    <select size="1" name="StartHr">
                            <%
                                    int i;
                                    String hr="", mi="";

                                    for(i=0; i<24; i++){
                                            hr = "";
                                            if(i < 10)	hr = "0";
                                            hr = hr.concat("" + i);
                                    %>
                                            <option><%=hr%></option>
                                    <%

                                    }
                            %>

                            </select>
                            &nbsp;Min</b></font><select size="1" name="StartMi">
                            <%
                                    for(i=0; i<60; i++){
                                            mi = "";
                                            if(i < 10)	mi = "0";
                                            mi = mi.concat("" + i);
                                    %>
                                            <option><%=mi%></option>
                                    <%

                                    }
                            %>
                        </select>
                        </td>
                        <td width="41%" height="30" align="center" bgcolor="#F2F2F2">
                            <font face="Bookman Old Style" size="2" color="#2e4057"><b>End Date&nbsp;
                            <input type="text" id="jDatepicker2" name="datebox2" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">&nbsp;
                            Hour&nbsp;
                                    <select size="1" name="EndHr">
                            <%
                                    for(i=0; i<24; i++){
                                            hr = "";
                                            if(i < 10)	hr = "0";
                                            hr = hr.concat("" + i);
                                    %>
                                            <option><%=hr%></option>
                                    <%

                                    }
                            %>
                            </select>
                            &nbsp;Min</b></font>
                                    <select size="1" name="EndMi">
                            <%
                                    for(i=0; i<60; i++){
                                            mi = "";
                                            if(i < 10)	mi = "0";
                                            mi = mi.concat("" + i);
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
            <input type="button" value="Submit" id="jButton" tabindex="3" onClick="javascript: return validateForm(TrfAlertCfgFrm);">
        </p>

    </body>

</html>
