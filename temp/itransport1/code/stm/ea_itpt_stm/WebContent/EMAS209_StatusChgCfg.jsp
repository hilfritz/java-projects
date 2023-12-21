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

   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "EMAS-007", rptType, true))
     return;
%>
<html>
<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>EXPRESSWAY - Status Change Log</title>

<script language="JavaScript" src="DateSelect.js"></script>
<script language="JavaScript" src="DateCfg.js"></script>

<%@ include file="webaddress.jsp"%>
<script language="javascript">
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

function popMsg(Msg){
	alert(Msg);
	top.document.location = "<%=STATweb%>Template.jsp";
}

function popDisable(){
	alert('Please use the date icon to select a date');
	document.location = "<%=STATweb%>/EMAS209_StatusChgCfg.jsp";
}
</script>
</head>

<!--
<body background="images/back.jpg" link="#800080" alink="#800080">
-->
<body bgcolor="#ecf0fe" link="#800080" alink="#800080">

<p><b><font color="#000000" size="3" face="Arial">EXPRESSWAY -
Status Change Log</font></b></p>
<br>
<ul>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select date, and
    time for the starting and ending of the log</font></li>
    <li><font face="Bookman Old Style" size="2" color="#000000">Select report display format</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit
    button to confirm.</font>
    </li>
</ul>
<br>
<div align="center">
  <center>
  <form name="StatusChgRepCfgFrm" method="POST" action="DispatchEML2.jsp?Sel=9" target="main">
  <table border="1" cellpadding="0" cellspacing="0" width="75%" style="border-style:1px ridge GRAY">
  <!--
    <tr>
      <td width="50%" height="20" align="center" bgcolor="#527acc">
        <b>
        <font face="Bookman Old Style" size="2" color="#FFFFFF">Start Date - Time</font>
 </b>
      </td>
      <td width="50%" height="20" align="center" bgcolor="#527acc">
        <b><font color="#FFFFFF" face="Bookman Old Style" size="2">End Date - Time&nbsp;</font>&nbsp;</b>
      </td>
    </tr>
-->
    <tr>
      <td width="50%" height="30" align="center" bgcolor="#F2F2F2">
	  <font face="Bookman Old Style" size="2" color="#6600CC"> <b>Start Date - Time </b>&nbsp; 
        <input type="text"
      name="datebox1" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''"><a href="javascript:show_calendar('StatusChgRepCfgFrm.datebox1');"
      onmouseover="window.status='Date Picker';return true;"
      onmouseout="window.status='';return true;"><img
      src="<%=IMAGEweb%>show-calendar.gif" width="24" height="22" border="0"></a>&nbsp;&nbsp;&nbsp;
		<select size="1" name="StartHour">
          <option>00</option>
          <option>01</option>
          <option>02</option>
	  <option>03</option>
          <option>04</option>
          <option>05</option>
	  <option>06</option>
          <option>07</option>
          <option>08</option>
	  <option>09</option>
          <option>10</option>
          <option>11</option>
          <option>12</option>
	  <option>13</option>
          <option>14</option>
          <option>15</option>
	  <option>16</option>
          <option>17</option>
          <option>18</option>
	  <option>19</option>
          <option>20</option>
          <option>21</option>
          <option>22</option>
          <option>23</option>
         </select>&nbsp;Hour</font>
      </td>
      <td width="50%" height="30" align="center" bgcolor="#F2F2F2">
	  <font face="Bookman Old Style" size="2" color="#6600CC"> <b>End Date - Time </b>&nbsp;
        <input type="text"
      name="datebox2" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''"><a href="javascript:show_calendar('StatusChgRepCfgFrm.datebox2');"
      onmouseover="window.status='Date Picker';return true;"
      onmouseout="window.status='';return true;"><img
      src="<%=IMAGEweb%>show-calendar.gif" width="24" height="22" border="0"></a>&nbsp;&nbsp;&nbsp;
	  <select size="1" name="EndHour">
          <option>00</option>
          <option>01</option>
          <option>02</option>
	  <option>03</option>
          <option>04</option>
          <option>05</option>
	  <option>06</option>
          <option>07</option>
          <option>08</option>
	  <option>09</option>
          <option>10</option>
          <option>11</option>
          <option>12</option>
	  <option>13</option>
          <option>14</option>
          <option>15</option>
	  <option>16</option>
          <option>17</option>
          <option>18</option>
	  <option>19</option>
          <option>20</option>
          <option>21</option>
          <option>22</option>
          <option>23</option>
        </select>&nbsp;Hour</font>
      </td>
    </tr>
    
    <tr>
      <td width="100%" colspan="2" align="center" height="30" bgcolor="#F2F2F2">
        <font color="#6600CC" face="Bookman Old Style" size="2"><b>&nbsp;Report
        Display Format:&nbsp;</b>&nbsp;<input type="radio" value="PDF" name="DisplayType" checked>PDF&nbsp;&nbsp; <input type="radio" value="HTMLCSS" name="DisplayType">HTML&nbsp;&nbsp; <input type="radio" value="CSV" name="DisplayType">CSV</font>

        </td>
    </tr>
    <tr>
      <td width="100%" height="30" align="center" bgcolor="#e8e8e8" colspan="2">
        <font face="Arial Black"><input type="button" value="Submit" tabindex="3" style="font-family: Arial" onClick="javascript: return validateForm(StatusChgRepCfgFrm);"></font></td>
    </tr>
  </table>
  </form>
  </center>
</div>
<p>&nbsp;</p>
<div align="center" style="width: 1145; height: 16">
</div>

<p><b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="<%=STATweb%>ReportListing.jsp<%= paramStr %>">Back
to EMAS Report List</a></font></u></b></p>

</body>

</html>
