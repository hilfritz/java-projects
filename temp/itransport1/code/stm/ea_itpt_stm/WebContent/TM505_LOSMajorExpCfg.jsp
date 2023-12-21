<%@ page language="java" import="java.util.Calendar, 
                                 itransport.stm.constants.basecode.FunctionTypeCode,
                                 itransport.stm.DboBean,
                                 itransport.stm.utils.SessionUtil"%>
<%
   SessionUtil sessionUtil = SessionUtil.getInstance();
   sessionUtil.setHttpResponse(response);
   sessionUtil.setHttpRequest(request);
   if (!sessionUtil.checkValidSession())
     return;

   String rptType = (request.getParameter("rptType") != null) ? request.getParameter("rptType") : "";
   String paramStr = "?rptType="+rptType;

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
	String p_SelConfigFile="";  
	String p_CBDStartHr="";  	
	String p_CBDStartMi=""; 
	String p_CBDEndHr=""; 
	String p_CBDEndMi=""; 
	String p_ConfigFile="";		        		
	p_selsrc=request.getParameter("SelDataSource1");
	p_datebox1=request.getParameter("datebox1");
	p_datebox2=request.getParameter("datebox2");
	p_SelConfigFile=request.getParameter("SelConfigFile");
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
	if (p_SelConfigFile==null)
		p_SelConfigFile="";	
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
<script language="JavaScript" src="DateSelect.js"></script>
<script language="JavaScript" src="DateCfg.js"></script>

<%@ include file = "webaddress.jsp"%>

<script language="javascript">
function popMsg(Msg){
	alert(Msg);
	top.document.location = "<%=STATweb%>Template.jsp";
}

function popDisable(){
	alert('Please use the date icon to select a date');
	//document.location = "<%=STATweb%>TM505_LOSMajorExpCfg.jsp";
}

function loadExpressway(SelDataSource1,datebox1,datebox2,SelConfigFile,CBDStartHr,CBDStartMi,CBDEndHr,CBDEndMi,firstload,configfile)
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
	parstr = parstr+"&SelInterval="+inv+"&SelConfigFile="+SelConfigFile+"&firstload="+firstload+"&configfile="+configfile;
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
	var stconf = document.ERPLOSCfgFrm.configfile.value;
	if ("<%=p_SelConfigFile%>" == ""){
		document.ERPLOSCfgFrm.SelConfigFile.value=stconf;
	 }
	else{
		document.ERPLOSCfgFrm.SelConfigFile.value="<%=p_SelConfigFile%>";
	}
	 document.ERPLOSCfgFrm.SelDataSource1.value="<%=p_selsrc%>";
	 document.ERPLOSCfgFrm.datebox1.value="<%=p_datebox1%>";
	 document.ERPLOSCfgFrm.datebox2.value="<%=p_datebox2%>";
	 
	 if ("<%=p_SelInterval%>"=="15")    
		document.ERPLOSCfgFrm.SelInterval[0].checked=true; 
	 else if ("<%=p_SelInterval%>"=="30") 
		document.ERPLOSCfgFrm.SelInterval[1].checked=true;  
	 else 
		document.ERPLOSCfgFrm.SelInterval[2].checked=true; 
		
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
</script>

</head>

<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

<!--
<body background="images/back.jpg" link="#800080" alink="#800080">
-->
<body bgcolor="#ecf0fe" link="#800080" alink="#800080">
<%	/*String deptId = (String) session.getAttribute("deptId"); 
	if(deptId == null){
		response.sendRedirect(STATweb + "CheckNull.jsp");
	}
	else if(deptId.equals("TM")||deptId.equals("STAT")){*/
%>

<p><b><font color="#000000" size="3" face="Arial">TRAFFIC MANAGEMENT - Level Of Service (LOS) Of
        Major Expressway</font></b></p>
<br>
<ul>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select configuration file, data source,
    and expressway</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select the start and end date of the report to be generated.</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select to include
    Weekday, Saturday, or Sunday</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select the Peak
    Period time range</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit
    button to confirm.</font></li>
</ul>
<br>
<div align="center">
  <center>
   <form name="ERPLOSCfgFrm" method="POST" action="<%=STATweb%>DispatchTML2.jsp?Sel=5" target="_blank">
  <table border="1" width="75%" style="border-style:1px ridge GRAY"  height="30" cellspacing="0" cellpadding="0">
    <tr>
      <td width="100%" align="center" bgcolor="#F2F2F2" height="30">
	  <font color="#6600CC" size="2" face="Bookman Old Style"><b>Configure File</b>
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
        </select>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
        <font color="#6600CC" size="2" face="Bookman Old Style"><b>Data Source </b></font>
		
		<select size="1" name="SelDataSource1" 
		onchange="javascript:loadExpressway(SelDataSource1.value,datebox1.value,datebox2.value,SelConfigFile.value,CBDStartHr.value,CBDStartMi.value,CBDEndHr.value,CBDEndMi.value,'0',configfile.value);">
        <option value="EMAS">EMAS</option>
        <option value="ERP">ERP</option>
        <option value="IT">i-transport</option>
		<option value="TS">Traffic Scan</option>
		<option value="WVT">WVT</option>
		<option value="KPE">KPE</option></select>
		&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
        &nbsp;<font color="#6600CC" size="2" face="Bookman Old Style"><b>Expressway</b></font>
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
        <font color="#6600CC" size="2" face="Bookman Old Style"><b>Start Date: </b></font>
		<input type="text"
      name="datebox1" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">
	  <a href="javascript:show_calendar('ERPLOSCfgFrm.datebox1');"
      onmouseover="window.status='Date Picker';return true;"
      onmouseout="window.status='';return true;"><img
      src="<%=IMAGEweb%>show-calendar.gif" width="24" height="22" border="0"></a>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; <font color="#6600CC" size="2" face="Bookman Old Style"><b>End Date: </b></font>
	  <input type="text"
      name="datebox2" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">
	  <a href="javascript:show_calendar('ERPLOSCfgFrm.datebox2');"
      onmouseover="window.status='Date Picker';return true;"
      onmouseout="window.status='';return true;"><img
      src="<%=IMAGEweb%>show-calendar.gif" width="24" height="22" border="0"></a></td>
    </tr>
    <tr>
      <td width="100%" align="center" bgcolor="#F2F2F2" height="30">
        <b><font color="#6600CC" size="2" face="Bookman Old Style">Peak Period:&nbsp;
        Start&nbsp;<select size="1" name="CBDStartHr">
        <option value="00">00</option>
        <option value="01">01</option>
        <option value="02">02</option>
        <option value="03">03</option>
        <option value="04">04</option>
		<option value="05">05</option>
        <option value="06">06</option>
        <option value="07">07</option>
        <option value="08">08</option>
        <option value="09">09</option>
		<option value="10">10</option>
        <option value="11">11</option>
        <option value="12">12</option>
        <option value="13">13</option>
        <option value="14">14</option>
		<option value="15">15</option>
        <option value="16">16</option>
        <option value="17">17</option>
        <option value="18">18</option>
        <option value="19">19</option>
		<option value="20">20</option>
        <option value="21">21</option>
        <option value="22">22</option>
        <option value="23">23</option>
      </select>&nbsp;Hr&nbsp;<select size="1" name="CBDStartMi">
        <option value="00"> 00</option>
		<option value="05"> 05</option>
		<option value="10"> 10</option>
        <option value="15"> 15</option>
		<option value="20"> 20</option>
		<option value="25"> 25</option>
        <option value="30"> 30</option>
		<option value="35"> 35</option>
		<option value="40"> 40</option>
        <option value="45"> 45</option>
		<option value="50"> 50</option>
		<option value="55"> 55</option>
      </select>&nbsp;Minute&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
        End&nbsp;<select size="1" name="CBDEndHr">
        <option value="00">00</option>
        <option value="01">01</option>
        <option value="02">02</option>
        <option value="03">03</option>
        <option value="04">04</option>
		<option value="05">05</option>
        <option value="06">06</option>
        <option value="07">07</option>
        <option value="08">08</option>
        <option value="09">09</option>
		<option value="10">10</option>
        <option value="11">11</option>
        <option value="12">12</option>
        <option value="13">13</option>
        <option value="14">14</option>
		<option value="15">15</option>
        <option value="16">16</option>
        <option value="17">17</option>
        <option value="18">18</option>
        <option value="19">19</option>
		<option value="20">20</option>
        <option value="21">21</option>
        <option value="22">22</option>
        <option value="23">23</option>      
        </select>&nbsp;Hr&nbsp;<select size="1" name="CBDEndMi">
        <option value="00"> 00</option>
		<option value="05"> 05</option>
		<option value="10"> 10</option>
        <option value="15"> 15</option>
		<option value="20"> 20</option>
		<option value="25"> 25</option>
        <option value="30"> 30</option>
		<option value="35"> 35</option>
		<option value="40"> 40</option>
        <option value="45"> 45</option>
		<option value="50"> 50</option>
		<option value="55"> 55</option>
      </select>&nbsp;Minute</font></b>
      </td>
    </tr>
    <tr>
      <td width="100%" align="center" bgcolor="#F2F2F2" height="30">
	  <font color="#6600CC" size="2" face="Bookman Old Style"><b>Day:</b>&nbsp;
      <input type="checkbox" name="SelMonday" value="1" checked>Monday&nbsp;
      <input type="checkbox" name="SelTuesday" value="1" checked>Tuesday&nbsp;
      <input type="checkbox" name="SelWednesday" value="1" checked>Wednesday&nbsp;
      <input type="checkbox" name="SelThursday" value="1" checked>Thursday&nbsp;
      <input type="checkbox" name="SelFriday" value="1" checked>Friday&nbsp;   
      <input type="checkbox" name="SelSaturday" value="1" >Saturday&nbsp;
      <input type="checkbox" name="SelSunday" value="1">Sunday&nbsp;
      <input type="checkbox" name="SelPubDay" value="1">Public Holiday
	  </font></td>
    </tr>
    <tr>
      <td width="100%" align="center" bgcolor="#F2F2F2" height="30">
	  <font color="#6600CC" size="2" face="Bookman Old Style"><b>Interval:</b>
	  <input type="radio" value="15" name="SelInterval" checked>15mins
      <input type="radio" value="30" name="SelInterval">30mins
	  <input type="radio" value="60" name="SelInterval">60mins</font></td>
    </tr>
    <tr>
      <td width="100%" align="center" height="30" bgcolor="#e8e8e8">
	  <input type="button" value="Submit" name="B1" onClick="javascript: return validateForm(ERPLOSCfgFrm);"></td>
    </tr>
  </table>
  <input type="hidden" name="firstload" value="<%=p_firstload%>">
  <input type="hidden" name="configfile" value="<%=p_ConfigFile%>">
  </form>
  </center>
</div>
<p>&nbsp;</p>
<div align="center" style="width: 1145; height: 16">
</div>
<p><b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="<%=STATweb%>ReportListing.jsp<%= paramStr %>">Back
to Traffic Management Report List</a></font></u></b></p>
<script>assignValue()</script>
</body>

</html>

