<%-- 
    Document    : EMAS_Number_of_Breakdown_Vehicles.jsp
    Created     : Feb 8, 2012, 10:46:05 AM

    History     : 

    Date           User        Comments
    24.05.2012      HT         Modified 
--%>

<%@ include file="../../websession.jsp"%>

<%
   String hr="", mi="", temp="";
   int	i=0;
%>

<html>
    
    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <title>EXPRESSWAY - Operator Command Log</title>
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
    </head>
        
    <%@ include file="../../webspecifics.jsp"%>
        
    <script language="javascript">
        function validateForm(form,button)
        {
            var splitDt1 = null;
            var getSetDate = null;
            var getNewDate = new Date();
            
            if (form.datebox1.value == "" || form.datebox1.value == "dd/mm/yyyy")
            {
                    alert("Start date error: Please select a date in dd/mm/yyyy format");
                    form.datebox1.focus();
                    return false;
            }

            if (form.datebox2.value == "" || form.datebox2.value == "dd/mm/yyyy")
            {
                    alert("End date error: Please select a date in dd/mm/yyyy format");
                    form.datebox2.focus();
                    return false;
            }
	     disableButtonForDownload(button);
            splitDt1 = form.datebox1.value.split("/");

            getSetDate = new Date(splitDt1[2], (splitDt1[1]-1), splitDt1[0]);

            document.OpLogRepCfgFrm.SetKey.value = setKeyDB(getNewDate, getSetDate);

            form.submit();

            return true;	
        }

    </script>

    <body>

        <div align="center">

            <div align="center" style="width: 1024px;">
                
            <br>
            <p><b><font color="#000000" size="3" face="Arial">Operator Command Log (Expressway & Tunnel)</font></b></p>
            <br>
            <table>
                <tr>
                    <td align="left">
                    <ol>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select a command type.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select date and time.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select the report display format.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Click "Submit" button to generate report.</font>
                    </ol>
                    </td>
                </tr>
            </table>
            <br>

            <form name="OpLogRepCfgFrm" method="POST" action="<%=EMASDir%>RepGenEMAS.jsp?Sel=15" target="_self"> 
                <table border="1" cellpadding="0" cellspacing="0" width="80%" style="border-style:1px ridge #2e4057">
                    
                    <tr>
                        <td width="17%" height="60" align="center" colspan="2">
                            <b><font face="Bookman Old Style" size="2" color="#2e4057">Command Type</font></b><br>
                            <select size="1" name="SelType">
                            <option value="1">All</option>
                            <option value="2">System Admin</option>
                            <option value="3">Equipment</option>
                            <option value="4">Incident Record</option>
                            <option value="5">Predefined Plan</option>
                            <option value="6">Inference Plan</option>
                            </select>
                        </td>
                    </tr>
                    <tr>
                        <td width="42%" height="60" align="center">
                            <font face="Bookman Old Style" size="2" color="#2e4057"><b>Start Date&nbsp;
                            <input type="text" id="jDatepicker" name="datebox1" size="10" maxlength="10" value="dd/mm/yyyy" readonly="readonly" onclick="this.value=''">
                            &nbsp;Hour&nbsp; 
                                    <select size="1" name="StartHr">
                            <%
                                    for(i=0; i<24; i++){
                                            hr = "";
                                            if(i < 10)	hr="0";
                                            temp = "" + i;
                                            hr = hr.concat(temp);
                                            %>
                                                    <option><%=hr%></option>
                                            <%

                                    }
                            %>
                            </select>

                            &nbsp;Mins</b></font>
                                    <select size="1" name="StartMi">
                            <%
                                    for(i=0; i<60; i++){
                                        mi = "";
                                        if(i < 10)	mi="0";
                                        temp = "" + i;
                                        mi = mi.concat(temp);
                                        %>
                                                <option><%=mi%></option>
                                        <%

                                    }
                            %>
                            </select>
                        </td>
                        <td width="41%" align="center" height="60">
                            <font face="Bookman Old Style" size="2" color="#2e4057"><b>End Date&nbsp;
                                <input type="text" id="jDatepicker2" name="datebox2" size="10" maxlength="10" value="dd/mm/yyyy" readonly="readonly" onclick="this.value=''">
                            &nbsp;Hour&nbsp; 
                                    <select size="1" name="EndHr">
                            <%
                                    for(i=0; i<24; i++){
                                            hr = "";
                                            if(i < 10)	hr="0";
                                            temp = "" + i;
                                            hr = hr.concat(temp);
                                            %>
                                                    <option><%=hr%></option>
                                            <%

                                    }
                            %>
                            </select>

                            &nbsp;Mins</b></font>
                            <select size="1" name="EndMi">
                            <%
                                    for(i=0; i<60; i++){
                                            mi = "";
                                            if(i < 10)	mi="0";
                                            temp = "" + i;
                                            mi = mi.concat(temp);
                                            %>
                                                    <option><%=mi%></option>
                                            <%

                                    }
                            %>
                            </select>
                        </td>
                    </tr>
                    <tr>
                        <td width="100%" colspan="3" height="30">
                            <p align="center">
                                <font color="#2e4057" face="Bookman Old Style" size="2">&nbsp;<b>Report Format:&nbsp;</b>
                                &nbsp;<input type="radio" value="PDF" name="DisplayType" checked>PDF&nbsp;&nbsp; 
                                <input type="radio" value="HTMLCSS" name="DisplayType">HTML&nbsp;&nbsp; 
                                <input type="radio" value="CSV" name="DisplayType">CSV</font>
                            </p>
                        </td>
                    </tr>

                </table>
                <input type="hidden" name="token" value="">        
                <input type="hidden" name="SetKey" value="">
		<input type="hidden" name="stmRequestor" value="<%=sessionUtil.getUser().getRealName()%>">		
                
            </form>

            <p align="center">
                <input type="button" value="Submit" id="jButton" tabindex="3" onClick="javascript: return validateForm(OpLogRepCfgFrm,this.id);">
            </p>

            </div>

        </div>

    </body>

</html>
