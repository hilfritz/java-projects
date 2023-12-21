<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Emas Report List</title>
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
	else if(!deptId.equals("EMAS")&&(!deptId.equals("ITSC"))&&(!deptId.equals("STAT"))){
		response.sendRedirect(STATweb + "NotAuthorise.html");
	}
	else{													
%>

<%@ include file="SetActiveTime.jsp"%>

<div align="left">
  <table border="1" cellpadding="0" cellspacing="0" width="100%">
    <caption><b><font face="Arial" size="5" color="#6600CC"><img border="0" src="<%=IMAGEweb%>emas.gif" width="56" height="47">
      EMAS Report List&nbsp;</font></b></caption>
    <tr>
      <td bgcolor="#FFFFCC" width="45%" height="30"><font color="#000000" size="3">1.&nbsp;&nbsp;
        <a href="<%=STATweb%>DispatchEML1.jsp?Sel=1">IR Other Information (Road Work / Obstacle /
        Miscellaneous)</a></font></td>
      <td bgcolor="#FFFFCC" width="451" height="30"><font color="#003399" size="2">Towing service for Road      
      Works/Obstacle/Miscellaneous on all expressways&nbsp;</font>     
      </td>
    </tr>
    <tr>
      <td bgcolor="#FFFFFF" width="45%" height="30" size="3">2.&nbsp;&nbsp; <a href="<%=STATweb%>DispatchEML1.jsp?Sel=2">Expressway Towing Service</a></td>
   <td bgcolor="#FFFFFF" width="451" height="30"><font color="#003399" size="2">Towing service (action is TOW) for  
      Accident/Vehicle Breakdown of all expressways</font>     
</td>
    </tr>
    <tr>
      <td bgcolor="#FFFFCC" width="45%" height="30" size="3">3.&nbsp;&nbsp;<a href="<%=STATweb%>DispatchEML1.jsp?Sel=3"> Expressway Operations Report</a></td>
    <td bgcolor="#FFFFCC" width="451" height="30"><font color="#003399" size="2">Operations and is only for  
      Accident/Vehicle Breakdown of all expressways and Tunnels</font>  
</td>
    </tr>
    <tr>
      <td bgcolor="#FFFFFF" width="45%" height="30" size="3">4.&nbsp;&nbsp; <a href="<%=STATweb%>DispatchEML1.jsp?Sel=4">Tunnel Operations Report</a></td>
    <td bgcolor="#FFFFFF" width="451" height="30"><font color="#003399" size="2">CTE/FCT/WSV Tunnel operations,&nbsp;
      only for Accident/Vehicle Breakdown</font>  
</td>
    </tr>
    <tr>
      <td bgcolor="#FFFFCC" width="45%" height="30" size="3">5.&nbsp;&nbsp; <a href="<%=STATweb%>DispatchEML1.jsp?Sel=5">Late Response Cases For Expressway (Response Time exceeds thresholds
        )</a></td>
    <td bgcolor="#FFFFCC" width="451" height="30"><font color="#003399" size="2">Late response by EMAS recovery (exceeds thresholds)  
       for Accident / Vehicle Breakdown of all expressways and tunnels</font> 
</td>
    </tr>
<!--
    <tr>
      <td bgcolor="#FFFFFF" width="45%" height="30" size="3">6.&nbsp;&nbsp; <a href="<%=STATweb%>DispatchEML1.jsp?Sel=6">Late Response Cases For Tunnel (Response Time &gt; 10
        Mins)</a></td>
    <td bgcolor="#FFFFFF" width="451" height="30"><font color="#003399" size="2">Late response by EMAS recovery &gt; 1o  
      mins for Accident / Vehicle Breakdown of CTE Tunnel only</font>  
</td>
    </tr>
-->
    <tr>
      <td bgcolor="#FFFFFF" width="45%" height="30" size="3">6.&nbsp;&nbsp; <a href="<%=STATweb%>DispatchEML1.jsp?Sel=7">Summary Of Expressway Report</a></td>
    <td bgcolor="#FFFFFF" width="451" height="30"><font color="#003399" size="2">Summary information of Accident / Vehicle  
      Breakdown</font>
	</td>
    </tr>
<!--
    <tr>
      <td bgcolor="#FFFFFF" width="45%" height="30" size="3">8.&nbsp;&nbsp; <a href="<%=STATweb%>DispatchEML1.jsp?Sel=8">Statistical Calculation</a></td>
   <td bgcolor="#FFFFFF" width="451" height="30"><font color="#003399" size="2">Statistical computations for all  
      expressways</font>
	</td>
    </tr>
-->
    <tr>
      <td bgcolor="#FFFFCC" width="45%" height="30" size="3">7.&nbsp;&nbsp; <a href="<%=STATweb%>DispatchEML1.jsp?Sel=9">Status Change Log</a></td>
    <td bgcolor="#FFFFCC" width="451" height="30"><font color="#003399" size="2">Commands sent to
      equipments for all  
      expressways in user specified period</font> 
	</td>
    </tr>
	
    <tr>
      <td bgcolor="#FFFFFF" width="45%" height="30" size="3">8.&nbsp;&nbsp; <a href="<%=STATweb%>DispatchEML1.jsp?Sel=10"> Overall Performance of Recovery Crew (Open Expressways and Tunnels)</a></td>
    <td bgcolor="#FFFFFF" width="451" height="30"><font color="#003399" size="2">Overall performance of recovery crew for      
      Open Expressways and Tunnels&nbsp;&nbsp;</font>     
	</td>
    </tr>
<!--	
    <tr>
      <td bgcolor="#FFFFCC" width="45%" height="30" size="3">10. <a href="<%=STATweb%>DispatchEML1.jsp?Sel=11"> Overall Performance of Recovery Crew
        (CTE Tunnel)</a></td>
    <td bgcolor="#FFFFCC" width="451" height="30"><font color="#003399" size="2">Overall performance of recovery crew for  
      CTE Tunnel</font> 
	</td>
    </tr>
-->
    <tr>
      <td bgcolor="#FFFFCC" width="45%" height="30" size="3">9.&nbsp;&nbsp; <a href="<%=STATweb%>DispatchEML1.jsp?Sel=12"> No. of Breakdown Vehicles</a></td>
	  <td bgcolor="#FFFFCC" width="451" height="30"><font color="#003399" size="2">No of breakdown vehicles on an expressway  
      on monthly basis</font> 
	  </td>
    </tr>
	
    <tr>
      <td bgcolor="#FFFFFF" width="45%" height="30" size="3">10.<a href="<%=STATweb%>DispatchEML1.jsp?Sel=13"> Accident along Expressway</a></td>
    <td bgcolor="#FFFFFF" width="451" height="30"><font color="#003399" size="2">No of accidents on an expressway on      
      monthly basis&nbsp;</font>     
	</td>
    </tr>
	
    <tr>
      <td bgcolor="#FFFFCC" width="45%" height="30" size="3">11.<a href="<%=STATweb%>DispatchEML1.jsp?Sel=14"> All Accident and Breakdown Vehicle Details</a></td>
    <td bgcolor="#FFFFCC" width="451" height="30"><font color="#003399" size="2">Accident and Breakdown details on a user  
      specified expressway in a user specified month</font> 
</td>
    </tr>
    <tr>
      <td bgcolor="#FFFFFF" width="45%" height="30" size="3">12.<a href="<%=STATweb%>DispatchEML1.jsp?Sel=15"> Operator Command Log</a></td>
    <td bgcolor="#FFFFFF" width="451" height="30"><font color="#003399" size="2">Commands sent by operators/duty officer</font> 
</td>
    </tr>
    <tr>
      <td bgcolor="#FFFFCC" width="45%" height="30" size="3">13.<a href="<%=STATweb%>DispatchEML1.jsp?Sel=16"> Technical Alarm Log</a></td>
    <td bgcolor="#FFFFCC" width="451" height="30"><font color="#003399" size="2">Technical Alarms Log & Reading Alarms Log for Expressways and Tunnels (CTE/FCT/WSV)</font> 
</td>
    </tr>
    <tr>
      <td bgcolor="#FFFFFF" width="45%" height="30" size="3">14.<a href="<%=STATweb%>DispatchEML1.jsp?Sel=17"> Histories - IR Log</a></td>
    <td bgcolor="#FFFFFF" width="451" height="30"><font color="#003399" size="2">Past Incident Records</font> 
</td>
    </tr>
    <tr>
      <td bgcolor="#FFFFCC" width="45%" height="30" size="3">15.<a href="<%=STATweb%>DispatchEML1.jsp?Sel=18"> Tunnel Equipment Measure Curves - PMCS</a></td>
    <td bgcolor="#FFFFCC" width="451" height="30"><font color="#003399" size="2">Plant Monitoring Controller Server  
      measurement</font>
</td>
    </tr>
    <tr>
      <td bgcolor="#FFFFFF" width="45%" height="30" size="3">16.<a href="<%=STATweb%>DispatchEML1.jsp?Sel=19"> Traffic Measure Curves - FELS</a></td>
  <td bgcolor="#FFFFFF" width="451" height="30"><font color="#003399" size="2">Front End Logical Server measurement</font> 
</td>
    </tr>
    <tr>
      <td bgcolor="#FFFFCC" width="45%" height="30" size="3">17.<a href="<%=STATweb%>DispatchEML1.jsp?Sel=20"> Traffic Alert Log</a></td>
    <td bgcolor="#FFFFCC" width="451" height="30"><font color="#003399" size="2">Traffic Alert report</font> 
</td>
    </tr>
<!--
    <tr>
      <td bgcolor="#FFFFCC" width="45%" height="30" size="3">21. <a href="<%=STATweb%>DispatchEML1.jsp?Sel=21"> Maintenance Report For EMAS Equipment and Connection</a></td>
    <td bgcolor="#FFFFCC" width="451" height="30"><font color="#003399" size="2">Provides the equipment fault information of EMAS and connection with EMAS</font> 
	</td>
    </tr>
-->
    <tr>
      <td bgcolor="#FFFFFF" width="45%" height="30"><font color="#000000" size="3">18. 
        <a href="<%=STATweb%>DispatchTEL1.jsp?Sel=1">Expressway Network Performance Analysis</a></font></td>
      <td bgcolor="#FFFFFF" height="30"><font color="#003399" size="2">Shows the Level Of Service (LOS) of the selected 
expressway during selected period.</font>     
      </td>
    </tr>
    <tr>
      <td bgcolor="#FFFFCC" width="45%" height="30"><font color="#000000" size="3">19.  <a href="<%=STATweb%>D
ispatchTEL1.jsp?Sel=2">Arterial Road Network Performance Analysis</a></td>
    <td bgcolor="#FFFFCC" height="30"><font color="#003399" size="2">Shows the Level Of Service (LOS) of the selected Ar
terial Road on selected date.</font>     
	</td>
    </tr>

    <tr>
      <td bgcolor="#FFFFFF" width="45%" height="30"><font color="#000000" size="3">20.  <a href="<%=STATweb%>DispatchEML1.jsp?Sel=24">Expressway Average Traffic Volume(Peak-Hours and Daily)</a></td>
    <td bgcolor="#FFFFFF" height="30"><font color="#003399" size="2">Shows the volume of selected expressway and camera ID on selected period. </font></td>
    </tr>
<!--
    <tr>
      <td bgcolor="#FFFFCC" width="45%" height="30"><font color="#000000" size="3">25.  <a href="<%=STATweb%>DispatchEML1.jsp?Sel=25">FCT Operations Report</a></td>
    <td bgcolor="#FFFFCC" height="30"><font color="#003399" size="2">FCT operation report shows FCT traffic volume,vehicle breakdown details,usage of SOS,incident management performance, traffic congestion, etc</font></td>
    </tr>
-->
    <tr>
    <td bgcolor="#FFFFCC" width="45%" height="30"><font color="#000000" size="3">21.  <a href="<%=STATweb%>DispatchEML1.jsp?Sel=26">LTM Expressway Response Performance Report</a></td>
    <td bgcolor="#FFFFCC" height="30"><font color="#003399" size="2">Shows the response and clearance time of Incident Management Team within thresholds. </font></td>
    </tr>
	
    <tr>
    <td bgcolor="#FFFFFF" width="45%" height="30"><font color="#000000" size="3">22.  <a href="<%=STATweb%>DispatchEML1.jsp?Sel=27">LTM Overall Expressway Performance Report </a></td>
    <td bgcolor="#FFFFFF" height="30"><font color="#003399" size="2">Shows the response and clearance time of Incident Management Team. </font></td>
    </tr>
	
  </table>
</div>
<%
	}
%>
</body>

</html>
