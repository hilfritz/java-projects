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

   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "RS-004", rptType, true))
      return;
%>
<html>
<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Road Safety - Automatic Traffic Data Collection Report</title>

<script language="JavaScript" src="../DateSelect.js"></script>
<script language="JavaScript" src="../DateCfg.js"></script>

<%@ include file="../webaddress.jsp"%>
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
	if (!validateDate(form.datebox1.value))
	{
		alert("Date error: Please select a date in dd/mm/yyyy format");
		form.datebox1.focus();
		return false;
	}
	
	form.submit();

	return true;
}

function validateForm2(form)
{
	if (!validateDate(form.datebox2.value))
	{
		alert("Start date error: Please select a date in dd/mm/yyyy format");
		form.datebox2.focus();
		return false;
	}

	if (!validateDate(form.datebox3.value))
	{
		alert("End date error: Please select a date in dd/mm/yyyy format");
		form.datebox3.focus();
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

<p><b><font color="#000000" size="3" face="Arial">Road Safety - Automatic
Traffic Data Collection</font></b></p>
<table bgcolor="#FFFFFF"  width="100%" ><tr><td width="100%"><br>
<ul>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select the Survey Date
    / Survey Location</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit
    button to confirm.</font></li>
</ul>
<center>
     <table border="1" cellpadding="0" cellspacing="0" width="850" style="border-style:1px ridge GRAY">
      <tr>
        <td colspan="4" align="center" bgcolor="#527acc" width="850"  height="20">
		<b><font face="Bookman Old Style" size="2" color="#FFFFFF">Select by</font></b></td>
      </tr>
      <tr>
	  <form name="AutoCountFrm1" method="POST" action="<%=D00003rs%>RDSEU_AutoCountSearchBy.jsp<%= paramStr %>&SearchBy=Date" target="main">
        <td width="120" bgcolor="#F2F2F2" align="left"  height="30">
		<font face="Bookman Old Style" size="2" color="#6600CC"><b>&nbsp;Survey Date</b></font></td>
        <td width="650" bgcolor="#F2F2F2" colspan="2"  height="30">&nbsp;&nbsp;&nbsp;
        <input type="text" name="datebox1" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''" >
		<a href="javascript:show_calendar('AutoCountFrm1.datebox1');"
      onmouseover="window.status='Date Picker';return true;"
      onmouseout="window.status='';return true;"><img
      src="<%=IMAGEweb%>show-calendar.gif" width="24" height="22" border="0"></a></td>
        <td width="80" bgcolor="#e8e8e8" align="center" valign="middle"  height="30">
		<input type="button" value="Submit" name="B1" onClick="return validateForm(document.AutoCountFrm1);"></td>
	</form>
      </tr>
      <tr>
	   <form name="AutoCountFrm12" method="POST" action="<%=D00003rs%>RDSEU_AutoCountSearchBy.jsp<%= paramStr %>&SearchBy=Loc" target="main">
        <td width="120" bgcolor="#F2F2F2" align="left"  height="30"><font face="Bookman Old Style" size="2" color="#6600CC">
          <b>&nbsp;Survey Location</b></font></td>
        <td width="300" bgcolor="#F2F2F2"  height="30">&nbsp;&nbsp;&nbsp;   
          <input type="text" name="SelLoc" size="40"></td>
		  
		<td width="350" bgcolor="#F2F2F2"  height="30">&nbsp;&nbsp;&nbsp;<font face="Bookman Old Style" size="2" color="#6600CC"><b>From</b></font>
		
        <input type="text" name="datebox2" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''" > 
		<a href="javascript:show_calendar('AutoCountFrm12.datebox2');"
      onmouseover="window.status='Date Picker';return true;"
      onmouseout="window.status='';return true;"><img 
      src="<%=IMAGEweb%>show-calendar.gif" width="24" height="22" border="0"></a>		
		&nbsp;&nbsp;&nbsp;<font face="Bookman Old Style" size="2" color="#6600CC"><b>To</b></font>
        <input type="text" name="datebox3" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''" >
		<a href="javascript:show_calendar('AutoCountFrm12.datebox3');"
      onmouseover="window.status='Date Picker';return true;"
      onmouseout="window.status='';return true;"><img 
      src="<%=IMAGEweb%>show-calendar.gif" width="24" height="22" border="0"></a>	
	  
		</td>
		
        <td width="80" bgcolor="#e8e8e8" align="center" valign="middle"  height="30">
          <input type="button" value="Submit" name="B3" onClick="return validateForm2(document.AutoCountFrm12);">
		  
		  </td>
		</form>
      </tr>
   </table>
   </center>
<p>&nbsp;</p>
<div align="center" style="width: 1145; height: 16">
</div>

<p><b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="<%=STATweb%>ReportListing.jsp<%= paramStr %>">Back
to Traffic Management Report List</a></font></u></b></p>
 <br><br><br><br><br></td></tr></table>
</body>

</html>

