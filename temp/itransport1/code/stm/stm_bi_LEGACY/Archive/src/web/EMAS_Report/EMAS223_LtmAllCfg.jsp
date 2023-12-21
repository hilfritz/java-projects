
<%@ include file="../websession.jsp"%>

<%
   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "EMAS-022", rptType, true))
     return;
%>

<html>
    
    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 5.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <title>LTM Overall Expressway Performance</title>
        <link type="text/css" href="css/jspPages.css" rel="Stylesheet"/>
        <%@ include file="../webaddress.jsp"%>
    </head>

    <script language="javascript">
        function validateForm(form)
        {
                if (!validateDate(form.datebox1.value))
                {
                        alert("Start date error: Please select a date in dd/mm/yyyy format");
                        form.datebox1.focus();
                        return false;
                }

                if (!validateDate(form.datebox2.value))
                {
                        alert("End date error: Please select a date in dd/mm/yyyy format");
                        form.datebox2.focus();
                        return false;
                }

                form.submit();

                return true;	
        }

        function popMsg(Msg){
                alert(Msg);
                top.document.location = "<%=EMASReport%>Template.jsp";
        }

        function popDisable(){
                //alert('Please use the date icon to select a date');
        }
    </script>


    <jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

    <body>
        <%
                int	i=0;	
        %>

        <div align="center">
            <br>
            <p><b><font color="#000000" size="3" face="Arial">LTM Overall Expressway Performance Report</font></b></p>
            <br>
            <table>
                <tr>
                    <td align="left">
                    <ol>
                        <li><font face="Bookman Old Style" size="2" color="#000000">Select an Expressway.</font></li>
                        <li><font face="Bookman Old Style" size="2" color="#000000">Select Start Date and End Date (Max 2 months).</font></li>
                        <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit button to confirm.</font> </li>
                    </ol>
                    </td>
                </tr>
            </table>
            <br>
        </div>

        <div align="center">

            <form name="EmasLtmResFrm" method="POST" action="DispatchEML2.jsp?Sel=27" target="main">

                <table border="1" cellpadding="0" cellspacing="0" width="75%" style="border-style:1px ridge GRAY" bgcolor="#F2F2F2"> 

                    <tr>       
                        <td width="40%" height="30" valign="middle" bgcolor="#F2F2F2" align="center">  
                                        <b><font face="Bookman Old Style" size="2" color="#2e4057">Expressway</font></b>&nbsp;
                                <select size="1" width="40%" name="SelRoad">  
                                        <option value="ALL"> &nbsp; All</option>      
                        <%	
                                        String vcode="";
                                        String vname="";
                                        MYdboBean.setSQLQuery("SELECT DISTINCT EWAY_CODE, EWAY_LAB, decode(EWAY_LAB,'TUN','CTE TUNNEL',EWAY_LAB) EWAYNAME FROM EWAY_CONFIG order by 3");	// prepare sql
                                        try{
                                                MYdboBean.makeConnection();												// connect
                                                if(MYdboBean.checkStatement()){											// create stmt
                                                        if(MYdboBean.RunQuery()){											// exe. query, get rs
                                                                while(MYdboBean.getNextRec()){									// while get net rec
                                                                        vcode = MYdboBean.getStrColumn("EWAY_LAB");							
                                                                        vname = MYdboBean.getStrColumn("EWAYNAME");
                                                                        %>
                                                                                <option value="<%=vcode%>"> &nbsp; <%=vname%></option>
                                                                        <% 	
                                                                        }
                                                                }					
                                                        }				
                                        }catch(Exception e){
                                                MYdboBean.takeDown();
                                                %>
                                                        <script>popMsg('Access database error!!'+e.getMessage())</script>
                                                <%
                                        }
                                        MYdboBean.takeDown();					
                                %>            
                    </select> 
                    </td>    
                    <td width="60%" height="30" align="center" bgcolor="#F2F2F2" >
                        <b> <font face="Bookman Old Style" size="2" color="#2e4057">Start Date</font> &nbsp;</b>
                        <input type="text" id="jDatepicker" name="datebox1" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">
                                &nbsp;&nbsp;&nbsp;
                        <b> <font face="Bookman Old Style" size="2" color="#2e4057">End Date </font> &nbsp;</b>
                        <input type="text" id="jDatepicker2" name="datebox2" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">

                    </td>
                    </tr>                  
                    <tr>
                    <td width="100%" colspan="2" height="30" bgcolor="#F2F2F2">
                        <p align="center"><font color="#2e4057" face="Bookman Old Style" size="2">&nbsp;<b>Report
                        Display Format:&nbsp;</b>
                                &nbsp;<input type="radio" value="PDF" name="DisplayType" checked>PDF&nbsp;&nbsp; 
                                <input type="radio" value="HTMLCSS" name="DisplayType">HTML&nbsp;&nbsp; 
                                <input type="radio" value="EXC" name="DisplayType">EXCEL</font>
                                </p>
                        </td>
                    </tr>

                </table>    
            </form>

        </div>

        <p align="center">
            <input type="button" value="Submit" id="jButton" tabindex="3" onClick="javascript: return validateForm(EmasLtmResFrm);">
        </p>

    </body>
    
</html>
