
<%@ include file="websession.jsp"%>

<%
   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "TM-001", rptType, true))
      return;
%>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <title>Traffic Management - Traffic Restricted Zone Report </title>
        <link type="text/css" href="css/jspPages.css" rel="Stylesheet"/>
        <%@ include file = "webaddress.jsp"%>
    </head>


<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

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
    

<%
String p_zone1=request.getParameter("txtzone1");
String p_zone2=request.getParameter("txtzone2");
String p_zone3=request.getParameter("txtzone3");
String p_zone4=request.getParameter("txtzone4");
String p_zone5=request.getParameter("txtzone5");
String p_mpshr=request.getParameter("MPStartHr");
String p_mpsmi=request.getParameter("MPStartMi");
String p_mpehr=request.getParameter("MPEndHr");
String p_mpemi=request.getParameter("MPEndMi");
String p_opshr=request.getParameter("OPStartHr");
String p_opsmi=request.getParameter("OPStartMi");
String p_opehr=request.getParameter("OPEndHr");
String p_opemi=request.getParameter("OPEndMi");
String p_epshr=request.getParameter("EPStartHr");
String p_epsmi=request.getParameter("EPStartMi");
String p_epehr=request.getParameter("EPEndHr");
String p_epemi=request.getParameter("EPEndMi");

String src="config";
String redstr= STATweb;
redstr=redstr.concat("TM504_TrfResZoneMain.jsp"+ paramStr+"&src=");
redstr=redstr.concat(src);
redstr=redstr.concat("&mpsh=");
redstr=redstr.concat(p_mpshr);
redstr=redstr.concat("&mpsm=");
redstr=redstr.concat(p_mpsmi);
redstr=redstr.concat("&mpeh=");
redstr=redstr.concat(p_mpehr);
redstr=redstr.concat("&mpem=");
redstr=redstr.concat(p_mpemi);
redstr=redstr.concat("&opsh=");
redstr=redstr.concat(p_opshr);
redstr=redstr.concat("&opsm=");
redstr=redstr.concat(p_opsmi);
redstr=redstr.concat("&opeh=");
redstr=redstr.concat(p_opehr);
redstr=redstr.concat("&opem=");
redstr=redstr.concat(p_opemi);
redstr=redstr.concat("&epsh=");
redstr=redstr.concat(p_epshr);
redstr=redstr.concat("&epsm=");
redstr=redstr.concat(p_epsmi);
redstr=redstr.concat("&epeh=");
redstr=redstr.concat(p_epehr);
redstr=redstr.concat("&epem=");
redstr=redstr.concat(p_epemi);
redstr=redstr.concat("&name1=");
redstr=redstr.concat(p_zone1);	
redstr=redstr.concat("&name2=");
redstr=redstr.concat(p_zone2);	
redstr=redstr.concat("&name3=");
redstr=redstr.concat(p_zone3);	
redstr=redstr.concat("&name4=");
redstr=redstr.concat(p_zone4);	
redstr=redstr.concat("&name5=");
redstr=redstr.concat(p_zone5);
%>

<script language="javascript">
    function setOptNewInterval(clickedRadioBtn){
        checkStartHour(clickedRadioBtn);
        checkEndHour(clickedRadioBtn);
    }

    function getRadioValue(clickedRadioBtn){
        
        if(document.TrfCondInCBDCfgFrm.SelInterval[2].checked!=true && clickedRadioBtn){
            document.TrfCondInCBDCfgFrm.CBDEndHr.options.length = 0;
            for(var x = 0; x<25; x++){
                if (x < 10){
                    document.TrfCondInCBDCfgFrm.CBDEndHr.options[document.TrfCondInCBDCfgFrm.CBDEndHr.options.length] = new Option('0'+x,'0'+x,false,false);
                }else{
                    document.TrfCondInCBDCfgFrm.CBDEndHr.options[document.TrfCondInCBDCfgFrm.CBDEndHr.options.length] = new Option(x,x,false,false);
                }
            }
        }
        
        if(document.TrfCondInCBDCfgFrm.SelInterval[0].checked==true){
            return 15;
        }else if(document.TrfCondInCBDCfgFrm.SelInterval[1].checked==true){
            return 30;
        }else if(document.TrfCondInCBDCfgFrm.SelInterval[2].checked==true){
            return 60;
        }
    }

    function checkStartHour(clickedRadioBtn){

        var add = getRadioValue(clickedRadioBtn);

        document.TrfCondInCBDCfgFrm.CBDStartMi.options.length = 0;
        var x = 0;
        for(x = 0; x<60; x=x+add){
            if (x < 10){
                document.TrfCondInCBDCfgFrm.CBDStartMi.options[document.TrfCondInCBDCfgFrm.CBDStartMi.options.length] = new Option('0'+x,'0'+x,false,false);
            }else{
                document.TrfCondInCBDCfgFrm.CBDStartMi.options[document.TrfCondInCBDCfgFrm.CBDStartMi.options.length] = new Option(x,x,false,false);
            }
        }
    }

    function checkEndHour(clickedRadioBtn){

        var add = getRadioValue(clickedRadioBtn);

        document.TrfCondInCBDCfgFrm.CBDEndMi.options.length = 0;
        
        if(document.TrfCondInCBDCfgFrm.CBDEndHr.value == 24){
            
            document.TrfCondInCBDCfgFrm.CBDEndMi.options.value = 0;
            document.TrfCondInCBDCfgFrm.CBDEndMi.value = '00';
            document.TrfCondInCBDCfgFrm.CBDEndMi.options[document.TrfCondInCBDCfgFrm.CBDEndMi.options.length] = new Option('00','00',false,false);
            
        }else if(getRadioValue() == 60 && clickedRadioBtn){

            document.TrfCondInCBDCfgFrm.CBDEndMi.options[document.TrfCondInCBDCfgFrm.CBDEndMi.options.length] = new Option('00','00',false,false);
            
            document.TrfCondInCBDCfgFrm.CBDEndHr.options.length = 0;
            for(var x = 1; x<25; x++){
                if (x < 10){
                    document.TrfCondInCBDCfgFrm.CBDEndHr.options[document.TrfCondInCBDCfgFrm.CBDEndHr.options.length] = new Option('0'+x,'0'+x,false,false);
                }else{
                    document.TrfCondInCBDCfgFrm.CBDEndHr.options[document.TrfCondInCBDCfgFrm.CBDEndHr.options.length] = new Option(x,x,false,false);
                }
            }
            
        }else if(document.TrfCondInCBDCfgFrm.CBDEndHr.value == 00){

            for(var x = add; x<60; x=x+add){
                if (x < 10){
                    document.TrfCondInCBDCfgFrm.CBDEndMi.options[document.TrfCondInCBDCfgFrm.CBDEndMi.options.length] = new Option('0'+x,'0'+x,false,false);
                }else{
                    document.TrfCondInCBDCfgFrm.CBDEndMi.options[document.TrfCondInCBDCfgFrm.CBDEndMi.options.length] = new Option(x,x,false,false);
                }
            }
            
        }else{

            for(var x = 0; x<60; x=x+add){
                if (x < 10){
                    document.TrfCondInCBDCfgFrm.CBDEndMi.options[document.TrfCondInCBDCfgFrm.CBDEndMi.options.length] = new Option('0'+x,'0'+x,false,false);
                }else{
                    document.TrfCondInCBDCfgFrm.CBDEndMi.options[document.TrfCondInCBDCfgFrm.CBDEndMi.options.length] = new Option(x,x,false,false);
                }
            }
                        
        }
    }

function popMsg(Msg){
	alert(Msg);
	top.document.location = "<%=STATweb%>Template.jsp";
}

function popDisable(){
	alert('Please use the date icon to select a date');
	//document.location = "<%=STATweb%>TM504_TrfResZoneCfg.jsp";
}

function validateDate(input){
	var validformat=/^\d{2}\/\d{2}\/\d{4}$/ 
	var returnval=false;
	var dateval = input;

	if (!validformat.test(dateval))
	   returnval = false;
	else
	{ 
	  //Detailed check for valid date ranges
	  var dayfield=dateval.split("/")[0];
	  var monthfield=dateval.split("/")[1];
	  var yearfield=dateval.split("/")[2];
	  var dayobj = new Date(yearfield, monthfield-1, dayfield)
	  if ((dayobj.getMonth()+1!=monthfield)||(dayobj.getDate()!=dayfield)||(dayobj.getFullYear()!=yearfield))
	     returnval=false;
	   else
	   returnval=true;
	}

	return returnval;
}

function validateForm(form)
{
	if (!validateDate(form.datebox1.value))
	{
		alert("M1 Start date error: Please select a date in dd/mm/yyyy format");
		form.datebox1.focus();
		return false;
	}
	if (!validateDate(form.datebox2.value))
	{
		alert("M1 End date error: Please select a date in dd/mm/yyyy format");
		form.datebox2.focus();
		return false;
	}
	if (!validateDate(form.datebox3.value))
	{
		alert("M2 Start date error: Please select a date in dd/mm/yyyy format");
		form.datebox3.focus();
		return false;
	}
	if (!validateDate(form.datebox4.value))
	{
		alert("M2 End date error: Please select a date in dd/mm/yyyy format");
		form.datebox4.focus();
		return false;
	}
	if (form.CBDStartHr.value=="00" && form.CBDStartMi.value=="00" && form.CBDEndHr.value=="00" && form.CBDEndMi.value=="00")
	{
		alert("Time error: Please select a time range");
		return false;	
	}
	
	form.submit();

	return true;	
}


    /* create an array of days which need to be disabled */
    var disabledDays = ["2-21-2012","2-24-2012","2-27-2012","2-28-2012","3-3-2012","3-17-2012","4-2-2012","4-3-2012","4-4-2012","4-5-2012"];
    var jspHoliday = [<%= strAllHolidays.toString() %>];
    
    function clearDateBox(){
        document.TrfCondInCBDCfgFrm.datebox1.value = "";
        document.TrfCondInCBDCfgFrm.datebox2.value = "";
    }
    
    function getDaysInfo(){
        
        var newDays = [];
        
        if (document.TrfCondInCBDCfgFrm.SelMonday.checked == false){
            newDays.push(1);
        }
        
        if (document.TrfCondInCBDCfgFrm.SelTuesday.checked == false){
            newDays.push(2);
        }
        
        if (document.TrfCondInCBDCfgFrm.SelWednesday.checked == false){
            newDays.push(3);
        }
        
        if (document.TrfCondInCBDCfgFrm.SelThursday.checked == false){
            newDays.push(4);
        }
        
        if (document.TrfCondInCBDCfgFrm.SelFriday.checked == false){
            newDays.push(5);
        }
        
        if (document.TrfCondInCBDCfgFrm.SelSaturday.checked == false){
            newDays.push(6);
        }
        
        if (document.TrfCondInCBDCfgFrm.SelSunday.checked == false){
            newDays.push(0);
        }
        
        return newDays;
    }


    /* utility functions */
    function nationalDays(date) {
        
            if(document.TrfCondInCBDCfgFrm.SelPubDay.checked == false){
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
            jQuery('#month1startdate').datepicker({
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
            jQuery('#month1enddate').datepicker({
                    changeMonth: true,
                    changeYear: true,
                    dateFormat: 'dd/mm/yy',
                    autoSize:true,
                    maxDate: "+1Y",
                    constrainInput: true,
                    beforeShowDay: noWeekendsOrHolidays
            });
    });
        /* create datepicker */
    jQuery(document).ready(function() {
            jQuery('#month2startdate').datepicker({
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
            jQuery('#month2enddate').datepicker({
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

<body>

    <br>
    <div align="center">
        <br>
        <p><b><font color="#000000" size="3" face="Arial">TRAFFIC MANAGEMENT - Traffic Conditions in the Restricted Zone Report</font></b></p>
        <br>
        <table>
            <tr>
                <td align="left">
                <ol>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Select data source.</li></font>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Select start and end date for the month 1 and 2 of the report to be generated.</li></font>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Select Start and End Time</li></font>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Select to include Weekday, Saturday, or Sunday</li></font>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Select the time interval</li></font>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Click Submit button to confirm.</li></font>
                </ol>
                </td>
            </tr>
        </table>
        <br>
    </div>
    
<div align="center">
   <form name="TrfCondInCBDCfgFrm" method="POST" action="<%=STATweb%>DispatchTML2.jsp?Sel=4" target="_self">
  <table border="1" width="80%" style="border-style:1px ridge GRAY" cellspacing="0" cellpadding="0" height="30" bgcolor="#F2F2F2"> 
    <tr>
      <td width="100%" colspan="2" align="center" height="30">
	  <table width="100%"><tr><td width="50%" align="center" height="30">
	  <font size="2" face="Bookman Old Style" color="#2e4057"><b>Data Source</b></font>
	  <select size="1" name="SelDataSource1">
        <option value="ERP">ERP</option>     
        <option value="IT">i-transport</option>
	  </select></td>
	  <td width="50%" align="center" height="30"><font size="2" face="Bookman Old Style" color="#2e4057"><b>ZoneID</b></font>
	  <select size="1" name="SelZone">
	  <%if(p_zone1!=null && !p_zone1.trim().equals("")){ %>
	  <option value="1-<%=p_zone1%>"><%=p_zone1%></option>
	  <%} if(p_zone2!=null && !p_zone2.trim().equals("")){ %>   
	  <option value="2-<%=p_zone2%>"><%=p_zone2%></option>
	  <%} if(p_zone3!=null && !p_zone3.trim().equals("")){ %>
	  <option value="3-<%=p_zone3%>"><%=p_zone3%></option>
	  <%} if(p_zone4!=null && !p_zone4.trim().equals("")){ %>
	  <option value="4-<%=p_zone4%>"><%=p_zone4%></option>
	  <%} if(p_zone5!=null && !p_zone5.trim().equals("")){ %>
	  <option value="5-<%=p_zone5%>"><%=p_zone5%></option>
	  <%}%>
	  </select>
	  </td></tr></table></td>
    </tr>
    <tr>
      <td width="50%" height="30">
        <p align="center"><font face="Bookman Old Style" size="2" color="red"><b>--- Month 1 ---
       </b></font><br>
        <font face="Bookman Old Style" size="2" color="#2e4057"><b>Start Date: </b></font><input type="text"
      name="datebox1" id="month1startdate" size="10" maxlength="10" value="dd/mm/yyyy">
        &nbsp;&nbsp;
        <font face="Bookman Old Style" size="2" color="#2e4057"><b>End Date:</b></font><input type="text"
      name="datebox2" id="month1enddate" size="10" maxlength="10" value="dd/mm/yyyy" 
      onchange="checkSameMonth(datebox1.value,datebox2.value,document.TrfCondInCBDCfgFrm.datebox2)">
	  
      </td>
	  <td width="50%" bgcolor="#F2F2F2" height="30"><p align="center">
	  <font face="Bookman Old Style" size="2" color="red"><b>--- Month 2 ---
       </b></font><br>
        <font face="Bookman Old Style" size="2" color="#2e4057"><b>Start Date:</b></font>  <input type="text"
      name="datebox3" id="month2startdate" size="10" maxlength="10" value="dd/mm/yyyy">
	  &nbsp;&nbsp;
        <font face="Bookman Old Style" size="2" color="#2e4057"><b>End Date:</b></font>  <input type="text"
      name="datebox4" id="month2enddate" size="10" maxlength="10" value="dd/mm/yyyy" 
      onchange="checkSameMonth(datebox3.value,datebox4.value,document.TrfCondInCBDCfgFrm.datebox4)">
	  </td>
    </tr>
    <tr>
      <td width="100%" colspan="2" bgcolor="#F2F2F2" height="30">
        <p align="center"><b><font face="Bookman Old Style" size="2" color="#2e4057">Time:&nbsp;&nbsp;&nbsp;
        Start&nbsp;<select size="1" name="CBDStartHr" onclick="checkStartHour(false)">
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
            for(int i = 0; i<60; i=i+5){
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
      </select>&nbsp;Minute&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
      End&nbsp;<select size="1" name="CBDEndHr" onclick="checkEndHour(false)">
        <% 
            for(int i = 0; i<25; i++){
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
        </select>&nbsp;Hr&nbsp;<select size="1" name="CBDEndMi">
             <% 
                for(int x = 15; x<60; x=x+15){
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
      </select>&nbsp;Minute</font></b>

      </td>
    </tr>
    <tr>
      <td width="100%" colspan="2" align="center" bgcolor="#F2F2F2" height="30">
	  <font face="Bookman Old Style" size="2" color="#2e4057"><b>Day:</b>&nbsp;&nbsp;&nbsp;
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
      <td width="100%" colspan="2" align="center" bgcolor="#F2F2F2" height="30">
	  <font face="Bookman Old Style" size="2" color="#2e4057"><b>Interval:</b>
	  <input type="radio" value="15" onclick="setOptNewInterval(true)" name="SelInterval" checked>15mins
      <input type="radio" value="30" onclick="setOptNewInterval(true)" name="SelInterval">30mins
	  <input type="radio" value="60" onclick="setOptNewInterval(true)" name="SelInterval">60mins</font></td>
    </tr>
  </table>
      
    <p align="center">
        <input type="button" value="Submit" id="jButton" tabindex="3" name="B1" onClick="javascript: return validateForm(TrfCondInCBDCfgFrm);">
        <input type="button" value="Return" id="jButton4" tabindex="3" name="B1" onClick="javascript:history.back()">
    </p>
    
  <input type="hidden" name="mpshr" value="<%=p_mpshr%>">
  <input type="hidden" name="mpsmi" value="<%=p_mpsmi%>">
  <input type="hidden" name="mpehr" value="<%=p_mpehr%>">
  <input type="hidden" name="mpemi" value="<%=p_mpemi%>"> 
  <input type="hidden" name="opshr" value="<%=p_opshr%>">
  <input type="hidden" name="opsmi" value="<%=p_opsmi%>">
  <input type="hidden" name="opehr" value="<%=p_opehr%>">
  <input type="hidden" name="opemi" value="<%=p_opemi%>"> 
  <input type="hidden" name="epshr" value="<%=p_epshr%>">
  <input type="hidden" name="epsmi" value="<%=p_epsmi%>">
  <input type="hidden" name="epehr" value="<%=p_epehr%>">
  <input type="hidden" name="epemi" value="<%=p_epemi%>"> 
  </form>
</div>

</body>

</html>

