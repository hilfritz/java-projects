<%-- 
    Document    : EMAS_Summary_Of_Expressway_Report.jsp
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
        <meta name="GENERATOR" content="Microsoft FrontPage 5.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
        <title>EXPRESSWAY - Summary Of Expressway Report</title>
    </head>

    <%@ include file="../../webspecifics2.jsp"%>
    
    <script language="javascript">
        function validateForm(form,button)
        {
            var response= '';
            var clearance = '';
            var result = true;
            var msg1 = '';

            response = eval('form.res1.value');
            if (isNaN(response) || response.length>2)
            {
                //alert("Please entered the number on response"+i+".");
                    msg1 = msg1+'Please enter :Response in number (2 digits)\n';
                    result = false;
            }

	     if(form.res1.value == ''){
		msg1 = msg1+"Please enter threshold for response.\n";
		result = false;
	     }

	     if(form.clr1.value == ''){
		msg1 = msg1+"Please enter threshold for clearance.\n";
		result = false;
	     }

            clearance = eval('form.clr1.value');
            if (isNaN(clearance) || clearance.length>2)
            {
                //alert("Please entered the number on clearance"+i+".");
                    msg1 = msg1+'Please enter :Clearance in number (2 digits)\n';
                    result = false;
            }

            if (result)
            { 
				//if($("input[name='DisplayType']:checked").val() == 'CSV') 
				disableButtonForDownload(button);
				var getNewDate = new Date();		  


				if(form.DateType[0].checked){

				var getSetDate = new Date(form.SelYear.value, form.SelMonth.value-1, getNewDate.getDate());
				document.SumEwyCfgFrm.SetKey.value = setKeyDB(getNewDate, getSetDate);
			  
				}else{		  
						document.SumEwyCfgFrm.SetKey.value = setOneKeyDB("");
				}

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
            <p><b><font color="#000000" size="3" face="Arial">Summary Of Expressway Report</font></b></p>
            <br>
            <table>
                <tr>
                    <td align="left">
                    <ol>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select Expressways/Tunnels.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select either by month or by week of current month of the report to be generated.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Set the threshold values for response and clearance.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select report display format.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Click "Submit" button to generate report.</li></font>
                    </ol>
                    </td>
                </tr>
            </table>
            <br>

            <form name="SumEwyCfgFrm" method="POST" action="<%=EMASDir%>RepGenEMAS.jsp?Sel=7" target="_self">

                <table border="1" cellpadding="0" cellspacing="0" width="75%" style="border-style:1px ridge #2e4057">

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
                        <option value=<%=year%> selected><%=year%></option>
                <%
                                }
                                else
                                {
                %>
                        <option value=<%=year%> ><%=year%></option>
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
                                        <input type="text" name="res1" id="res1" size="3" value="" maxlength="2" onkeyup="onInsertNumber(res1.value, document.SumEwyCfgFrm.res1)" />
                                        &nbsp;mins</font></p>
                                </td>
                                <td width="50%" height="30" align="center" >
                                        <p align="center"><font face="Bookman Old Style" size="2" color="#2e4057"><b>Clearance threshold:&nbsp; &nbsp; </b>
                                        <input type="text" name="clr1" id="clr1" size="3" value="" maxlength="2" onkeyup="onInsertNumber(clr1.value, document.SumEwyCfgFrm.clr1)" />    		
                                        &nbsp;mins</font></p>
                                </td>
                        </tr>	

                    <tr>
                    <td width="100%"  colspan="2" height="30" >
                        <p align="center"><font color="#2e4057" face="Bookman Old Style" size="2">&nbsp;<b>Report
                        Format:&nbsp;</b>&nbsp;
                        <input type="radio" value="PDF" name="DisplayType" checked>PDF&nbsp;&nbsp; 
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
                <input type="button" value="Submit" id="jButton" tabindex="3" onClick="return validateForm(document.SumEwyCfgFrm,this.id);">
            </p>

            </div>

        </div>

    </body>

</html>
