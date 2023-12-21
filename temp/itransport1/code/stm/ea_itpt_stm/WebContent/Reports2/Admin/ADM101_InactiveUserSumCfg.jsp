<%-- 
    Document    : ADM101_InactiveUserSumCfg.jsp
    Created     : Feb 8, 2012, 10:46:05 AM
    Author      : Harvy Torres
    Description : Dispatching the Admin Report Page
    History     : 

    Date           User        Comments
    15/05/2012      HT         Modified. 
--%>

<%@ include file="../../websession.jsp"%>

<html>
    
    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <title>Inactive User Summary Report</title>
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
    </head>

    <%@ include file="../../webspecifics2.jsp"%>
    
    <script language="javascript">
        function getDays(){
            
            var getDays = new Date(new Date().getFullYear(),document.InactiveUserCfgFrm.monthtime.value,0).getDate();
            
            /* Clears the option values */
            document.InactiveUserCfgFrm.daytime.options.value = 0;
            
            for(var x = 1; x<=getDays; x++){
                document.InactiveUserCfgFrm.daytime.options[document.InactiveUserCfgFrm.daytime.options.length] = new Option(x,x,false,false);
            }
            
            return true;
        }
		function validateForm(form,button)
        {
            //if($("input[name='DisplayType']:checked").val() == 'CSV')
			disableButtonForDownload(button);          

            form.submit();
            return true;	
        }
    </script>
    
    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

    <body>

        <div align="center">

            <div align="center" style="width: 1024px;">
                
            <br>
            
            <p><b><font color="#000000" size="3" face="Arial">Inactive User Summary Report</font></b></p><br>
                        
            <table>
                <tr>
                    <td align="left">
                    <ol>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select inactive months and days</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Click "Submit" button to generate report.</li></font>
                    </ol>
                    </td>
                </tr>
            </table>
            <br>
            
            <form name="InactiveUserCfgFrm" method="POST" action="<%=AdminDir%>RepGenAdmin.jsp?Sel=1" target="_self">
                
                <table border="1" cellpadding="0" cellspacing="0"  width="900" style="border-style:1px ridge #2e4057">
                    
                    <tr>
                        <td width="100%" height="30" align="center">
                            <font face="Bookman Old Style" size="2" color="#2e4057"><b>Inactive time threshold: &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                                    </b></font>
                                <select size="1" name="monthtime" onchange="getDays()">
                            <%
                                for(int monthTime=1; monthTime<=12; monthTime++){
                                    %>
                                        <option><%=monthTime%></option>
                                    <%	
                                }
                            %>
                                </select>
                                
                                <font face="Bookman Old Style" size="2" color="#2e4057">&nbsp;months </font>
                                
                                &nbsp;&nbsp;
                                
                                <select size="1" name="daytime">
                            <%
                                for(int dayTime=1; dayTime<=31; dayTime++){
                                    %>
                                        <option><%=dayTime%></option>
                                    <%	
                                }
                            %>
                                </select>
                                    
                                <font face="Bookman Old Style" size="2" color="#2e4057">&nbsp;days </font>
                        </td>
                    </tr>
                    
                    <tr>
                        <td width="100%" colspan="3" height="30" align="center">
                            <font color="#2e4057" face="Bookman Old Style" size="2">&nbsp;<b>Report Format:&nbsp;</b>&nbsp;
                                <input type="radio" value="PDF" name="DisplayType" checked>PDF&nbsp;&nbsp; 
                                <input type="radio" value="HTMLCSS" name="DisplayType">HTML&nbsp;&nbsp; 
                                <input type="radio" value="CSV" name="DisplayType">CSV</font>
                        </td>
                    </tr>
                    <input type="hidden" name="token" value="">
                </table>
                    
                <p align="center">
                    <input type="submit" value="Submit" id="jButton" tabindex="3" onClick="javascript: return validateForm(InactiveUserCfgFrm,this.id);">
                </p>  
                
            </form>

            </div>

        </div>

    </body>

</html>
