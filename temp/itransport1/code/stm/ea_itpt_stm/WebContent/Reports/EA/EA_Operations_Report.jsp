<%-- 
    Document    : EA803_OpsCfg.jsp
    Created     : Feb 8, 2012, 10:46:05 AM
    Author      : Harvy Torres
    Description : Report for the Operations Report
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
        <title>EMAS Arterial - Operations Report</title>
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
    </head>
    
    <%@ include file="../../webspecifics.jsp"%>
        
    <script language="javascript">
        function validateForm(form,button)
        {
        var start='';
        var end = '';
        var response= '';
        var clearance = '';
        var result = true;
        var decimal = -1;
        var msg1 = '';
        var blankcnt = 0;
        for (var i = 1; i < 6; i++)
        {
            start = eval('form.start'+i+'.value');
            end = eval('form.end'+i+'.value');
            response = eval('form.res'+i+'.value');
            clearance = eval('form.clr'+i+'.value');

            if(((start!=null) && (start!='')) && ((end!=null) && (end!='')) && ((response!=null) && (response!='')) && ((clearance!=null) && (clearance!='')))
            {
                    decimal = start.indexOf(".");
                    if (decimal < 0) {decimal = start.length;}

                    if (isNaN(start) || (decimal+3 < start.length))
                    {
                            //alert("Please enter the number on start"+i+".");
                            msg1 = msg1+'Please enter Seg. '+i+':Start km in number (2 decimal places)\n';
                            result = false;
                    }


                    decimal = end.indexOf(".");
                    if (isNaN(end) || (decimal+3 < end.length))
                    {
                            //alert("Please entered the number on end"+i+".");
                            msg1 = msg1+'Please enter Seg. '+i+':End km in number (2 decimal places)\n';
                            result = false;
                    }


                    if (isNaN(response) || response.length>2)
                    {
                            //alert("Please entered the number on response"+i+".");
                            msg1 = msg1+'Please enter Seg. '+i+':Response in number (2 digits)\n';
                            result = false;
                    }


                    if (isNaN(clearance) || clearance.length>2)
                    {
                            //alert("Please entered the number on clearance"+i+".");
                            msg1 = msg1+'Please enter Seg. '+i+':Clearance in number (2 digits)\n';
                            result = false;
                    }
                }
                else if(((start==null) || (start=='')) && ((end==null) || (end=='')) && ((response==null) || (response=='')) && ((clearance==null) || (clearance=='')))
                {
                                blankcnt = blankcnt + 1; 
                }
                else
                {
                                msg1 = msg1+'Please enter all required inputs for Seg.'+i+'\n';
                                result = false;
                }
        } 
        if(blankcnt==5)
        {
                        msg1 = msg1+'Please enter all required inputs for Segment 1\n';
                        result = false;		
        }
        if (result)
        { 
		  //if($("input[name='DisplayType']:checked").val() == 'CSV') 
			disableButtonForDownload(button);

		  var getNewDate = new Date();		  

		  var getSetDate = new Date(form.SelYear.value, form.SelMonth.value-1, getNewDate.getDate());

  	 	  document.OpRepCfgFrm.SetKey.value = setKeyDB(getNewDate, getSetDate);

          form.submit();

        }
        else 
        {
                alert(msg1);
        }
        return result;
        }
    </script>

    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

    <body>
        
        <div align="center">

            <div align="center" style="width: 1024px;">
                
            <br>
            <p><b><font color="#000000" size="3" face="Arial">EMAS Arterial - Operations Report</font></b></p>
            <br>
            <table>
                <tr>
                    <td align="left">
                    <ol>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select one EMAS Arterial Corridor.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select the month of the report to be generated.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Click "Submit" button to generate report.</li></font>
                    </ol>
                    </td>
                </tr>
            </table>
            <br>

            <form name="OpRepCfgFrm" method="POST" action="<%=EMASArterialDir%>RepGenEMASArterial.jsp?Sel=3" target="_self">
                <table border="1" cellpadding="0" cellspacing="0" width="75%" style="border-style:1px ridge #2e4057">

                    <tr>
                    <td height="30" align="center" width="60%">
                                <b><font face="Bookman Old Style" size="2" color="#2e4057">&nbsp;EMAS Arterial</font></b>
                                <select size="1" name="SelEa">

                        <%	
                            MYdboBean.setSQLQuery("SELECT * FROM EAC_CONFIG order by EAC_DESC");
                            try{
                                MYdboBean.makeConnection();					
                                if(MYdboBean.checkStatement()){				
                                    if(MYdboBean.RunQuery()){				
                                        while(MYdboBean.getNextRec()){			
                                        %>
                                                <option><%=MYdboBean.getStrColumn("EAC_DESC")%></option>
                                        <%
                                        }
                                    }
                                }
                            }catch(Exception e){
                                MYdboBean.takeDown();
                                e.printStackTrace();
                            }
                            MYdboBean.takeDown();
                        %>

                        </select></td>
                    <td height="30" align="center" width="40%">
                        <font face="Bookman Old Style" size="2" color="#2e4057"><b>Report month</b>
                        <select size="1" name="SelYear">

                <%
                        Calendar cal = Calendar.getInstance();
                        int currYear = cal.get(Calendar.YEAR);
                        int currMon = cal.get(Calendar.MONTH)+1;
                        int year = 0;
                        String mon = null;
                        for (int i=4;i>=0;i--)
                        {
                                year = currYear -i;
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
                        </select>&nbsp;year&nbsp;<select size="1" name="SelMonth">
                <%
                        for (int i=1;i<=12;i++)
                        {
                                if (i>=10)
                                        mon=""+i;
                                else
                                        mon="0"+i;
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
                    </tr>

                    <tr>
                    <td width="100%" colspan="2" height="30" align="center" >
                                <b><font face="Bookman Old Style" size="2" color="#2e4057">Segments (in km)</font></b>
                        </td>
                    </tr>
                    <tr>
                        <td width="100%" colspan="2" height="30" align="center" >
                            <table border=0 cellpadding="2">
                                    <tr>
                                            <td height="30" align="left">
                                                    <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057"><b>Segment 1: &nbsp;&nbsp;&nbsp;</b></font></p>
                                            </td>
                                            <td height="30" align="right">
                                                    <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Start:</font></p>
                                            </td>
                                            <td height="30" align="center">
                                                    <input type="text" name="start1" id="start1" size="3" value="" maxlength="3" onkeyup="onInsertNumber(start1.value, document.OpRepCfgFrm.start1)"/>
                                            </td>
                                            <td height="30" align="left">
                                                <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">km &nbsp;&nbsp;&nbsp;</font></p>
                                            </td>
                                            <td height="30" align="right">
                                                    <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">End:</font></p>
                                            </td>
                                            <td height="30" align="center">	
                                                    <input type="text" name="end1" id="end1" size="3" value="" maxlength="3" onkeyup="onInsertNumber(end1.value, document.OpRepCfgFrm.end1)"/>
                                            </td>
                                            <td height="30" align="left">
                                                    <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">km &nbsp;&nbsp;&nbsp;</font></p>
                                            </td>
                                            <td height="30" align="right">
                                                    <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Response:</font></p>
                                            </td>
                                            <td height="30" align="center">	
                                                    <input type="text" name="res1" id="res1" size="3" value="" maxlength="2" onkeyup="onInsertNumber(res1.value, document.OpRepCfgFrm.res1)"/>
                                            </td>
                                            <td height="30" align="left">
                                                    <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">mins &nbsp;&nbsp;&nbsp;</font></p>
                                            </td>
                                            <td height="30" align="right">
                                                    <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Clearance:</font></p>
                                            </td>
                                            <td height="30" align="center">	
                                                    <input type="text" name="clr1" id="clr1" size="3" value="" maxlength="2" onkeyup="onInsertNumber(clr1.value, document.OpRepCfgFrm.clr1)"/>    		
                                            </td>
                                            <td height="30" align="left">
                                                    <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">mins</font></p>
                                            </td>
                                    </tr>
                                    <tr>
                                            <td height="30" align="left">
                                                    <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057"><b>Segment 2:</b></font></p>
                                            </td>
                                            <td  height="30" align="right">
                                                    <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Start:</font></p>
                                            </td>
                                            <td  height="30" align="center">
                                                    <input type="text" name="start2" id="start2" size="3" value="" maxlength="3" onkeyup="onInsertNumber(start2.value, document.OpRepCfgFrm.start2)"/>
                                            </td>
                                            <td  height="30" align="left">
                                                    <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">km</font></p>
                                            </td>
                                            <td  height="30" align="right">
                                                    <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">End:</font></p>
                                            </td>
                                            <td  height="30" align="center">	
                                                    <input type="text" name="end2" id="end2" size="3" value="" maxlength="3" onkeyup="onInsertNumber(end2.value, document.OpRepCfgFrm.end2)"/>
                                            </td>
                                            <td  height="30" align="left">
                                                    <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">km</font></p>
                                            </td>
                                            <td height="30" align="right">
                                                    <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Response:</font></p>
                                            </td>
                                            <td  height="30" align="center">	
                                                    <input type="text" name="res2" id="res2" size="3" value="" maxlength="2" onkeyup="onInsertNumber(res2.value, document.OpRepCfgFrm.res2)"/>
                                            </td>
                                            <td  height="30" align="left">
                                                    <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">mins</font></p>
                                            </td>
                                            <td height="30" align="right">
                                                    <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Clearance:</font></p>
                                            </td>
                                            <td  height="30" align="center">	
                                                    <input type="text" name="clr2" id="clr2" size="3" value="" maxlength="2" onkeyup="onInsertNumber(clr2.value, document.OpRepCfgFrm.clr2)"/>    		
                                            </td>
                                            <td  height="30" align="left">
                                                    <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">mins</font></p>
                                            </td>
                                    </tr>
                                    <tr>
                                            <td height="30" align="left">
                                                    <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057"><b>Segment 3:</b></font></p>
                                            </td>
                                            <td  height="30" align="right">
                                                    <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Start:</font></p>
                                            </td>
                                            <td  height="30" align="center">
                                                    <input type="text" name="start3" id="start3" size="3" value="" maxlength="3" onkeyup="onInsertNumber(start3.value, document.OpRepCfgFrm.start3)"/>
                                            </td>
                                            <td  height="30" align="left">
                                                    <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">km</font></p>
                                            </td>
                                            <td  height="30" align="right">
                                                    <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">End:</font></p>
                                            </td>
                                            <td  height="30" align="center">	
                                                    <input type="text" name="end3" id="end3" size="3" value="" maxlength="3" onkeyup="onInsertNumber(end3.value, document.OpRepCfgFrm.end3)"/>
                                            </td>
                                            <td  height="30" align="left">
                                                    <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">km</font></p>
                                            </td>
                                            <td height="30" align="right">
                                                    <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Response:</font></p>
                                            </td>
                                            <td  height="30" align="center">	
                                                    <input type="text" name="res3" id="res3" size="3" value="" maxlength="2" onkeyup="onInsertNumber(res3.value, document.OpRepCfgFrm.res3)"/>
                                            </td>
                                            <td  height="30" align="left">
                                                    <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">mins</font></p>
                                            </td>
                                            <td height="30" align="right">
                                                    <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Clearance:</font></p>
                                            </td>
                                            <td  height="30" align="center">	
                                                    <input type="text" name="clr3" id="clr3" size="3" value="" maxlength="2" onkeyup="onInsertNumber(clr3.value, document.OpRepCfgFrm.clr3)"/>    		
                                            </td>
                                            <td  height="30" align="left">
                                                    <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">mins</font></p>
                                            </td>
                                    </tr>
                                    <tr>
                                            <td height="30" align="left">
                                                    <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057"><b>Segment 4:</b></font></p>
                                            </td>
                                            <td  height="30" align="right">
                                                    <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Start:</font></p>
                                            </td>
                                            <td  height="30" align="center">
                                                    <input type="text" name="start4" id="start4" size="3" value="" maxlength="3" onkeyup="onInsertNumber(start4.value, document.OpRepCfgFrm.start4)"/>
                                            </td>
                                            <td  height="30" align="left">
                                                    <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">km</font></p>
                                            </td>
                                            <td  height="30" align="right">
                                                    <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">End:</font></p>
                                            </td>
                                            <td  height="30" align="center">	
                                                    <input type="text" name="end4" id="end4" size="3" value="" maxlength="3" onkeyup="onInsertNumber(end4.value, document.OpRepCfgFrm.end4)"/>
                                            </td>
                                            <td  height="30" align="left">
                                                    <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">km</font></p>
                                            </td>
                                            <td height="30" align="right">
                                                    <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Response:</font></p>
                                            </td>
                                            <td  height="30" align="center">	
                                                    <input type="text" name="res4" id="res4" size="3" value="" maxlength="2" onkeyup="onInsertNumber(res4.value, document.OpRepCfgFrm.res4)"/>
                                            </td>
                                            <td  height="30" align="left">
                                                    <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">mins</font></p>
                                            </td>
                                            <td height="30" align="right">
                                                    <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Clearance:</font></p>
                                            </td>
                                            <td  height="30" align="center">	
                                                    <input type="text" name="clr4" id="clr4" size="3" value="" maxlength="2" onkeyup="onInsertNumber(clr4.value, document.OpRepCfgFrm.clr4)"/>    		
                                            </td>
                                            <td  height="30" align="left">
                                                    <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">mins</font></p>
                                            </td>
                                    </tr>
                                    <tr>
                                            <td height="30" align="left">
                                                    <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057"><b>Segment 5:</b></font></p>
                                            </td>
                                            <td  height="30" align="right">
                                                    <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Start:</font></p>
                                            </td>
                                            <td  height="30" align="center">
                                                    <input type="text" name="start5" id="start5" size="3" value="" maxlength="3" onkeyup="onInsertNumber(start5.value, document.OpRepCfgFrm.start5)"/>
                                            </td>
                                            <td  height="30" align="left">
                                                    <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">km</font></p>
                                            </td>
                                            <td  height="30" align="right">
                                                    <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">End:</font></p>
                                            </td>
                                            <td  height="30" align="center">	
                                                    <input type="text" name="end5" id="end5" size="3" value="" maxlength="3" onkeyup="onInsertNumber(end5.value, document.OpRepCfgFrm.end5)"/>
                                            </td>
                                            <td  height="30" align="left">
                                                    <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">km</font></p>
                                            </td>
                                            <td height="30" align="right">
                                                    <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Response:</font></p>
                                            </td>
                                            <td  height="30" align="center">	
                                                    <input type="text" name="res5" id="res5" size="3" value="" maxlength="2" onkeyup="onInsertNumber(res5.value, document.OpRepCfgFrm.res5)"/>
                                            </td>
                                            <td  height="30" align="left">
                                                    <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">mins</font></p>
                                            </td>
                                            <td height="30" align="right">
                                                    <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Clearance:</font></p>
                                            </td>
                                            <td  height="30" align="center">	
                                                    <input type="text" name="clr5" id="clr5" size="3" value="" maxlength="2" onkeyup="onInsertNumber(clr5.value, document.OpRepCfgFrm.clr5)"/>    		
                                            </td>
                                            <td  height="30" align="left">
                                                    <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">mins</font></p>
                                            </td>
                                    </tr>
                                </table>
                        </td>
                    </tr>
                    <tr>
                        <td colspan="2" height="30" width=100%>
                            <p align="center"><font color="#2e4057" face="Bookman Old Style" size="2">&nbsp;<b>Report Format:&nbsp;</b>
                            &nbsp;<input type="radio" value="PDF" name="DisplayType" checked>PDF&nbsp;&nbsp; 
                            <input type="radio" value="HTMLCSS" name="DisplayType">HTML&nbsp;&nbsp; 
                            <input type="radio" value="CSV" name="DisplayType">EXCEL</font>
                            </p>
                        </td>
                    </tr>
                    <tr>
                </table>
                        
                <input type="hidden" name="SetKey" value="">
				<input type="hidden" name="token" value="">
                
            </form>
       
            <p align="center">
                <input type="button" value="Submit" id="jButton" tabindex="3" onClick="return validateForm(document.OpRepCfgFrm,this.id);">
            </p>

            </div>
                 
        </div>
                 
    </body>

</html>

                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  