<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Traffic Management Report List</title>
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
	String accLevel = (String) session.getAttribute("accLevel"); 
	String deptId = (String) session.getAttribute("deptId"); 
	String userName = (String) session.getAttribute("userId");
	
	if(deptId == null){
		response.sendRedirect(STATweb + "CheckNull.jsp");
	}
	else if(!deptId.equals("TM")&&(!deptId.equals("STAT"))){
		response.sendRedirect(STATweb + "NotAuthorise.html");
	}
	else{
		
%>

<%@ include file="SetActiveTime.jsp"%>

<div align="left">
  <table border="1" cellpadding="0" cellspacing="0" width="100%" height="29">
    <caption><b><font face="Arial" size="5" color="#6600CC"><img border="0" src="<%=IMAGEweb%>manage.gif" width="48" height="47">
      Traffic Management
Report List</font></b></caption>
    <tr>
      <td bgcolor="#FFFFCC" width="40%" height="30"><font color="#000000" size="3">1.&nbsp;&nbsp; <a href="DispatchTML1.jsp?Sel=1">ERP Trigger</a></font></td>
      <td bgcolor="#FFFFCC" width="896" height="30"><font color="#003399" size="2">Weekly average speed along the
      stretch of road and current ERP rate, CBD Saturday report will be  
      associated with selected week</font> 
      </td>
    </tr>
    <tr>
      <td bgcolor="#FFFFFF" width="40%" height="30"><font color="#000000" size="3">2.&nbsp;&nbsp; <a href="DispatchTML1.jsp?Sel=2">ERP Report</a></font></td>
      <td bgcolor="#FFFFFF" width="896" height="30"><font color="#003399" size="2">Summary of ERP rate changes,  
      speed and volume along the ERP gantry before and after ERP rate changed,  
      CBD Saturday report will be associated with selected week</font> 
      </td>
    </tr>
    <tr>
      <td bgcolor="#FFFFCC" width="40%" height="30"><font color="#000000" size="3">3.&nbsp;&nbsp; <a href="DispatchTML1.jsp?Sel=3">ERP Rate Review</a></font></td>
      <td bgcolor="#FFFFCC" width="896" height="30"><font color="#003399" size="2">Current ERP rate and average  
      speed along the ERP gantry, CBD Saturday report will be associated with  
      selected week</font> 
      </td>
    </tr>
    <tr>
      <td bgcolor="#FFFFFF" width="40%" height="30"><font color="#000000" size="3">4.&nbsp;&nbsp; <a href="DispatchTML1.jsp?Sel=4">Traffic Conditions In The
        Restricted Zone</a></font></td>
      <td bgcolor="#FFFFFF" width="896" height="30"><font color="#003399" size="2">Traffic volume entering the  
      restricted zone for user selected 2 months</font> 
      </td>
    </tr>
    <tr>
      <td bgcolor="#FFFFCC" width="40%" height="30"><font color="#000000" size="3">5.&nbsp;&nbsp; <a href="DispatchTML1.jsp?Sel=5">Level Of Service (LOS) Of
        Major Expressway</a></font></td>
      <td bgcolor="#FFFFCC" width="896" height="30"><font color="#003399" size="2">Level of service (average  
      speed) for expressways during morning or evening peak period of 3 months</font> 
      </td>
    </tr>
    <tr>
      <td bgcolor="#FFFFFF" width="40%" height="30"><font color="#000000" size="3">6.&nbsp;&nbsp; <a href="DispatchTML1.jsp?Sel=6">ERP Reduction Report</a></font></td>
      <td bgcolor="#FFFFFF" width="896" height="30"><font color="#003399" size="2">Average speed in the RZ or  
      along the ERP gantry during ERP operation period, CBD Saturday report will  
      be associated with selected week</font> 
      </td>
    </tr>
    <tr>
      <td bgcolor="#FFFFCC" width="40%" height="30"><font color="#000000" size="3">7.&nbsp;&nbsp; <a href="DispatchTML1.jsp?Sel=7">Traffic Scan Routes -
        Phase 2B Monitoring Points (fixed route)</a></font></td>
      <td bgcolor="#FFFFCC" width="896" height="30"><font color="#003399" size="2">Average speed along the  
      pre-fixed routes</font>  
      </td>
    </tr>
    <tr>
      <td bgcolor="#FFFFFF" width="40%" height="30"><font color="#000000" size="3">8.&nbsp;&nbsp; <a href="DispatchTML1.jsp?Sel=8">Traffic Scan Routes -
        Evening Speeds (fixed route)</a></font></td>
      <td bgcolor="#FFFFFF" width="896" height="30"><font color="#003399" size="2">Average evening speed along  
      the pre-fixed routes</font>  
      </td>
    </tr>
    <tr>
      <td bgcolor="#FFFFCC" width="40%" height="30"><font color="#000000" size="3">9.&nbsp;&nbsp; <a href="DispatchTML1.jsp?Sel=9">Adhoc Survey Manual Count</a></font></td>
      <td bgcolor="#FFFFCC" width="896" height="30"><font color="#003399" size="2">No of vehicle passing in  
      certain direction in pre-decided location within given time period, 2  
      files are involved and uploaded by user: 1 image file and 1 excel data  
      file</font>
      </td>
    </tr>
    <tr>
      <td bgcolor="#FFFFFF" width="40%" height="30"><font color="#000000" size="3">10.&nbsp;&nbsp; <a href="DispatchTML1.jsp?Sel=10">Automatic Traffic Data Collection</a></font></td>
      <td bgcolor="#FFFFFF" width="896" height="30"><font color="#003399" size="2">Measure traffic flow on  
      various routes and road. Information is obtained from loops detector and  
      uploaded by user</font> 
      </td>
    </tr>
    <tr>
      <td bgcolor="#FFFFCC" width="40%" height="29"><font color="#000000" size="3">11.&nbsp;&nbsp; <a href="DispatchTML1.jsp?Sel=11">Travel
        Time (fixed route)</a></font></td>
      <td bgcolor="#FFFFCC" width="896" height="29"><font color="#003399" size="2">Time taken to travel from 1  
      location to another on certain pre-fixed routes during different time of  
      day and weather conditions</font>  
      </td>
    </tr>
    <tr>
      <td bgcolor="#FFFFFF" width="896" height="30"><font color="#000000" size="3">12.&nbsp;&nbsp;<a href="DispatchTML1.jsp?Sel=12">Network Information - Junction</a></font></td>
      <td bgcolor="#FFFFFF" width="896" height="30"><font color="#003399" size="2">Junction planed information  
    and phase diagram</font> 
      </td>
    </tr>
    <tr>
      <td bgcolor="#FFFFCC" width="896" height="30"><font color="#000000" size="3">13.&nbsp;&nbsp;<a href="DispatchTML1.jsp?Sel=13">EMAS Arterial Speed Report</a></font></td>
      <td bgcolor="#FFFFCC" width="896" height="30"><font color="#003399" size="2">Speed value detected by detection camera for EMAS Arterial</font> 
      </td>
    </tr>
    <tr>
      <td bgcolor="#FFFFFF" width="896" height="30"><font color="#000000" size="3">14.&nbsp;&nbsp;<a href="DispatchTML1.jsp?Sel=14">EMAS Arterial Vehicle Count Report</a></font></td>
      <td bgcolor="#FFFFFF" width="896" height="30"><font color="#003399" size="2">Volume detected by detection camera for EMAS Arterial</font> 
      </td>
    </tr>
    <tr>
      <td bgcolor="#FFFFCC" width="896" height="30"><font color="#000000" size="3">15.&nbsp;&nbsp;<a href="DispatchTML1.jsp?Sel=15">EMAS Arterial Average Occupancy Report</a></font></td>
      <td bgcolor="#FFFFCC" width="896" height="30"><font color="#003399" size="2">Occupancy detected by detection camera for EMAS Arterial</font> 
      </td>
    </tr>
    <tr>
      <td bgcolor="#FFFFFF" width="896" height="30"><font color="#000000" size="3">16.&nbsp;&nbsp;<a href="DispatchTML1.jsp?Sel=16">EMAS Arterial Average Headway Report</a></font></td>
      <td bgcolor="#FFFFFF" width="896" height="30"><font color="#003399" size="2">Headway detected by detection camera for EMAS Arterial</font> 
      </td>
    </tr>
    <tr>
      <td bgcolor="#FFFFCC" width="896" height="30"><font color="#000000" size="3">17.&nbsp;&nbsp;<a href="DispatchTML1.jsp?Sel=17">WSV Speed Report</a></font></td>
      <td bgcolor="#FFFFCC" width="896" height="30"><font color="#003399" size="2">Speed value detected by detection camera for Woodsville</font> 
      </td>
    </tr>
    <tr>
      <td bgcolor="#FFFFFF" width="896" height="30"><font color="#000000" size="3">18.&nbsp;&nbsp;<a href="DispatchTML1.jsp?Sel=18">WSV Vehicle Count Report</a></font></td>
      <td bgcolor="#FFFFFF" width="896" height="30"><font color="#003399" size="2">Volume detected by detection camera for Woodsville</font> 
      </td>
    </tr>
    <tr>
      <td bgcolor="#FFFFCC" width="896" height="30"><font color="#000000" size="3">19.&nbsp;&nbsp;<a href="DispatchTML1.jsp?Sel=19">WSV Average Occupancy Report</a></font></td>
      <td bgcolor="#FFFFCC" width="896" height="30"><font color="#003399" size="2">Occupancy detected by detection camera for Woodsville</font> 
      </td>
    </tr>
    <tr>
      <td bgcolor="#FFFFFF" width="896" height="30"><font color="#000000" size="3">20.&nbsp;&nbsp;<a href="DispatchTML1.jsp?Sel=20">WSV Average Headway Report</a></font></td>
      <td bgcolor="#FFFFFF" width="896" height="30"><font color="#003399" size="2">Headway detected by detection camera for Woodsville</font> 
      </td>
    </tr>
    <tr>
      <td bgcolor="#FFFF00" width="40%" height="30" colspan="2">
        <p align="left">
        <%	
	if(accLevel == null){
%>
		<script>popTimeOut()</script>
<%
	}
	if((accLevel.equals("2")) || (accLevel.equals("1"))){
                File file=new File("/usr/local/oracle/ora9ias/bi/j2ee/home/default-web-app/itransport/upload/planning/SCMS.MDB");
                java.util.Date dt=new java.util.Date(file.lastModified());
                java.text.SimpleDateFormat sdf=new java.text.SimpleDateFormat("dd-MMM-yy");
                String sdt=sdf.format(dt);
%>

<font color="#6600FF">
<b><u><a href="UpLoadApplet.html">Upload(M)</a></b></u><b>&nbsp;&nbsp;
<a href="ConfigRoute.jsp"><b>Edit / New Route</b></a> <b>&nbsp;&nbsp;
&nbsp;&nbsp;<a href="ConfigList.jsp">Edit Configuration File </a>&nbsp;&nbsp;
<a href="RepRouteMapList.jsp"> <u>Report Route Mapping</u></a></b>&nbsp;&nbsp;
<a href="downloadgis.jsp"><b>GIS Files Downloading</b></a>&nbsp;&nbsp;
<a href="upload/planning/SCMS.MDB">SCMS.MDB(Date:<%=sdt%>)</a></font>
<%
	}
%>
      </td>
    </tr>
  </table>
</div>
<br>
<%
	}
%>

</body>

</html>
