
<%@ include file="../../websession.jsp"%>

<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
        <meta name="GENERATOR" content="Microsoft FrontPage 4.0">
        <meta name="ProgId" content="FrontPage.Editor.Document">
        <title>Traffic Management - Traffic Restricted Zone Report </title>
        <link type="text/css" href="../../css/jspPages.css" rel="Stylesheet"/>
        <%@ include file = "../../webspecifics.jsp"%>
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
String redstr= TrafficManagementDir;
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
function validateForm(form,button)
{
        var splitDt1 = null;
        var splitOtherDt1 = null;
        var getSetDate = null;
        var getSetOtherDate = null;        
        var getNewDate = new Date();
        
        if (validateDate(form.datebox1, "Month 1 Start Date") == false){
            return false;
        }
        
        if (validateDate(form.datebox2, "Month 1 End Date") == false){
            return false;
        }

        if (validateDate(form.datebox3, "Month 2 Start Date") == false){
            return false;
        }
        
        if (validateDate(form.datebox4, "Month 2 End Date") == false){
            return false;
        }

	if(form.datebox1.value == form.datebox3.value){
		alert("Start Month 1 and Start Month 2 should not be the same");
		return false;
	}

	if(form.datebox2.value == form.datebox4.value){
		alert("End Month 1 and Start Month 2 should not be the same");
		return false;
	}

	if (form.CBDStartHr.value=="00" && form.CBDStartMi.value=="00" && form.CBDEndHr.value=="00" && form.CBDEndMi.value=="00")
	{
		alert("Time error: Please select a time range");
		return false;	
	}
	
		disableButtonForDownload(button);
        splitDt1 = form.datebox1.value.split("/");

	 splitOtherDt1 = form.datebox3.value.split("/");

        getSetDate = new Date(splitDt1[2], (splitDt1[1]-1), splitDt1[0]);

	 getSetOtherDate = new Date(splitOtherDt1 [2], (splitOtherDt1 [1]-1), splitOtherDt1 [0]);

	 if (getSetDate > getSetOtherDate) {
	        document.TrfCondInCBDCfgFrm.SetKey.value = setKeyDB(getNewDate, getSetOtherDate);	
	 }else{
	        document.TrfCondInCBDCfgFrm.SetKey.value = setKeyDB(getNewDate, getSetDate);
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
    
</script>

<body>

    <div align="center">

        <div align="center" style="width: 1024px;">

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
                    <font face="Bookman Old Style" size="2" color="#000000"><li>Click "Submit" button to generate report.</li></font>
                </ol>
                </td>
            </tr>
        </table>
        <br>
   <form name="TrfCondInCBDCfgFrm" method="POST" action="<%=TrafficManagementDir%>RepGenTrafficManagement.jsp?Sel=4" target="_self">
  <table border="1" width="80%" style="border-style:1px ridge GRAY" cellspacing="0" cellpadding="0" height="30"> 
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
      name="datebox1" id="jDatepicker" size="10" maxlength="10" value="dd/mm/yyyy">
        &nbsp;&nbsp;
        <font face="Bookman Old Style" size="2" color="#2e4057"><b>End Date:</b></font><input type="text"
      name="datebox2" id="jDatepicker2" size="10" maxlength="10" value="dd/mm/yyyy">
	  
      </td>
	  <td width="50%" height="30"><p align="center">
	  <font face="Bookman Old Style" size="2" color="red"><b>--- Month 2 ---
       </b></font><br>
        <font face="Bookman Old Style" size="2" color="#2e4057"><b>Start Date:</b></font>  <input type="text"
      name="datebox3" id="jDatepicker3" size="10" maxlength="10" value="dd/mm/yyyy">
	  &nbsp;&nbsp;
        <font face="Bookman Old Style" size="2" color="#2e4057"><b>End Date:</b></font>  <input type="text"
      name="datebox4" id="jDatepicker4" size="10" maxlength="10" value="dd/mm/yyyy">
	  </td>
    </tr>
    <tr>
      <td width="100%" colspan="2" height="30">
        <p align="center"><b><font face="Bookman Old Style" size="2" color="#2e4057">Time:&nbsp;&nbsp;&nbsp;
        Start&nbsp;<select size="1" name="CBDStartHr" onchange="setFromStartTime(document.TrfCondInCBDCfgFrm.CBDStartHr,document.TrfCondInCBDCfgFrm.CBDStartMi,document.TrfCondInCBDCfgFrm.CBDEndHr,document.TrfCondInCBDCfgFrm.CBDEndMi,document.TrfCondInCBDCfgFrm.SelInterval);">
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
      </select>&nbsp;Hr&nbsp;<select size="1" name="CBDStartMi" onchange="setFromStartTime(document.TrfCondInCBDCfgFrm.CBDStartHr,document.TrfCondInCBDCfgFrm.CBDStartMi,document.TrfCondInCBDCfgFrm.CBDEndHr,document.TrfCondInCBDCfgFrm.CBDEndMi,document.TrfCondInCBDCfgFrm.SelInterval);">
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
      End&nbsp;<select size="1" name="CBDEndHr" onchange="loadCmbBxHr(document.TrfCondInCBDCfgFrm.CBDStartHr,document.TrfCondInCBDCfgFrm.CBDStartMi,document.TrfCondInCBDCfgFrm.CBDEndHr,document.TrfCondInCBDCfgFrm.CBDEndMi,document.TrfCondInCBDCfgFrm.SelInterval);">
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
      <td width="100%" colspan="2" align="center" height="30">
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
      <td width="100%" colspan="2" align="center" height="30">
            <font face="Bookman Old Style" size="2" color="#2e4057"><b>Interval&nbsp;</b>
            <input type="radio" value="15" onclick="setFromRadioButton(document.TrfCondInCBDCfgFrm.CBDStartHr,document.TrfCondInCBDCfgFrm.CBDStartMi,document.TrfCondInCBDCfgFrm.CBDEndHr,document.TrfCondInCBDCfgFrm.CBDEndMi,document.TrfCondInCBDCfgFrm.SelInterval);" name="SelInterval" checked>15 mins&nbsp;
            <input type="radio" value="30" onclick="setFromRadioButton(document.TrfCondInCBDCfgFrm.CBDStartHr,document.TrfCondInCBDCfgFrm.CBDStartMi,document.TrfCondInCBDCfgFrm.CBDEndHr,document.TrfCondInCBDCfgFrm.CBDEndMi,document.TrfCondInCBDCfgFrm.SelInterval);" name="SelInterval" >30 mins&nbsp;
            <input type="radio" value="60" onclick="setFromRadioButton(document.TrfCondInCBDCfgFrm.CBDStartHr,document.TrfCondInCBDCfgFrm.CBDStartMi,document.TrfCondInCBDCfgFrm.CBDEndHr,document.TrfCondInCBDCfgFrm.CBDEndMi,document.TrfCondInCBDCfgFrm.SelInterval);" name="SelInterval">1 hour
            </font>
      </td>
    </tr>
  </table>
      
    <p align="center">
        <input type="button" value="Submit" id="jButton" tabindex="3" name="B1" onClick="javascript: return validateForm(TrfCondInCBDCfgFrm,this.id);">
        <input type="button" value="Return" id="jButton4" tabindex="3" name="B1" onClick="javascript:history.back()">
    </p>
  <input type="hidden" name="SetKey" value="">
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
  <input type="hidden" name="token" value="">
  </form>
</div>
</div>
</body>

</html>

                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              