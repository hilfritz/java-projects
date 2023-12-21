<!-- begin jsp\app\buyer\reqdetail.jsp -->

<%--
*************************************************************************************
Name	:	reqdetail.jsp

This page allows the user to view detailed information about the selected mr, and its
associated mrlines.

Copyright 2000-2001 MRO Software, Inc.
*************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
	import= "psdi.jsp.beans.* , psdi.jsp.common.* , psdi.jsp.util.* , psdi.mbo.* , psdi.app.mr.*, psdi.workflow.*, psdi.util.* , psdi.jsp.app.inbox.* " %>

<%@ include file="../../common/system/header.jsp" %>

<%@ include file="getbeans.jsp" %>

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler"/>
<psdi:handlerequest classname="psdi.jsp.app.buyer.ReqDetailsHandler" />


<html>

<head>
	<!-- import the style sheets -->
	<link rel=stylesheet type="text/css" href="../../css/power.css">

	<title>MAXIMO - Desktop Requisitions - Review Requisition</title>
</head>

<body>

<psdi:dialogtitle title="Review Requisition" />
<%@ include file="../../common/system/menubar.jsp" %>


<form name="mainForm" method="post" action="reqdetail.jsp?&mboSetBeanId=mr&key=<%=req.getString("mrnum")%>">

<div style='position:absolute; z-index:50; top:40; left:780'>
	<table>
		<tr>
			<td	align="right">
				<a class="viewreport"	href="reqdetail.jsp?actions=detailrep" >
				<IMG border="0" SRC="../../images/img_woreq_viewdetails.gif" >&nbsp;View Report</a>
				&nbsp;&nbsp;
				<a href="reqdetail.jsp?actions=wfhelp" >
				<IMG border="0" SRC="../../images/btn_help.gif" >&nbsp;Show Workflow Help</a>
			</td>
		</tr>
	</table>
</div>

						<psdi:tabgroup id="reqdetails" tabcount="3" type="table" param="tabletab" left="15">

							<psdi:tab
								default="true"
								tabid="Details"
								text="Details"
								href="reqdetail.jsp?tabletab=Details" />

							<psdi:tab
								tabid="History"
								text="History"
								href="reqdetail.jsp?tabletab=History" />

							<psdi:tab
								tabid="Map"
								text="Map"
								href="reqdetail.jsp?tabletab=Map" />

						</psdi:tabgroup>

<psdi:tabbody tabgroup="reqdetails" tabid="Details" include="details.jsp" />
<psdi:tabbody tabgroup="reqdetails" tabid="History" include="history.jsp" />
<psdi:tabbody tabgroup="reqdetails" tabid="Map" include="approvals.jsp" />
</form>

</body>

</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\buyer\reqdetail.jsp -->
