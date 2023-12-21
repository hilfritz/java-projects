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

   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "TM-003", rptType, true))
      return;
%>
<html>
<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>TRAFFIC MANAGEMENT - Adhoc Survey Manual Count</title>
<%@ include file="webaddress.jsp"%>
<script language="JavaScript" src="DateSelect.js"></script>
<script language="JavaScript" src="DateCfg.js"></script>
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
<%
		String sqlquery = "SELECT SURVEY_DATE FROM TM_MANUAL_COUNT";
%>

<p><b><font color="#000000" size="3" face="Arial">TRAFFIC MANAGEMENT - Adhoc Survey Manual Count</font></b></p>
<br>
<ul>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select the Survey Date / Assignment Number / Survey Location</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit
    button to confirm.</font></li>
</ul><br>
<center>
  <table border="1" width="75%" style="border-style:1px ridge GRAY" cellspacing="0" cellpadding="0" height="30">
      <tr>
        <td colspan="3" width="100%" align="center" bgcolor="#527acc" height="20">
		<b><font size="2" face="Bookman Old Style" color="#FFFFFF">Select by</font></b></td>
      </tr>
      <tr>
	  <form name="ManCountFrm1" method="POST" action="<%=STATweb%>TM509_SearchBy.jsp<%= paramStr %>&SearchBy=Date" target="main">
        <td width="20%" bgcolor="#F2F2F2" height="30"><font size="2" face="Bookman Old Style" color="#6600CC">
		<b>&nbsp;Survey Date</b></font></td>
        <td width="70%" bgcolor="#F2F2F2" height="30">
        &nbsp;<input type="text" name="datebox1" size="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">
		<a href="javascript:show_calendar('ManCountFrm1.datebox1');"
      onmouseover="window.status='Date Picker';return true;"
      onmouseout="window.status='';return true;"><img
      src="images/show-calendar.gif" width="24" height="22" border="0"></a></td>
        <td width="10%" bgcolor="#e8e8e8" align="center" valign="middle" height="30">
		<input type="button" value="Submit" name="B1" onClick="javascript: return validateForm(ManCountFrm1);"></td>
	</form>
      </tr>
      <tr>
	   <form name="ManCountFrm2" method="POST" action="<%=STATweb%>TM509_SearchBy.jsp<%= paramStr %>&SearchBy=AssNo" target="main">
      <td width="20%" bgcolor="#F2F2F2" height="30"><font size="2" face="Bookman Old Style" color="#6600CC">
          <b>&nbsp;Assign. No.</b></font></td>
        <td width="70%" bgcolor="#F2F2F2" height="30">
         &nbsp;<input type="text" name="SelAssNo" size="10"></td>
        <td width="10%" bgcolor="#e8e8e8" align="center" valign="middle" height="30">
          <input type="submit" value="Submit" name="B2"></td>
		</form>
      </tr>
      <tr>
	   <form name="ManCountFrm3" method="POST" action="<%=STATweb%>TM509_SearchBy.jsp<%= paramStr %>&SearchBy=Loc" target="main">
        <td width="20%" bgcolor="#F2F2F2" height="30"><font size="2" face="Bookman Old Style" color="#6600CC">
          <b>&nbsp;Survey Location</b></font></td>
        <td width="70%" bgcolor="#F2F2F2" height="30">   
          &nbsp;<input type="text" name="SelLoc" size="70"></td>
        <td width="10%" bgcolor="#e8e8e8" align="center" valign="middle" height="30">
          <input type="submit" value="Submit" name="B3"></td>
		  </form>
      </tr>
    </table>
  </center>
<p>&nbsp;</p>
<div align="center" style="width: 1145; height: 16">
</div>
<p><b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="<%=STATweb%>ReportListing.jsp<%= paramStr %>">Back
to Traffic Management Report List</a></font></u></b></p>

</body>

</html>

