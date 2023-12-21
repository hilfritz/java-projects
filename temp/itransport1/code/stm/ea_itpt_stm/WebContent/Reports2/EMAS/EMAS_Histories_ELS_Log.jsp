<%-- 
    Document    : EMAS_Histories_ELS_Log.jsp
    Created     : Feb 8, 2012, 10:46:05 AM

    History     : 

    Date           User        Comments
    24.05.2012      HT         Modified 
--%>

<%@ include file="../../websession.jsp"%>

<html>
    
    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <title>EXPRESSWAY - Histories IR Log</title>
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

	     if ((form.datebox1.value == form.datebox2.value)){
               if((form.StartHr.value == form.EndHr.value)){
	           if((form.StartMi.value == form.EndMi.value)){
		 	alert("Start Time and End Time must not be the same.")
			 return false;
		    }else if((form.StartMi.value == form.EndMi.value)){
		 	alert("Start Time must not be greater than End Time");
			return false;
		    }
		 }else if((form.StartHr.value > form.EndHr.value)){
		 	alert("Start Time must not be greater than End Time");
			return false;
	        }
	     }
	     //if($("input[name='DisplayType']:checked").val() == 'CSV') 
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
            <p><b><font color="#000000" size="3" face="Arial">Expressway & Tunnel - Histories IR Log</font></b></p>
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

            <form name="HisIRRepCfgFrm" method="POST" action="<%=EMASDir%>RepGenEMAS.jsp?Sel=17" target="_self">
                
                <table border="1" cellpadding="0" cellspacing="0" width="75%" style="border-style:1px ridge #2e4057">
                <tr>
                    <td width="18%" height="60" align="center" colspan="2">
                        <font face="Bookman Old Style" size="2" color="#2e4057"><b>Event Type</b><br></font>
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
                        </select>
                    </td>
                </tr>
                <tr>
                    <td width="41%" height="60" align="center" >
                        <font face="Bookman Old Style" size="2" color="#2e4057"><b>Start Date
                        <input type="text"
                    name="datebox1" size="10" maxlength="10" id="jDatepicker" value="dd/mm/yyyy"  readonly="readonly" onclick="this.value=''"
                    onFocus="if(this.value == this.defaultValue) this.value = ''">

                        &nbsp;Hour&nbsp;
                                <select size="1" name="StartHr">
                        <%
                                for(i=0; i<24; i++){
                                        hr = "";
                                        if(i < 10)	hr = "0";
                                        hr = hr.concat("" + i);
                                %>
                                        <option value=<%=hr%>><%=hr%></option>
                                <%

                                }
                        %>
                        </select>
                        &nbsp;Min</b></font><select size="1" name="StartMi">
                        <%
                                for(i=0; i<60; i++){
                                        mi = "";
                                        if(i < 10)	mi = "0";
                                        mi = mi.concat("" + i);
                                %>
                                        <option value=<%=mi%>><%=mi%></option>
                                <%

                                }
                        %>
                        </select>
                    </td>
                    <td width="41%" height="60" align="center" >
                        <font face="Bookman Old Style" size="2" color="#2e4057"><b>End Date
                        <input type="text"
                    name="datebox2" size="10" maxlength="10" id="jDatepicker2" value="dd/mm/yyyy"  readonly="readonly" onclick="this.value=''"
                    onFocus="if(this.value == this.defaultValue) this.value = ''">

                    &nbsp;Hour&nbsp;
                        <select size="1" name="EndHr">
                        <%
                                for(i=0; i<24; i++){
                                        hr = "";
                                        if(i < 10)	hr = "0";
                                        hr = hr.concat("" + i);
                                %>
                                        <option value=<%=hr%>><%=hr%></option>
                                <%

                                }
                        %>

                        </select>
                    &nbsp;Min</b></font><select size="1" name="EndMi">
                        <%
                                for(i=0; i<60; i++){
                                        mi = "";
                                        if(i < 10)	mi = "0";
                                        mi = mi.concat("" + i);
                                %>
                                        <option <%=mi%>><%=mi%></option>
                                <%

                                }
                        %>
                        </select>
                    </td>
                    </tr>
                    
                    <tr>
                        <td width="100%" colspan="3" height="30" >
                            <p align="center"><font color="#2e4057" face="Bookman Old Style" size="2">&nbsp;<b>Report Format:&nbsp;</b>
                                    &nbsp;<input type="radio" value="PDF" name="DisplayType" checked>PDF&nbsp;&nbsp; 
                                    <input type="radio" value="HTMLCSS" name="DisplayType">HTML&nbsp;&nbsp; 
                                    <input type="radio" value="CSV" name="DisplayType">EXCEL</font>
                                    </p>
                        </td>
                    </tr>

                </table>
                <input type="hidden" name="token" value="">        
                <input type="hidden" name="SetKey" value="">
                <input type="hidden" name="stmRequestor" value="<%=sessionUtil.getUser().getRealName()%>">
                
            </form>

            <p align="center">
                <input type="button" value="Submit" id="jButton" tabindex="3" onClick="javascript: return validateForm(HisIRRepCfgFrm,this.id);">
            </p>

            </div>
        </div>
    </body>

</html>
