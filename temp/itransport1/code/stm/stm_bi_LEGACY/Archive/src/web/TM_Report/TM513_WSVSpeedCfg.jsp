
<%@ include file="websession.jsp"%>

<%
   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "TM-010", rptType, true))
      return;
   
   String getReportType = request.getParameter("ReportSelected");
   String setTypes = getReportType;
   
   if (getReportType.equals("Count")){
       getReportType = "Vehicle Count";
   }
   
%>

<html>
    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <title>Traffic Plan - WVT Speed Report</title>
        <%@ include file="webaddress.jsp"%>
        <link type="text/css" href="css/jspPages.css" rel="Stylesheet"/>
    </head>
    
    <jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

    
        <%	
            
            StringBuffer strAllHolidays = new StringBuffer();
            
            MYdboBean.setSQLQuery("SELECT str_date FROM holiday");
            try{
                    MYdboBean.makeConnection();												
                    if(MYdboBean.checkStatement()){											
                            if(MYdboBean.RunQuery()){											
                                    while(MYdboBean.getNextRec()){	
                                        if(strAllHolidays.length() > 0){
                                            strAllHolidays.append(',');
                                        }
                                        strAllHolidays.append('"').append(MYdboBean.getStrColumn("str_date")).append('"');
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
    
    
    <script language="javascript">
    function setOptNewInterval(clickedRadioBtn){
        checkStartHour(clickedRadioBtn);
        checkEndHour(clickedRadioBtn);
    }

    function getRadioValue(clickedRadioBtn){
        
        if(document.WSVSpeedFrm.SelInterval[3].checked!=true && clickedRadioBtn){
            document.WSVSpeedFrm.CBDEndHr.options.length = 0;
            for(var x = 0; x<25; x++){
                if (x < 10){
                    document.WSVSpeedFrm.CBDEndHr.options[document.WSVSpeedFrm.CBDEndHr.options.length] = new Option('0'+x,'0'+x,false,false);
                }else{
                    document.WSVSpeedFrm.CBDEndHr.options[document.WSVSpeedFrm.CBDEndHr.options.length] = new Option(x,x,false,false);
                }
            }
        }
        
        if(document.WSVSpeedFrm.SelInterval[0].checked==true){
            return 5;
        }else if(document.WSVSpeedFrm.SelInterval[1].checked==true){
            return 15;
        }else if(document.WSVSpeedFrm.SelInterval[2].checked==true){
            return 30;
        }else if(document.WSVSpeedFrm.SelInterval[3].checked==true){
            return 60;
        }
    }

    function checkStartHour(clickedRadioBtn){

        var add = getRadioValue(clickedRadioBtn);

        document.WSVSpeedFrm.CBDStartMi.options.length = 0;
        var x = 0;
        for(x = 0; x<60; x=x+add){
            if (x < 10){
                document.WSVSpeedFrm.CBDStartMi.options[document.WSVSpeedFrm.CBDStartMi.options.length] = new Option('0'+x,'0'+x,false,false);
            }else{
                document.WSVSpeedFrm.CBDStartMi.options[document.WSVSpeedFrm.CBDStartMi.options.length] = new Option(x,x,false,false);
            }
        }
    }

    function checkEndHour(clickedRadioBtn){

        var add = getRadioValue(clickedRadioBtn);

        document.WSVSpeedFrm.CBDEndMi.options.length = 0;
        
        if(document.WSVSpeedFrm.CBDEndHr.value == 24){
            
            document.WSVSpeedFrm.CBDEndMi.options.value = 0;
            document.WSVSpeedFrm.CBDEndMi.value = '00';
            document.WSVSpeedFrm.CBDEndMi.options[document.WSVSpeedFrm.CBDEndMi.options.length] = new Option('00','00',false,false);
            
        }else if(getRadioValue() == 60 && clickedRadioBtn){

            document.WSVSpeedFrm.CBDEndMi.options[document.WSVSpeedFrm.CBDEndMi.options.length] = new Option('00','00',false,false);
            
            document.WSVSpeedFrm.CBDEndHr.options.length = 0;
            for(var x = 1; x<25; x++){
                if (x < 10){
                    document.WSVSpeedFrm.CBDEndHr.options[document.WSVSpeedFrm.CBDEndHr.options.length] = new Option('0'+x,'0'+x,false,false);
                }else{
                    document.WSVSpeedFrm.CBDEndHr.options[document.WSVSpeedFrm.CBDEndHr.options.length] = new Option(x,x,false,false);
                }
            }
            
        }else if(document.WSVSpeedFrm.CBDEndHr.value == 00){

            for(var x = add; x<60; x=x+add){
                if (x < 10){
                    document.WSVSpeedFrm.CBDEndMi.options[document.WSVSpeedFrm.CBDEndMi.options.length] = new Option('0'+x,'0'+x,false,false);
                }else{
                    document.WSVSpeedFrm.CBDEndMi.options[document.WSVSpeedFrm.CBDEndMi.options.length] = new Option(x,x,false,false);
                }
            }
            
        }else{

            for(var x = 0; x<60; x=x+add){
                if (x < 10){
                    document.WSVSpeedFrm.CBDEndMi.options[document.WSVSpeedFrm.CBDEndMi.options.length] = new Option('0'+x,'0'+x,false,false);
                }else{
                    document.WSVSpeedFrm.CBDEndMi.options[document.WSVSpeedFrm.CBDEndMi.options.length] = new Option(x,x,false,false);
                }
            }
                        
        }
    }
    
    function popDisable(){
            alert('Please use the date icon to select a date');
    }
    
    function validateForm(form)
    {
            var days = 0;
            var daydifference = 0;var answer;
            var d1,d2,m1,m2,y1,y2,str1,str2;
            
            //document.WSVSpeedFrm.ReportType.value = "<%= getReportType.toString() %>";
            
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

            if(form.CBDStartHr.value=="00" && form.CBDStartMi.value=="00" && form.CBDEndHr.value=="00" && form.CBDEndMi.value=="00")
            {
                    alert("Time error: Please select a time range");
                    form.datebox2.focus();
                    return false;	
            }

            str1 = form.datebox1.value;
            str2 = form.datebox2.value;
            d1=parseInt(str1.substring(0,2),10);
            m1=parseInt(str1.substring(3,5),10);
            y1=parseInt(str1.substring(6,10),10);
            d2=parseInt(str2.substring(0,2),10);
            m2=parseInt(str2.substring(3,5),10);
            y2=parseInt(str2.substring(6,10),10);
            var fromdate = new Date(y1,m1,d1);
            var todate = new Date(y2,m2,d2);
            daydifference = todate - fromdate;
            days = Math.round(daydifference/(1000*60*60*24));

            if(days >= 14)
            {
                    answer = confirm('Report generation will take more than 10 minutes. Do you want to proceed?');
                    if (!answer){
                            return false;
                    }
            }

            form.submit();

            return true;	
    }
    
    /* create an array of days which need to be disabled */
    var disabledDays = ["2-21-2012","2-24-2012","2-27-2012","2-28-2012","3-3-2012","3-17-2012","4-2-2012","4-3-2012","4-4-2012","4-5-2012"];
    var jspHoliday = [<%= strAllHolidays.toString() %>];
    
    function clearDateBox(){
        document.WSVSpeedFrm.datebox1.value = "";
        document.WSVSpeedFrm.datebox2.value = "";
    }
    
    function getDaysInfo(){
        
        var newDays = [];
        
        if (document.WSVSpeedFrm.SelMonday.checked == false){
            newDays.push(1);
        }
        
        if (document.WSVSpeedFrm.SelTuesday.checked == false){
            newDays.push(2);
        }
        
        if (document.WSVSpeedFrm.SelWednesday.checked == false){
            newDays.push(3);
        }
        
        if (document.WSVSpeedFrm.SelThursday.checked == false){
            newDays.push(4);
        }
        
        if (document.WSVSpeedFrm.SelFriday.checked == false){
            newDays.push(5);
        }
        
        if (document.WSVSpeedFrm.SelSaturday.checked == false){
            newDays.push(6);
        }
        
        if (document.WSVSpeedFrm.SelSunday.checked == false){
            newDays.push(0);
        }
        
        return newDays;
    }


    /* utility functions */
    function nationalDays(date) {
        
            if(document.WSVSpeedFrm.SelPubDay.checked == false){
                var m = date.getMonth(), d = date.getDate(), y = date.getFullYear();
                //console.log('Checking (raw): ' + m + '-' + d + '-' + y);

                for (i = 0; i < jspHoliday.length; i++) {
                        if($.inArray(y + '.' + (m+1) + '.' + d,jspHoliday) != -1 ) {
                                //console.log('bad:  ' + (m+1) + '-' + d + '-' + y + ' / ' + disabledDays[i]);
                                return [false];
                        }
                }
            }
            
            var setDays = getDaysInfo();
            for (i = 0; i < setDays.length; i++) {
                if($.inArray(date.getDay(),setDays) != -1 ) {
                            //console.log('bad:  ' + (m+1) + '-' + d + '-' + y + ' / ' + disabledDays[i]);
                            return [false];
                    }
            }
            
            //console.log('good:  ' + (m+1) + '-' + d + '-' + y);
            return [true];
    }
    
    function noWeekendsOrHolidays(date) {
            //var noWeekend = jQuery.datepicker.noWeekends(date);
            //return noWeekend[0] ? nationalDays(date) : noWeekend;
            return nationalDays(date);
    }

    /* create datepicker */
    jQuery(document).ready(function() {
            jQuery('#startdate').datepicker({
                    changeMonth: true,
                    changeYear: true,
                    dateFormat: 'dd/mm/yy',
                    autoSize:true,
                    maxDate: "+1Y",
                    constrainInput: true,
                    beforeShowDay: noWeekendsOrHolidays
            });
    });
    
    jQuery(document).ready(function() {
            jQuery('#enddate').datepicker({
                    changeMonth: true,
                    changeYear: true,
                    dateFormat: 'dd/mm/yy',
                    autoSize:true,
                    maxDate: "+1Y",
                    constrainInput: true,
                    beforeShowDay: noWeekendsOrHolidays
            });
    });
    </script>
    
    <body><br>

        <div align="center">

            <br><p><b><font color="#000000" size="3" face="Arial">
                    Woodsville <%= getReportType.toString() %> Report
                    </font></b></p><br>
            <table>
                <tr>
                    <td align="left">
                    <ol>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select a detection camera ID from the drop down list</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select a date, time, day, interval</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Choose to include public holiday/incident records</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Choose report type and fusion method</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Click Submit button to confirm.</li></font>
                    </ol>
                    </td>
                </tr>
            </table>
            <br>

            <form name="WSVSpeedFrm" method="POST" action="DispatchTML2.jsp?Sel=17" target="_self">

            <table border="1" cellpadding="0" cellspacing="0" width="80%" style="border-style:1px ridge GRAY" bgcolor="#F2F2F2"> 
            <tr>
                <td width="100%" height="30" colspan="2" align="center" valign="middle" align="center">
                    <b><font face="Bookman Old Style" size="2" color="#2e4057">Equipment ID </font> &nbsp;</b>
                <select size="1" name="SelCamID">

                            <%	
                                    String eqtid="";
                                    String loc="";
                                    String sql="";

                                    sql="SELECT distinct A.EQUIP_ID EQT_ID,B.LOC_DESC  FROM ST_EQUIP_MAPPING A, ";
                                    sql=sql+"(select eqt_id, loc_desc from gis_st_camera where EQT_TYPE = 'DET' AND eqt_id LIKE '%\\_01\\_%' escape '\\' ) B  ";
                                    sql=sql+" WHERE A.EQUIP_ID = B.EQT_ID order by A.EQUIP_ID "; 

                                    MYdboBean.setSQLQuery(sql);
                                    try{
                                            MYdboBean.makeConnection();												
                                            if(MYdboBean.checkStatement()){											
                                                    if(MYdboBean.RunQuery()){											
                                                            while(MYdboBean.getNextRec()){	
                                                                    eqtid = MYdboBean.getStrColumn("EQT_ID");
                                                                    loc = MYdboBean.getStrColumn("LOC_DESC");
                                                            %>									
                                                                    <option value="<%=eqtid%>"><%=eqtid%> - <%=loc%></option>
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
                <td width="100%" colspan="2" height="30" align="center" bgcolor="#F2F2F2" >
                    <font face="Bookman Old Style" size="2" color="#2e4057"><b>Measure Type</b>&nbsp;
                    <input type="radio" value="1" name="SelIntervalType" checked>1 mins&nbsp;
                    <input type="radio" value="5" name="SelIntervalType" >5 mins&nbsp;</font>
                </td>
            </tr>
            <tr>
                    <td width="50%" height="30" align="center" bgcolor="#F2F2F2" >
                    <b> <font face="Bookman Old Style" size="2" color="#2e4057">From </font> &nbsp;</b>
                    <input type="text" name="datebox1" id="startdate" size="10" maxlength="10" value="dd/mm/yyyy" 
                           onchange="diffStartDate(dateStartInMonths(datebox1.value),datebox1.value,datebox2.value, document.WSVSpeedFrm.datebox1,'a month')">
                    
                            &nbsp;&nbsp;&nbsp;&nbsp;
                    <b> <font face="Bookman Old Style" size="2" color="#2e4057">To </font> &nbsp;</b>
                    <input type="text" name="datebox2" id="enddate" size="10" maxlength="10" value="dd/mm/yyyy" 
                           onchange="diffEndDate(dateEndInMonths(datebox1.value),datebox1.value,datebox2.value, document.WSVSpeedFrm.datebox2,'a month')">
                  
                </td>
                <td width="50%" bgcolor="#F2F2F2" height="30" >
                    <p align="center"><b><font face="Bookman Old Style" size="2" color="#2e4057">
                    Start&nbsp;<select size="1" name="CBDStartHr" onchange="checkStartHour(true)">
               <% 
                    for(int i = 0; i<24; i++){
                        if((i == 0) || (i <= 9)){
                %>
                            <option value="0<%=i%>">0<%=i%></option>
                <%       
                        }else if(i > 9){
                %>
                            <option value="<%=i%>"><%=i%></option>
                <%   
                        }
                    }
                %>
                </select>&nbsp;Hr&nbsp;<select size="1" name="CBDStartMi">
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
                </select>&nbsp;Minute&nbsp;&nbsp;&nbsp;&nbsp;
                    End&nbsp;<select size="1" name="CBDEndHr" onchange="checkEndHour(false)">
                <% 
                    for(int x = 0; x<25; x++){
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
                    </select>&nbsp;Hr&nbsp;<select size="1" name="CBDEndMi">
                <% 
                    for(int x = 5; x<=60; x=x+5){
                        if((x == 0) || (x <= 9)){
                %>
                            <option value="0<%=x%>">0<%=x%></option>
                <%       
                        }else if(x == 60){
                %>
                            <option value="00">00</option>
                <%   
                        }else if(x > 9){
                %>
                            <option value="<%=x%>"><%=x%></option>
                <%   
                        }
                    }
                %>
                </select>&nbsp;Minute</font></b>
                </td>
            </tr>   
            <tr> 
                    <td width="100%" colspan="2" align="center" bgcolor="#F2F2F2" height="30">
                    <font face="Bookman Old Style" size="2" color="#2e4057"><b>Days&nbsp;</b>
                <input type="checkbox" name="SelMonday" value="1" onchange="clearDateBox()" checked>Monday&nbsp;
                <input type="checkbox" name="SelTuesday" value="1" onchange="clearDateBox()" checked>Tuesday&nbsp;
                <input type="checkbox" name="SelWednesday" value="1" onchange="clearDateBox()" checked>Wednesday&nbsp;
                <input type="checkbox" name="SelThursday" value="1" onchange="clearDateBox()" checked>Thursday&nbsp;
                <input type="checkbox" name="SelFriday" value="1" onchange="clearDateBox()" checked>Friday&nbsp;   
                <input type="checkbox" name="SelSaturday" value="1" onchange="clearDateBox()" >Saturday&nbsp;
                <input type="checkbox" name="SelSunday" value="1" onchange="clearDateBox()" >Sunday&nbsp;
                <input type="checkbox" name="SelPubDay" value="1" onchange="clearDateBox()" >Public Holiday
                </font></td>
            </tr> 


            <tr>
                <td width="50%" align="center" bgcolor="#F2F2F2" height="30">
                    <font face="Bookman Old Style" size="2" color="#2e4057"><b>Interval&nbsp;</b>
                    <input type="radio" value="5" onclick="setOptNewInterval(true)" name="SelInterval" checked>5 mins&nbsp;
                    <input type="radio" value="15" onclick="setOptNewInterval(true)" name="SelInterval" >15 mins&nbsp;
                    <input type="radio" value="30" onclick="setOptNewInterval(true)" name="SelInterval" >30 mins&nbsp;
                <input type="radio" value="60" onclick="setOptNewInterval(true)" name="SelInterval">1 hour</font></td> 

                <% if(!setTypes.toString().equals("Count")){ %>
                    <td width="50%" align="center" bgcolor="#F2F2F2" height="30" >
                        <font face="Bookman Old Style" size="2" color="#2e4057"><b>Fusion&nbsp;</b>
                        <input type="checkbox" value="15" name="SelFusion15" onchange=" getType()">15th Percentile&nbsp;
                        <input type="checkbox" value="85" name="SelFusion85" >85th Percentile&nbsp;
                        <input type="checkbox" value="AVG" name="SelFusionAVG" checked>Average
                        </font>
                    </td>	
                <%}else{ %>
                    <td width="50%" align="center" bgcolor="#F2F2F2" height="30">
                        <font face="Bookman Old Style" size="2" color="#2e4057"><b>Types&nbsp;</b>
                        <input type="radio" value="G" name="SelVehType" checked>General Vehicles&nbsp;
                        <input type="radio" value="C" name="SelVehType">Classified Vehicles
                        </font>
                    </td>
                <%}%>
            </tr>

                    <tr>
                <td width="50%" align="center" bgcolor="#F2F2F2" height="30">
                    <font face="Bookman Old Style" size="2" color="#2e4057"><b>Lane Type&nbsp;</b>
                    <input type="radio" value="ALL" name="SelRepType" checked>Carriage Way&nbsp;
                    <input type="radio" value="ONE" name="SelRepType" >Lane by lane
                    </font></td>

                <td width="50%" align="center" bgcolor="#F2F2F2" height="30">
                    <font face="Bookman Old Style" size="2" color="#2e4057"><b>Show&nbsp;</b>
                <input type="checkbox" name="SelIncident" value="1">Incident records      
                </font></td>  

            </tr>
            
            <input type="hidden" name="ReportType" value="<%= getReportType.toString() %>">
            
            </table>

                    <p align="center">
                        <input type="button" id="jButton" value="Submit" name="B1" onClick="javascript: return validateForm(WSVSpeedFrm);">
                    </p>
                    
            </form>

    </div>

</html>
