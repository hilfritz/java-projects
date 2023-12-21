<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 5.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Road Safety Eng - Arterial Road Counting Station Report</title>

<script language="JavaScript" src="../DateSelect.js"></script>
<script language="JavaScript" src="../DateCfg.js"></script>
</head>

<%@ include file="../webaddress.jsp"%> <%@ page language="java" import="java.sql.*,itransport.stm.*" %>
<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean">
</jsp:useBean>


<script language="javascript">
function popMsg(Msg){
	alert(Msg);
	top.document.location = "<%=STATweb%>Template.html";
}

function popDisable(){
	alert('Please use the date icon to select a date');
	//document.location = "<%=D00003rs%>/RDSEU701_ArRdCfg.jsp";
}
</script>


<body background="<%=IMAGEweb%>back.jpg" link="#800080" alink="#800080">

<%
	String deptId = (String) session.getAttribute("deptId"); 
	if(deptId == null){
		response.sendRedirect(STATweb + "CheckNull.jsp");
	}
	else if(deptId.equals("RDSEU")||deptId.equals("ITSC")||deptId.equals("STAT")){
		
%>
<p><b><font color="#6600CC" size="3" face="Arial">ROAD SAFETY ENG - Arterial Road 
Counting Station Report</font></b></p>
<ul>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select Survey Date 
  / Survey Location</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit button 
  to confirm.</font></li>
</ul>
<table border="1" cellpadding="0" cellspacing="0" width="100%" bordercolor="#800000">
  <tr>
    <td width="100%" height="20" align="center" bgcolor="#000000" colspan="3">
    <b><font face="Bookman Old Style" size="2" color="#FFFFFF">Select by</font></b>
    </td>
  </tr>
  <tr>
    <form name="CtStnArdRdFrm1" method="POST" action="<%=STATweb%>rdseu/RDSEU701_ArRdCfg_SearchBy.jsp?SearchBy=Date" target="main">
      <td width="30%" bgcolor="#FFFF00"><b>
      <font face="Bookman Old Style" size="2" color="#6600CC">Survey Date</font>
      </b></td>
      <td width="50%" bgcolor="#FFFF00">
      <input type="text" name="datebox1" size="10" value="dd/mm/yyyy" onFocus="javascript:popDisable()" ;>
      <a href="javascript:show_calendar('CtStnArdRdFrm1.datebox1');" onmouseover="window.status='Date Picker';return true;" onmouseout="window.status='';return true;">
      <img src="<%=IMAGEweb%>show-calendar.gif" width="24" height="22" border="0"></a></td>
      <td width="20%" bgcolor="#FFFF00" align="center" valign="middle">
      <input type="submit" value="Submit" name="B1" style="float: left"></td>
    </form>
  </tr>
  <tr>
    <form name="CtStnArdRdFrm2" method="POST" action="<%=D00003rs%>/RDSEU701_ArRdCfg_SearchBy.jsp?SearchBy=Loc" target="main">
      <td width="30%" bgcolor="#FFFF00"><b>
      <font face="Bookman Old Style" size="2" color="#6600CC">Survey Location</font>
      </b></td>
      <td width="50%" bgcolor="#FFFF00">
      <input type="text" name="SelLoc" size="40"></td>
      <td width="20%" bgcolor="#FFFF00" align="center" valign="middle">
      <input type="submit" value="Submit" name="B3" style="float: left"></td>
    </form>
  </tr>
</table>
&nbsp;
<p><b><u><font face="Bookman Old Style" size="3" color="#990000">
<a href="<%=D00003rs%>/DispatchRDSEU1.jsp?Sel=1">Back to Road Safety Eng Counting 
Station Configuration</a></font></u></b> <%
	}
	else{
%>
<script>popMsg('Request denied!!')</script>
<%
	}
%> </p>

</body>

</html>
