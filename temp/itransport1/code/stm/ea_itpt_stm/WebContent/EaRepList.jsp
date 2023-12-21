<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Emas Report List</title>
<script language="JavaScript">

</script>
</head>

<%@ include file="webaddress.jsp"%>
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
	else if(!deptId.equals("EA")&&(!deptId.equals("ITSC"))&&(!deptId.equals("STAT"))){
		response.sendRedirect(STATweb + "NotAuthorise.html");
	}
	else{													
%>

<%@ include file="SetActiveTime.jsp"%>

<div align="left">
  <table border="1" cellpadding="0" cellspacing="0" width="100%">
    <caption><b><font face="Arial" size="5" color="#6600CC"><img border="0" src="<%=IMAGEweb%>emas.gif" width="56" height="47">
      EA Report List&nbsp;</font></b></caption>
    <tr>
      <td bgcolor="#FFFFCC" width="45%" height="30"><font color="#000000" size="3">1.&nbsp;&nbsp;
        <a href="<%=STATweb%>DispatchEAL1.jsp?Sel=1">IR Other Information (Road Work / Obstacle /
        Miscellaneous)</a></font></td>
      <td bgcolor="#FFFFCC" width="451" height="30"><font color="#003399" size="2">Towing service for Road      
      Works/Obstacle/Miscellaneous on all EMAS Arterial Roads&nbsp;</font>     
      </td>
    </tr>
    <tr>
      <td bgcolor="#FFFFFF" width="45%" height="30" size="3">2.&nbsp;&nbsp; <a href="<%=STATweb%>DispatchEAL1.jsp?Sel=2">EMAS Arterial Towing Service</a></td>
   <td bgcolor="#FFFFFF" width="451" height="30"><font color="#003399" size="2">Towing service (action is TOW) for  
      Accident/Vehicle Breakdown of all EMAS Arterial Roads</font>     
</td>
    </tr>
    <tr>
      <td bgcolor="#FFFFCC" width="45%" height="30" size="3">3.&nbsp;&nbsp;<a href="<%=STATweb%>DispatchEAL1.jsp?Sel=3"> EMAS Arterial Operations Report</a></td>
    <td bgcolor="#FFFFCC" width="451" height="30"><font color="#003399" size="2">Operations and is only for  
      Accident/Vehicle Breakdown of all EMAS Arterial Roads</font>  
</td>
    </tr>
    <tr>
      <td bgcolor="#FFFFFF" width="45%" height="30" size="3">4.&nbsp;&nbsp; <a href="<%=STATweb%>DispatchEAL1.jsp?Sel=4">Late Response Cases For EMAS Arterial (Response Time exceeds thresholds
        )</a></td>
    <td bgcolor="#FFFFFF" width="451" height="30"><font color="#003399" size="2">Late response by EMAS Arterial recovery (exceeds thresholds)  
      for Accident / Vehicle Breakdown of all EMAS Arterial Corridors</font> 
</td>
    </tr>
    <tr>
      <td bgcolor="#FFFFCC" width="45%" height="30" size="3">5.&nbsp;&nbsp; <a href="<%=STATweb%>DispatchEAL1.jsp?Sel=5">Status Change Log</a></td>
    <td bgcolor="#FFFFCC" width="451" height="30"><font color="#003399" size="2">Commands sent to equipments for all EMAS Arterials in user specified period</font> 
</td>
    </tr>
    <tr>
      <td bgcolor="#FFFFFF" width="45%" height="30" size="3">6.&nbsp;&nbsp; <a href="<%=STATweb%>DispatchEAL1.jsp?Sel=6"> Overall Performance of Recovery Crew</a></td>
    <td bgcolor="#FFFFFF" width="451" height="30"><font color="#003399" size="2">Overall performance of recovery crew for      
      EMAS Arterial&nbsp;&nbsp;</font>     
</td>
    </tr>
    <tr>
      <td bgcolor="#FFFFCC" width="45%" height="30" size="3">7.&nbsp;&nbsp; <a href="<%=STATweb%>DispatchEAL1.jsp?Sel=7"> No. of Breakdown Vehicles</a></td>
    <td bgcolor="#FFFFCC" width="451" height="30"><font color="#003399" size="2">No of breakdown vehicles on an EMAS Arterial Corridor 
    on monthly basis</font> 
</td>
    </tr>    
    <tr>
      <td bgcolor="#FFFFFF" width="45%" height="30" size="3">8.&nbsp;&nbsp; <a href="<%=STATweb%>DispatchEAL1.jsp?Sel=8"> All Accident and Breakdown Vehicle Details</a></td>
    <td bgcolor="#FFFFFF" width="451" height="30"><font color="#003399" size="2">Accident and Breakdown details on a user  
      specified EMAS Arterial Corridor in a user specified month</font> 
</td>
    </tr>
    <tr>
      <td bgcolor="#FFFFCC" width="45%" height="30" size="3">9.&nbsp;&nbsp; <a href="<%=STATweb%>DispatchEAL1.jsp?Sel=9"> Operator Command Log</a></td>
    <td bgcolor="#FFFFCC" width="451" height="30"><font color="#003399" size="2">Commands sent by operators/duty officer</font> 
</td>
    </tr>    
    <tr>
      <td bgcolor="#FFFFFF" width="45%" height="30" size="3">10. <a href="<%=STATweb%>DispatchEAL1.jsp?Sel=10"> Histories - IR Log</a></td>
    <td bgcolor="#FFFFFF" width="451" height="30"><font color="#003399" size="2">Past Incident Records</font> 
</td>
    </tr>
    <tr>
      <td bgcolor="#FFFFCC" width="45%" height="30" size="3">11. <a href="<%=STATweb%>DispatchEAL1.jsp?Sel=11"> Traffic Measure Curves - FELS</a></td>
  <td bgcolor="#FFFFCC" width="451" height="30"><font color="#003399" size="2">Front End Logical Server measurement</font> 
</td>
    </tr>
    <tr>
      <td bgcolor="#FFFFFF" width="45%" height="30"><font color="#000000" size="3">12. <a href="<%=STATweb%>DispatchEAL1.jsp?Sel=12">EMAS Arterial Average Traffic Volume(Peak-Hours and Daily)</a></td>
    <td bgcolor="#FFFFFF" height="30"><font color="#003399" size="2">Shows the volume of selected corridor and camera ID on selected period. </font></td>
    </tr>
    <tr>
      <td bgcolor="#FFFFCC" width="45%" height="30" size="3">13. <a href="<%=STATweb%>DispatchEAL1.jsp?Sel=13"> LTM EMAS Arterial Response Performance Report</a></td>
    <td bgcolor="#FFFFCC" width="451" height="30"><font color="#003399" size="2">Show the response and clearance time of Incident Management Team</font> 
</td>
    </tr>
    <tr>
      <td bgcolor="#FFFFFF" width="45%" height="30" size="3">14. <a href="<%=STATweb%>DispatchEAL1.jsp?Sel=14"> LTM Overall EMAS Arterial Performance Report</a></td>
    <td bgcolor="#FFFFFF" width="451" height="30"><font color="#003399" size="2">Show the response and clearance time of Incident Management Team</font>     
</td>
    </tr>        
    <tr>
      <td bgcolor="#FFFFCC" width="45%" height="30" size="3">15. <a href="<%=STATweb%>DispatchEAL1.jsp?Sel=15"> PGS Report</a></td>
    <td bgcolor="#FFFFCC" width="451" height="30"><font color="#003399" size="2">Show the occupancy of 1 carpark during a selected period</font> 
</td>
    </tr>        
  </table>
</div>
<%
	}
%>
</body>

</html>
