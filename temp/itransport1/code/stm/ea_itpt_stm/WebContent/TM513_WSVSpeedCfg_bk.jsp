<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Traffic Plan - WSV Speed Report</title>
<script language="JavaScript" src="DateSelect.js"></script>
<script language="JavaScript" src="DateCfg.js"></script>
</head>
<%@ include file="webaddress.jsp"%>
<%@ page language="java" import="java.sql.*,itransport.stm.*" %>
<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

<script language="javascript">
function popMsg(Msg){
	alert(Msg);
	top.document.location = "Template.html";
}
function popDisable(){
	alert('Please use the date icon to select a date');
}

function underconstruct(){
	alert('Under Construction');
}

</script>

<body background="<%=IMAGEweb%>back.jpg" link="#800080" alink="#800080">

<p><b><font color="#6600CC" size="3" face="Arial">WSV Speed Report</font></b></p>
            <ul>
            <li><font face="Bookman Old Style" size="2" color="#000000">Select a detection camera ID from the drop down list</font></li>
            <li><font face="Bookman Old Style" size="2" color="#000000">Select a date, time, day, interval</font></li>
            <li><font face="Bookman Old Style" size="2" color="#000000">Choose to include public holiday/incident records</font></li>
            <li><font face="Bookman Old Style" size="2" color="#000000">Choose report type and fusion method</font></li>
            <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit button to confirm.</font></li>
            </ul>

<form name="WSVSpeedFrm" method="POST" action="DispatchTML2.jsp?Sel=17" target="_blank">
<div align="center">
  <center>
<table border="1" cellpadding="0" cellspacing="0" width="1000" bordercolor="#800000">
<center>  
  <tr>
    <td width="100%" height="30" colspan="3" align="center" valign="middle" bgcolor="#FFFFCC" align="center">
      <select size="1" name="SelCamID">
          
		  <%	
			String eqtid="";
		  	String loc="";
			String sql="";
			
			sql="SELECT distinct A.EQUIP_ID EQT_ID,B.LOC_DESC LOC_DESC FROM ST_EQUIP_MAPPING A, ";
			sql=sql+"(select eqt_id, loc_desc from gis_st_camera where eqt_id LIKE '%\\_01\\_%' escape '\\' union select eqt_id, loc_desc from gis_st_tun_camera where eqt_id LIKE '%\\_01\\_%' escape '\\') B  ";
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
  	<td width="40%" height="25" align="center" bgcolor="#FFFFCC" >
        <b> <font face="Bookman Old Style" size="2" color="#6600CC">From </font> &nbsp;</b>
        <input type="text" name="datebox1" size="10" value="dd/mm/yyyy" onFocus="javascript:popDisable()" ;>
        <a href="javascript:show_calendar('WSVSpeedFrm.datebox1');" 
         onmouseover="window.status='Date Picker';return true;" onmouseout="window.status='';return true;">
         <img src="<%=IMAGEweb%>show-calendar.gif" width="24" height="22" border="0"></a>
		&nbsp;&nbsp;&nbsp;&nbsp;
        <b> <font face="Bookman Old Style" size="2" color="#6600CC">To </font> &nbsp;</b>
        <input type="text" name="datebox2" size="10" value="dd/mm/yyyy" onFocus="javascript:popDisable()" ;>
        <a href="javascript:show_calendar('WSVSpeedFrm.datebox2');" 
         onmouseover="window.status='Date Picker';return true;" onmouseout="window.status='';return true;">
         <img src="<%=IMAGEweb%>show-calendar.gif" width="24" height="22" border="0"></a>
    </td>
    <td width="60%" bgcolor="#FFFFCC" height="25" colspan="2">
        <p align="center"><b><font color="#6600CC">
        <font size="2">
        Start <select size="1" name="CBDStartHr">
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
      </select>Hr <select size="1" name="CBDStartMi">
        <option value="00"> 00</option>
        <option value="15"> 15</option>
        <option value="30"> 30</option>
        <option value="45"> 45</option>
      </select> Minute&nbsp;&nbsp;&nbsp;&nbsp;
        End <select size="1" name="CBDEndHr">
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
        </select>Hr<select size="1" name="CBDEndMi">
        <option value="00"> 00</option>
        <option value="15"> 15</option>
        <option value="30"> 30</option>
        <option value="45"> 45</option>
      </select> Minute</font></font></b>
      </td>
  </tr>   
  <tr> 
  	<td width="100%" colspan="3" align="center" bgcolor="#FFFFCC" height="30"><font color="#6600CC"><b>Days&nbsp;</b>
      <input type="checkbox" name="SelMonday" value="1" checked>Monday&nbsp;
      <input type="checkbox" name="SelTuesday" value="1" >Tuesday&nbsp;
      <input type="checkbox" name="SelWednesday" value="1" >Wednesday&nbsp;
      <input type="checkbox" name="SelThursday" value="1" >Thursday&nbsp;
      <input type="checkbox" name="SelFriday" value="1" >Friday&nbsp;   
      <input type="checkbox" name="SelSaturday" value="1" >Saturday&nbsp;
      <input type="checkbox" name="SelSunday" value="1">Sunday&nbsp;
      <input type="checkbox" name="SelPubDay" value="1">Public Holiday
    </font></td>
  </tr> 
  
  
  <tr>
      <td width="30%" align="center" bgcolor="#FFFFCC" height="30"><font color="#6600CC"><b>Interval&nbsp;</b>
	  <input type="radio" value="5" name="SelInterval" checked>5 mins&nbsp;
	  <input type="radio" value="15" name="SelInterval" >15 mins&nbsp;
	  <input type="radio" value="30" name="SelInterval" >30 mins&nbsp;
      <input type="radio" value="60" name="SelInterval">1 hour</font></td> 
	  
      <td width="40%" align="center" bgcolor="#FFFFCC" height="30"><font color="#6600CC"><b>Types&nbsp;</b>
      <input type="radio" value="G" name="SelVehType" checked>General Vehicles&nbsp;
      <input type="radio" value="C" name="SelVehType">Classified Vehicles</font></td>
      
      <td width="30%" align="center" bgcolor="#FFFFCC" height="30"><font color="#6600CC"><b>Show&nbsp;</b>
      <input type="checkbox" name="SelIncident" value="1">Incident records      
    </font></td>
  </tr>
  
  	<tr>
      <td width="40%" align="center" bgcolor="#FFFFCC" height="30"><font color="#6600CC"><b>Report Type&nbsp;</b>
	  <input type="radio" value="ALL" name="SelRepType" checked>All lanes&nbsp;
	  <input type="radio" value="ONE" name="SelRepType" >Lane by lane
	  </font></td>
      
      <td width="60%" align="center" bgcolor="#FFFFCC" height="30" colspan="2"><font color="#6600CC"><b>Fusion&nbsp;</b>
	  <input type="radio" value="15" name="SelFusion" checked>15th Percentile&nbsp;
	  <input type="radio" value="85" name="SelFusion" >85th Percentile&nbsp;
	  <input type="radio" value="AVG" name="SelFusion" >Average
	  </font></td>
  </tr>
  
  <tr>
    <td valign="middle" colspan="3" bgcolor="#C0C0C0" align="center">
      <p align="center"><input type="submit" value="Submit" name="B1"></p>
    </td>
  </tr>
  </center>
</table>
  </center>
</div>
</form>

<p>&nbsp;</p>
<div align="center" style="width: 1145; height: 16">
</div>

<p><b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="TrfManageRepList.jsp">Back
to Traffic Management Report List</a></font></u></b></p>

</body>

</html>
