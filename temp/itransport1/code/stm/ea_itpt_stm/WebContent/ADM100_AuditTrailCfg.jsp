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

   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "ADM-003", rptType, true))
     return;
%>
<html>
<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Audit Trail Report</title>

<script language="JavaScript" src="DateSelect.js"></script>
<script language="JavaScript" src="DateCfg.js"></script>
<%@ include file="webaddress.jsp"%>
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
</script>
</head>

<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

<!--
<body background="images/back.jpg" link="#800080" alink="#800080">
-->
<body bgcolor="#ecf0fe" link="#800080" alink="#800080">

<p><b><font color="#000000" size="3" face="Arial">Audit Trail Report</font></b></p>
<table bgcolor="#ecf0fe"  width="100%" ><tr><td width="100%"><br>
<ul>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select report
    type (Action Log / Frequency).</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select date, and
    time for the starting and ending period.</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit
    button to confirm.</font>
    <p><br>
  </li>
</ul>
<br>
<div align="center">
  <center>
  <form name="AuditTrailCfgFrm" method="POST" action="<%=STATweb%>DispatchADM2.jsp?Sel=3" target="main">
  <table border="1" cellpadding="0" cellspacing="0" width="900" style="border-style:1px ridge GRAY">
    <tr>
      <td width="100%" colspan="2" height="30" align="center" bgcolor="#F2F2F2">
	  <font face="Bookman Old Style" size="2" color="#6600CC"><b>
		<input type="radio" name="rptno" value="1">Action Log Report&nbsp;&nbsp;
		<input type="radio" name="rptno" value="2" checked>Frequency Report</b></font>
      </td>
	</tr>
	<tr>
      <td width="40%" height="30" align="center" bgcolor="#F2F2F2"><font face="Bookman Old Style" size="2" color="#6600CC"><b>From</b></font>&nbsp;
        <input type="text"
      name="datebox1" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">
	  <a href="javascript:show_calendar('AuditTrailCfgFrm.datebox1');"
      onmouseover="window.status='Date Picker';return true;"
      onmouseout="window.status='';return true;"><img
      src="images/show-calendar.gif" width="24" height="22" border="0"></a>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
        <select size="1" name="StartHr">
          <%
          	int i;
          	String hr="", mi="";
          	
          	for(i=0; i<24; i++){
          		hr = "";
          		if(i < 10)	hr = "0";
          		hr = hr.concat("" + i);
          	%>
          		<option><%=hr%></option>
          	<%
          		
          	}
          %>
        </select><font face="Bookman Old Style" size="2" color="#6600CC"><b>&nbsp;Hour </b></font>
        <select size="1" name="StartMi">
          <%
          	for(i=0; i<60; i++){
          		mi = "";
          		if(i < 10)	mi = "0";
          		mi = mi.concat("" + i);
          	%>
          		<option><%=mi%></option>
          	<%
          		
          	}
          %>
        </select>
		<font face="Bookman Old Style" size="2" color="#6600CC"><b>&nbsp;Min </b></font>
      </td>
      <td width="40%" height="30" bgcolor="#F2F2F2"><p align="center">
        <font face="Bookman Old Style" size="2" color="#6600CC"><b>To&nbsp; </b></font><input type="text"
      name="datebox2" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">
	  <a href="javascript:show_calendar('AuditTrailCfgFrm.datebox2');"
      onmouseover="window.status='Date Picker';return true;"
      onmouseout="window.status='';return true;"><img
      src="images/show-calendar.gif" width="24" height="22" border="0"></a>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
        <select size="1" name="EndHr">
          <%
          	for(i=0; i<24; i++){
          		hr = "";
          		if(i < 10)	hr = "0";
          		hr = hr.concat("" + i);
          	%>
          		<option><%=hr%></option>
          	<%
          		
          	}
          %>
        </select>
        <font face="Bookman Old Style" size="2" color="#6600CC"><b>&nbsp;Hour </b></font><select size="1" name="EndMi">
          <%
          	for(i=0; i<60; i++){
          		mi = "";
          		if(i < 10)	mi = "0";
          		mi = mi.concat("" + i);
          	%>
          		<option><%=mi%></option>
          	<%
          		
          	}
          %>
        </select>		<font face="Bookman Old Style" size="2" color="#6600CC"><b>Min </b></font>
        </p>
      </td>
    </tr>
	
  <tr>
      <td width="100%" colspan="3" height="30" bgcolor="#F2F2F2">
        <p align="center"><font color="#6600CC" face="Bookman Old Style" size="2">&nbsp;<b>Report
        Display Format:&nbsp;</b>&nbsp;
		<input type="radio" value="PDF" name="DisplayType" checked>PDF&nbsp;&nbsp; 
		<input type="radio" value="HTMLCSS" name="DisplayType">HTML&nbsp;&nbsp; 
		<input type="radio" value="CSV" name="DisplayType">CSV</font>
		</p>
        </td>
    </tr>
    <tr>
      <td width="100%" height="30" colspan="3" bgcolor="#e8e8e8">
        <p align="center"><input type="button" value="Submit" name="B1" onClick="javascript: return validateForm(AuditTrailCfgFrm);" >
		</p></td>
    </tr>
  </table>
  </form>
  </center>
</div>

<p>&nbsp;</p>
<div align="center" style="width: 1145; height: 16">
</div>
<p><b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="<%=STATweb%>ReportListing.jsp<%= paramStr %>">Back
to Admin Report List</a></font></u></b></p>
<br><br><br><br><br></td></tr></table>
</body>

</html>
