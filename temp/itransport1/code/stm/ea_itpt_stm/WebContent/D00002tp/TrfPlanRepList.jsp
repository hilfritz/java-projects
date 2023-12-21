<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Planning Report List</title>
</head>

<%@ include file="../webaddress.jsp"%>
<%@ page language="java" import="java.io.*,java.sql.*,itransport.stm.*"%>

<script language="javascript">
function popNoLogOn(AlertMsg)
{
	alert(AlertMsg);
	top.document.location="<%=STATweb%>TMLogOn.jsp";
}
function popTimeOut()
{
	alert("Session Time Out");
	top.document.location="<%=STATweb%>LogOff.jsp";
}

function popMsg(AlertMsg)
{
	alert(AlertMsg);
}
</script>

<body link="#000000" vlink="#000000" alink="#000000" bgcolor="#CCCCFF">
<%
	String accLevel = (String) session.getAttribute("accLevel"); 
	String deptId = (String) session.getAttribute("deptId"); 
	String userName = (String) session.getAttribute("userId");
	
	if(deptId == null)
	{
		response.sendRedirect(STATweb + "CheckNull.jsp");
	}
	else if(!deptId.equals("TP")&&(!deptId.equals("STAT")))
	{
		response.sendRedirect(STATweb + "NotAuthorise.html");
	}
	else
	{
		
%>

<%@ include file="../SetActiveTime.jsp"%>

<div align="left">
  <table border="1" cellpadding="0" cellspacing="0" width="100%">
    <caption><font face="Arial" size="5" color="#6600CC"><b><img border="0" src="<%=IMAGEweb%>plan.gif" width="48" height="47">
      PlanningReport List</b></font></caption>
	  <!--
    <tr>
      <td bgcolor="#FFFFCC" width="896" height="30"><font color="#000000" size="3">1.&nbsp;&nbsp;<a href="DispatchTPL1.jsp?Sel=1">Screenlines</a></font></td>
      <td bgcolor="#FFFFCC" width="896" height="30"><font color="#003399" size="2">Shows PCU statistics for  
    screen lines of Expressways and&nbsp; Arterial roads</a></font>   
      </td>
    </tr>
	-->
    <tr>
      <td bgcolor="#FFFFCC" width="896" height="30"><font color="#000000" size="3">1.&nbsp;&nbsp;<a href="DispatchTPL1.jsp?Sel=2">Traffic Count Information - Link
        (mid-block)</a></font></td>
      <td bgcolor="#FFFFCC" width="896" height="30"><font color="#003399" size="2">Classified traffic count  
    information in 15 mins interval</a></font> 
      </td>
    </tr>
	<!--
    <tr>
      <td bgcolor="#FFFFFF" width="896" height="30"><font color="#000000" size="3">3.&nbsp;&nbsp;Traffic Count Information - Junction (KIV)
        </font></td>
      <td bgcolor="#FFFFFF" width="896" height="30"><font color="#003399" size="2">Total traffic count (no  
  vehicle classification) of selected junction</a></font> 
      </td>
    </tr>
-->
    <tr>
      <td bgcolor="#FFFFFF" width="896" height="30"><font color="#000000" size="3">2.&nbsp;&nbsp;<a href="DispatchTPL1.jsp?Sel=4">Travel Time</a></font></td>
      <td bgcolor="#FFFFFF" width="896" height="30"><font color="#003399" size="2">Travel time and distance along  
    the route</font> 
      </td>
    </tr>
	<!--
    <tr>
      <td bgcolor="#FFFFCC" width="896" height="30"><font color="#000000" size="3">5.&nbsp;&nbsp;<a href="DispatchTPL1.jsp?Sel=5">Network Information - Link</a></font></td>
      <td bgcolor="#FFFFCC" width="896" height="30"><font color="#003399" size="2">Static road information</font> 
      </td>
    </tr>
	-->
    <tr>
      <td bgcolor="#FFFFCC" width="896" height="30"><font color="#000000" size="3">3.&nbsp;&nbsp;<a href="DispatchTPL1.jsp?Sel=6">Network Information - Junction</a></font></td>
      <td bgcolor="#FFFFCC" width="896" height="30"><font color="#003399" size="2">Junction planed information  
    and phase diagram</font> 
      </td>
    </tr>
    <tr>
      <td bgcolor="#FFFFFF" width="40%" height="30"><font color="#000000" size="3">4.&nbsp;&nbsp; <a href="DispatchTPL1.jsp?Sel=7">Adhoc Survey Manual Count</a></font></td>
      <td bgcolor="#FFFFFF" width="896" height="30"><font color="#003399" size="2">No of vehicle passing in  
      certain direction in pre-decided location within given time period, 2  
      files are involved and uploaded by user: 1 image file and 1 excel data  
      file</font>
      </td>
    </tr>
    <tr>
      <td bgcolor="#FFFF00" width="1792" colspan="2" height="30">
	<%	
		if((accLevel.equals("2")) || (accLevel.equals("1")))
		{
	                File file=new File("/usr/local/oracle/ora9ias/bi/j2ee/home/default-web-app/itransport/upload/planning/SCMS.MDB");
        	        java.util.Date dt=new java.util.Date(file.lastModified());
	                java.text.SimpleDateFormat sdf=new java.text.SimpleDateFormat("dd/MM/yy");
        	        String sdt=sdf.format(dt);

	%>
        <p align="center"><font color="#FFFFFF"><b><u><a href="EditPCU.jsp">Edit PCU</a></u></b>
         &nbsp;&nbsp;&nbsp;&nbsp;
         <b><a href="<%=STATweb%>upload/planning/SCMS.MDB">SCMS.MDB(Date:<%=sdt%>(dd/mm/yy))</a></b>
          </font></td>
         	
        <%
		}
	%>
    </tr>
  </table>
</div>
<%
	}
%>

</body>

</html>
