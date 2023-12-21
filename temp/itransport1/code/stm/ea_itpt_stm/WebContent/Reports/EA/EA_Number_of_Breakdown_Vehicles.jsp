<%-- 
    Document    : EA807_BDownCfg.jsp
    Created     : Feb 8, 2012, 10:46:05 AM
    Author      : Harvy Torres
    Description : Report for the number of Vehicles Breakdown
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
        <title>EMAS Arterial - Number of Breakdown Vehicles</title>
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
    </head>
    
    <%@ include file="../../webspecifics.jsp"%>
    <script language="javascript">
        function validateForm(form,button)
        {
		  disableButtonForDownload(button);
		  var getNewDate = new Date();		  

		  var getSetDate = new Date(form.SelYear.value, form.SelMonth.value-1, getNewDate.getDate());

  	 	  document.TowServRepCfgFrm.SetKey.value = setKeyDB(getNewDate, getSetDate);

          form.submit();

          return true;	
        }
    </script>
    
    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

    <body>

        <div align="center">

            <div align="center" style="width: 1024px;">

            <br>
            <p><b><font color="#000000" size="3" face="Arial">EMAS Arterial - Number of Breakdown Vehicles</font></b></p>
            <br>
            <table>
                <tr>
                    <td align="left">
                    <ol>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select the EMAS Arterial Corridor Name</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select the month and type of report to be generated.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select report format display.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Click "Submit" button to generate report.</li></font>
                    </ol>
                    </td>
                </tr>
            </table>
            <br>


        <form name="TowServRepCfgFrm" method="POST" action="<%=EMASArterialDir%>RepGenEMASArterial.jsp?Sel=7" target="_self">
            <table border="1" cellpadding="0" cellspacing="0" width="75%" style="border-style:1px ridge #2e4057">

                <tr>
                    <td width="100%" colspan="2" height="30" align="center">
                                <b><font face="Bookman Old Style" size="2" color="#2e4057">EMAS Arterial</font></b>&nbsp;
                        <select size="1" name="SelEA">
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
                                </select>
                    </td>
                </tr>
    
                <tr>
                    <td width="50%" height="30" align="center">
                        <font face="Bookman Old Style" size="2" color="#2e4057">
                                <b> <select size="1" name="SelYear">
                <%
                        Calendar cal = Calendar.getInstance();
                        int currYear = cal.get(Calendar.YEAR);
                        int currMon = cal.get(Calendar.MONTH)+1;
                        int year = 0;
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
                        <option value=<%=mon%>><%=mon%></option>
                <%
                                }
                        }
                %>
                        </select>&nbsp;month </b></font>
                    </td>
                    <td width="50%" height="30" align="center">
                        <font face="Bookman Old Style" size="2" color="#2e4057"><b>Type</b></font>&nbsp;
                        <select size="1" name="SelType">
                                        <option value="1">Assist</option>     
                                        <option value="3">Move-off</option>
                                        <option value="13">All</option>    
                                </select>
                    </td>
                </tr>
                <tr>
                    <td width="100%" colspan="2" height="30">
                        <p align="center"><font color="#2e4057" face="Bookman Old Style" size="2">&nbsp;<b>Report Format:&nbsp;</b>
                        &nbsp;<input type="radio" value="PDF" name="DisplayType" checked>PDF&nbsp;&nbsp; 
                        <input type="radio" value="HTMLCSS" name="DisplayType">HTML&nbsp;&nbsp; 
                        <input type="radio" value="CSV" name="DisplayType">CSV</font>
                        </p>
                    </td>
                </tr>
                
            <input type="hidden" name="SetKey" value="">
			<input type="hidden" name="token" value="">
            
            </table>
                                           
        <p align="center">
            <input type="button" value="Submit" id="jButton" tabindex="3" onClick="javascript: return validateForm(document.TowServRepCfgFrm,this.id);">
        </p>
 
        </form>

        </div>

        </div>
    </body>

</html>
