<!-- begin jsp\app\po\viewhist.jsp. Copyright 2000 PSDI and MRO.com, Inc. -->

<%--
*************************************************************************************
Name	:	viewhist.jsp
Author	:	IB

This page is to view the Purchase Order status and workflow history info.

Copyright 2000 PSDI and MRO.COM
*************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.wotrack.*, psdi.workflow.*, psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:handlerequest classname="psdi.jsp.common.workflow.Workflow" />

<html>
<head>
	<title>MAXIMO - Purchase Orders -  Purchase Order History</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<psdi:dialogtitle title="Purchase Order History" />

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post" action="viewhist.jsp?">

	<psdi:tabgroup id="viewhist" tabcount="3" type="table" param="tabletab" left="13">
			<psdi:tab
				tabid="history"
				text="History"
				href="viewhist.jsp?tabletab=history"
				default="true"/>
			<psdi:tab
				tabid="wfhistory"
				text="Current Assignees"
				href="viewhist.jsp?tabletab=wfhistory"/>

			<psdi:tab
				tabid="map"
				text="Workflow Map"
				href="viewhist.jsp?tabletab=map"/>
	</psdi:tabgroup>

<psdi:grid id="historydiv1" vspacing="0" border="true" left="15" colwidths="980">

	<psdi:tabbody tabgroup="viewhist" tabid="history" >
			<psdi:table id="poStatustbl"
				mbosetid="POStatus"
				mboname="POSTATUS"
				parentmbo="rec"
				relationship="POSTATUS"
				orderby="changedate desc"
				rowsperpage="6"
				title="Status History"
				form="mainForm"
                width="960"
				left="8"
				vspacing="5">

					<psdi:tablebody norowmsg="No status history records found." enablefilter="true">
						<psdi:columndefinition description="Status" 			 	dataattribute="status" width="80"/>
						<psdi:columndefinition description="Date" 			 		dataattribute="changedate" width="120"/>
						<psdi:columndefinition description="Modified By"	 	 	dataattribute="changeby" width="250"/>
						<psdi:columndefinition description="Memo" 				 	dataattribute="memo" width="500"/>
					</psdi:tablebody>
			</psdi:table>
			<br>
			<%@ include file="../../common/workflow/history.jsp" %>
			<!-- Vendor Status Information -->
			<psdi:table id="vendorstatuslines"
				mbosetid="vendorstatusline"
				parentmbo="rec"
				relationship="VENDORSTATUS"
				title="Vendor Status Information"
				rowsperpage="6"
				tabletype="dataonly"
                width="960"
				left="8"
				vspacing="10">

				<psdi:tablebody norowmsg="There is no vendor status information for this PO." enablefilter="true">
					<psdi:columndefinition columntype="data"	description="Date"		dataattribute="statusdate" />
					<psdi:columndefinition columntype="data"	description="Line"		dataattribute="polinenum" />
					<psdi:columndefinition columntype="data"	description="Description"	dataattribute="description" />
					<psdi:columndefinition columntype="data"	description="Vendor Status"	dataattribute="status" />
				</psdi:tablebody>
			</psdi:table>

			<!-- Advance Ship Notice -->
			<psdi:table id="shiplines"
				mbosetid="shipmentline"
				parentmbo="rec"
				relationship="SHIPMENTLINE"
				title="Advance Ship Notice Information"
				rowsperpage="6"
				tabletype="dataonly"
                width="960"
				left="8"
				vspacing="20">

				<psdi:tablebody norowmsg="There is no advance ship notice information for this PO." enablefilter="true">
					<psdi:columndefinition columntype="data"	description="ASN Date"		dataattribute="shipment.enterdate" sortable="false"/>
					<psdi:columndefinition columntype="data"	description="Line"		dataattribute="polinenum" />
					<psdi:columndefinition columntype="link"	description="Item"			dataattribute="itemnum" 		href="itemdetail.jsp" 		parameters="itemdetails" 	returnvalues="itemnum" />
					<psdi:columndefinition columntype="data"	description="Description"	dataattribute="itemdescription" />
					<psdi:columndefinition columntype="data"	description="Shipped Qty"	dataattribute="shippedqty" />
					<psdi:columndefinition columntype="data"	description="Packing Slip"	dataattribute="packingslipnum" />
					<psdi:columndefinition columntype="data"	description="Ship Date"		dataattribute="shipment.shipdate" sortable="false" />
					<psdi:columndefinition columntype="data"	description="Expected Receipt Date"	dataattribute="shipment.expreceiptdate"  sortable="false"/>
				</psdi:tablebody>

			</psdi:table>
			<br>
	
                  <psdi:grid id="buttongrid1" buttons="1" form="mainForm">
                        <psdi:button text="OK" name="okhistory" default="true" />
                  </psdi:grid>
	</psdi:tabbody>

	 <psdi:tabbody tabgroup="viewhist" tabid="wfhistory" >
	            <%@ include file="../../common/workflow/currentassignees.jsp" %>

	            <psdi:grid id="buttons1" buttons="1" buttonwidth="80" form="mainForm">
	                <psdi:button text="OK" name="okhistory" default="true"/>
	            </psdi:grid>

        </psdi:tabbody>

	<psdi:tabbody tabgroup="viewhist" tabid="map">

		<psdi:wfdiagram beanid="rec" />
		<%@ include file="../../common/workflow/currentassignees.jsp" %>
            <psdi:grid id="buttongrid1" buttons="1" form="mainForm">
                <psdi:button text="OK" name="okhistory" default="true"/>
            </psdi:grid>
	</psdi:tabbody>

</psdi:grid>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>


<!-- end jsp\app\wotrack\wohistory.jsp-->

