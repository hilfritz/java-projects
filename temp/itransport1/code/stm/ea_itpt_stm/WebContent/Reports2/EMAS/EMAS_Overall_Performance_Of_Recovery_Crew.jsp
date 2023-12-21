<%-- 
    Document    : EMAS_Overall_Performance_Of_Recovery_Crew.jsp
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
        <title>EXPRESSWAY - Overall Performance Of Recovery Crew For Expressway</title>
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
    </head>
    
    <%@ include file="../../webspecifics2.jsp"%>
     
<script language="javascript">
    function onClickRadioButton(){
        if(document.getElementById("rdbtn1").checked == true){
            document.EwyCrewRepCfgFrm.res2.disabled = true;
            document.EwyCrewRepCfgFrm.clr2.disabled = true;
            document.EwyCrewRepCfgFrm.res1.disabled = false;
            document.EwyCrewRepCfgFrm.clr1.disabled = false;
        }else if(document.getElementById("rdbtn2").checked == true){
            document.EwyCrewRepCfgFrm.res1.disabled = true;
            document.EwyCrewRepCfgFrm.clr1.disabled = true;
            document.EwyCrewRepCfgFrm.res2.disabled = false;
            document.EwyCrewRepCfgFrm.clr2.disabled = false;
        }else if(document.getElementById("rdbtn3").checked == true){
            document.EwyCrewRepCfgFrm.res1.disabled = false;
            document.EwyCrewRepCfgFrm.clr1.disabled = false;
            document.EwyCrewRepCfgFrm.res2.disabled = false;
            document.EwyCrewRepCfgFrm.clr2.disabled = false;
        }
        
    }
    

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
                    msg1 = msg1+'Please enter Expressway Response in number (2 digits)\n';
                    result = false;
            }

            clearance = eval('form.clr1.value');
            if (isNaN(clearance) || clearance.length>2)
            {
                //alert("Please entered the number on clearance"+i+".");
                    msg1 = msg1+'Please enter Expressway Clearance in number (2 digits)\n';
                    result = false;
            }
            
            response = eval('form.res2.value');
            if (isNaN(response) || response.length>2)
            {
                //alert("Please entered the number on response"+i+".");
                    msg1 = msg1+'Please enter Tunnel Response in number (2 digits)\n';
                    result = false;
            }

            clearance = eval('form.clr2.value');
            if (isNaN(clearance) || clearance.length>2)
            {
                //alert("Please entered the number on clearance"+i+".");
                    msg1 = msg1+'Please enter Tunnel Clearance in number (2 digits)\n';
                    result = false;
            }

    if (result)
    { 
		  //if($("input[name='DisplayType']:checked").val() == 'CSV') 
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
    
    function reloadForm(){

        document.location = "EMAS_Overall_Performance_Of_Recovery_Crew.jsp<%= paramStr %>&SelectReport="+SelectReport.value;

    }
    </script>
    
    <body>

        <div align="center">

            <div align="center" style="width: 1024px;">
                <br>
                <p><b><font color="#000000" size="3" face="Arial">Expressway - Overall Performance Of Recovery Crew For Expressway</font></b></p>
                <br>
                <table>
                    <tr>
                        <td align="left">
                        <ol>
                            <font face="Bookman Old Style" size="2" color="#000000"><li>Select the month of the report to be generated.</li></font>
                            <font face="Bookman Old Style" size="2" color="#000000"><li>Set the threshold values for response and clearance.</li></font>
                            <font face="Bookman Old Style" size="2" color="#000000"><li>Select Report Format:.</li></font>
                            <font face="Bookman Old Style" size="2" color="#000000"><li>Click "Submit" button to generate report.</li></font>
                        </ol>
                        </td>
                    </tr>
                </table>
                <br>


                <form name="EwyCrewRepCfgFrm" method="POST" action="<%=EMASDir%>RepGenEMAS.jsp?Sel=10" target="_self">

                    <table border="1" cellpadding="0" cellspacing="0" width="75%" style="border-style:1px solid GRAY">

                        <tr>
                            <td width="100%" height="30" align="center" colspan="3">
                                <font color="#2e4057" face="Bookman Old Style" size="2"><b>
                                    <input type="radio" value="Expressway" name="SelectReport" onclick="onClickRadioButton()" id="rdbtn1">Expressway&nbsp;&nbsp; 
                                    <input type="radio" value="Tunnels" name="SelectReport" onclick="onClickRadioButton()" id="rdbtn2" >Tunnels&nbsp;&nbsp;
                                    <input type="radio" value="Both" name="SelectReport" onclick="onClickRadioButton()" id="rdbtn3" checked>Both
                                </b>
                                </font>
                            </td>
                        </tr>

                        <tr>
                        <td width="100%" height="30" colspan="3">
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
                            <option value=<%=mon%> selected><%=mon%></option>
                    <%
                                    }
                                    else
                                    {
                    %>
                            <option value=<%=mon%> ><%=mon%></option>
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
                            <td width="50%"  height="30" align="center">
                                <font face="Bookman Old Style" size="2" color="#2e4057"><b>Open Expressway</b>&nbsp;&nbsp;&nbsp;
                            </td>
                        <td width="50%"  height="30" align="center">
                                <font face="Bookman Old Style" size="2" color="#2e4057"><b>Tunnels</b>&nbsp;&nbsp;&nbsp;
                            </td>
                        </tr>

                        <tr>
                            <td width="50%"  height="30" align="center">
                                <font face="Bookman Old Style" size="2" color="#2e4057"><b>Response:</b>&nbsp;&nbsp;&nbsp;
                                <input type="text" name="res1" id="res1" size="3" onkeyup="onInsertNumber(res1.value, document.EwyCrewRepCfgFrm.res1)" value=""/>
                                &nbsp;mins</font>
                            </td>
                            <td width="50%"  height="30" align="center">
                                <font face="Bookman Old Style" size="2" color="#2e4057"><b>Response:</b>&nbsp;&nbsp;&nbsp;
                                <input type="text" name="res2" id="res2" size="3" onkeyup="onInsertNumber(res2.value, document.EwyCrewRepCfgFrm.res2)" value=""/>
                                &nbsp;mins</font>
                            </td>
                        </tr>
                        <tr>
                            <td width="50%"  height="30" align="center">
                                <font face="Bookman Old Style" size="2" color="#2e4057"><b>Clearance:</b>&nbsp;&nbsp;
                                <input type="text" name="clr1" id="clr1" size="3" onkeyup="onInsertNumber(clr1.value, document.EwyCrewRepCfgFrm.clr1)" value=""/>    		
                                &nbsp;mins</font>
                            </td>
                            <td width="50%"  height="30" align="center">
                                <font face="Bookman Old Style" size="2" color="#2e4057"><b>Clearance:</b>&nbsp;&nbsp;
                                <input type="text" name="clr2" id="clr2" size="3" onkeyup="onInsertNumber(clr2.value, document.EwyCrewRepCfgFrm.clr2)" value=""/>    		
                                &nbsp;mins</font>
                            </td>
                        </tr>

                        <tr>
                            <td width="100%" height="30" colspan="3">
                                <p align="center"><font color="#2e4057" face="Bookman Old Style" size="2"><b>&nbsp;Report Format:&nbsp;</b>&nbsp;
                                <input type="radio" value="PDF" name="DisplayType" checked>PDF&nbsp;&nbsp; 
                                <input type="radio" value="HTMLCSS" name="DisplayType">HTML&nbsp;&nbsp; 
                                <input type="radio" value="CSV" name="DisplayType">EXCEL</font>
                            </td>
                        </tr>

                    </table>
		    <input type="hidden" name="token" value="">
                    <input type="hidden" name="SetKey" value="">
                    <input type="hidden" name="stmRequestor" value="<%=sessionUtil.getUser().getRealName()%>">

                </form>

            </div>

            <p align="center">
                <input type="button" value="Submit" id="jButton" tabindex="3" onClick="return validateForm(document.EwyCrewRepCfgFrm,this.id);">
            </p>

        </div>
                    
    </body>

</html>
