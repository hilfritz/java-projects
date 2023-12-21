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

   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "RS-001", rptType, true))
     return;
%>
<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 5.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Road Safety Eng - Counting Station Configuration</title>
<%@ include file="../webaddress.jsp"%>

<script language="javascript">
function selconfig(){
	var selroadtype;
	selroadtype = document.CtStnCfgFrm.SelRoadType.value;
	
	if(selroadtype == 1){
		location.href = "<%=D00003rs%>RDSEU701_ExWayCfg.jsp<%= paramStr %>";
	}
	else if(selroadtype == 2){
		location.href = "<%=D00003rs%>RDSEU701_ArtRdCfg.jsp<%= paramStr %>";
	}
	else if(selroadtype == 3){
		location.href = "<%=D00003rs%>RDSEU701_EACfg.jsp<%= paramStr %>";
	}
	
}

function popMsg(Msg){
	alert(Msg);
	top.document.location = "<%=STATweb%>Template.jsp";
}
</script>

</head>


<body background="../images/back.jpg" link="#800080" alink="#800080">
<%
	/*String deptId = (String) session.getAttribute("deptId"); 
	if(deptId == null){
		response.sendRedirect(STATweb + "CheckNull.jsp");
	}
	else if(deptId.equals("RDSEU")||deptId.equals("STAT")){*/
%>
<p><b><font color="#6600CC" size="3" face="Arial">ROAD SAFETY -
Counting Station Configuration</font></b></p>
<ul>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select a road type.</font></li>
</ul>
<p>&nbsp;&nbsp;</p>
<div align="center">
  <center>
   <form name="CtStnCfgFrm" method="POST" action="<%=D00003rs%>DispatchRDSEU1.jsp?Sel=1" target="main">
  <table border="1" cellpadding="0" cellspacing="0" width="100%" bordercolor="#990000">
    <tr>
      <td width = "100%" height="20" bgcolor="#000000" colspan ="3">
        <p align="center"><b>
        <font face="Bookman Old Style" size="2" color="#FFFFFF">Road Type</font>
        </b>
      </td>      
    </tr>
    <tr>
      <td width = "100%" height="30" bgcolor="#FFFF00" colspan = "3">
        <p align="center">
        <select size="1" name="SelRoadType" onchange="selconfig()">
        <option value="1">Select a Road type</option>
        <option value="1">Expressway</option>
        <option value="2">Arterial Road</option>	
        <option value="3">EMAS Arterial Road</option>
                 &nbsp; </select>
        </p>
      </td>      
    </tr>
  </center>
  </table>
  </form>
</div>
<p>&nbsp;&nbsp;<b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="<%=STATweb%>ReportListing.jsp<%= paramStr %>">Back to Road Safety Report List</a></font></u></b> </p>

</body>

</html>
