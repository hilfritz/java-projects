
<%@ include file="../websession.jsp"%>

<%
   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "EA-003", rptType, true))
      return;
%>

<html>
    <head>
    <meta http-equiv="Content-Language" content="en-us">
    <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
    <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
    <meta name="ProgId" content="FrontPage.Editor.Document">
    <title>EMAS Arterial - Operations Report</title>
    <link type="text/css" href="css/jspPages.css" rel="Stylesheet"/>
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

                        if (!checkNumber(start) || (decimal+3 < start.length))
                        {
                                //alert("Please enter the number on start"+i+".");
                                msg1 = msg1+'Please enter Seg. '+i+':Start km in number (2 decimal places)\n';
                                result = false;
                        }


                        decimal = end.indexOf(".");
                        if (!checkNumber(end) || (decimal+3 < end.length))
                        {
                                //alert("Please entered the number on end"+i+".");
                                msg1 = msg1+'Please enter Seg. '+i+':End km in number (2 decimal places)\n';
                                result = false;
                        }


                        if (!checkNumber(response) || response.length>2)
                        {
                                //alert("Please entered the number on response"+i+".");
                                msg1 = msg1+'Please enter Seg. '+i+':Response in number (2 digits)\n';
                                result = false;
                        }


                        if (!checkNumber(clearance) || clearance.length>2)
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
                form.submit();
        }
        else 
        {
                alert(msg1);
        }
        return result;
        }
    </script>

    <jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

    <body>

        <div align="center">
            <br>
            <p><b><font color="#000000" size="3" face="Arial">EMAS Arterial - Operations Report</font></b></p>
            <br>
            <table>
                <tr>
                    <td align="left">
                    <ol>
                        <li><font face="Bookman Old Style" size="2" color="#000000">Select one EMAS Arterial Corridor.</font></li>
                        <li><font face="Bookman Old Style" size="2" color="#000000">Select the month of the report to be generated.</font></li>
                        <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit button to confirm.</font></li>
                    </ol>
                    </td>
                </tr>
            </table>
            <br>
        </div>

        <div align="center">

            <form name="OpRepCfgFrm" method="POST" action="<%=EAReport%>DispatchEAL2.jsp?Sel=3" target="main">
                <table border="1" cellpadding="0" cellspacing="0" width="75%" style="border-style:1px ridge GRAY" bgcolor="#F2F2F2">

                    <tr>
                    <td height="30" align="center" width="60%">
                                <b><font face="Bookman Old Style" size="2" color="#2e4057">&nbsp;EMAS Arterial</font></b>
                                <select size="1" name="SelEa">

                        <%	
                                        String sql = "SELECT * FROM EAC_CONFIG order by EAC_DESC";
                                        MYdboBean.setSQLQuery(sql);	// prepare sql
                                        try{
                                                MYdboBean.makeConnection();												// connect
                                                if(MYdboBean.checkStatement()){											// create stmt
                                                        if(MYdboBean.RunQuery()){											// exe. query, get rs
                                                                while(MYdboBean.getNextRec()){									// while get net rec
                                                                %>
                                                                        <option><%=MYdboBean.getStrColumn("EAC_DESC")%></option>
                                                                <%
                                                                }
                                                        }
                                                }
                                        }catch(Exception e){
                                                MYdboBean.takeDown();
                                                %>
                                                        <script>popMsg('Access database error!!')</script>
                                                <%
                                        }
                                        MYdboBean.takeDown();
                                %>

                        </select></td>
                    <td height="30" align="center" bgcolor="#F2F2F2" width="40%">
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
                                        mon=""+i;
                                else
                                        mon="0"+i;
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
                                            <td height="30" align="left" bgcolor="#F2F2F2">
                                                    <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057"><b>Segment 1: &nbsp;&nbsp;&nbsp;</b></font></p>
                                            </td>
                                            <td height="30" align="right" bgcolor="#F2F2F2">
                                                    <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Start:</font></p>
                                            </td>
                                            <td height="30" align="center" bgcolor="#F2F2F2">
                                                    <input type="text" name="start1" id="start1" size="3" value=""/>
                                            </td>
                                            <td height="30" align="left" bgcolor="#F2F2F2">
                                                <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">km &nbsp;&nbsp;&nbsp;</font></p>
                                            </td>
                                            <td height="30" align="right" bgcolor="#F2F2F2">
                                                    <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">End:</font></p>
                                            </td>
                                            <td height="30" align="center" bgcolor="#F2F2F2">	
                                                    <input type="text" name="end1" id="end1" size="3" value=""/>
                                            </td>
                                            <td height="30" align="left" bgcolor="#F2F2F2">
                                                    <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">km &nbsp;&nbsp;&nbsp;</font></p>
                                            </td>
                                            <td height="30" align="right" bgcolor="#F2F2F2">
                                                    <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Response:</font></p>
                                            </td>
                                            <td height="30" align="center" bgcolor="#F2F2F2">	
                                                    <input type="text" name="res1" id="res1" size="3" value=""/>
                                            </td>
                                            <td height="30" align="left" bgcolor="#F2F2F2">
                                                    <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">mins &nbsp;&nbsp;&nbsp;</font></p>
                                            </td>
                                            <td height="30" align="right" bgcolor="#F2F2F2">
                                                    <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Clearance:</font></p>
                                            </td>
                                            <td height="30" align="center" bgcolor="#F2F2F2">	
                                                    <input type="text" name="clr1" id="clr1" size="3" value=""/>    		
                                            </td>
                                            <td height="30" align="left" bgcolor="#F2F2F2">
                                                    <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">mins</font></p>
                                            </td>
                                    </tr>
                                    <tr>
                                            <td height="30" align="left" bgcolor="#F2F2F2">
                                                    <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057"><b>Segment 2:</b></font></p>
                                            </td>
                                            <td  height="30" align="right" bgcolor="#F2F2F2">
                                                    <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Start:</font></p>
                                            </td>
                                            <td  height="30" align="center" bgcolor="#F2F2F2">
                                                    <input type="text" name="start2" id="start2" size="3" value=""/>
                                            </td>
                                            <td  height="30" align="left" bgcolor="#F2F2F2">
                                                    <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">km</font></p>
                                            </td>
                                            <td  height="30" align="right" bgcolor="#F2F2F2">
                                                    <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">End:</font></p>
                                            </td>
                                            <td  height="30" align="center" bgcolor="#F2F2F2">	
                                                    <input type="text" name="end2" id="end2" size="3" value=""/>
                                            </td>
                                            <td  height="30" align="left" bgcolor="#F2F2F2">
                                                    <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">km</font></p>
                                            </td>
                                            <td height="30" align="right" bgcolor="#F2F2F2">
                                                    <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Response:</font></p>
                                            </td>
                                            <td  height="30" align="center" bgcolor="#F2F2F2">	
                                                    <input type="text" name="res2" id="res2" size="3" value=""/>
                                            </td>
                                            <td  height="30" align="left" bgcolor="#F2F2F2">
                                                    <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">mins</font></p>
                                            </td>
                                            <td height="30" align="right" bgcolor="#F2F2F2">
                                                    <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Clearance:</font></p>
                                            </td>
                                            <td  height="30" align="center" bgcolor="#F2F2F2">	
                                                    <input type="text" name="clr2" id="clr2" size="3" value=""/>    		
                                            </td>
                                            <td  height="30" align="left" bgcolor="#F2F2F2">
                                                    <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">mins</font></p>
                                            </td>
                                    </tr>
                                    <tr>
                                            <td height="30" align="left" bgcolor="#F2F2F2">
                                                    <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057"><b>Segment 3:</b></font></p>
                                            </td>
                                            <td  height="30" align="right" bgcolor="#F2F2F2">
                                                    <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Start:</font></p>
                                            </td>
                                            <td  height="30" align="center" bgcolor="#F2F2F2">
                                                    <input type="text" name="start3" id="start3" size="3" value=""/>
                                            </td>
                                            <td  height="30" align="left" bgcolor="#F2F2F2">
                                                    <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">km</font></p>
                                            </td>
                                            <td  height="30" align="right" bgcolor="#F2F2F2">
                                                    <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">End:</font></p>
                                            </td>
                                            <td  height="30" align="center" bgcolor="#F2F2F2">	
                                                    <input type="text" name="end3" id="end3" size="3" value=""/>
                                            </td>
                                            <td  height="30" align="left" bgcolor="#F2F2F2">
                                                    <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">km</font></p>
                                            </td>
                                            <td height="30" align="right" bgcolor="#F2F2F2">
                                                    <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Response:</font></p>
                                            </td>
                                            <td  height="30" align="center" bgcolor="#F2F2F2">	
                                                    <input type="text" name="res3" id="res3" size="3" value=""/>
                                            </td>
                                            <td  height="30" align="left" bgcolor="#F2F2F2">
                                                    <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">mins</font></p>
                                            </td>
                                            <td height="30" align="right" bgcolor="#F2F2F2">
                                                    <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Clearance:</font></p>
                                            </td>
                                            <td  height="30" align="center" bgcolor="#F2F2F2">	
                                                    <input type="text" name="clr3" id="clr3" size="3" value=""/>    		
                                            </td>
                                            <td  height="30" align="left" bgcolor="#F2F2F2">
                                                    <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">mins</font></p>
                                            </td>
                                    </tr>
                                    <tr>
                                            <td height="30" align="left" bgcolor="#F2F2F2">
                                                    <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057"><b>Segment 4:</b></font></p>
                                            </td>
                                            <td  height="30" align="right" bgcolor="#F2F2F2">
                                                    <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Start:</font></p>
                                            </td>
                                            <td  height="30" align="center" bgcolor="#F2F2F2">
                                                    <input type="text" name="start4" id="start4" size="3" value=""/>
                                            </td>
                                            <td  height="30" align="left" bgcolor="#F2F2F2">
                                                    <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">km</font></p>
                                            </td>
                                            <td  height="30" align="right" bgcolor="#F2F2F2">
                                                    <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">End:</font></p>
                                            </td>
                                            <td  height="30" align="center" bgcolor="#F2F2F2">	
                                                    <input type="text" name="end4" id="end4" size="3" value=""/>
                                            </td>
                                            <td  height="30" align="left" bgcolor="#F2F2F2">
                                                    <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">km</font></p>
                                            </td>
                                            <td height="30" align="right" bgcolor="#F2F2F2">
                                                    <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Response:</font></p>
                                            </td>
                                            <td  height="30" align="center" bgcolor="#F2F2F2">	
                                                    <input type="text" name="res4" id="res4" size="3" value=""/>
                                            </td>
                                            <td  height="30" align="left" bgcolor="#F2F2F2">
                                                    <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">mins</font></p>
                                            </td>
                                            <td height="30" align="right" bgcolor="#F2F2F2">
                                                    <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Clearance:</font></p>
                                            </td>
                                            <td  height="30" align="center" bgcolor="#F2F2F2">	
                                                    <input type="text" name="clr4" id="clr4" size="3" value=""/>    		
                                            </td>
                                            <td  height="30" align="left" bgcolor="#F2F2F2">
                                                    <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">mins</font></p>
                                            </td>
                                    </tr>
                                    <tr>
                                            <td height="30" align="left" bgcolor="#F2F2F2">
                                                    <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057"><b>Segment 5:</b></font></p>
                                            </td>
                                            <td  height="30" align="right" bgcolor="#F2F2F2">
                                                    <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Start:</font></p>
                                            </td>
                                            <td  height="30" align="center" bgcolor="#F2F2F2">
                                                    <input type="text" name="start5" id="start5" size="3" value=""/>
                                            </td>
                                            <td  height="30" align="left" bgcolor="#F2F2F2">
                                                    <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">km</font></p>
                                            </td>
                                            <td  height="30" align="right" bgcolor="#F2F2F2">
                                                    <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">End:</font></p>
                                            </td>
                                            <td  height="30" align="center" bgcolor="#F2F2F2">	
                                                    <input type="text" name="end5" id="end5" size="3" value=""/>
                                            </td>
                                            <td  height="30" align="left" bgcolor="#F2F2F2">
                                                    <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">km</font></p>
                                            </td>
                                            <td height="30" align="right" bgcolor="#F2F2F2">
                                                    <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Response:</font></p>
                                            </td>
                                            <td  height="30" align="center" bgcolor="#F2F2F2">	
                                                    <input type="text" name="res5" id="res5" size="3" value=""/>
                                            </td>
                                            <td  height="30" align="left" bgcolor="#F2F2F2">
                                                    <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">mins</font></p>
                                            </td>
                                            <td height="30" align="right" bgcolor="#F2F2F2">
                                                    <p align="right"><font face="Bookman Old Style" size="2" color="#2e4057">Clearance:</font></p>
                                            </td>
                                            <td  height="30" align="center" bgcolor="#F2F2F2">	
                                                    <input type="text" name="clr5" id="clr5" size="3" value=""/>    		
                                            </td>
                                            <td  height="30" align="left" bgcolor="#F2F2F2">
                                                    <p align="left"><font face="Bookman Old Style" size="2" color="#2e4057">mins</font></p>
                                            </td>
                                    </tr>
                                </table>
                        </td>
                    </tr>
                    <tr>
                        <td colspan="2" height="30" bgcolor="#F2F2F2" width=100%>
                            <p align="center"><font color="#2e4057" face="Bookman Old Style" size="2">&nbsp;<b>Report Display Format:&nbsp;</b>
                            &nbsp;<input type="radio" value="PDF" name="DisplayType" checked>PDF&nbsp;&nbsp; 
                            <input type="radio" value="HTMLCSS" name="DisplayType">HTML&nbsp;&nbsp; 
                            <input type="radio" value="CSV" name="DisplayType">EXCEL</font>
                            </p>
                        </td>
                    </tr>
                    <tr>
                </table>
            </form>

        </div>
                        
        <p align="center">
            <input type="button" value="Submit" id="jButton" tabindex="3" onClick="return validateForm(document.OpRepCfgFrm);">
        </p>
        
    </body>

</html>

