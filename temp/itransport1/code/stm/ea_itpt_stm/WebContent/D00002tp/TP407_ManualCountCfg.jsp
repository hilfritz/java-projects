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

   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "TP-005", rptType, true))
      return;

%>

<html>
<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>PLANNING - Adhoc Survey Manual Count</title>

<script language="JavaScript" src="../DateSelect.js"></script>
<script language="JavaScript" src="../DateCfg.js"></script>
<%@ include file="../webaddress.jsp"%>
<script language="javascript">
function popMsg(Msg){
	alert(Msg);
	top.document.location =  "<%=STATweb%>Template.jsp";
}

function popDisable()
{
	alert('Please use the date icon to select a date');
	document.location = "TP407_ManualCountCfg.jsp";
}

function selected1(type)
{
	var url="";
	var value="";

	if(type == 1)		value=document.ManCountCfgFrm.SelSurveyDate.value;
	else if(type == 2)	value=document.ManCountCfgFrm.SelAssignNo.value;
	else if(type == 3)	value=document.ManCountCfgFrm.SelSurveyLoc.value;

	url = "DispatchTPL2.jsp?Sel=9&Type=" + type + "&Value=" + value;
	document.location = url;
}

</script>
</head>

<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

<body background="../images/back.jpg" link="#800080" alink="#800080">
<%
	/*String deptId = (String) session.getAttribute("deptId"); 
	if(deptId == null)
	{
		response.sendRedirect("CheckNull.jsp");
	}
	else if(deptId.equals("TP")||deptId.equals("STAT"))
	{*/

		String sqlquery = "SELECT SURVEY_DATE FROM TM_MANUAL_COUNT";
%>

<p><b><font color="#6600CC" size="3" face="Arial">PLANNING - Adhoc Survey Manual Count</font></b></p>
<ul>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select the Survey Date / Assignment Number / Survey Location</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit
    button to confirm.</font></li>
</ul>
     <table border="1" cellpadding="0" cellspacing="0" width="500">
      <tr>
        <td colspan="3" align="center" bgcolor="#FFCCFF" width="496"><b><font color="#6600CC">Select
          by</font></b></td>
      </tr>
      <tr>
	  <form name="ManCountFrm1" method="POST" action="TP407_SearchBy.jsp?SearchBy=Date" target="main">
        <td width="120" bgcolor="#FFCCCC"><b>Survey Date</b></td>
        <td width="300" bgcolor="#FFCCCC">
        <input type="text" name="datebox1" size="10" value="dd/mm/yyyy" onFocus="javascript:popDisable()";>
		<a href="javascript:show_calendar('ManCountFrm1.datebox1');"
      onmouseover="window.status='Date Picker';return true;"
      onmouseout="window.status='';return true;"><img
      src="../images/show-calendar.gif" width="24" height="22" border="0"></a></td>
        <td width="80" bgcolor="#FFCCCC" align="center" valign="middle"><input type="submit" value="Submit" name="B1"></td>
	</form>
      </tr>
      <tr>
	   <form name="ManCountFrm2" method="POST" action="TP407_SearchBy.jsp?SearchBy=AssNo" target="main">
      <td width="120" bgcolor="#FFCCCC">
          <b>Assign. No.</b></td>
        <td width="300" bgcolor="#FFCCCC">
         <input type="text" name="SelAssNo" size="10"></td>
        <td width="80" bgcolor="#FFCCCC" align="center" valign="middle">
          <input type="submit" value="Submit" name="B2"></td>
		</form>
      </tr>
      <tr>
	   <form name="ManCountFrm3" method="POST" action="TP407_SearchBy.jsp?SearchBy=Loc" target="main">
        <td width="120" bgcolor="#FFCCCC">
          <b>Survey Location</b></td>
        <td width="300" bgcolor="#FFCCCC">   
          <input type="text" name="SelLoc" size="40"></td>
        <td width="80" bgcolor="#FFCCCC" align="center" valign="middle">
          <input type="submit" value="Submit" name="B3"></td>
		  </form>
      </tr>
    </table>
  </form>
&nbsp;


<p><b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="<%=STATweb%>ReportListing.jsp<%= paramStr %>">Back
to Planning Report List</a></font></u></b></p>

</body>

</html>

