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

   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "TP-003", rptType, true))
      return;

%>
<html>
<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Traffic Plan - Network Information Junction </title>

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

function validateForm(form)
{
   var result = true;
   var errmsg = '';
   
   if (form.txtjunction.value == '' || form.txtjunction.value==null) 
   {
		result=false;
		alert('Please enter junction name');
   }
   if (result)
   { 
	  form.submit();
   }

   return result;
}

</script>
</head>
<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

<!--
<body background="<%=IMAGEweb%>back.jpg" link="#800080" alink="#800080">
-->
<body bgcolor="#ecf0fe" link="#800080" alink="#800080">

<p><b><font color="#000000" size="3" face="Arial">Network Information Link</font></b></p>
<table bgcolor="#FFFFFF"  width="100%" ><tr><td width="100%"><br>
<ul>
  <li><font face="Bookman Old Style" size="2" color="#000000">Enter junction name</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit
    button to confirm.</font></li>
</ul>
<center>
     <table border="1" cellpadding="0" cellspacing="0" width="850" style="border-style:1px ridge GRAY">
      <tr>
        <td colspan="4" align="center" bgcolor="#527acc" width="100%"  height="20">
		<b><font size="2" face="Bookman Old Style" color="#FFFFFF">Select
          by</font></b></td>
      </tr>
      <tr>
	  <form name="NetInfoJuncSelFrm" method="POST" action="<%=D00002tp%>TP406_NetInfoJuncCfg.jsp<%= paramStr %>" >
        <td width="100%" bgcolor="#F2F2F2" align="center" height="30"><font size="2" face="Bookman Old Style" color="#6600CC">
		<b>Junction name</b></font>
        <input type="text" name="txtjunction" size="70" value="">
		&nbsp;&nbsp;&nbsp;
		<input type="submit" value="Submit" name="B1" >
		<!--
		<input type="button" value="Submit" name="B1" onClick="return validateForm(document.NetInfoJuncSelFrm);">
		-->
		</td>
	  </form>
      </tr>
    </table>
	</center>
<p>&nbsp;</p>
<div align="center" style="width: 1145; height: 16">
</div>
<p><b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="<%=STATweb%>ReportListing.jsp<%= paramStr %>">Back
to Planning Report List</a></font></u></b></p>
<br><br><br><br><br></td></tr></table>
</body>

</html>

