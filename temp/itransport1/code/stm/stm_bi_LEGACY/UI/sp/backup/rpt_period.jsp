<%
   String title = request.getParameter("title");
%>
<html>
<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<title><%=title%></title>
<%@ include file="../webaddress.jsp"%>
<script language="JavaScript" src="../js/DateSelect.js"></script>
<script language="JavaScript" src="../js/DateCfg.js"></script>
<script language="javascript" src="../js/jquery-1.6.2.min.js"></script>
<script language="javascript">
function validateForm(form)
{
	if (form.startDate.value=="" || form.startDate.value=="dd/mm/yyyy")
	{
		alert("Start Date must be entered.");
		return false;
	}

	if (form.endDate.value=="" || form.endDate.value=="dd/mm/yyyy")
	{
		alert("End Date must be entered.");
		return false;
	}

	return true;
}

/*$(document).ready(function() {
	var default_value = $('#startDate1').val();
	alert(default_value);

	$('#startDate1').focus(function() {
		if(this.value == default_value) {
			this.value = '';
		}
	});
	$('#startDate1').blur(function() {
		if(this.value == '') {
			this.value = default_value;
		}
	});
	$('form').submit(function() {
		alert('hello');
		return false;
	});
});*/

</script>
</head>


<body link="#800080" alink="#800080">

<p><b><font color="#6600CC" size="3" face="Arial"><%=title%></font></b></p>
<ul>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select a date by clicking on the icon.</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit button to confirm.</font></li>
</ul>
<p>&nbsp;&nbsp; <font face="Bookman Old Style" size="2" color="#000000"> </font>&nbsp;
<font face="Bookman Old Style" size="2" color="#000000"> </font></p>
<div align="center">
  <center>
  <form name="form" method="POST" action="<%=STATweb%>execute">
  <table border="1" cellpadding="0" cellspacing="0" width="500" bordercolor="#990000">
    <tr>
      <td width="500" height="20" bgcolor="#000000">
        <p align="center"><b><font face="Bookman Old Style" size="2" color="#FFFFFF">Report Date&nbsp;</font></b>
      </td>
    </tr>
    <tr>
      <td width="500" height="30" bgcolor="#eff2ff">
        <p align="center"><font face="Bookman Old Style" size="2" color="#6600CC"><b>Start&nbsp;</b></font>
		<input type="text" id="startDate" name="startDate" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">
		<a href="javascript:show_calendar('form.startDate');"
          onmouseover="window.status='Date Picker';return true;"
          onmouseout="window.status='';return true;"><img
          src="<%=IMAGEweb%>calendar.jpg" width="24" height="22" border="0"></a>
		&nbsp;
		<font face="Bookman Old Style" size="2" color="#6600CC"><b>End&nbsp;</b></font>
		<input type="text" id="endDate" name="endDate" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">
		<a href="javascript:show_calendar('form.endDate');"
          onmouseover="window.status='Date Picker';return true;"
          onmouseout="window.status='';return true;"><img
          src="<%=IMAGEweb%>calendar.jpg" width="24" height="22" border="0"></a>
		</p>
      </td>
    </tr>
    <tr>
      <td width="500" height="30" bgcolor="#C0C0C0">
	    <input type="hidden" name="reptType" value="<%=request.getParameter("type")%>">
		<input type="hidden" name="title" value="<%=title%>">
		<input type="hidden" name="returnPage" value="sp/rpt_period.jsp">
        <p align="center"><font face="Arial Black"><input type="submit" value="Submit" tabindex="3" style="font-family: Arial" onclick="return validateForm(document.form);">
      </font>
        </td>
    </tr>
  </table>
  </form>
  </center>
</div>
<p>&nbsp;&nbsp; </p>
<p>&nbsp;</p>

<p><b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="<%=STATweb%>sp/rpt_storeproc.jsp">Back to Index List</a></font></u></b></p>
</body>

</html>
