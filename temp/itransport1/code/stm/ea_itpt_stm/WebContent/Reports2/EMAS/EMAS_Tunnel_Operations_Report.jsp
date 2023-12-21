<%-- 
    Document    : EMAS_Tunnel_Operations_Report.jsp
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
        <title>EXPRESSWAY - Tunnel Operations Report</title>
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
                        msg1 = msg1+'Please enter Response in number (2 digits)\n';
                        result = false;
                    }

                    clearance = eval('form.clr1.value');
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

  	 	  document.TunOpRepCfgFrm.SetKey.value = setKeyDB(getNewDate, getSetDate);
		  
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
            <p><b><font color="#000000" size="3" face="Arial">Tunnel Operations Report</font></b></p>
            <br>
            <table>
                <tr>
                    <td align="left">
                    <ol>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select a Tunnel.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select year and month.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Set the threshold values for response and clearance.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Click "Submit" button to generate report.</li></font>
                    </ol>
                    </td>
                </tr>
            </table>
            <br>

            <form name="TunOpRepCfgFrm" method="POST" action="<%=EMASDir%>RepGenEMAS.jsp?Sel=4" target="_self">

                <table border="1" cellpadding="0" cellspacing="0" width="75%" style="border-style:1px ridge #2e4057">

                    <tr>
                    <td height="30" align="center"  width="50%">
                        <font face="Bookman Old Style" size="2" color="#2e4057"><b>Tunnel</b></font>&nbsp;
                        <select size="1" name="SelExpWay">

                        <%	
                                String vcode = "";
                                String sql = "SELECT DISTINCT EWAY_LAB, DECODE(EWAY_LAB,'TUN','CTE TUNNEL',EWAY_LAB) EWAY_DESC FROM EWAY_CONFIG where EWAY_LAB IN ('TUN','FCT','WVT','KPE','MCE') order by 2";
                                MYdboBean.setSQLQuery(sql);	// prepare sql
                                try{
                                        MYdboBean.makeConnection();												// connect
                                        if(MYdboBean.checkStatement()){											// create stmt
                                                if(MYdboBean.RunQuery()){											// exe. query, get rs
                                                        while(MYdboBean.getNextRec()){									// while get net rec
                                                                vcode = MYdboBean.getStrColumn("EWAY_LAB"); 
                                                        %>
                                                                <option value="<%=vcode%>"><%=MYdboBean.getStrColumn("EWAY_DESC")%></option>  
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

                    <td width="50%" height="30" align="center" >

                        <font face="Bookman Old Style" size="2" color="#2e4057"><b>Report month</b>&nbsp;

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
                        <option value=<%=mon%> ><%=mon%></option>
                <%
                                }
                        }
                %>
                        </select>&nbsp;month&nbsp;</font></td>

                    </tr>

                        <tr>
                        <td width="100%" colspan="2" height="30" align="center" >
                                <table border=0 width="90%">
                                        <tr>
                                                        <td width="50%" height="30" align="center" >
                                                        <p align="center"><font face="Bookman Old Style" size="2" color="#2e4057"><b>Response threshold:&nbsp; &nbsp; </b>
                                                        <input type="text" name="res1" id="res1" size="3" value="" maxlength="2" onkeyup="onInsertNumber(res1.value, document.TunOpRepCfgFrm.res1)"/>&nbsp; 
                                                        mins</font></p>
                                                </td>
                                                <td width="50%" height="30" align="center" >
                                                        <p align="center"><font face="Bookman Old Style" size="2" color="#2e4057"><b>Clearance threshold:&nbsp; &nbsp; </b> 	
                                                        <input type="text" name="clr1" id="clr1" size="3" value="" maxlength="2" onkeyup="onInsertNumber(clr1.value, document.TunOpRepCfgFrm.clr1)"/>&nbsp;    		
                                                        mins</font></p>
                                                </td>
                                                </tr>
                                        </table>
                                </td>
                        </tr>	

                    <tr>
                    <td width="100%" colspan="2" height="30" >
                        <p align="center"><font face="Bookman Old Style" size="2" color="#2e4057">&nbsp;<b>Report
                        Format:&nbsp;</b>
                                &nbsp;<input type="radio" value="PDF" name="DisplayType" checked>PDF&nbsp;&nbsp; 
                                <input type="radio" value="HTMLCSS" name="DisplayType">HTML&nbsp;&nbsp; 
                                <input type="radio" value="CSV" name="DisplayType">EXCEL</font>
                                </p>
                        </td>
                    </tr>
		   <input type="hidden" name="token" value="">
                    <input type="hidden" name="SetKey" value="">
                    <input type="hidden" name="stmRequestor" value="<%=sessionUtil.getUser().getRealName()%>">

                </table>

            </form>

            <p align="center">
                <input type="button" value="Submit" id="jButton" tabindex="3" onClick="return validateForm(document.TunOpRepCfgFrm,this.id);">
            </p>

            </div>
                        
        </div>

    </body>
    
</html>
