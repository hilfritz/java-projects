<%-- 
    Document    : GLIDE306_DetectorCfg.jsp
    Created     : Feb 8, 2012, 10:46:05 AM
    Author      : Harvy Torres
    Description : Report for EA PGS Report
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
        <title>GLIDE - Intersection Inventory Quaterly Report</title>
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
    </head>
    
    <%@ include file="../../webspecifics2.jsp"%>
<script language="javascript">
        function validateForm(form,button)
        {
           
	     disableButtonForDownload(button);     

            form.submit();
            return true;	
        }
    </script>


    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

    <body>

        <div align="center">

            <div align="center" style="width: 1024px;">
            
            <br><p><b><font color="#000000" size="3" face="Arial">GLIDE - Intersection Inventory Quaterly Report</font></b></p><br>
            
            <table>
                <tr>
                    <td align="left">
                    <ol>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select the quarter or snapshot report to be generated.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Click "Submit" button to generate report.</li></font>
                    </ol>
                    </td>
                </tr>
            </table><br>
            
            <form name="MaintainRepCfgFrm" method="POST" action="<%=GlideDir%>RepGenGlide.jsp?Sel=1" target="_self">
                
                <table border="1" cellpadding="0" cellspacing="0" width="900" style="border-style:1px ridge #2e4057">
                    
                    <tr>
                        <td width="100%" height="20" colspan="2">
                            <p align="center"><b><font face="Bookman Old Style" size="2" color="#2e4057">Select</font></b></p></td>
                        </tr>
                    <tr>

                        <td width="50%" height="30">
                            <p align="center">
                            <input type="radio" value="Quarter" checked name="R1">
                            <font face="Bookman Old Style" size="2" color="#2e4057">Quarter Report<b>&nbsp;
                                <select size="1" name="SelQuarter">
                                    <%	
                                        MYdboBean.setSQLQuery("SELECT DISTINCT QUARTER FROM dbo.GLIDE36 order by QUARTER");	
                                        try{
                                            MYdboBean.makeConnection();		
                                            if(MYdboBean.checkStatement()){
                                                if(MYdboBean.RunQuery()){	
                                                    while(MYdboBean.getNextRec()){
                                                        %>	<option><%=MYdboBean.getStrColumn("QUARTER")%></option> <%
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
                            </b></font></p>

                        </td>

                        <td width="50%" height="30">
                            <p align="center">
                            <input type="radio" value="SnapShot" name="R1"><font face="Bookman Old Style" size="2" color="#2e4057">SnapShot<b></font>
                        </td>

                    </tr>
					<input type="hidden" name="token" value="">

                </table>
                                    
                <p align="center">
                    <input type="submit" value="Submit" id="jButton" tabindex="3" onClick="javascript: return validateForm(MaintainRepCfgFrm,this.id);">
                </p>

            </form>

            </div>
        
        </div>
        
    </body>

</html>

