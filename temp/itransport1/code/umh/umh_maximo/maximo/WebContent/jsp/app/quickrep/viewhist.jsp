<!-- begin jsp\app\quickrep\viewhist.jsp. -->

<%--
*************************************************************************************
Name	:	viewhist.jsp

This page is include file  to view the work order status history info fpr Quick Reporting.

Copyright 2000-2001 MRO Software, Inc.
*************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.wotrack.*, psdi.workflow.*, psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>

<%@ include file="../../common/system/header.jsp" %>

<html>
<head>
	<title>MAXIMO - Quick Reporting -  Work Order History</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<psdi:dialogtitle title="Work Order History" />


<%@ include file="../../common/system/menubar.jsp" %>

<psdi:handlerequest classname="psdi.jsp.common.workflow.Workflow" />

<form name="mainForm" method="post" action="viewhist.jsp?">

	<psdi:tabgroup id="viewhist" tabcount="3" type="table" param="tabletab" left="13" >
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

<psdi:grid id="grid2" colwidths="982" form="mainForm" border="true" left="15" vspacing="0">

	<psdi:tabbody tabgroup="viewhist" tabid="history" >
			<psdi:table id="woStatustbl"
				mbosetid="QCStatus"
				parentmbo="rec"
				relationship="WOSTATUS"
				rowsperpage="6"
				form="mainForm"
				title="Status History"
				left="8"
				width="962"
				vspacing="10">

					<psdi:tablebody norowmsg="No status history records found." enablefilter="open">
						<psdi:columndefinition description="Status" 			 	dataattribute="status" width="80"/>
						<psdi:columndefinition description="Date" 			 		dataattribute="changedate" width="120"/>
						<psdi:columndefinition description="Modified By"	 	 	dataattribute="changeby" width="250"/>
						<psdi:columndefinition description="Memo" 				 	dataattribute="memo" width="350"/>
						<psdi:columndefinition description="GL Account" 		 	dataattribute="glaccount" width="150"/>
					</psdi:tablebody>
			</psdi:table>
<br><br>
			<%@ include file="../../common/workflow/history.jsp" %>
                  <psdi:grid id="buttongrid1" buttons="1" form="mainForm">
                        <psdi:button text="OK" name="okhistory"  default="true" />
                  </psdi:grid>

	</psdi:tabbody>

	 <psdi:tabbody tabgroup="viewhist" tabid="wfhistory" >
	            <%@ include file="../../common/workflow/currentassignees.jsp" %>

	            <psdi:grid id="buttons1" buttons="2" buttonwidth="120,80" form="mainForm">
	                <psdi:button text="Detailed History" name="wfhistory" />
	                <psdi:button text="OK" name="okhistory"  default="true"/>
	            </psdi:grid>

        </psdi:tabbody>

	<psdi:tabbody tabgroup="viewhist" tabid="map">

		<psdi:wfdiagram beanid="rec" />
		<%@ include file="../../common/workflow/currentassignees.jsp" %>
            <psdi:grid id="buttongrid1" buttons="1" form="mainForm">
               <psdi:button text="OK" name="okhistory"  default="true" />
            </psdi:grid>
	</psdi:tabbody>

</psdi:grid>


</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>


<!-- end jsp\app\quickrep\viewhist.jsp -->

