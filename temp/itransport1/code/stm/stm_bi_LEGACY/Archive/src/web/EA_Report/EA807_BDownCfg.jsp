
<%@ include file="w../ebsession.jsp"%>

<%
   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "EA-007", rptType, true))
      return;
%>

<html>
    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <title>EMAS Arterial - Number of Breakdown Vehicles</title>
        <link type="text/css" href="css/jspPages.css" rel="Stylesheet"/>
        <%@ include file="../webaddress.jsp"%>
    </head>

    <jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

    <body>

        <div align="center">
            <br>
            <p><b><font color="#000000" size="3" face="Arial">EMAS Arterial - Number of Breakdown Vehicles</font></b></p>
            <br>
            <table>
                <tr>
                    <td align="left">
                    <ol>
                        <li><font face="Bookman Old Style" size="2" color="#000000">Select the EMAS Arterial Corridor Name</font></li>
                        <li><font face="Bookman Old Style" size="2" color="#000000">Select the month and type of report to be generated.</font></li>
                        <li><font face="Bookman Old Style" size="2" color="#000000">Select report format display.</font></li>
                        <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit button to confirm.</font></li>
                    </ol>
                    </td>
                </tr>
            </table>
            <br>
        </div>
        
        <div align="center">

        <form name="TowServRepCfgFrm" method="POST" action="<%=EAReport%>DispatchEAL2.jsp?Sel=7" target="main">
            <table border="1" cellpadding="0" cellspacing="0" width="75%" style="border-style:1px ridge GRAY" bgcolor="#F2F2F2">

                <tr>
                    <td width="100%" colspan="2" height="30" align="center">
                                <b><font face="Bookman Old Style" size="2" color="#2e4057">EMAS Arterial</font></b>&nbsp;
                        <select size="1" name="SelEA">
                        <%	
                                        MYdboBean.setSQLQuery("SELECT * FROM EAC_CONFIG order by EAC_DESC");	// prepare sql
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
                                </select>
                    </td>
                </tr>
    
                <tr>
                    <td width="50%" height="30" align="center" bgcolor="#F2F2F2">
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
                        </select>&nbsp;month </b></font>
                    </td>
                    <td width="50%" height="30" align="center" bgcolor="#F2F2F2">
                        <font face="Bookman Old Style" size="2" color="#2e4057"><b>Type</b></font>&nbsp;
                        <select size="1" name="SelType">
                                        <option value="1">Assist</option>     
                                        <option value="3">Move-off</option>
                                        <option value="13">All</option>    
                                </select>
                    </td>
                </tr>
                <tr>
                    <td width="100%" colspan="2" height="30" bgcolor="#F2F2F2">
                        <p align="center"><font color="#2e4057" face="Bookman Old Style" size="2">&nbsp;<b>Report Display Format:&nbsp;</b>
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
            <input type="submit" value="Submit" id="jButton" tabindex="3">
        </p>

    </body>

</html>
