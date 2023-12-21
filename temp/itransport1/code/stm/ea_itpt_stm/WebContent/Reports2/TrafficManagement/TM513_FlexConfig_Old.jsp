
<%@ include file="../../websession.jsp"%>

<%
   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "TM-010", rptType, true))
      return;
   
   String setAreaType = "";
   String getAreaType = request.getParameter("AreaType");
   
   if(getAreaType.toString().equals("WVT")){
       setAreaType = "Woodsville";
   }else if(getAreaType.toString().equals("EA")){
       setAreaType = "EMAS Arterial";
   }else if(getAreaType.toString().equals("SGT")){
       setAreaType = "Sentosa Gateway";
   }
   
   String getReportType = request.getParameter("ReportSelected");
   String setTypes = getReportType;
   
   if (getReportType.equals("Count")){
       setTypes = "Vehicle Count";
   }else if (getReportType.equals("Occupancy")){
       if (getAreaType.equals("EA")){
         setTypes = "Loop Occupancy";
       }
   }
   
   String getSelRoad = "";
                                   
    try{
        getSelRoad = request.getParameter("SelRoad");
        
        if (getSelRoad == null) 
            getSelRoad="";
        
    }catch (Exception ex){
        ex.printStackTrace();
    }
   
%>

<html>
    <head>
        <meta http-equiv="Content-Language" content="en-us">
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <title>Traffic Plan - WVT Speed Report</title>
        <%@ include file="../../webspecifics.jsp"%>
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
    </head>
    
    <jsp:useBean id="MYdboBean" scope="page" class="itpt.stm.DboBean"></jsp:useBean>

    
        <%	
            String p_setroad = "";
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
        
        if(document.FlexConfigForm.SelInterval[3].checked!=true && clickedRadioBtn){
            document.FlexConfigForm.CBDEndHr.options.length = 0;
            for(var x = 0; x<25; x++){
                if (x < 10){
                    document.FlexConfigForm.CBDEndHr.options[document.FlexConfigForm.CBDEndHr.options.length] = new Option('0'+x,'0'+x,false,false);
                }else{
                    document.FlexConfigForm.CBDEndHr.options[document.FlexConfigForm.CBDEndHr.options.length] = new Option(x,x,false,false);
                }
            }
        }
        
        if(document.FlexConfigForm.SelInterval[0].checked==true){
            return 5;
        }else if(document.FlexConfigForm.SelInterval[1].checked==true){
            return 15;
        }else if(document.FlexConfigForm.SelInterval[2].checked==true){
            return 30;
        }else if(document.FlexConfigForm.SelInterval[3].checked==true){
            return 60;
        }
    }

    function checkStartHour(clickedRadioBtn){

        var add = getRadioValue(clickedRadioBtn);

        document.FlexConfigForm.CBDStartMi.options.length = 0;
        var x = 0;
        for(x = 0; x<60; x=x+add){
            if (x < 10){
                document.FlexConfigForm.CBDStartMi.options[document.FlexConfigForm.CBDStartMi.options.length] = new Option('0'+x,'0'+x,false,false);
            }else{
                document.FlexConfigForm.CBDStartMi.options[document.FlexConfigForm.CBDStartMi.options.length] = new Option(x,x,false,false);
            }
        }
    }

    function checkEndHour(clickedRadioBtn){

        var add = getRadioValue(clickedRadioBtn);

        document.FlexConfigForm.CBDEndMi.options.length = 0;
        
        if(document.FlexConfigForm.CBDEndHr.value == 24){
            
            document.FlexConfigForm.CBDEndMi.options.value = 0;
            document.FlexConfigForm.CBDEndMi.value = '00';
            document.FlexConfigForm.CBDEndMi.options[document.FlexConfigForm.CBDEndMi.options.length] = new Option('00','00',false,false);
            
        }else if(getRadioValue() == 60 && clickedRadioBtn){

            document.FlexConfigForm.CBDEndMi.options[document.FlexConfigForm.CBDEndMi.options.length] = new Option('00','00',false,false);
            
            document.FlexConfigForm.CBDEndHr.options.length = 0;
            for(var x = 1; x<25; x++){
                if (x < 10){
                    document.FlexConfigForm.CBDEndHr.options[document.FlexConfigForm.CBDEndHr.options.length] = new Option('0'+x,'0'+x,false,false);
                }else{
                    document.FlexConfigForm.CBDEndHr.options[document.FlexConfigForm.CBDEndHr.options.length] = new Option(x,x,false,false);
                }
            }
            
        }else if(document.FlexConfigForm.CBDEndHr.value == 00){

            for(var x = add; x<60; x=x+add){
                if (x < 10){
                    document.FlexConfigForm.CBDEndMi.options[document.FlexConfigForm.CBDEndMi.options.length] = new Option('0'+x,'0'+x,false,false);
                }else{
                    document.FlexConfigForm.CBDEndMi.options[document.FlexConfigForm.CBDEndMi.options.length] = new Option(x,x,false,false);
                }
            }
            
        }else{

            for(var x = 0; x<60; x=x+add){
                if (x < 10){
                    document.FlexConfigForm.CBDEndMi.options[document.FlexConfigForm.CBDEndMi.options.length] = new Option('0'+x,'0'+x,false,false);
                }else{
                    document.FlexConfigForm.CBDEndMi.options[document.FlexConfigForm.CBDEndMi.options.length] = new Option(x,x,false,false);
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

            //document.FlexConfigForm.ReportType.value = "<%= getReportType.toString() %>";
            
            /*if (form.datebox1.value == "" || form.datebox1.value == "dd/mm/yyyy")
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
            }*/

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
        document.FlexConfigForm.datebox1.value = "";
        document.FlexConfigForm.datebox2.value = "";
    }
    
    function getDaysInfo(){
        
        var newDays = [];
        
        if (document.FlexConfigForm.SelMonday.checked == false){
            newDays.push(1);
        }
        
        if (document.FlexConfigForm.SelTuesday.checked == false){
            newDays.push(2);
        }
        
        if (document.FlexConfigForm.SelWednesday.checked == false){
            newDays.push(3);
        }
        
        if (document.FlexConfigForm.SelThursday.checked == false){
            newDays.push(4);
        }
        
        if (document.FlexConfigForm.SelFriday.checked == false){
            newDays.push(5);
        }
        
        if (document.FlexConfigForm.SelSaturday.checked == false){
            newDays.push(6);
        }
        
        if (document.FlexConfigForm.SelSunday.checked == false){
            newDays.push(0);
        }
        
        return newDays;
    }


    /* utility functions */
    function nationalDays(date) {
        
            if(document.FlexConfigForm.SelPubDay.checked == false){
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
    
function reloadForm(SelRoad,datebox1,datebox2,CBDStartHr,CBDStartMi,CBDEndHr,CBDEndMi,AreaType,ReportSelected){
            var inv; var invtype;
            var mon;var tue;var wed;var thu;var fri;var sat;var sun;var pub;
            var lane;var fus15; var fus85; var fusavg;var ir;

            if (document.FlexConfigForm.SelInterval[0].checked==true)
                    inv="5";
            else if (document.FlexConfigForm.SelInterval[1].checked==true)
                    inv="15"; 	
            else if (document.FlexConfigForm.SelInterval[2].checked==true) 
                    inv="30"; 	
            else  
                    inv="60";	

            if (document.FlexConfigForm.SelIntervalType[0].checked==true)
                    invtype="1";
            else if (document.FlexConfigForm.SelIntervalType[1].checked==true)
                    invtype="2"; 		

            if (document.FlexConfigForm.SelMonday.checked==true)  
                    mon="1";
            else 
                    mon="0";
            if (document.FlexConfigForm.SelTuesday.checked==true)  
                    tue="1";
            else 
                    tue="0";
            if (document.FlexConfigForm.SelWednesday.checked==true)  
                    wed="1";
            else 
                    wed="0";
            if (document.FlexConfigForm.SelThursday.checked==true)  
                    thu="1";
            else 
                    thu="0";
            if (document.FlexConfigForm.SelFriday.checked==true)  
                    fri="1";
            else 
                    fri="0";
            if (document.FlexConfigForm.SelSaturday.checked==true)  
                    sat="1";
            else 
                    sat="0";
            if (document.FlexConfigForm.SelSunday.checked==true)  
                    sun="1";
            else 
                    sun="0";
            if (document.FlexConfigForm.SelPubDay.checked==true)  
                    pub="1";
            else 
                    pub="0";

            if (document.FlexConfigForm.SelFusion15.checked==true)  
                    fus15="15";
            else 
                    fus15="";
            if (document.FlexConfigForm.SelFusion85.checked==true)  
                    fus85="85";
            else 
                    fus85="";
            if (document.FlexConfigForm.SelFusionAVG.checked==true)  
                    fusavg="AVG";
            else 
                    fusavg="";

            if (document.FlexConfigForm.SelRepType[0].checked==true)
                    lane="ALL";
            else   
                    lane="ONE"; 

            if (document.FlexConfigForm.SelIncident.checked==true)  
                    ir="1";
            else 
                    ir="";				

        document.location = "<%=TrafficManagementDir%>TM513_FlexConfig.jsp<%= paramStr %>&SelRoad="+SelRoad+"&datebox1="+datebox1+"&datebox2="+datebox2+"&CBDStartHr="+CBDStartHr+"&CBDStartMi="+CBDStartMi+"&CBDEndHr="+CBDEndHr+"&CBDEndMi="+CBDEndMi+"&SelInterval="+inv+"&SelMonday="+mon+"&SelTuesday="+tue+"&SelWednesday="+wed+"&SelThursday="+thu+"&SelFriday="+fri+"&SelSaturday="+sat+"&SelSunday="+sun+"&SelPubDay="+pub+"&SelFusion15="+fus15+"&SelFusion85="+fus85+"&SelFusionAVG="+fusavg+"&SelRepType="+lane+"&SelIncident="+ir+"&SelIntervalType="+invtype+"&AreaType="+AreaType+"&ReportSelected="+ReportSelected;
    } 
    
    function assignRoadValue(){
        if ("<%=getSelRoad%>" == ""){}else{
        document.FlexConfigForm.SelRoad.value = "<%=getSelRoad%>";}
    }
    </script>
    
    <body>
        
        <div align="center">

            <div align="center" style="width: 1024px;">
                
            <br><p><b><font color="#000000" size="3" face="Arial">
                    <%= setAreaType.toString() %> <%= setTypes.toString() %> Report
                    </font></b></p><br>
            <table>
                <tr>
                    <td align="left">
                    <ol>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select a detection camera ID from the drop down list</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Select a date, time, day, interval</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Choose to include public holiday/incident records</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Choose report type and fusion method</li></font>
                        <font face="Bookman Old Style" size="2" color="#000000"><li>Click "Submit" button to generate report.</li></font>
                    </ol>
                    </td>
                </tr>
            </table>
            <br>

            <form name="FlexConfigForm" method="POST" action="RepGenTrafficManagement.jsp?Sel=17" target="_self">
                
            <input type="hidden" name="AreaType" value="<%= getAreaType.toString() %>">
            <input type="hidden" name="ReportType" value="<%= getReportType.toString() %>">
                
            <table border="1" cellpadding="0" cellspacing="0" width="80%" style="border-style:1px ridge #2e4057"> 
                
            
            <% if(getAreaType.toString().equals("EA")){ %>
              <tr>      
                <td width="100%" height="30" colspan="2" valign="middle" align="center"> <b>
                <font face="Bookman Old Style" size="2" color="#2e4057">Select Road &nbsp; </font></b>        
                <select size="1" width="40%" name="SelRoad" onchange="javascript:reloadForm(SelRoad.value,datebox1.value,datebox2.value,CBDStartHr.value,CBDStartMi.value,CBDEndHr.value,CBDEndMi.value,AreaType.value,ReportType.value);">        
                <%		
                                String vcode="";
                                String str2="";int lncnt=0;
                                str2 = "select distinct case when instr(a.location_description,',') < 2 then a.location_description ";
                                str2 = str2 + "else substr(a.location_description,0,(instr(a.location_description,',')-1))||')' end as loc  ";
                                str2 = str2 + "from eac_equipment a, GIS_EA_FELS_ATTR b where a.eqpt_code = b.eqt_id ";
                                str2 = str2 + "and b.eqt_type = 'det' and a.location_description is not null order by 1";

                                MYdboBean.setSQLQuery(str2);
                                try{
                                        MYdboBean.makeConnection();												// connect
                                        if(MYdboBean.checkStatement()){											// create stmt
                                                if(MYdboBean.RunQuery()){											// exe. query, get rs
                                                        while(MYdboBean.getNextRec()){									// while get net rec
                                                                vcode = MYdboBean.getStrColumn("loc");								
                                                                if(lncnt==0){p_setroad = vcode; lncnt=lncnt+1;}	
                                                                %>
                                                                <option value="<%=vcode%>"><%=vcode%></option>
                                                                <%	
                                                        }					
                                                }
                                        }				
                                }catch(Exception e){
                                        MYdboBean.takeDown();
                                        %>
                                                <script>popMsg('Access database error!!')</script>
                                        <%
                                }
                                MYdboBean.takeDown();					
                        %>             
            </select> </td>
            </tr>  
            
            <%}%>    
                
            <script>assignRoadValue()</script>
                
            <tr>
                <td width="100%" height="30" colspan="2" align="center" valign="middle" align="center">
                    <b><font face="Bookman Old Style" size="2" color="#2e4057">Equipment ID </font> &nbsp;</b>
                <select size="1" name="SelCamID">

                            <%	
                                    String eqtid="", loc="", sql="", locDesc = "";
                                    
                                    if(getAreaType.toString().equals("EA")){
                                        if(p_setroad==null){p_setroad="";}
                                        locDesc= (request.getParameter("SelRoad") != null) ? request.getParameter("SelRoad") : p_setroad;
                                        sql = "SELECT a.EQT_ID, b.location_description LOC_DESC from GIS_EA_FELS_ATTR a, eac_equipment b where a.eqt_id = b.eqpt_code and  ";
                                        sql = sql + " a.eqt_type= 'det' and b.location_description like '%" + ((locDesc.trim().length()>0)?locDesc.substring(1,locDesc.length()-1):"@@@@@@@@@@")+ "%' order by a.eqt_id"; 
                                    }else{
                                        sql="SELECT distinct A.EQUIP_ID EQT_ID,B.LOC_DESC  FROM TM_ST_EQUIP_CONFIG A, ";
                                        sql=sql+"(select eqt_id, loc_desc from gis_st_camera where eqt_id LIKE 'DET_01%') B  ";
                                        sql=sql+" WHERE A.EQUIP_ID = B.EQT_ID AND A.DATA_COLLECTION=1 order by A.EQUIP_ID "; 
                                    }
                                    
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
                <td width="100%" colspan="2" height="30" align="center" >
                    <font face="Bookman Old Style" size="2" color="#2e4057"><b>Measure Type</b>&nbsp;
                    <input type="radio" value="1" name="SelIntervalType" checked>1 mins&nbsp;
                    <% if(getAreaType.toString().equals("EA")){ %>
                        <input type="radio" value="2" name="SelIntervalType" >5 mins&nbsp;</font>
                    <% }else{ %>
                        <input type="radio" value="5" name="SelIntervalType" >5 mins&nbsp;</font>
                    <% } %>
                    
                </td>
            </tr>
            <tr>
                <td width="40%" height="30" align="center" >
                    <b> <font face="Bookman Old Style" size="2" color="#2e4057">From </font> &nbsp;</b>
                    <input type="text" name="datebox1" id="startdate" size="10" maxlength="10" value="dd/mm/yyyy">
                    
                            &nbsp;&nbsp;&nbsp;&nbsp;
                    <b> <font face="Bookman Old Style" size="2" color="#2e4057">To </font> &nbsp;</b>
                    <input type="text" name="datebox2" id="enddate" size="10" maxlength="10" value="dd/mm/yyyy">
                  
                </td>
                <td width="60%" height="30" >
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
                    <td width="100%" colspan="2" align="center" height="30">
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
                <td align="center" height="30" colspan="2">
                    <font face="Bookman Old Style" size="2" color="#2e4057"><b>Interval&nbsp;</b>
                    <input type="radio" value="5" onclick="setOptNewInterval(true)" name="SelInterval" checked>5 mins&nbsp;
                    <input type="radio" value="15" onclick="setOptNewInterval(true)" name="SelInterval" >15 mins&nbsp;
                    <input type="radio" value="30" onclick="setOptNewInterval(true)" name="SelInterval" >30 mins&nbsp;
                <input type="radio" value="60" onclick="setOptNewInterval(true)" name="SelInterval">1 hour</font></td> 
            </tr>
            <tr>
                <% if(!getReportType.toString().equals("Count")){ %>
                    <td align="center" height="30" colspan="2">
                        <font face="Bookman Old Style" size="2" color="#2e4057"><b>Fusion&nbsp;</b>
                        <input type="checkbox" value="15" name="SelFusion15" >15th Percentile&nbsp;
                        <input type="checkbox" value="85" name="SelFusion85" >85th Percentile&nbsp;
                        <input type="checkbox" value="AVG" name="SelFusionAVG" checked>Average
                        </font>
                    </td>	
                <%}else{ %>
                    <td align="center" height="30" colspan="2">
                        <font face="Bookman Old Style" size="2" color="#2e4057"><b>Types&nbsp;</b>
                        <input type="radio" value="G" name="SelVehType" checked>General Vehicles&nbsp;
                        <input type="radio" value="C" name="SelVehType" >Classified Vehicles
                        <input type="hidden" value="15" name="SelFusion15">
                        <input type="hidden" value="85" name="SelFusion85" >
                        <input type="hidden" value="AVG" name="SelFusionAVG">
                        </font>
                    </td>
                <%}%>
            </tr>

            <tr>
                <td width="40%" align="center" height="30">
                    <font face="Bookman Old Style" size="2" color="#2e4057"><b>Lane Type&nbsp;</b>
                    <input type="radio" value="ALL" name="SelRepType" checked>Carriage Way&nbsp;
                    <input type="radio" value="ONE" name="SelRepType" >Lane by lane
                    </font></td>

                <td width="60%" align="center" height="30">
                    <font face="Bookman Old Style" size="2" color="#2e4057"><b>Show&nbsp;</b>
                <input type="checkbox" name="SelIncident" value="1">Incident records      
                </font></td>  

            </tr>
            
            </table>
		<% if(!getAreaType.toString().equals("SGT")){ %>
                    <p align="center">
                        <input type="button" id="jButton" value="Submit" name="B1" onClick="javascript: return validateForm(FlexConfigForm);">
                    </p>
		<% } %>
            </form>

            <% if(getAreaType.toString().equals("WVT")){ %>
                <table><tr><td>&nbsp;</td></tr><tr><td>&nbsp;</td></tr>
                    <tr>
                        <td align="left"><font face="Bookman Old Style" size="2" color="#2e4057"><b>* Note: Location of MAC, MCN and MCS</b></font>
                            <ul>
                                <font face="Bookman Old Style" size="2" color="#000000" style="list-style: none;"><li>MAC - From Macpherson Rd to Bendemeer Rd</li></font>
                                <font face="Bookman Old Style" size="2" color="#000000" style="list-style: none;"><li>MCS - From Upper Serangoon Rd to Bendemeer Rd</li></font>
                                <font face="Bookman Old Style" size="2" color="#000000" style="list-style: none;"><li>MCN - From Serangoon Rd to Upper Serangoon Rd </li></font>
                            </ul>
                        </td>
                    </tr>
                </table>
            <% } %>

            </div>
            
        </div>
            
    </body>
    
</html>
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                