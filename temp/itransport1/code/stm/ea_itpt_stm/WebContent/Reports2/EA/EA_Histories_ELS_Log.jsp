<%-- 
    Document    : EA807_BDownCfg.jsp
    Created     : Feb 8, 2012, 10:46:05 AM
    Author      : Harvy Torres
    Description : Report for Operator Command Log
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
        <title>EMAS Arterial - Histories ELS Log</title>
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
    </head>
        
    <%@ include file="../../webspecifics2.jsp"%>
        
    <script language="javascript">
        function validateForm(form,button)
        {
            var splitDt1 = null;
            var getSetDate = null;
            var getNewDate = new Date();
            
            if (form.datebox1.value == "" || form.datebox1.value == "dd/mm/yyyy")
            {
                displayStartDateAlarm();
                form.datebox1.focus();
                return false;
            }else if (form.datebox2.value == "" || form.datebox2.value == "dd/mm/yyyy")
            {
                displayEndDateAlarm();
                form.datebox2.focus();
                return false;
            }
            
	     disableButtonForDownload(button);
            splitDt1 = form.datebox1.value.split("/");

            getSetDate = new Date(splitDt1[2], (splitDt1[1]-1), splitDt1[0]);

            document.HisIRRepCfgFrm.SetKey.value = setKeyDB(getNewDate, getSetDate);

            form.submit();

            return true;	
        }
    </script>

    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

    <body>

        
        <div align="center">

            <div align="center" style="width: 1024px;">
                
            <br>
            <p><b><font color="#000000" size="3" face="Arial">EMAS Arterial - Histories ELS Log</font></b></p>
            <br>
            <table>
                <tr>
                    <td align="left">
                    <ol>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select an event type.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select date, and time for the starting and ending period.</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Click "Submit" button to generate report.</li></font>
                    </ol>
                    </td>
                </tr>
            </table>
            <br>

            <form name="HisIRRepCfgFrm" method="POST" action="<%=EMASArterialDir%>RepGenEMASArterial.jsp?Sel=10" target="_self">
        
                <table border="1" cellpadding="0" cellspacing="0" width="80%" style="border-style:1px ridge #2e4057">
                    <tr>
                    <td width="17%" height="60" align="center" colspan="2">
                        <b><font face="Bookman Old Style" size="2" color="#2e4057">Event Type</font></b><br>
                        <select size="1" name="SelType">
                        <option value="99">ALL</option>	
                        <%	
                            String desc="";
                            int i;
                            String hr="", mi="";
                            MYdboBean.setSQLQuery("SELECT * FROM IR_TYPE");	// prepare sql
                            try{
                                    MYdboBean.makeConnection();												// connect
                                    if(MYdboBean.checkStatement()){											// create stmt
                                        if(MYdboBean.RunQuery()){											// exe. query, get rs
                                            while(MYdboBean.getNextRec()){									// while get net rec
                                                desc = MYdboBean.getStrColumn("TYPE_DESC");
                                                if(desc.length() > 8){
                                                        if(!desc.substring(0,7).equals("removed")){
                                                        %>
                                                                <option value="<%=MYdboBean.getStrColumn("TYPE_ID")%>"><%=MYdboBean.getStrColumn("TYPE_DESC")%></option>
                                                        <%
                                                        }
                                                }
                                                else{
                                                        %>
                                                        <option value="<%=MYdboBean.getStrColumn("TYPE_ID")%>"><%=MYdboBean.getStrColumn("TYPE_DESC")%></option>
                                                <%	

                                                }
                                            }
                                        }
                                    }
                            }catch(Exception e){
                                MYdboBean.takeDown();
                                e.printStackTrace();
                            }
                            MYdboBean.takeDown();			
                        %>
                        &nbsp; </select>
                    </td>
                </tr>
                <tr>    
                    <td width="42%" height="60" align="center" >
                        <font face="Bookman Old Style" size="2" color="#2e4057"><b>Start Date&nbsp;
                        <input type="text"
                            name="datebox1" size="10" maxlength="10" id="jDatepicker" readonly="readonly" 
                            value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''"
                            onclick="this.value = ''">&nbsp;
                        &nbsp;Hour&nbsp;<select size="1" name="StartHr">
                        <%
                                for(i=0; i<24; i++){
                                        hr = "";
                                        if(i < 10)	hr = "0";
                                        hr = hr.concat("" + i);
                                %>
                                        <option><%=hr%></option>
                                <%

                                }
                        %>
                        </select>
                        &nbsp;Min&nbsp;</b></font><select size="1" name="StartMi">
                        <%
                                for(i=0; i<60; i++){
                                        mi = "";
                                        if(i < 10)	mi = "0";
                                        mi = mi.concat("" + i);
                                %>
                                        <option><%=mi%></option>
                                <%

                                }
                        %>
                        </select>
                    </td>
                    <td width="41%" height="60" align="center">
                        <font face="Bookman Old Style" size="2" color="#2e4057"><b>End Date&nbsp;
                        <input type="text"
                            name="datebox2" size="10" maxlength="10" value="dd/mm/yyyy" id="jDatepicker2" readonly="readonly"
                            onFocus="if(this.value == this.defaultValue) this.value = ''"
                            onclick="this.value = ''">&nbsp;
                        &nbsp;Hour&nbsp;<select size="1" name="EndHr">
                        <%
                                for(i=0; i<24; i++){
                                        hr = "";
                                        if(i < 10)	hr = "0";
                                        hr = hr.concat("" + i);
                                %>
                                        <option><%=hr%></option>
                                <%

                                }
                        %>

                        </select>
                        &nbsp;Min&nbsp;</b></font><select size="1" name="EndMi">
                        <%
                                for(i=0; i<60; i++){
                                        mi = "";
                                        if(i < 10)	mi = "0";
                                        mi = mi.concat("" + i);
                                %>
                                        <option><%=mi%></option>
                                <%

                                }
                        %>
                        </select>
                    </td>
                </tr>
                    
                <tr>
                    <td width="100%" colspan="3" height="30" >
                        <p align="center"><font color="#2e4057" face="Bookman Old Style" size="2">&nbsp;<b>Report Format:&nbsp;</b>&nbsp;
                            <input type="radio" value="PDF" name="DisplayType" checked>PDF&nbsp;&nbsp; 
                            <input type="radio" value="HTMLCSS" name="DisplayType">HTML&nbsp;&nbsp; 
                            <input type="radio" value="CSV" name="DisplayType">EXCEL</font>
                        </p>
                    </td>
                </tr>
                
                <input type="hidden" name="SetKey" value="">
				<input type="hidden" name="token" value="">
                
                </table>
                        
            </form>

            <p align="center">
                <input type="button" value="Submit" id="jButton" tabindex="3" onClick="javascript: return validateForm(HisIRRepCfgFrm,this.id);">
            </p>

            </div>
     
        </div>       
    </body>

</html>
