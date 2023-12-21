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

   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), null, rptType, true))
      return;

%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Planning - Screenlines Report </title>

<script language="JavaScript" src="../DateSelect.js"></script>
<script language="JavaScript" src="../DateCfg.js"></script>

<%@ include file="../webaddress.jsp"%>

<script language="javascript">
function popMsg(Msg)
{
	alert(Msg);
	top.document.location = "<%=STATweb%>Template.jsp";
}

function popDisable()
{
	alert('Please use the date icon to select a date');
	document.location = "TP401_ScreenLinesCfg.jsp";
}

</script>
</head>

<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

<body background="../images/back.jpg">
<%	/*String deptId = (String) session.getAttribute("deptId"); 
	if(deptId == null){
		response.sendRedirect(STATweb + "CheckNull.jsp");
	}
	else if(deptId.equals("TP")||deptId.equals("STAT")){*/
%>

<p><b><font color="#6600CC" size="3" face="Arial">PLANNING - Screenlines Report</font></b></p>

<ul>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select start and end date
    of the report to be generated.</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select Start and
    End Time</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select to include
    Weekday, Saturday, and/or Sunday</font></li>
    <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit
    button to confirm.</font></li>
</ul>

<div align="center">
  <center>
  <form name="ScreenLinesCfgrm" method="POST"  target="_blank" action="DispatchTPL2.jsp?Sel=1">
  <table border="1" cellpadding="0" cellspacing="0" width="500" bordercolor="#990000">
    <tr>
      <td bgcolor="#66FFFF">
        <p align="center"><font color="#6600CC"><b><font size="2">Start Date: </font><input type="text"
      name="datebox1" size="10" value="dd/mm/yyyy" onFocus="javascript:popDisable()";><a href="javascript:show_calendar('ScreenLinesCfgrm.datebox1');"
      onmouseover="window.status='Date Picker';return true;"
      onmouseout="window.status='';return true;"><img
      src="../images/show-calendar.gif" width="24" height="22" border="0"></a>&nbsp;</b></font></td>
      <td bgcolor="#66FFFF">
      
        <p align="center"><font color="#6600CC"><b><font size="2">End Date: </font><input type="text"
      name="datebox2" size="10" value="dd/mm/yyyy" onFocus="javascript:popDisable()";><a href="javascript:show_calendar('ScreenLinesCfgrm.datebox2');"
      onmouseover="window.status='Date Picker';return true;"
      onmouseout="window.status='';return true;"><img
      src="../images/show-calendar.gif" width="24" height="22" border="0"></a></b></font></td>
    </tr>
    <tr>
      <td bgcolor="#99FFCC">
        <p align="center"><b><font size="2" color="#6600CC">
        Start <select size="1" name="StartHour">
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
      </select>Hr <select size="1" name="StartMinute">
        <option value="00"> 00</option>
        <option value="15"> 15</option>
        <option value="30"> 30</option>
        <option value="45"> 45</option>
      </select> Minute</font></b>

      </td>
      <td bgcolor="#99FFCC">
        <p align="center"><b><font size="2" color="#6600CC">
        End <select size="1" name="EndHour">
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
        </select>Hr<select size="1" name="EndMinute">
        <option value="00"> 00</option>
        <option value="15"> 15</option>
        <option value="30"> 30</option>
        <option value="45"> 45</option>
      </select> Minute</font></b>

      </td>
    </tr>
    <tr>
      <td bgcolor="#99FF99" colspan="2">
        <p align="center"><b><font color="#6600CC">Day Includes&nbsp;&nbsp;&nbsp;
        <input type="checkbox" name="SelWeekDay" value="1" checked>Weekday
      <input type="checkbox" name="SelSatDay" value="1">Saturday&nbsp; <input type="checkbox" name="SelSunDay" value="1">Sunday</font></b>

      </td>
    </tr>
    <tr>
      <td bgcolor="#C0C0C0" colspan="2">
        <p align="center"><input type="submit" value="Submit" name="B1"></td>
    </tr>
  </table>
  </form>
  </center>
</div>

<div align="center">
  <center>
  </center>
</div>

<p><b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="<%=STATweb%>ReportListing.jsp<%= paramStr %>">Back
to Planning Report List</a></font></u></b></p>

</body>

</html>

