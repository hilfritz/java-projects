<%-- 
    Document    : ADM101_InactiveUserSumCfg.jsp
    Created     : Feb 8, 2012, 10:46:05 AM
    Author      : Harvy Torres
    Description : Dispatching the Admin Report Page
    History     : 

    Date           User        Comments
    15/05/2012      HT         Modified. 
--%>

<html>
    
    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <title>Function Access Summary Report</title>
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
    </head>

    <%@ include file="../../webspecifics2.jsp"%>
     <script language="javascript">       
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
            
            <p><b><font color="#000000" size="3" face="Arial">Function Access Summary Report</font></b></p><br>
                        
            <table>
                <tr>
                    <td align="left">
                    <ol>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select report type (Action Log / Frequency).</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select date, and time for the starting and ending period.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Click "Submit" button to generate report.</li></font>
                    </ol>
                    </td>
                </tr>
            </table>
            <br>

            <form name="FuncAccessCfgFrm" method="POST" action="<%=AdminDir%>RepGenAdmin.jsp?Sel=2" target="_self">
                
                <table border="1" cellpadding="0" cellspacing="0" width="900" style="border-style:1px ridge #2e4057">
                    <tr>
                        <td width="50%" height="30" align="center">

                            <input type="radio" name="rptno" value="1"> 
                            <font face="Bookman Old Style" size="2" color="#2e4057"><b>By Group</b></font> &nbsp;&nbsp;
                                <select size="1" name="selGroup">
                                     <%	
                                        MYdboBean.setSQLQuery("SELECT GROUP_ID, GROUP_NAME from STAT_GROUP ORDER BY UPPER(GROUP_NAME)");
                                        
                                        try{
                                            MYdboBean.makeConnection();												
                                            if(MYdboBean.checkStatement()){											
                                                if(MYdboBean.RunQuery()){											
                                                    while(MYdboBean.getNextRec()){	
                                                    %>									
                                                        <option value="<%=MYdboBean.getStrColumn("GROUP_ID")%>">
                                                            <%=MYdboBean.getStrColumn("GROUP_NAME")%>
                                                        </option>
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
                                &nbsp; 
                                </select>

                        </td>

                        <td width="50%" height="30">
                            
                            <p align="center">
                                
                                <input type="radio" name="rptno" value="2" checked> 
                                <font face="Bookman Old Style" size="2" color="#2e4057"><b>By User</b></font> 
                                <select size="1" name="selUser">
                                    <%	
                                        MYdboBean.setSQLQuery("SELECT USER_ID, USERNAME from STM_USER ORDER BY UPPER(USERNAME)");
                                        
                                        try{
                                            MYdboBean.makeConnection();												
                                            if(MYdboBean.checkStatement()){											
                                                if(MYdboBean.RunQuery()){											
                                                    while(MYdboBean.getNextRec()){	
                                                    %>									
                                                            <option value="<%=MYdboBean.getStrColumn("USER_ID")%>">
                                                                <%=MYdboBean.getStrColumn("USERNAME")%></option>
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
                                &nbsp; 
                                </select>

                            </p>
                        </td>
                    </tr>

                    <tr>
                        <td width="100%" colspan="3" height="30">
                            <p align="center"><font color="#2e4057" face="Bookman Old Style" size="2">&nbsp;<b>Report Format:&nbsp;</b>&nbsp;
                                <input type="radio" value="PDF" name="DisplayType" checked>PDF&nbsp;&nbsp; 
                                <input type="radio" value="HTMLCSS" name="DisplayType">HTML&nbsp;&nbsp; 
                                <input type="radio" value="CSV" name="DisplayType">CSV</font>
                        </td>
                    </tr>

                </table>     
                            
                <p align="center">
                    <input type="submit" value="Submit" id="jButton" tabindex="3" onClick="javascript: return validateForm(FuncAccessCfgFrm,this.id);">
                </p>  
                <input type="hidden" name="token" value="">
            </form>
                                
            </div>
                                
        </div>

    </body>

</html>
