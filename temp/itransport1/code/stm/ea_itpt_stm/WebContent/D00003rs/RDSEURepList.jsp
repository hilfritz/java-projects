<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 5.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Traffic Engineering Work Group Report List</title>
<script language="JavaScript">
<!--
document.onmouseover = function ( e ) {   
if ( !e ) e = window.event;   
var el = e.target ? e.target : e.srcElement;   
while ( el != null && el.tagName != "A" ) el = el.parentNode;   
if ( el == null ) return;   
if ( e.preventDefault ) e.preventDefault();   
else e.returnValue = true;};
-->
</script>
</head>

<%@ include file="../webaddress.jsp"%>
<%@ page language="java" import="java.io.*,java.sql.*,itransport.stm.*"%>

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
	String userName = (String) session.getAttribute("userId");
	
	if(deptId == null){
		response.sendRedirect(STATweb + "CheckNull.jsp");
	}
	else if(!deptId.equals("RDSEU")&&(!deptId.equals("STAT"))){
		response.sendRedirect(STATweb + "NotAuthorise.html");
	}
	else {
%>

<%@ include file="../SetActiveTime.jsp"%>

<div align="left">
  <table border="1" cellpadding="0" cellspacing="0" width="100%">
<!--    <caption><b><font size="5" color="#6600CC"><img border="0" src="<%=IMAGEweb%>TEWG.gif" width="56" height="47"> -->
<caption><b><font size="5" color="#6600CC">
      Road Safety <!--Security Department--> Report List&nbsp;</font></b></caption>
    <tr>
      <td bgcolor="#FFFFCC" width="50%" height="30"><font color="#000000" size="3">1.&nbsp;&nbsp;
       <a href="<%=D00003rs%>DispatchRDSEU1.jsp?Sel=1">EMAS - EMAS Arterial Counting Station Report</a></font></td>
      <td bgcolor="#FFFFCC" height="30"><font color="#003399" size="2">This report will provide the data from EMAS camera or TM station.</font>     
	</tr>
	<tr>
      <td bgcolor="#FFFFFF" width="50%" height="30"><font color="#000000" size="3">2.&nbsp;&nbsp;
        <a href="<%=D00003rs%>DispatchRDSEU1.jsp?Sel=2">Road Detector Report</a></font></td>
      <td bgcolor="#FFFFFF" height="30"><font color="#003399" size="2">This report will provide the data from GLIDE road detectors.</font>
      </td>
    </tr>
    <tr>
      <td bgcolor="#FFFFCC" width="50%" height="30"><font color="#000000" size="3">3.&nbsp;&nbsp;
        <a href="<%=D00003rs%>DispatchRDSEU1.jsp?Sel=3">Automatic Traffic Data Collection</a></font></td>
      <td bgcolor="#FFFFCC" height="30"><font color="#003399" size="2">Measure traffic flow on  
      various routes and road. Information is obtained from loops detector and  
      uploaded by user.</font>
      </td>
    </tr>
    <tr>
      <td bgcolor="#FFFFFF" width="50%" height="30"><font color="#000000" size="3">4.&nbsp;&nbsp;
        <a href="<%=D00003rs%>DispatchRDSEU1.jsp?Sel=4">Accident Record on Expressway and Arterial Road</a></font></td>
      <td bgcolor="#FFFFFF" height="30"><font color="#003399" size="2">This report will provide the accident data for EMAS and Arterial road.</font>
      </td>
    </tr>
  </table>
</div>
<%
	}
%>
</body>

</html>
