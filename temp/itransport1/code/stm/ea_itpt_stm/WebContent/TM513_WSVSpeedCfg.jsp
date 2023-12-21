<%@ page language="java" import="java.util.Calendar, java.sql.*,itransport.stm.*,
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

   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "TM-010", rptType, true))
      return;
%>
<html>
<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Traffic Plan - WVT Speed Report</title>
<script language="JavaScript" src="DateSelect.js"></script>
<script language="JavaScript" src="DateCfg.js"></script>
</head>
<%@ include file="webaddress.jsp"%>

<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

<script language="javascript">
function popMsg(Msg){
	alert(Msg);
	top.document.location = "<%=STATweb%>Template.jsp";
}
function popDisable(){
	alert('Please use the date icon to select a date');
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
	var days = 0;
	var daydifference = 0;var answer;
	var d1,d2,m1,m2,y1,y2,str1,str2;
	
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

</script>
<!--
<body background="images/back.jpg" link="#800080" alink="#800080">
-->
<body bgcolor="#ecf0fe" link="#800080" alink="#800080">
<p><b><font color="#000000" size="3" face="Arial">WVT Speed Report</font></b></p>
<br>
            <ul>
            <li><font face="Bookman Old Style" size="2" color="#000000">Select a detection camera ID from the drop down list</font></li>
            <li><font face="Bookman Old Style" size="2" color="#000000">Select a date, time, day, interval</font></li>
            <li><font face="Bookman Old Style" size="2" color="#000000">Choose to include public holiday/incident records</font></li>
            <li><font face="Bookman Old Style" size="2" color="#000000">Choose report type and fusion method</font></li>
            <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit button to confirm.</font></li>
            </ul>
<br>
<form name="WSVSpeedFrm" method="POST" action="DispatchTML2.jsp?Sel=17" target="_blank">
<div align="center">
  <center>
<table border="1" cellpadding="0" cellspacing="0" width="80%" style="border-style:1px ridge GRAY"> 
  <tr>
    <td width="100%" height="30" colspan="2" align="center" valign="middle" bgcolor="#F2F2F2" align="center">
	<b><font face="Bookman Old Style" size="2" color="#6600CC">Equipment ID </font> &nbsp;</b>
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
  	<td width="50%" height="30" align="center" bgcolor="#F2F2F2" >
        <b> <font face="Bookman Old Style" size="2" color="#6600CC">From </font> &nbsp;</b>
        <input type="text" name="datebox1" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''" >
        <a href="javascript:show_calendar('WSVSpeedFrm.datebox1');" 
         onmouseover="window.status='Date Picker';return true;" onmouseout="window.status='';return true;">
         <img src="images/show-calendar.gif" width="24" height="22" border="0"></a>
		&nbsp;&nbsp;&nbsp;&nbsp;
        <b> <font face="Bookman Old Style" size="2" color="#6600CC">To </font> &nbsp;</b>
        <input type="text" name="datebox2" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''" >
        <a href="javascript:show_calendar('WSVSpeedFrm.datebox2');" 
         onmouseover="window.status='Date Picker';return true;" onmouseout="window.status='';return true;">
         <img src="images/show-calendar.gif" width="24" height="22" border="0"></a>
    </td>
    <td width="50%" bgcolor="#F2F2F2" height="30" >
        <p align="center"><b><font face="Bookman Old Style" size="2" color="#6600CC">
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
      </select>&nbsp;Minute&nbsp;&nbsp;&nbsp;&nbsp;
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
	<font face="Bookman Old Style" size="2" color="#6600CC"><b>Days&nbsp;</b>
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
      <td width="50%" align="center" bgcolor="#F2F2F2" height="30">
	  <font face="Bookman Old Style" size="2" color="#6600CC"><b>Interval&nbsp;</b>
	  <input type="radio" value="5" name="SelInterval" checked>5 mins&nbsp;
	  <input type="radio" value="15" name="SelInterval" >15 mins&nbsp;
	  <input type="radio" value="30" name="SelInterval" >30 mins&nbsp;
      <input type="radio" value="60" name="SelInterval">1 hour</font></td> 
 
      <td width="50%" align="center" bgcolor="#F2F2F2" height="30" >
	  <font face="Bookman Old Style" size="2" color="#6600CC"><b>Fusion&nbsp;</b>
	  <input type="checkbox" value="15" name="SelFusion15" >15th Percentile&nbsp;
	  <input type="checkbox" value="85" name="SelFusion85" >85th Percentile&nbsp;
	  <input type="checkbox" value="AVG" name="SelFusionAVG" checked>Average
	  </font></td>	
  </tr>
  
  	<tr>
      <td width="50%" align="center" bgcolor="#F2F2F2" height="30">
	  <font face="Bookman Old Style" size="2" color="#6600CC"><b>Lane by&nbsp;</b>
	  <input type="radio" value="ALL" name="SelRepType" checked>All lanes&nbsp;
	  <input type="radio" value="ONE" name="SelRepType" >Lane by lane
	  </font></td>
  
      <td width="50%" align="center" bgcolor="#F2F2F2" height="30">
	  <font face="Bookman Old Style" size="2" color="#6600CC"><b>Show&nbsp;</b>
      <input type="checkbox" name="SelIncident" value="1">Incident records      
    </font></td>  

  </tr>
  
  <tr>
    <td valign="middle" colspan="2" bgcolor="#e8e8e8" align="center" height="30">
      <p align="center"><input type="button" value="Submit" name="B1" onClick="javascript: return validateForm(WSVSpeedFrm);"></p>
    </td>
  </tr>
</table>
  </center>
</div>
</form>

<p>&nbsp;</p>
<div align="center" style="width: 1145; height: 16">
</div>

<p><b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="<%=STATweb%>ReportListing.jsp<%= paramStr %>">Back
to Traffic Management Report List</a></font></u></b></p>

</body>

</html>
