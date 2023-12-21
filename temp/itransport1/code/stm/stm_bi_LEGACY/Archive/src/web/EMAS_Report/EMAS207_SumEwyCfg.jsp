<%@ page language="java" import="java.util.Calendar, 
                                 itransport.stm.constants.basecode.FunctionTypeCode,
                                 itransport.stm.DboBean,
                                 itransport.stm.utils.SessionUtil"%>
<%
   SessionUtil sessionUtil = SessionUtil.getInstance();
   sessionUtil.setHttpResponse(response);
   sessionUtil.setHttpRequest(request);
   if (!sessionUtil.checkValidSession())
     return;

   String rptType = (request.getParameter("rptType") != null) ? request.getParameter("rptType") : "";
   String paramStr = "?rptType="+rptType;

   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "EMAS-006", rptType, true))
     return;
%>
<html>
    
    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 5.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <link type="text/css" href="css/jspPages.css" rel="Stylesheet"/>
        <title>EXPRESSWAY - Summary Of Expressway Report</title>
        <%@ include file="../webaddress.jsp"%>
    </head>

    <script language="javascript">


    function validateForm(form)
    {
    var start='';
    var end = '';
    var response= '';
    var clearance = '';
    var result = true;
    var decimal = -1;
    var msg1 = '';


            response = eval('form.res1.value');
            if (!checkNumber(response) || response.length>2)
            {
                //alert("Please entered the number on response"+i+".");
                    msg1 = msg1+'Please enter :Response in number (2 digits)\n';
                    result = false;
        }

            clearance = eval('form.clr1.value');
            if (!checkNumber(clearance) || clearance.length>2)
            {
                //alert("Please entered the number on clearance"+i+".");
                    msg1 = msg1+'Please enter :Clearance in number (2 digits)\n';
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
            <p><b><font color="#000000" size="3" face="Arial">EXPRESSWAY - Summary Of Expressway Report</font></b></p>
            <br>
            <table>
                <tr>
                    <td align="left">
                    <ol>
                        <li><font face="Bookman Old Style" size="2" color="#000000">Select Expressways/Tunnels.</font></li>
                        <li><font face="Bookman Old Style" size="2" color="#000000">Select the month or week of current month of the report to be generated.</font></li>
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

        <form name="SumEwyCfgFrm" method="POST" action="<%=EMASReport%>DispatchEML2.jsp?Sel=7" target="_self">

        <table border="1" cellpadding="0" cellspacing="0" width="75%" style="border-style:1px ridge GRAY" bgcolor="#F2F2F2">

                <tr>

                    <td width="100%" colspan="2" height="80" align="center" >
                        <font face="Bookman Old Style" size="2" color="#2e4057">
                        <b>Expressway</b><br>
                        <INPUT TYPE="CHECKBOX" id="check1" NAME="eway" VALUE="AYE" CHECKED>AYE&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;   
                        <INPUT TYPE="CHECKBOX" id="check2" NAME="eway" VALUE="ECP" CHECKED>ECP&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;  
                        <INPUT TYPE="CHECKBOX" NAME="eway" VALUE="PIE" CHECKED>PIE&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;    
                        <INPUT TYPE="CHECKBOX" NAME="eway" VALUE="BKE" CHECKED>BKE&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;    
                        <INPUT TYPE="CHECKBOX" NAME="eway" VALUE="KJE" CHECKED>KJE&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;     
                        <INPUT TYPE="CHECKBOX" NAME="eway" VALUE="SLE" CHECKED>SLE&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;    
                        <INPUT TYPE="CHECKBOX" NAME="eway" VALUE="TPE" CHECKED>TPE&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;    
                        <INPUT TYPE="CHECKBOX" NAME="eway" VALUE="CTE" CHECKED>CTE&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;     
                        <INPUT TYPE="CHECKBOX" NAME="eway" VALUE="MCE" CHECKED>MCE&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;     
                        <INPUT TYPE="CHECKBOX" NAME="eway" VALUE="KPE" CHECKED>KPE<br/>
                        <INPUT TYPE="CHECKBOX" NAME="eway" VALUE="CTE TUNNEL" CHECKED>CTE TUNNEL&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;    
                        <INPUT TYPE="CHECKBOX" NAME="eway" VALUE="MCE TUNNEL" CHECKED>MCE TUNNEL&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;  
                        <INPUT TYPE="CHECKBOX" NAME="eway" VALUE="KPE TUNNEL" CHECKED>KPE TUNNEL&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;   
                        <INPUT TYPE="CHECKBOX" NAME="eway" VALUE="FCT" CHECKED>FCT &nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp;   
                        <INPUT TYPE="CHECKBOX" NAME="eway" VALUE="WVT" CHECKED>WVT</font>
                    </td>

                </tr>

            <tr>

            <td width="50%"  height="30" align="center" >
                <font face="Bookman Old Style" size="2" color="#2e4057"><b>By month</b>&nbsp;
            <input type="radio" value="YearMon" name="DateType" checked>
            <select size="1" name="SelYear">
        <%
                Calendar cal = Calendar.getInstance();
                int currYear = cal.get(Calendar.YEAR);
                int currMon = cal.get(Calendar.MONTH)+1;
                int year = 0;
                String mon = null;
                for (int i=4;i>=0;i--)
                {
                        year = currYear-i;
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
                </select>&nbsp;year&nbsp;
                        <select size="1" name="SelMonth">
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
                </select>&nbsp;month</font></td>
            <td width="50%" height="30" align="center" >
                <font face="Bookman Old Style" color="#2e4057" size="2"><b>By week</b>&nbsp;
            <input type="radio" value="Period" name="DateType"> Current Month&nbsp;
            <select size="1" name="SelWeek">
            <option value="1">1-7</option>
            <option value="2">8-14</option>
            <option value="3">15-21</option>
            </select>&nbsp;Dates</font></td>

            </tr>

                <tr>
                        <td width="50%" height="30" align="center" >
                                <p align="center"><font face="Bookman Old Style" size="2" color="#2e4057"><b>Response threshold:&nbsp; &nbsp; </b>
                                <input type="text" name="res1" id="res1" size="3" value=""/>
                                &nbsp;mins</font></p>
                        </td>
                        <td width="50%" height="30" align="center" >
                                <p align="center"><font face="Bookman Old Style" size="2" color="#2e4057"><b>Clearance threshold:&nbsp; &nbsp; </b>
                                <input type="text" name="clr1" id="clr1" size="3" value=""/>    		
                                &nbsp;mins</font></p>
                        </td>
                </tr>	

            <tr>
            <td width="100%"  colspan="2" height="30" >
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
        <input type="button" value="Submit" id="jButton" tabindex="3" onClick="return validateForm(document.SumEwyCfgFrm);">
    </p>

    </body>

</html>
