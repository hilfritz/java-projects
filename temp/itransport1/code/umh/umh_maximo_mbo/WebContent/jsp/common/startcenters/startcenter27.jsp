
<%--
*********************************************************************************************************
Name: startcenter27.jsp

EMAS Arterial Contractor startcenter

author: adji
*********************************************************************************************************
--%>

<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.util.*, psdi.mbo.*, psdi.util.*, psdi.jsp.common.*, psdi.jsp.app.inbox.*, psdi.security.*,
		 java.rmi.*, java.rmi.server.*, psdi.server.*, psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<html>
<head>
<title>MAXIMO Start Center</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">

</head>

<%@ include file="navbar.jsp" %>
<%-- <% SAContext.get(request).putValue( "inboxRowsPerPage", "5" );%> 

	../reports/reportlaunch.jsp
	
--%>

	<% MXSession mxs = (MXSession)session.getValue("MXSession"); %>
	<center>
		<span id="name" class="startcenterwelcome">Welcome, <%=inboxBean.getUserName()%> </span>
	</center>
	
	<!-- MOTION Menu -->
	<a class="startcentermodule" id="Module1" style="position: absolute; width: 120px; top: 50px; left: 797px;" onmouseover="javascript: this.className='startcentermodulehover'; showstartcenterMenu('MOTION', '857', '90'); event.cancelBubble=true" onmouseout="this.className='startcentermodule'" onclick="javascript: this.className='startcentermodulehover'; showstartcenterMenu('MOTIONS', '857', '90'); event.cancelBubble=true">
		<img class="time" src="../../images/startcenters/reporting.gif" style="position:absolute;top:0;left:0;verticle-align:middle" >
		<span style="position:absolute;top:22;left:65;padding-left:1px;">MOTION<img src="../../images/startcenters/horiz_line.gif" style="position:absolute;top:14;left:-6;width:8;height:1"><img src="../../images/startcenters/horiz_line.gif" style="position:absolute;top:14;left:0;width:100%;height:1"></SPAN>
	</a>
 
        <script language="javascript"> 
        hardModule0menuCaptions='MOTION'
        hardModule0menuLinks= 'motionLaunch.jsp';
	</script>
	
	<%-- 
	<left>
		<span id="reports" class="startcenterwelcome" style="cursor:hand;" onclick="location.replace('../reports/reportlaunch.jsp');" ><img src="../../images/startcenters/contractor_reports.bmp"  ></span>
	</left>
	--%>
	<left>
		<span id="assingments" class="startcenterwelcome">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<img src="../../images/startcenters/contractor_assignments.bmp" ></span>
	</left>
	
	<!-- Start Inbox Section -->
	<% 	UserInfo userInfo = mxs.getUserInfo();
		if(userInfo.showWFInBox() == true)
		{ %>
			<form name="WorkFlow" method="post" action="startcenter.jsp">
				<div style="position:absolute;top:150;left:0">
					<%@ include file="../../app/inbox/emasart_contractor_startcenter_inbox_table.jsp" %>
				</div>
			</form>
	<% 	} %>
	<!-- End Inbox Section -->

</body>

<script language="JavaScript"> 
hardCodedMenuNames = new Array
hardCodedMenuDescs = new Array
hardMenuList='MOTION'
hardMenuDescList='MOTION'
hardCodedMenuNames = hardMenuList.split(",")
hardCodedMenuDescs = hardMenuDescList.split(",")
window.onload = showbody
function showbody()
{
	document.body.style.visibility="visible"
}
</script>

<%@ include file="../../common/system/footer.jsp" %>



</html>

