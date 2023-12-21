
<%@ include file="../../websession.jsp"%>

<html>
    <head>
    <meta http-equiv="Content-Language" content="en-us">
    <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
    <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
    <meta name="ProgId" content="FrontPage.Editor.Document">
    <title>i-Transport - GLIDE Raw Data Report</title>
    <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
    <%@ include file="../../webspecifics2.jsp"%>
    <script language="javascript">
    function validateForm(form,button)

    {
        var splitDt1 = null;
        var getSetDate = null;
        var getNewDate = new Date();

        if (validateDate(form.datebox1, "Start Date") == false){
            return false;
        }

        if (validateDate(form.datebox2, "End Date") == false){
            return false;
        }

        if(form.CBDStartHr.value=="00" && form.CBDStartMi.value=="00" && form.CBDEndHr.value=="00" && form.CBDEndMi.value=="00")
        {
            alert("Time error: Please select a time range");
            form.datebox2.focus();
            return false;	
        }
		disableButtonForDownload(button);

        splitDt1 = form.datebox1.value.split("/");

        getSetDate = new Date(splitDt1[2], (splitDt1[1]-1), splitDt1[0]);

        document.RawDataFrm.SetKey.value = setKeyDB(getNewDate, getSetDate);

        form.submit();

        return true;	
    }

    </script>
    </head>

    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>


    <body>

            <div align="center">

                <div align="center" style="width: 1024px;">

                    <br>
                    <p><b><font color="#000000" size="3" face="Arial">GLIDE Raw Data Report</font></b></p>
                    <br>
                    <table>
                        <tr>
                            <td align="left">
                            <ol>
                                <font face="Bookman Old Style" size="2" color="#000000"><li>Select a site ID from the drop down list</li></font>
                                <font face="Bookman Old Style" size="2" color="#000000"><li>Select a date, time, interval</li></font>
                                <font face="Bookman Old Style" size="2" color="#000000"><li>Choose types</li></font>
                                <font face="Bookman Old Style" size="2" color="#000000"><li>Click "Submit" button to generate report.</li></font>
                            </ol>
                            </td>
                        </tr>
                    </table>
                    <br>

                    <form name="RawDataFrm" method="POST" action="<%=RawDataDir%>RepGenRawData.jsp?Sel=3" target="_self">
                    <div align="center">
                    <table border="1" cellpadding="0" cellspacing="0" width="900" style="border-style:1px ridge #2e4057"> 
                    <tr>
                        <td height="30" colspan="2" align="center" valign="middle" align="center">
                            <b><font face="Bookman Old Style" size="2" color="#2e4057">Junction (Site ID) </font> &nbsp;</b>
                        <select size="1" name="SelCamID" style="width: 650px; margin:5px 0 5px 0; overflow: auto">

                                    <%	
                                            String eqtid="";
                                            String loc="";
                                            String sql="";
                                            sql = "select distinct a.SITE_ID, c.loc_desc from GLIDE_ARM_LINK a, gis_glide_site b, gis_intersection c "
                                                    + "where a.SITE_ID = b.SITE_ID and b.node_id=c.node_id order by a.site_id";

                                            MYdboBean.setSQLQuery(sql);
                                            try{
                                                    MYdboBean.makeConnection();												
                                                    if(MYdboBean.checkStatement()){											
                                                            if(MYdboBean.RunQuery()){											
                                                                    while(MYdboBean.getNextRec()){	
                                                                            eqtid = MYdboBean.getStrColumn("SITE_ID");
                                                                            loc = MYdboBean.getStrColumn("LOC_DESC");
                                                                    %>									
                                                                            <option value="<%=eqtid%>-<%=loc%>"><%=eqtid%> - <%=loc.toString().trim()%></option>
                                                                            <!--<option value="<%=eqtid%>"><%=eqtid%></option> -->
                                                                    <%
                                                                    }
                                                            }
                                                    }
                                            }catch(Exception e){
                                                    MYdboBean.takeDown();
                                                    %>
                                                    <script>popMsg("error in access database")</script>
                                                    <%
                                            }
                                            MYdboBean.takeDown();		
                                    %>          
                            </select>
                        </td>
                    </tr>
                    <tr>
                        <td width="50%" height="30" align="center" >
                            <b><font face="Bookman Old Style" size="2" color="#2e4057">From </font> &nbsp;</b>
                            <input type="text" id="jDatepicker" name="datebox1" size="10" maxlength="10" value="dd/mm/yyyy">

                                    &nbsp;&nbsp;&nbsp;&nbsp;
                            <b><font face="Bookman Old Style" size="2" color="#2e4057">To </font> &nbsp;</b>
                            <input type="text" id="jDatepicker2" name="datebox2" size="10" maxlength="10" value="dd/mm/yyyy">

                        </td>
                        <td width="50%" height="30">
                            <p align="center"><b><font face="Bookman Old Style" size="2" color="#2e4057">Start&nbsp;
                            <select size="1" name="CBDStartHr" onchange="checkCmbBxTimeNoIntvl(document.RawDataFrm.CBDStartHr,document.RawDataFrm.CBDStartMi,document.RawDataFrm.CBDEndHr,document.RawDataFrm.CBDEndMi);">
                                    <% 
                                        for(int x = 0; x<24; x++){
                                            if(x < 10){
                                    %>
                                                <option value="0<%=x%>">0<%=x%></option>
                                    <%       
                                            }else if(x > 9){
                                    %>
                                                <option value="<%=x%>"><%=x%></option>
                                    <%   
                                            }
                                        }
                                    %>
                            </select>
                                &nbsp;Hr&nbsp;
                            <select size="1" name="CBDStartMi" onchange="checkCmbBxTimeNoIntvl(document.RawDataFrm.CBDStartHr,document.RawDataFrm.CBDStartMi,document.RawDataFrm.CBDEndHr,document.RawDataFrm.CBDEndMi);">
                                <% 
                                    for(int x = 0; x<60; x=x+5){
                                        if((x == 0) || (x <= 9)){
                                %>
                                            <option value="0<%=x%>">0<%=x%></option>
                                <%       
                                        }else if(x > 9){
                                %>
                                            <option value="<%=x%>"><%=x%></option>
                                <%   
                                        }
                                    }
                                %>
                            </select>
                                &nbsp;Minute&nbsp;&nbsp;&nbsp;&nbsp;End&nbsp;
                            <select size="1" name="CBDEndHr" onchange="loadCmbBxHrNoIntvl(document.RawDataFrm.CBDStartHr,document.RawDataFrm.CBDStartMi,document.RawDataFrm.CBDEndHr,document.RawDataFrm.CBDEndMi);">
                                <% 
                                    for(int x = 0; x<25; x++){
                                        if((x == 0) || (x <= 9)){
                                %>
                                            <option value="0<%=x%>">0<%=x%></option>
                                <%       
                                        }else if(x > 9){
                                            if(x == 24){
                                %>
                                                <option value="<%=x%>" selected=""><%=x%></option>
                                <%   
                                            }else{
                                %>
                                                <option value="<%=x%>"><%=x%></option>
                                <%   
                                            }
                                        }
                                    }
                                %>      
                            </select>
                                &nbsp;Hr&nbsp;
                            <select size="1" name="CBDEndMi">
                                <option value="00" selected="">00</option>
                            </select>&nbsp;Minute
                            </font></b>
                        </td>
                    </tr> 
 
                    </table>
                    <p align="center">
                            <input type="button" value="Submit" name="B1" id="jButton" tabindex="3" onClick="javascript: return validateForm(RawDataFrm,this.id);" >
                    </p>
					<input type="hidden" name="SetKey" value="">
					<input type="hidden" name="token" value="">
                    </form>
                </div>
            </div>
    </body>

</html>
