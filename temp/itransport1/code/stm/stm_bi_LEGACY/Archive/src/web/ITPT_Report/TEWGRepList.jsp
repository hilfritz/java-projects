<html>
<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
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
	top.document.location="<%=ITPTReport%>TMLogOn.jsp";
}
function popTimeOut(){
	alert("Session Time Out");
	top.document.location="<%=ITPTReport%>LogOff.jsp";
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
		response.sendRedirect(ITPTReport + "CheckNull.jsp");
	}
	else if(!deptId.equals("TEWG")&&(!deptId.equals("ITSC"))&&(!deptId.equals("STAT"))){
		response.sendRedirect(ITPTReport + "NotAuthorise.html");
	}
	else{
%>

<%@ include file="SetActiveTime.jsp"%>

<div align="left">
  <table border="1" cellpadding="0" cellspacing="0" width="100%">
<!--    <caption><b><font size="5" color="#6600CC"><img border="0" src="<%=IMAGEweb%>TEWG.gif" width="56" height="47"> -->
<caption><b><font size="5" color="#6600CC">
      i-transport PLATFORM Report List&nbsp;</font></b></caption>
    
	<!--
	<tr>
      <td bgcolor="#FFFFCC" width="50%" height="30"><font color="#000000" size="3">1.&nbsp;&nbsp;
        <a href="<%=ITPTReport%>TEWG1_ITEquipFault.jsp">Maintenance Report For i-transport Equipments</a></font></td>
      <td bgcolor="#FFFFCC" height="30"><font color="#003399" size="2">Shows the Level Of Service (LOS) of i-transport equipments of selected date.</font>     
      </td>
	</tr>
	-->
	<tr>
      <td bgcolor="#FFFFFF" width="40%" height="30"><font color="#000000" size="3">1.&nbsp;&nbsp;
        <a href="<%=ITPTReport%>DispatchITP1.jsp?Sel=1">EMAS Raw Data Report</a></font></td>
      <td bgcolor="#FFFFFF" height="30" width="500"><font color="#003399" size="2">Traffic raw data of types (Speed/Occupancy/Headway/Volume) by counting stations for EMAS</font>     
      </td>
	</tr>
	<tr>
      <td bgcolor="#FFFFCC" width="40%" height="30"><font color="#000000" size="3">2.&nbsp;&nbsp;
        <a href="<%=ITPTReport%>DispatchITP1.jsp?Sel=2">ERP Raw Data Report</a></font></td>
      <td bgcolor="#FFFFCC" height="30" width="500"><font color="#003399" size="2">Traffic raw data of types (Speed/Occupancy/Volume) by gantry for ERP</font>     
      </td>
	</tr>
	<tr>
      <td bgcolor="#FFFFFF" width="40%" height="30"><font color="#000000" size="3">3.&nbsp;&nbsp;
        <a href="<%=ITPTReport%>DispatchITP1.jsp?Sel=3">GLIDE Raw Data Report</a></font></td>
      <td bgcolor="#FFFFFF" height="30" width="500"><font color="#003399" size="2">Traffic raw data of types (Speed/Occupancy/Volume) by junction for GLIDE</font>     
      </td>
	</tr>
	<tr>
      <td bgcolor="#FFFFCC" width="40%" height="30"><font color="#000000" size="3">4.&nbsp;&nbsp;
        <a href="<%=ITPTReport%>DispatchITP1.jsp?Sel=4">Traffic Scan Raw Data Report</a></font></td>
      <td bgcolor="#FFFFCC" height="30" width="500"><font color="#003399" size="2">Traffic raw data by link id for Traffic Scan</font>     
      </td>
	</tr>
	<tr>
      <td bgcolor="#FFFFFF" width="40%" height="30"><font color="#000000" size="3">5.&nbsp;&nbsp;
        <a href="<%=ITPTReport%>DispatchITP1.jsp?Sel=5">EMAS Arterial Raw Data Report</a></font></td>
      <td bgcolor="#FFFFFF" height="30" width="500"><font color="#003399" size="2">Traffic raw data of types (Speed/Occupancy/Headway/Volume/Vehicle classification count) by detection camera for EMAS Arterial</font>     
      </td>
	</tr>
	<tr>
      <td bgcolor="#FFFFCC" width="40%" height="30"><font color="#000000" size="3">6.&nbsp;&nbsp;
        <a href="<%=ITPTReport%>DispatchITP1.jsp?Sel=6">KPE Raw Data Report</a></font></td>
      <td bgcolor="#FFFFCC" height="30" width="500"><font color="#003399" size="2">Traffic raw data of types (Speed/Occupancy/Headway/Volume) by AID camera for KPE</font>     
      </td>
	</tr>
	<tr>
      <td bgcolor="#FFFFFF" width="40%" height="30"><font color="#000000" size="3">7.&nbsp;&nbsp;
        <a href="<%=ITPTReport%>DispatchITP1.jsp?Sel=7">WSV Raw Data Report</a></font></td>
      <td bgcolor="#FFFFFF" height="30" width="500"><font color="#003399" size="2">Traffic raw data of types (Speed/Occupancy/Headway/Volume) by detection camera for WSV</font>     
      </td>
	</tr>
	<tr>
      <td bgcolor="#FFFFCC" width="40%" height="30"><font color="#000000" size="3">8.&nbsp;&nbsp;
        <a href="<%=ITPTReport%>DispatchITP1.jsp?Sel=8">CTE Raw Data Report</a></font></td>
      <td bgcolor="#FFFFCC" height="30" width="500"><font color="#003399" size="2">Traffic raw data of types (Speed/Occupancy/Headway/Volume) by counting stations for CTE</font>     
      </td>
	</tr>
	<tr>
      <td bgcolor="#FFFFFF" width="40%" height="30"><font color="#000000" size="3">9.&nbsp;&nbsp;
        <a href="<%=ITPTReport%>DispatchITP1.jsp?Sel=9">FCT Raw Data Report</a></font></td>
      <td bgcolor="#FFFFFF" height="30" width="500"><font color="#003399" size="2">Traffic raw data of types (Speed/Occupancy/Headway/Volume) by counting stations/detection camera for FCT</font>     
      </td>
    </tr>
  </table>
</div>
<%
	}
%>
</body>

</html>
