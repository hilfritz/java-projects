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
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>EXPRESSWAY - Statistical Calculation</title>
<%@ include file="../webaddress.jsp"%>

<script language="javascript">
function selconfig(){
	var seltype;

	seltype = document.SttCalRepCfgFrm.SelType.value;
	if(seltype == 1){
		//document.write ("EMAS208_Location.jsp");
		location.href = "<%=EMASReport%>EMAS208_Location.jsp<%= paramStr %>";
	}
	else if(seltype == 2){
		location.href = "<%=EMASReport%>EMAS208_Time.jsp<%= paramStr %>";
	}
	else if(seltype == 3){
		location.href = "<%=EMASReport%>EMAS208_Source.jsp<%= paramStr %>";
	}
	else if(seltype == 4){
		location.href = "<%=EMASReport%>EMAS208_Type.jsp<%= paramStr %>";
	}
}

function popMsg(Msg){
	alert(Msg);
	top.document.location = "<%=EMASReport%>Template.jsp";
}
</script>
</head>

<body background="<%=IMAGEweb%>back.jpg" link="#800080" alink="#800080">
<%
	/*String deptId = (String) session.getAttribute("deptId"); 
	if(deptId == null){
		response.sendRedirect(EMASReport + "CheckNull.jsp");
	}
	else if(deptId.equals("EMAS")||deptId.equals("ITSC")||deptId.equals("STAT")){*/
%>
<p><b><font color="#6600CC" size="3" face="Arial">EXPRESSWAY -
Statistical Calculation</font></b></p>
<ul>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select a report type.</font></li>
</ul>
<p>&nbsp;&nbsp;</p>
<div align="center">
  <center>
   <form name="SttCalRepCfgFrm" method="POST" action="<%=EMASReport%>DispatchEML2.jsp?Sel=8" target="main">
  <table border="1" cellpadding="0" cellspacing="0" width="400" bordercolor="#990000">
    <tr>
      <td height="20" bgcolor="#000000">
        <p align="center"><b>
        <font face="Bookman Old Style" size="2" color="#FFFFFF">Report Type</font>
        </b>
      </td>      
    </tr>
    <tr>
      <td height="30" bgcolor="#FFFF00">
        <p align="center">
        <select size="1" name="SelType" onchange="selconfig()">
        <option value="1">Select a type</option>
        <option value="1">Event Statistic according to Location</option>
        <option value="2">Event Statistic according to Time of the day</option>
		<option value="3">Event Statistic according to Event Source</option>
        <option value="4">Event Statistic according to Event Type</option>
        &nbsp; </select>
        </p>
      </td>      
    </tr>
  </center>
  </table>
  </form>
</div>
<p>&nbsp;&nbsp;<b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="<%=EMASReport%>ReportListing.jsp<%= paramStr %>">Back
to EMAS Report List</a></font></u></b> </p>

</body>
</html>

