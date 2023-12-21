<!-- begin jsp\common\startcenters\startcenter99.jsp -->

<%-- 
*********************************************************************************************************
Name: startcenter99.jsp
		
This page displays the KPI Executive Start Center.

Copyright 2001 MRO Software, inc.
*********************************************************************************************************
--%>

<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.util.*, psdi.mbo.*, psdi.util.*, psdi.jsp.common.*, psdi.jsp.app.inbox.*, psdi.security.*,
		 java.rmi.*, java.rmi.server.*, psdi.server.*, psdi.util.*,psdi.app.report.*"%>

<%@ include file="../../common/system/header.jsp" %>

<html>
<head>
<title>MAXIMO Start Center</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">

	<script language="javascript">
		var thisFrame = null;
		
		function frameView(myFrame)
		{
			
			var loadFrame = myFrame.name + "_load";
					
			if(myFrame.readyState == 'complete')
			{
				
				document.all(loadFrame).style.zIndex = -1;
				myFrame.style.zIndex = 5;
				
				fader(myFrame, 1, "visible");	
				
			}
			else 
			if(myFrame.readyState != 'complete')
			{
				
				myFrame.style.visibility = 'hidden';
				
			}
		}
		
		function refreshFrame(myFrame)
		{
			var loadFrame = myFrame.name + "_load";
			thisFrame = myFrame;
			document.all(loadFrame).focus();
			window.setTimeout(showLoad, 1010);						
		}
		
		
		function fader(theFrame, time, visType)
		{
			theFrame.style.filter="blendTrans(duration="+ time + ")";
			theFrame.filters.blendTrans.apply();
			theFrame.style.visibility = visType;
			theFrame.filters.blendTrans.play();
		}
		
		
		function showLoad()
		{
			if(thisFrame.contentWindow.reportframe.document.body.style.visibility == "hidden")
			{
				var loadFrame = thisFrame.name + "_load";
				var aFrame = document.all(loadFrame);
				thisFrame.style.zIndex = -1;
				aFrame.style.visibility = "hidden";
				aFrame.style.zIndex = 5;
				
				fader(aFrame, .25, "visible");				
			}	
			
		}
		
		
	</script>
	
</head>

<%@ include file="navbar.jsp" %>
<%-- <% SAContext.get(request).putValue( "inboxRowsPerPage", "5" );%> --%>



<div style="position:absolute;top:357;left:200"
		<td><img src="../../images/startcenters/kpi_wf_line_hz.gif"	height=1	width=800></td>
</div>

<div style="position:absolute;top:175;left:612"
		<td><img src="../../images/startcenters/report_wf_line.gif"	height=184	width=1></td>
</div>

<div style="position:absolute;top:376;left:612"
		<td><img src="../../images/startcenters/report_wf_line.gif"	height=184	width=1></td>
</div>

<!--Refresh All icon-->
<%--<div style="position:absolute;top:353;left:197"
		<td><img src="../../images/startcenters/btn_refreshall.gif"></td>
</div>--%>

<psdi:startcenter pagename="startcenter99.jsp" title="Executive Start Center" logo="../../images/spacer_transparent.gif"
	background="../../images/startcenters/hpkpi_circleimage.jpg" bodystyle="background-repeat:no-repeat; backgroundattachment: fixed; background-position:absolute; background-position-x:0; background-position-y:60;" >

	<% MXSession mxs = (MXSession)session.getValue("MXSession"); %>
	<center>
		<span id="name" class="startcenterwelcome">Welcome, <%=inboxBean.getUserName()%></span>
	</center>
	
	<!-- START KPI BENCHMARK RESULTS -->
	<div style="position:absolute;top:128;left:255"
	<tr>
		<td width="100%" height="28">
			<table	border="0" cellspacing="0" cellpadding="0">
		        <tr>
		          <td><img src="../../images/startcenters/hpkpi_hdrcurveleft.gif" width="27" height="28"></td>
		          <td background="../../images/startcenters/hpkpi_hdrbg.gif" class="kpitxthdr1">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;KPI 
		            Scorecard&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</td>
		          <td><img src="../../images/startcenters/hpkpi_hdrcurveright.gif" width="16" height="28"></td>
		        </tr>
		 	</table>
		</td>
	</tr>																					
	</div>
	
	<psdi:kpi 	top="180"		left="250"	type ="full"	kpiname="PMOVERDUE_KPI"			kpilink="../reports/viewroi.jsp?RoiName=pmoverdue_kpi&mroApp=KPI"/>
	<psdi:kpi 	top="180"		left="625"	type ="full"	kpiname="WOBACKLOG_KPI"			kpilink="../reports/viewroi.jsp?RoiName=wobacklog_kpi&mroApp=KPI"/>
	<psdi:kpi 	top="380"		left="250"	type ="full"	kpiname="EMRESPONSE_KPI"		kpilink="../reports/viewroi.jsp?RoiName=emresponse_kpi&mroApp=KPI"/>
	<psdi:kpi 	top="380"		left="625"	type ="full"	kpiname="WORKTYPE_KPI"			kpilink="../reports/viewroi.jsp?RoiName=worktype_kpi&mroApp=KPI"/>
	<!-- END KPI BENCHMARK RESULTS -->

</psdi:startcenter>


<%@ include file="../../common/system/footer.jsp" %>

</html>

  
<!-- end jsp\common\startcenters\startcenter99.jsp -->
