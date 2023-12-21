<!-- begin jsp\app\buyer\history.jsp-->

<%--
*************************************************************************************
Name	:	history.jsp

This page is an include to view the desktop order status history info.
The page will retrieve all the PO, PR, and RFQ information for one MRNUM.

Copyright 2000 PSDI and MRO.COM
*************************************************************************************
--%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
	import= "psdi.jsp.beans.* , psdi.jsp.common.* , psdi.jsp.util.* , psdi.mbo.* , psdi.app.mr.*, psdi.workflow.*, psdi.util.* , psdi.jsp.app.inbox.* " %>

<%@ include file="../../common/system/header.jsp" %>

<%@ include file="getbeans.jsp" %>


<psdi:usembosetbean scope="sacontext" id="prlines" 	parentmbo="req"	relationship="PR" 	classname="psdi.jsp.beans.MboSetBean"/>
<psdi:usembosetbean scope="sacontext" id="rfqlines" parentmbo="req"	relationship="RFQ"	classname="psdi.jsp.beans.MboSetBean"/>
<psdi:usembosetbean scope="sacontext" id="polines" 	parentmbo="req"	relationship="PO" 	classname="psdi.jsp.beans.MboSetBean"/>
<psdi:usembosetbean id="wfhistory" parentmbo="req" relationship="NONE" classname="psdi.jsp.beans.HistoryWFMboSetBean"/>

<psdi:usembosetbean scope="sacontext" id="mrStatus" parentmbo="req" relationship="MRSTATUS" classname="psdi.jsp.beans.MboSetBean"/>

<psdi:grid id="grid1" border="true" vspacing="0" left="17" >

	<psdi:grid id="grid2" border="true" height="42" colwidths="100,100,280,120,360" gridpadding="10">
		<psdi:label	text="Requisition:"		gridrow="1" gridcol="1" />
		<psdi:value 					gridrow="1" gridcol="2"	mboattribute="mrnum"		mbosetid="req" />
		<psdi:value 					gridrow="1" gridcol="3"	mboattribute="description"	mbosetid="req" />
		<psdi:label text="Status:"		gridrow="1" gridcol="4" />
		<psdi:value 					gridrow="1" gridcol="5"	mboattribute="status" 		mbosetid="req" />
	</psdi:grid>

<br>
	<!-- Display Order Information -->
	<psdi:table id="reqtbl"
		mbosetid="mrStatus"
		scope="sacontext"
		title="Status History"
		rowsperpage="5"
		width="960"
		tabletype="dataonly">

		<psdi:tablebody norowmsg="There are no lines for this record.">
			<psdi:columndefinition columntype="data"	description="Status"		dataattribute="status" />
			<psdi:columndefinition columntype="data"	description="Date"			dataattribute="changedate" />
			<psdi:columndefinition columntype="data"	description="Modified By"	dataattribute="changeby" />
			<psdi:columndefinition columntype="data"	description="Memo"			dataattribute="memo" />
		</psdi:tablebody>

	</psdi:table>
<br>
	<psdi:table
		id="history"
		mbosetid="wfhistory"
		title="Workflow History"
		rowsperpage="5"
		width="960"
		form="mainForm">

		<psdi:tablebody norowmsg="Workflow has not started for this record." nohighlight="true" enablefilter="true">
			<psdi:columndefinition description="Node" dataattribute="NODETYPE" width="80"/>
			<psdi:columndefinition description="Reassigned?" dataattribute="REASSIGNED" width="80" sortable="false"/>
			<psdi:columndefinition description="Description" dataattribute="DESCRIPTION" width="180" sortable="false"/>
			<psdi:columndefinition description="Action Processed" dataattribute="ACTIONTAKEN" width="140" sortable="false"/>
			<psdi:columndefinition description="Memo" dataattribute="memo" width="*"/>
			<psdi:columndefinition description="Date" dataattribute="TRANSDATE" width="90"/>
                        <psdi:columndefinition description="Labor" dataattribute="LABORCODE" width="90"/>
		</psdi:tablebody>
	</psdi:table>
<br>
	<psdi:table id="prinfo"
		mbosetid="prlines"
		title="Purchase Requisition Status History"
		rowsperpage="5"
		width="960"
		form="mainForm">

		<psdi:tablebody norowmsg="No PR status history records found.">
			<psdi:columndefinition columntype="data"	description="PR"			dataattribute="prnum" />
			<psdi:columndefinition columntype="data"	description="Creation Date"	dataattribute="issuedate" />
			<psdi:columndefinition columntype="data"	description="Status"		dataattribute="status" />
		</psdi:tablebody>

	</psdi:table>
<br>
	<psdi:table id="rfqinfo"
		mbosetid="rfqlines"
		title="Request for Quotation Status History"
		rowsperpage="5"
		width="960"
		form="mainForm">

		<psdi:tablebody norowmsg="No RFQ status history records found.">
			<psdi:columndefinition columntype="data"	description="RFQ"			dataattribute="rfqnum"/>
			<psdi:columndefinition columntype="data"	description="Creation Date"	dataattribute="enterdate" />
			<psdi:columndefinition columntype="data"	description="Status"		dataattribute="status" />
		</psdi:tablebody>

	</psdi:table>
<br>
	<psdi:table id="poinfo"
		mbosetid="polines"
		title="Purchase Order Status History"
		rowsperpage="5"
		width="960"
		form="mainForm">

		<psdi:tablebody norowmsg="No PO status history records found.">
			<psdi:columndefinition columntype="data"	description="PO"			dataattribute="ponum"/>
			<psdi:columndefinition columntype="data"	description="Creation Date"	dataattribute="orderdate" />
			<psdi:columndefinition columntype="data"	description="Status"		dataattribute="status" />
		</psdi:tablebody>

	</psdi:table>

	<psdi:grid id="buttongrid1" buttons="1" form="mainForm">
		<psdi:button 	text="Cancel" 		name="cancel"	default="true"/>
	</psdi:grid>


</psdi:grid>


<!-- End Order Information -->


<!-- end jsp\app\buyer\history.jsp-->
