<!-- begin jsp\app\invoice\stathist.jsp. Copyright 2000 PSDI and MRO.com, Inc. -->

<%--
*************************************************************************************
Name	:	stathist.jsp

This page is to view the invoice status and workflow history info.

Copyright 2000 PSDI and MRO.COM
*************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.wotrack.*, psdi.workflow.*, psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:handlerequest classname="psdi.jsp.common.workflow.Workflow" />

<html>
<head>
	<title>MAXIMO - Invoices - Invoice History</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<psdi:dialogtitle title="Invoice History" />


<%@ include file="../../common/system/menubar.jsp" %>


<form name="mainForm" method="post" action="stathist.jsp?">
	<psdi:tabgroup id="stathist" tabcount="3" type="table" param="tabletab" left="15">
			<psdi:tab
				tabid="history"
				text="History"
				href="stathist.jsp?tabletab=history"
				default="true"/>
			<psdi:tab
				tabid="wfhistory"
				text="Current Assignees"
				href="stathist.jsp?tabletab=wfhistory"/>

			<psdi:tab
				tabid="map"
				text="Workflow Map"
				href="stathist.jsp?tabletab=map"/>
	</psdi:tabgroup>

<psdi:grid id="historydiv1" vspacing="0" border="true" left="15" colwidths="980">

	<psdi:tabbody tabgroup="stathist" tabid="history" >
			<psdi:table id="Statustbl"
				mbosetid="invoiceStatus"
				parentmbo="rec"
				relationship="INVOICESTATUS"
				rowsperpage="6"
				title="Status History"
				form="mainForm"
				width="950"
				vspacing="10">

					<psdi:tablebody norowmsg="No status history records found." enablefilter="open">
						<psdi:columndefinition description="Status" 			 	dataattribute="status" width="80"/>
						<psdi:columndefinition description="Vendor"			dataattribute="vendor" width="150"/>
						<psdi:columndefinition description="Date" 			 		dataattribute="changedate" width="120"/>
						<psdi:columndefinition description="Modified By"	 	 	dataattribute="changeby" width="250"/>
						<psdi:columndefinition description="Memo" 				 	dataattribute="memo" width="350"/>
					</psdi:tablebody>
			</psdi:table>
<br><br>
			<%@ include file="../../common/workflow/history.jsp" %>

			<psdi:grid id="buttongrid1" buttons="1" form="mainForm">
				<psdi:button text="OK" name="okhistory" default="true"/>
			</psdi:grid>
	</psdi:tabbody>

	<psdi:tabbody tabgroup="stathist" tabid="wfhistory" >
	            <%@ include file="../../common/workflow/currentassignees.jsp" %>

	            <psdi:grid id="buttongrid2" buttons="1" buttonwidth="80" form="mainForm">
	                <psdi:button text="OK" name="okhistory" default="true" />
	            </psdi:grid>

        </psdi:tabbody>

	<psdi:tabbody tabgroup="stathist" tabid="map">

		<psdi:wfdiagram beanid="rec" />

		<%@ include file="../../common/workflow/currentassignees.jsp" %>

		<psdi:grid id="buttongrid3" buttons="1"  form="mainForm">
			<psdi:button text="OK" name="okhistory"  default="true" />
		</psdi:grid>

	</psdi:tabbody>


</psdi:grid>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>


<!-- end jsp\app\rfq\stathist.jsp-->
