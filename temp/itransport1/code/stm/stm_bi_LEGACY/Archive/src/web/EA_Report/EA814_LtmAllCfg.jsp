
<%@ include file="../websession.jsp"%>

<%
   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "EA-014", rptType, true))
      return;
%>

<html>
    <head>
    <meta http-equiv="Content-Language" content="en-us">
    <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
    <meta name="GENERATOR" content="Microsoft FrontPage 5.0">
    <meta name="ProgId" content="FrontPage.Editor.Document">
    <title>Road Safety Eng - EMAS Arterial LTM Response Performance</title>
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

        function popDisable(){
                alert('Please use the date icon to select a date');
        }
    </script>

<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean">
</jsp:useBean>


<body>
<%
	int	i=0;	

%>

    <div align="center">
        <br>
        <p><b><font color="#000000" size="3" face="Arial">EMAS Arterial Overall LTM Performance Report</font></b></p>
        <br>
        <table>
            <tr>
                <td align="left">
                <ol>
                    <li><font face="Bookman Old Style" size="2" color="#000000">Select an EMAS Arterial Corridor.</font></li>
                    <li><font face="Bookman Old Style" size="2" color="#000000">Select Start Date and End Date (Max 2 months).</font></li>
                    <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit button to generate report.</font> </li>
                </ol>
                </td>
            </tr>
        </table>
        <br>
    </div>

    <div align="center">

    <form name="EaLtmResFrm" method="POST" action="<%=EAReport%>DispatchEAL2.jsp?Sel=14" target="main">  <!--  target="_blank" -->
        <table border="1" cellpadding="0" cellspacing="0" width="75%" bgcolor="#F2F2F2" style="border-style:1px ridge GRAY">   
        <tr>       
            <td width="45%" height="30" valign="middle" align="center"> 
                            <b><font face="Bookman Old Style" size="2" color="#2e4057">EMAS Arterial Corridor</font></b>		
                    <select size="1" width="40%" name="SelRoad">  
                            <option value="ALL"> &nbsp; All</option>      
            <%	
                            String vcode="";
                            String vname="";
                            MYdboBean.setSQLQuery("SELECT distinct EAC_ID,EAC_DESC FROM EAC_CONFIG order by EAC_DESC");	// prepare sql
                            try{
                                    MYdboBean.makeConnection();												// connect
                                    if(MYdboBean.checkStatement()){											// create stmt
                                            if(MYdboBean.RunQuery()){											// exe. query, get rs
                                                    while(MYdboBean.getNextRec()){									// while get net rec
                                                            vcode = MYdboBean.getStrColumn("EAC_ID");							
                                                            vname = MYdboBean.getStrColumn("EAC_DESC");
                                                            %>
                                                                    <option value="<%=vname%>"> &nbsp; <%=vname%></option>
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
            <input type="text" name="datebox1" id="jDatepicker" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">

            &nbsp;&nbsp;&nbsp;
            <b> <font face="Bookman Old Style" size="2" color="#2e4057">End Date </font> &nbsp;</b>
            <input type="text" name="datebox2" id="jDatepicker2" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">

        </td>
        </tr>                  
        <tr>
            <td width="100%" colspan="4" height="30" align="center" bgcolor="#F2F2F2">
                    <font face="Bookman Old Style" size="2" color="#2e4057"><b>Report Display Format:&nbsp;&nbsp;&nbsp;</b>
                    <input type="radio" name="format" id="format" value="PDF" checked />PDF&nbsp;&nbsp;&nbsp;
                    <input type="radio" name="format" id="format" value="HTML" />HTML&nbsp;&nbsp;&nbsp;
                    <input type="radio" name="format" id="format" value="EXC" />EXCEL&nbsp;&nbsp;&nbsp;</font>
            </td>
        </tr>
        </table>    
    </form>

    </div>

    <p align="center">
        <input type="button" value="Submit" id="jButton" tabindex="3" onClick="javascript: return validateForm(EaLtmResFrm);">
    </p>

<script>assignValue()</script>

</body>

</html>
