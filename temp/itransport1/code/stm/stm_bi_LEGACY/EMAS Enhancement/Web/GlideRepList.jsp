<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Glide Report List</title>
</head>

<%@ include file="webspecifics.jsp"%>
<%@ page language="java" import="java.io.*,java.sql.*,itpt.stm.*"%>

<script language="javascript">
function popNoLogOn(AlertMsg){
	alert(AlertMsg);
	top.document.location="<%=STATweb%>TMLogOn.jsp";
}
function popTimeOut(){
	alert("Session Time Out");
	top.document.location="<%=STATweb%>LogOff.jsp";
}

function popMsg(AlertMsg){
	alert(AlertMsg);
}

</script>

<body link="#000000" vlink="#000000" alink="#000000" bgcolor="#CCCCFF">

<%
	String deptId = (String) session.getAttribute("deptId"); 
	String accLevel = (String) session.getAttribute("accLevel"); 
	String userName = (String) session.getAttribute("userId");
	if(deptId == null){
		response.sendRedirect(STATweb + "CheckNull.jsp");
	}
	else if(!deptId.equals("GLIDE")&&(!deptId.equals("ITSC"))&&(!deptId.equals("STAT"))){
		response.sendRedirect(STATweb + "NotAuthorise.html");
	}
	else{

%>

<%@ include file="SetActiveTime.jsp"%>

<div align="left">
  <table border="1" cellpadding="0" cellspacing="0" width="100%">
    <caption><b><font face="Arial" size="5" color="#2e4057"><img border="0" src="<%=IMAGEweb%>glide.gif" width="48" height="47">GLIDE Report List</font></b></caption>
    <tr>
      <td bgcolor="#FFFFCC" width="40%" height="30"><font color="#000000" size="3">1.&nbsp;&nbsp; <a href="<%=STATweb%>DispatchGLL1.jsp?Sel=6">Intersection Inventory Quarterly Report</a></font></td>
      <td bgcolor="#FFFFCC" height="30"><font color="#003399" size="2">This
        report shows the GLIDE inventory for the user specified quarter</font></td>
    </tr>
    <tr>
      <td bgcolor="#FFFFFF" width="40%" height="30"><font color="#000000" size="3">2.&nbsp;&nbsp; <a href="<%=STATweb%>DispatchGLL1.jsp?Sel=7">Fault Detector Report</a></font></td>
      <td bgcolor="#FFFFFF" height="30"><font color="#003399" size="2">This
        report shows all SA No and Region with 0 traffic count in last 8 hours</font></td>
    </tr>

  </table>
</div>
<%
	}
%>
</body>

</html>
