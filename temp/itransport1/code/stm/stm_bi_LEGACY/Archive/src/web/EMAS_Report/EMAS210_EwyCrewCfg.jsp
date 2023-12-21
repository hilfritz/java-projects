
<%@ include file="../websession.jsp"%>

<%
   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "EMAS-008", rptType, true))
     return;
%>

<html>
    <head>
    <meta http-equiv="Content-Language" content="en-us">
    <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
    <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
    <meta name="ProgId" content="FrontPage.Editor.Document">
    <title>EXPRESSWAY - Overall Performance Of Recovery Crew For Expressway</title>
    <link type="text/css" href="css/jspPages.css" rel="Stylesheet"/>
    <%@ include file="../webaddress.jsp"%>

    </head>

<script language="javascript">
    function popMsg(Msg){
            alert(Msg);
            top.document.location = "<%=EMASReport%>Template.jsp";
    }

    // check is number
    function checkNumber(fData)
    {
        var reg = new RegExp("^[-]?[0-9]+[\.]?[0-9]*$");
        return reg.test(fData)
    }

    function validateForm(form)
    {
    var response= '';
    var clearance = '';
    var result = true;
    var msg1 = '';

            response = eval('form.res1.value');
            if (!checkNumber(response) || response.length>2)
            {
                //alert("Please entered the number on response"+i+".");
                    msg1 = msg1+'Please enter Expressway Response in number (2 digits)\n';
                    result = false;
            }

            clearance = eval('form.clr1.value');
            if (!checkNumber(clearance) || clearance.length>2)
            {
                //alert("Please entered the number on clearance"+i+".");
                    msg1 = msg1+'Please enter Expressway Clearance in number (2 digits)\n';
                    result = false;
            }
            
            response = eval('form.res2.value');
            if (!checkNumber(response) || response.length>2)
            {
                //alert("Please entered the number on response"+i+".");
                    msg1 = msg1+'Please enter Tunnel Response in number (2 digits)\n';
                    result = false;
            }

            clearance = eval('form.clr2.value');
            if (!checkNumber(clearance) || clearance.length>2)
            {
                //alert("Please entered the number on clearance"+i+".");
                    msg1 = msg1+'Please enter Tunnel Clearance in number (2 digits)\n';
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
    
    function reloadForm(){

        document.location = "EMAS210_EwyCrewCfg.jsp<%= paramStr %>&SelectReport="+SelectReport.value;

    }
    </script>
    
<body>

    <div align="center">
        <br>
        <p><b><font color="#000000" size="3" face="Arial">EXPRESSWAY - Overall Performance Of Recovery Crew For Expressway</font></b></p>
        <br>
        <table>
            <tr>
                <td align="left">
                <ol>
                    <li><font face="Bookman Old Style" size="2" color="#000000">Select the month of the report to be generated.</font></li>
                    <li><font face="Bookman Old Style" size="2" color="#000000">Set the threshold values for response and clearance.</font></li>
                    <li><font face="Bookman Old Style" size="2" color="#000000">Select report display format.</font></li>
                    <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit button to confirm.</font></li>
                </ol>
                </td>
            </tr>
        </table>
        <br>
    </div>
    
    <div align="center">

        <form name="EwyCrewRepCfgFrm" method="POST" action="<%=EMASReport%>DispatchEML2.jsp?Sel=10" target="_self">
            
            <table border="1" cellpadding="0" cellspacing="0" width="75%" style="border-style:1px ridge GRAY" bgcolor="#F2F2F2">
                
                <tr>
                    <td width="100%" height="30" align="center">
                        <font color="#2e4057" face="Bookman Old Style" size="2"><b>
                        <input type="radio" value="Expressway" name="SelectReport" checked>Expressway&nbsp;&nbsp; 
                        <input type="radio" value="Tunnels" name="SelectReport">Tunnels&nbsp;&nbsp;
                        <input type="radio" value="Both" name="SelectReport">Both
                        </b>
                        </font>
                    </td>
                </tr>
                                
                <tr>
                <td width="100%" height="30">
                    <p align="center"><b><font face="Bookman Old Style" size="2" color="#2e4057">&nbsp;<select size="1" name="SelYear">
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
                    </select>&nbsp;month</font>
            </b>
                    </p>
                </td>
                </tr>

                <tr>
                    <td width="100%"  height="30" align="center">
                        <font face="Bookman Old Style" size="2" color="#2e4057"><b>Open Expressway</b>&nbsp;&nbsp;&nbsp;
                    </td>
                </tr>
                
                <tr>
                    <td width="100%"  height="30" align="center">
                        <font face="Bookman Old Style" size="2" color="#2e4057"><b>Response threshold:</b>&nbsp;&nbsp;&nbsp;
                        <input type="text" name="res1" id="res1" size="3" value=""/>
                        &nbsp;mins</font>
                        &nbsp;&nbsp;&nbsp;
                        <font face="Bookman Old Style" size="2" color="#2e4057"><b>Clearance threshold:</b>&nbsp;&nbsp;&nbsp;
                        <input type="text" name="clr1" id="clr1" size="3" value=""/>    		
                        &nbsp;mins</font>
                    </td>
                </tr>
                
                <tr>
                    <td width="100%"  height="30" align="center">
                        <font face="Bookman Old Style" size="2" color="#2e4057"><b>Tunnels</b>&nbsp;&nbsp;&nbsp;
                    </td>
                </tr>
                
                <tr>
                    <td width="100%"  height="30" align="center">
                        <font face="Bookman Old Style" size="2" color="#2e4057"><b>Response threshold:</b>&nbsp;&nbsp;&nbsp;
                        <input type="text" name="res2" id="res2" size="3" value=""/>
                        &nbsp;mins</font>
                        &nbsp;&nbsp;&nbsp;
                        <font face="Bookman Old Style" size="2" color="#2e4057"><b>Clearance threshold:</b>&nbsp;&nbsp;&nbsp;
                        <input type="text" name="clr2" id="clr2" size="3" value=""/>    		
                        &nbsp;mins</font>
                    </td>
                </tr>

                <tr>
                    <td width="100%" height="30" bgcolor="#F2F2F2">
                        <p align="center"><font color="#2e4057" face="Bookman Old Style" size="2"><b>&nbsp;Report Display Format:&nbsp;</b>&nbsp;
                        <input type="radio" value="PDF" name="DisplayType" checked>PDF&nbsp;&nbsp; 
                        <input type="radio" value="HTMLCSS" name="DisplayType">HTML&nbsp;&nbsp; 
                        <input type="radio" value="CSV" name="DisplayType">EXCEL</font>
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
