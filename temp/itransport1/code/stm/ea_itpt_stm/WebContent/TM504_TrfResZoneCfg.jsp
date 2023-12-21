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

   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "TM-001", rptType, true))
      return;
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Traffic Management - Traffic Restricted Zone Report </title>
<script language="JavaScript" src="DateSelect.js"></script>
<script language="JavaScript" src="DateCfg.js"></script>

<%@ include file = "webaddress.jsp"%>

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
</script>
</head>


<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

<!--
<body background="images/back.jpg" link="#800080" alink="#800080">
-->
<body bgcolor="#ecf0fe" link="#800080" alink="#800080">

<p><b><font color="#000000" size="3" face="Arial">TRAFFIC MANAGEMENT - Traffic Conditions in the Restricted Zone Report</font></b></p>
<br>
<ul>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select data source.</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select start and end date
    for the month 1 and 2 of the report to be generated.</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select Start and
    End Time</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select to include
    Weekday, Saturday, or Sunday</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select the time interval</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit
    button to confirm.</font></li>
</ul>
<br>
<div align="center">
  <center>
   <form name="TrfCondInCBDCfgFrm" method="POST" action="<%=STATweb%>DispatchTML2.jsp?Sel=4" target="_blank">
  <table border="1" width="80%" style="border-style:1px ridge GRAY" cellspacing="0" cellpadding="0" height="30">
    <tr>
      <td width="100%" colspan="2" align="center" bgcolor="#F2F2F2" height="30">
	  <table width="100%"><tr><td width="50%" align="center" height="30">
	  <font size="2" face="Bookman Old Style" color="#6600CC"><b>Data Source</b></font>
	  <select size="1" name="SelDataSource1">
        <option value="ERP">ERP</option>     
        <option value="IT">i-transport</option>
	  </select></td>
	  <td width="50%" align="center" height="30"><font size="2" face="Bookman Old Style" color="#6600CC"><b>ZoneID</b></font>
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
      <td width="50%" bgcolor="#F2F2F2" height="30">
        <p align="center"><font face="Bookman Old Style" size="2" color="red"><b>--- Month 1 ---
       </b></font><br>
        <font face="Bookman Old Style" size="2" color="#6600CC"><b>Start Date: </b></font><input type="text"
      name="datebox1" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">
	  <a href="javascript:show_calendar('TrfCondInCBDCfgFrm.datebox1');"
      onmouseover="window.status='Date Picker';return true;"
      onmouseout="window.status='';return true;"><img
      src="images/show-calendar.gif" width="24" height="22" border="0"></a>&nbsp;&nbsp;
        <font face="Bookman Old Style" size="2" color="#6600CC"><b>End Date:</b></font><input type="text"
      name="datebox2" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">
	  <a href="javascript:show_calendar('TrfCondInCBDCfgFrm.datebox2');"
      onmouseover="window.status='Date Picker';return true;"
      onmouseout="window.status='';return true;"><img
      src="images/show-calendar.gif" width="24" height="22" border="0"></a>
      </td>
	  <td width="50%" bgcolor="#F2F2F2" height="30"><p align="center">
	  <font face="Bookman Old Style" size="2" color="red"><b>--- Month 2 ---
       </b></font><br>
        <font face="Bookman Old Style" size="2" color="#6600CC"><b>Start Date:</b></font>  <input type="text"
      name="datebox3" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">
	  <a href="javascript:show_calendar('TrfCondInCBDCfgFrm.datebox3');"
      onmouseover="window.status='Date Picker';return true;"
      onmouseout="window.status='';return true;"><img
      src="images/show-calendar.gif" width="24" height="22" border="0"></a>&nbsp;&nbsp;
        <font face="Bookman Old Style" size="2" color="#6600CC"><b>End Date:</b></font>  <input type="text"
      name="datebox4" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">
	  <a href="javascript:show_calendar('TrfCondInCBDCfgFrm.datebox4');"
      onmouseover="window.status='Date Picker';return true;"
      onmouseout="window.status='';return true;"><img
      src="images/show-calendar.gif" width="24" height="22" border="0"></a></td>
    </tr>
    <tr>
      <td width="100%" colspan="2" bgcolor="#F2F2F2" height="30">
        <p align="center"><b><font face="Bookman Old Style" size="2" color="#6600CC">Time:&nbsp;&nbsp;&nbsp;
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
      </select>&nbsp;Minute&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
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
      <td width="100%" colspan="2" align="center" bgcolor="#F2F2F2" height="30">
	  <font face="Bookman Old Style" size="2" color="#6600CC"><b>Day:</b>&nbsp;&nbsp;&nbsp;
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
      <td width="100%" colspan="2" align="center" bgcolor="#F2F2F2" height="30">
	  <font face="Bookman Old Style" size="2" color="#6600CC"><b>Interval:</b>
	  <input type="radio" value="15" name="SelInterval" checked>15mins
      <input type="radio" value="30" name="SelInterval">30mins
	  <input type="radio" value="60" name="SelInterval">60mins</font></td>
    </tr>
    <tr>
      <td width="100%" colspan="2" align="center" bgcolor="#e8e8e8" height="30">
	  <input type="button" value="Submit" name="B1" onClick="javascript: return validateForm(TrfCondInCBDCfgFrm);" ></td>
    </tr>
  </table>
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
  </center>
</div>
<p>&nbsp;</p>
<div align="center" style="width: 1145; height: 16">
</div>
<p><b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="<%=redstr%>">Back
to Zones Configuration page</a></font></u></b></p>

</body>

</html>

