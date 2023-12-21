
<%@ include file="websession.jsp"%>

<%
   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "TM-002", rptType, true))
      return;
%>
<%	
	String p_selsrc="";
	String p_firstload="";
	String p_datebox1="";
	String p_datebox2="";
        String p_SelMonday="";  
        String p_SelTuesday="";  	
	String p_SelWednesday="";  	
	String p_SelThursday="";  
	String p_SelFriday="";  
	String p_SelSaturday="";  
	String p_SelSunday="";  
	String p_SelPubDay="";  
	String p_SelInterval="";  
	//String p_SelConfigFile="";  
	String p_CBDStartHr="";  	
	String p_CBDStartMi=""; 
	String p_CBDEndHr=""; 
	String p_CBDEndMi=""; 
	String p_ConfigFile="";		        		
	p_selsrc=request.getParameter("SelDataSource1");
	p_datebox1=request.getParameter("datebox1");
	p_datebox2=request.getParameter("datebox2");
	//p_SelConfigFile=request.getParameter("SelConfigFile");
	p_SelMonday=request.getParameter("SelMonday");
	p_SelTuesday=request.getParameter("SelTuesday");
	p_SelWednesday=request.getParameter("SelWednesday");
	p_SelThursday=request.getParameter("SelThursday");
	p_SelFriday=request.getParameter("SelFriday");
	p_SelSaturday=request.getParameter("SelSaturday");
	p_SelSunday=request.getParameter("SelSunday");
	p_SelPubDay=request.getParameter("SelPubDay");
	p_SelInterval=request.getParameter("SelInterval");
	
	p_CBDStartHr=request.getParameter("CBDStartHr");
	p_CBDStartMi=request.getParameter("CBDStartMi");
	p_CBDEndHr=request.getParameter("CBDEndHr");
	p_CBDEndMi=request.getParameter("CBDEndMi");
	p_firstload=request.getParameter("firstload");
	p_ConfigFile=request.getParameter("configfile");

	if (p_selsrc==null)
		p_selsrc="EMAS";	
	if (p_datebox1==null)
		p_datebox1="dd/mm/yyyy";	
	if (p_datebox2==null)
		p_datebox2="dd/mm/yyyy";			
%>
<html>  
    
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <title>Traffic Management - LOS Major Expressway Report </title>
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
    
<script language="javascript">
function setOptNewInterval(clickedRadioBtn){
        checkStartHour(clickedRadioBtn);
        checkEndHour(clickedRadioBtn);
    }

    function getRadioValue(clickedRadioBtn){
        
        if(document.ERPLOSCfgFrm.SelInterval[2].checked!=true && clickedRadioBtn){
            document.ERPLOSCfgFrm.CBDEndHr.options.length = 0;
            for(var x = 0; x<25; x++){
                if (x < 10){
                    document.ERPLOSCfgFrm.CBDEndHr.options[document.ERPLOSCfgFrm.CBDEndHr.options.length] = new Option('0'+x,'0'+x,false,false);
                }else{
                    document.ERPLOSCfgFrm.CBDEndHr.options[document.ERPLOSCfgFrm.CBDEndHr.options.length] = new Option(x,x,false,false);
                }
            }
        }
        
        if(document.ERPLOSCfgFrm.SelInterval[0].checked==true){
            return 15;
        }else if(document.ERPLOSCfgFrm.SelInterval[1].checked==true){
            return 30;
        }else if(document.ERPLOSCfgFrm.SelInterval[2].checked==true){
            return 60;
        }
    }

    function checkStartHour(clickedRadioBtn){

        var add = getRadioValue(clickedRadioBtn);

        document.ERPLOSCfgFrm.CBDStartMi.options.length = 0;
        var x = 0;
        for(x = 0; x<60; x=x+add){
            if (x < 10){
                document.ERPLOSCfgFrm.CBDStartMi.options[document.ERPLOSCfgFrm.CBDStartMi.options.length] = new Option('0'+x,'0'+x,false,false);
            }else{
                document.ERPLOSCfgFrm.CBDStartMi.options[document.ERPLOSCfgFrm.CBDStartMi.options.length] = new Option(x,x,false,false);
            }
        }
    }

    function checkEndHour(clickedRadioBtn){

        var add = getRadioValue(clickedRadioBtn);

        document.ERPLOSCfgFrm.CBDEndMi.options.length = 0;
        
        if(document.ERPLOSCfgFrm.CBDEndHr.value == 24){
            
            document.ERPLOSCfgFrm.CBDEndMi.options.value = 0;
            document.ERPLOSCfgFrm.CBDEndMi.value = '00';
            document.ERPLOSCfgFrm.CBDEndMi.options[document.ERPLOSCfgFrm.CBDEndMi.options.length] = new Option('00','00',false,false);
            
        }else if(getRadioValue() == 60 && clickedRadioBtn){

            document.ERPLOSCfgFrm.CBDEndMi.options[document.ERPLOSCfgFrm.CBDEndMi.options.length] = new Option('00','00',false,false);
            
            document.ERPLOSCfgFrm.CBDEndHr.options.length = 0;
            for(var x = 1; x<25; x++){
                if (x < 10){
                    document.ERPLOSCfgFrm.CBDEndHr.options[document.ERPLOSCfgFrm.CBDEndHr.options.length] = new Option('0'+x,'0'+x,false,false);
                }else{
                    document.ERPLOSCfgFrm.CBDEndHr.options[document.ERPLOSCfgFrm.CBDEndHr.options.length] = new Option(x,x,false,false);
                }
            }
            
        }else if(document.ERPLOSCfgFrm.CBDEndHr.value == 00){

            for(var x = add; x<60; x=x+add){
                if (x < 10){
                    document.ERPLOSCfgFrm.CBDEndMi.options[document.ERPLOSCfgFrm.CBDEndMi.options.length] = new Option('0'+x,'0'+x,false,false);
                }else{
                    document.ERPLOSCfgFrm.CBDEndMi.options[document.ERPLOSCfgFrm.CBDEndMi.options.length] = new Option(x,x,false,false);
                }
            }
            
        }else{

            for(var x = 0; x<60; x=x+add){
                if (x < 10){
                    document.ERPLOSCfgFrm.CBDEndMi.options[document.ERPLOSCfgFrm.CBDEndMi.options.length] = new Option('0'+x,'0'+x,false,false);
                }else{
                    document.ERPLOSCfgFrm.CBDEndMi.options[document.ERPLOSCfgFrm.CBDEndMi.options.length] = new Option(x,x,false,false);
                }
            }
                        
        }
    }

function popDisable(){
	alert('Please use the date icon to select a date');
	//document.location = "<%=STATweb%>TM505_LOSMajorExpCfg.jsp";
}

function loadExpressway(SelDataSource1,datebox1,datebox2,CBDStartHr,CBDStartMi,CBDEndHr,CBDEndMi,firstload,configfile)
{
	var parstr;
	var inv; 
	var mon;var tue;var wed;var thu;var fri;var sat;var sun;var pub;
	 if (document.ERPLOSCfgFrm.SelInterval[0].checked==true) 
		inv="15";
	 else if (document.ERPLOSCfgFrm.SelInterval[1].checked==true) 
		inv="30"; 	
	 else 
		inv="60"; 		
		
	 if (document.ERPLOSCfgFrm.SelMonday.checked==true)  
		mon="1";
	 else 
		mon="0";
	 if (document.ERPLOSCfgFrm.SelTuesday.checked==true)  
		tue="1";
	 else 
		tue="0";
	if (document.ERPLOSCfgFrm.SelWednesday.checked==true)  
		wed="1";
	 else 
		wed="0";
	if (document.ERPLOSCfgFrm.SelThursday.checked==true)  
		thu="1";
	 else 
		thu="0";
	if (document.ERPLOSCfgFrm.SelFriday.checked==true)  
		fri="1";
	 else 
		fri="0";
	if (document.ERPLOSCfgFrm.SelSaturday.checked==true)  
		sat="1";
	 else 
		sat="0";
	if (document.ERPLOSCfgFrm.SelSunday.checked==true)  
		sun="1";
	 else 
		sun="0";
	if (document.ERPLOSCfgFrm.SelPubDay.checked==true)  
		pub="1";
	 else 
		pub="0";
			
	parstr = "&datebox1="+datebox1+"&datebox2="+datebox2+"&SelMonday="+mon+"&SelTuesday="+tue+"&SelWednesday="+wed;
	parstr = parstr+"&SelThursday="+thu+"&SelFriday="+fri+"&SelSaturday="+sat+"&SelSunday="+sun+"&SelPubDay="+pub;
	parstr = parstr+"&SelInterval="+inv+"&firstload="+firstload+"&configfile="+configfile;
	parstr = parstr+"&CBDStartHr="+CBDStartHr+"&CBDStartMi="+CBDStartMi+"&CBDEndHr="+CBDEndHr+"&CBDEndMi="+CBDEndMi;
	document.location = "TM505_LOSMajorExpCfg.jsp?SelDataSource1="+SelDataSource1+parstr+'&rptType=<%=rptType%>';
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

function assignValue()
{
	var stload = document.ERPLOSCfgFrm.firstload.value;
	
	 document.ERPLOSCfgFrm.SelDataSource1.value="<%=p_selsrc%>";
	 document.ERPLOSCfgFrm.datebox1.value="<%=p_datebox1%>";
	 document.ERPLOSCfgFrm.datebox2.value="<%=p_datebox2%>";
	 
	 /*if ("<%=p_SelInterval%>"=="15")    
		document.ERPLOSCfgFrm.SelInterval[0].checked=true; 
	 else if ("<%=p_SelInterval%>"=="30") 
		document.ERPLOSCfgFrm.SelInterval[1].checked=true;  
	 else 
		document.ERPLOSCfgFrm.SelInterval[2].checked=true; */
		
	 if ("<%=p_SelMonday%>"=="1" || stload=="1") 
		document.ERPLOSCfgFrm.SelMonday.checked=true;
	 else 
		document.ERPLOSCfgFrm.SelMonday.checked=false;
	 if ("<%=p_SelTuesday%>"=="1" || stload=="1") 
		document.ERPLOSCfgFrm.SelTuesday.checked=true;
	 else 
		document.ERPLOSCfgFrm.SelTuesday.checked=false;
	 if ("<%=p_SelWednesday%>"=="1" || stload=="1") 
		document.ERPLOSCfgFrm.SelWednesday.checked=true;
	 else 
		document.ERPLOSCfgFrm.SelWednesday.checked=false;
	 if ("<%=p_SelThursday%>"=="1" || stload=="1") 
		document.ERPLOSCfgFrm.SelThursday.checked=true;
	 else 
		document.ERPLOSCfgFrm.SelThursday.checked=false;
	 if ("<%=p_SelFriday%>"=="1" || stload=="1") 
		document.ERPLOSCfgFrm.SelFriday.checked=true;
	 else 
		document.ERPLOSCfgFrm.SelFriday.checked=false;
	 if ("<%=p_SelSaturday%>"=="1") 
		document.ERPLOSCfgFrm.SelSaturday.checked=true;
	 else 
		document.ERPLOSCfgFrm.SelSaturday.checked=false;
	 if ("<%=p_SelSunday%>"=="1") 
		document.ERPLOSCfgFrm.SelSunday.checked=true;
	 else 
		document.ERPLOSCfgFrm.SelSunday.checked=false;
	 if ("<%=p_SelPubDay%>"=="1") 
		document.ERPLOSCfgFrm.SelPubDay.checked=true;
	 else 
		document.ERPLOSCfgFrm.SelPubDay.checked=false;			

	 <% if (p_CBDStartHr != null) { %>
	   document.ERPLOSCfgFrm.CBDStartHr.value="<%=p_CBDStartHr%>";
	 <% } %>
	 <% if (p_CBDStartMi != null) { %>
	   document.ERPLOSCfgFrm.CBDStartMi.value="<%=p_CBDStartMi%>";
	 <% } %>
	 <% if (p_CBDEndHr != null) { %>
	   document.ERPLOSCfgFrm.CBDEndHr.value="<%=p_CBDEndHr%>";
	 <% } %>
	 <% if (p_CBDEndMi != null) { %>
	   document.ERPLOSCfgFrm.CBDEndMi.value="<%=p_CBDEndMi%>";
	 <% } %>
 
}

    /* create an array of days which need to be disabled */
    var disabledDays = ["2-21-2012","2-24-2012","2-27-2012","2-28-2012","3-3-2012","3-17-2012","4-2-2012","4-3-2012","4-4-2012","4-5-2012"];
    var jspHoliday = [<%= strAllHolidays.toString() %>];
    
    function clearDateBox(){
        document.ERPLOSCfgFrm.datebox1.value = "";
        document.ERPLOSCfgFrm.datebox2.value = "";
    }
    
    function getDaysInfo(){
        
        var newDays = [];
        
        if (document.ERPLOSCfgFrm.SelMonday.checked == false){
            newDays.push(1);
        }
        
        if (document.ERPLOSCfgFrm.SelTuesday.checked == false){
            newDays.push(2);
        }
        
        if (document.ERPLOSCfgFrm.SelWednesday.checked == false){
            newDays.push(3);
        }
        
        if (document.ERPLOSCfgFrm.SelThursday.checked == false){
            newDays.push(4);
        }
        
        if (document.ERPLOSCfgFrm.SelFriday.checked == false){
            newDays.push(5);
        }
        
        if (document.ERPLOSCfgFrm.SelSaturday.checked == false){
            newDays.push(6);
        }
        
        if (document.ERPLOSCfgFrm.SelSunday.checked == false){
            newDays.push(0);
        }
        
        return newDays;
    }


    /* utility functions */
    function nationalDays(date) {
        
            if(document.ERPLOSCfgFrm.SelPubDay.checked == false){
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

<body>

    <br>
    <div align="center">
        <br>
        <p><b><font color="#000000" size="3" face="Arial">TRAFFIC MANAGEMENT - Level Of Service (LOS) Of Major Expressway</font></b></p>
        <br>
        <table>
            <tr>
                <td align="left">
                <ol>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Select data source, and expressway</li></font>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Select the start and end date of the report to be generated.</li></font>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Select to include Weekday, Saturday, or Sunday</li></font>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Select the Peak Period time range</li></font>
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Click Submit button to confirm.</li></font>
                </ol>
                </td>
            </tr>
        </table>
        <br>
    </div>

<div align="center">
   <form name="ERPLOSCfgFrm" method="POST" action="<%=STATweb%>DispatchTML2.jsp?Sel=5" target="_blank">
  <table border="1" width="75%" style="border-style:1px ridge GRAY"  height="30" cellspacing="0" cellpadding="0" bgcolor="#F2F2F2">
    <tr>
      <td width="100%" align="center" height="30">
	  <!--<font color="#2e4057" size="2" face="Bookman Old Style"><b>Configure File</b>
        </font><select size="1" name="SelConfigFile">
        
		<%	
			MYdboBean.setSQLQuery("SELECT REPORTNAME, VERSION, to_char(UPDATE_DATE, 'DD/MM/YYYY HH24:MI:SS') UPDATE_DATE1 FROM TM_CONFIG_DATA order by VERSION");
			try{
				MYdboBean.makeConnection();												
				if(MYdboBean.checkStatement()){											
					if(MYdboBean.RunQuery()){											
						while(MYdboBean.getNextRec()){									
							if (MYdboBean.getStrColumn("REPORTNAME").equals("LEVEL OF SERVICE(LOS) OF MAJOR EXPRESSWAYS")){		
							%>
								<option value="<%=MYdboBean.getStrColumn("UPDATE_DATE1")%>">Ver <%=MYdboBean.getStrColumn("VERSION")%> - <%=MYdboBean.getStrColumn("UPDATE_DATE1")%></option>
							<%	
									p_ConfigFile=MYdboBean.getStrColumn("UPDATE_DATE1");	}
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
        </select>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;-->
        <font color="#2e4057" size="2" face="Bookman Old Style"><b>Data Source </b></font>
		
		<select size="1" name="SelDataSource1" 
		onchange="javascript:loadExpressway(SelDataSource1.value,datebox1.value,datebox2.value,CBDStartHr.value,CBDStartMi.value,CBDEndHr.value,CBDEndMi.value,'0',configfile.value);">
        <option value="EMAS">EMAS</option>
        <option value="ERP">ERP</option>
        <option value="IT">i-transport</option>
		<option value="TS">Traffic Scan</option>
		<option value="WVT">WVT</option>
		<option value="KPE">KPE</option></select>
		&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
        &nbsp;<font color="#2e4057" size="2" face="Bookman Old Style"><b>Expressway</b></font>
        <select size="1" name="SelExpWay">	
		<% if(p_selsrc.equals("EMAS")){%>
		<option value="AYE">AYE</option>
		<option value="BKE">BKE</option>
		<option value="CTE">CTE</option>
		<option value="ECP">ECP</option>
		<option value="KJE">KJE</option>
		<option value="PIE">PIE</option>
		<option value="SLE">SLE</option>
		<option value="TPE">TPE</option>
		<%} else if(p_selsrc.equals("ERP")||p_selsrc.equals("IT")||p_selsrc.equals("TS")){%>
		<option value="AYE">AYE</option>
		<option value="BKE">BKE</option>
		<option value="CTE">CTE</option>
		<option value="TUN">CTE TUNNEL</option>
		<option value="ECP">ECP</option>
		<option value="FCT">FCT</option>
		<option value="KJE">KJE</option>
		<option value="KPE">KPE</option>
		<option value="PIE">PIE</option>
		<option value="SLE">SLE</option>
		<option value="TPE">TPE</option>
		<option value="WVT">WVT</option>			
		<%} else if(p_selsrc.equals("WVT")){%>
		<option value="WVT">WVT</option>			
		<%} else if(p_selsrc.equals("KPE")){%>
		<option value="KPE">KPE</option>		
		<%}%>
        </select></td>
    </tr>
    <tr>
      <td width="100%" align="center" bgcolor="#F2F2F2" height="30">
        <font color="#2e4057" size="2" face="Bookman Old Style"><b>Start Date: </b></font>
		<input type="text" id="startdate"
      name="datebox1" size="10" maxlength="10" value="dd/mm/yyyy" 
      onchange="diffStartDate(dateStartInMonths(datebox1.value),datebox1.value,datebox2.value, document.ERPLOSCfgFrm.datebox1,'a month')">
	  &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; <font color="#2e4057" size="2" face="Bookman Old Style"><b>End Date: </b></font>
	  <input type="text"
      name="datebox2" id="enddate" size="10" maxlength="10" value="dd/mm/yyyy"
      onchange="diffEndDate(dateEndInMonths(datebox1.value),datebox1.value,datebox2.value, document.ERPLOSCfgFrm.datebox2,'a month')">
          
</td>
    </tr>
    <tr>
      <td width="100%" align="center" bgcolor="#F2F2F2" height="30">
        <b><font color="#2e4057" size="2" face="Bookman Old Style">Peak Period:&nbsp;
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
      </select>&nbsp;Minute&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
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
      <td width="100%" align="center" bgcolor="#F2F2F2" height="30">
	  <font color="#2e4057" size="2" face="Bookman Old Style"><b>Day:</b>&nbsp;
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
      <td width="100%" align="center" bgcolor="#F2F2F2" height="30">
	  <font color="#2e4057" size="2" face="Bookman Old Style"><b>Interval:</b>
	  <input type="radio" value="15" onclick="setOptNewInterval(true)" name="SelInterval" checked>15 mins
          <input type="radio" value="30" onclick="setOptNewInterval(true)" name="SelInterval">30 mins
	  <input type="radio" value="60" onclick="setOptNewInterval(true)" name="SelInterval">60 mins</font></td>
    </tr>

  </table>
      
    <p align="center">
        <input type="button" value="Submit" id="jButton" tabindex="3" name="B1" onClick="javascript: return validateForm(ERPLOSCfgFrm);">
    </p>
    
  <input type="hidden" name="firstload" value="<%=p_firstload%>">
  <input type="hidden" name="configfile" value="<%=p_ConfigFile%>">
  </form>

</div>

<script>assignValue()</script>
</body>

</html>

