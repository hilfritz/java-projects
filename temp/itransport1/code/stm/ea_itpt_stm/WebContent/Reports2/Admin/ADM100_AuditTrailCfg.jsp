<%-- 
    Document    : ADM100_AuditTrailCfg.jsp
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
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
        <title>Audit Trail Report</title>
    </head>
    
    
    <script language="javascript">
        function validateForm(form,button)
        {

            var splitDt1 = null;
            var getSetDate = null;
            var getNewDate = new Date();

            if (form.datebox1.value == "dd/mm/yyyy" || form.datebox1.value == "" ){
                    alert("Start date error: Please select a date in dd/mm/yyyy format");
                    form.datebox1.focus();
                    return false;
            }else if (form.datebox2.value == "dd/mm/yyyy" || form.datebox2.value == "" ){
                    alert("End date error: Please select a date in dd/mm/yyyy format");
                    form.datebox2.focus();
                    return false;
            }
			
	     disableButtonForDownload(button);
            splitDt1 = form.datebox1.value.split("/");

            getSetDate = new Date(splitDt1[2], (splitDt1[1]-1), splitDt1[0]);

            document.AuditTrailCfgFrm.SetKey.value = setKeyDB(getNewDate, getSetDate);

            form.submit();
            return true;	
        }
    </script>
    
    <%@ include file="../../webspecifics2.jsp"%>
    
    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

    <body>

        <div align="center">

            <div align="center" style="width: 1024px;">
                
            <br>
            
            <p><b><font color="#000000" size="3" face="Arial">Audit Trail Report</font></b></p><br>
                        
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
            
            <form name="AuditTrailCfgFrm" method="POST" action="<%=AdminDir%>RepGenAdmin.jsp?Sel=3" target="_self">
                
            <table border="1" cellpadding="0" cellspacing="0" width="900" style="border-style:1px ridge #2e4057">
                <tr>
                    <td width="100%" colspan="2" height="30" align="center">
                        <font face="Bookman Old Style" size="2" color="#2e4057"><b>
                            <input type="radio" name="rptno" value="1">Action Log Report&nbsp;&nbsp;
                            <input type="radio" name="rptno" value="2" checked>Frequency Report</b>
                        </font>
                    </td>
                </tr>
                
                <tr>
                    <td width="40%" height="30" align="center">
                        
                        <font face="Bookman Old Style" size="2" color="#2e4057"><b>From</b></font>&nbsp;
                        
                        <input type="text" name="datebox1" size="10" id="jDatepicker" readonly="readonly"
                            maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">

                        &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;

                        <select size="1" name="StartHr">
                            <%
                                    String hr="", mi="";

                                    for(int startHr=0; startHr<24; startHr++){
                                        hr = "";
                                        if(startHr < 10)	hr = "0";
                                        hr = hr.concat("" + startHr);
                                    %>
                                        <option><%=hr%></option>
                                    <%

                                    }
                            %>
                        </select><font face="Bookman Old Style" size="2" color="#2e4057"><b>&nbsp;Hour </b></font>

                        <select size="1" name="StartMi">
                            <%
                                    for(int startMi=0; startMi<60; startMi++){
                                        mi = "";
                                        if(startMi < 10)	mi = "0";
                                        mi = mi.concat("" + startMi);
                                    %>
                                        <option><%=mi%></option>
                                    <%

                                    }
                            %>
                        </select>

                        <font face="Bookman Old Style" size="2" color="#2e4057"><b>&nbsp;Min </b></font>
                    </td>
                    
                <td width="40%" height="30"><p align="center">
                        
                    <font face="Bookman Old Style" size="2" color="#2e4057"><b>
                        To&nbsp; </b>
                    </font>
                    
                    <input type="text" name="datebox2" size="10" id="jDatepicker2" maxlength="10" readonly="readonly"
                           value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">
                    
                    &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                    
                    <select size="1" name="EndHr">
                        <%
                            for(int endHr=0; endHr<24; endHr++){
                                    hr = "";
                                    if(endHr < 10) hr = "0";
                                    hr = hr.concat("" + endHr);
                            %>
                                    <option><%=hr%></option>
                            <%

                            }
                        %>


                    </select>
                        
                    <font face="Bookman Old Style" size="2" color="#2e4057"><b>&nbsp;Hour </b></font><select size="1" name="EndMi">
                        <%
                            for(int endMi=0; endMi<60; endMi++){
                                    mi = "";
                                    if(endMi < 10)	mi = "0";
                                    mi = mi.concat("" + endMi);
                            %>
                                    <option><%=mi%></option>
                            <%

                            }
                        %>
                    </select>
                    
                    <font face="Bookman Old Style" size="2" color="#2e4057"><b>Min </b></font>
                    
                    </p>
                </td>
                
            </tr>

            <tr>
                <td width="100%" colspan="3" height="30">
                    <p align="center"><font color="#2e4057" face="Bookman Old Style" size="2">&nbsp;<b>Report
                    Format:&nbsp;</b>&nbsp;
                            <input type="radio" value="PDF" name="DisplayType" checked>PDF&nbsp;&nbsp; 
                            <input type="radio" value="HTMLCSS" name="DisplayType">HTML&nbsp;&nbsp; 
                            <input type="radio" value="CSV" name="DisplayType">CSV</font>
                            </p>
                </td>
            </tr>
                
            </table>
             <input type="hidden" name="SetKey" value="">
			 <input type="hidden" name="token" value="">
            <p align="center">
                <input type="button" value="Submit" id="jButton" tabindex="3" name="B1" onClick="javascript: return validateForm(AuditTrailCfgFrm,this.id);">
            </p>  
                
            </form>
                    
            </div>
                    
        </div>

    </body>

</html>
