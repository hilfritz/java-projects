<!-- begin jsp\app\buyer\openreqs.jsp. -->

<%--
*********************************************************************************************************
Name:


Copyright 2000 PSDI and MRO.com, Inc.
*********************************************************************************************************
--%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.invoice.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.* , psdi.jsp.app.inbox.*"%>

<%@ include file="../../common/system/header.jsp" %>

<%@ include file="getbeans.jsp" %>


<psdi:grid id="grid4" left="17" height="300" vspacing="15" border="true" colwidths="980">

	<% if (!Util.isParam(request, "tableToScroll"))
			openReqs.findAllOpenMRsForCurrentUser(); %>

<form name="mainForm" method="post">
<br>
	<psdi:table id="openreqstbl"
		mbosetid="openReqs"
		scope="sacontext"
		rowsperpage="10"
		tabletype="dataonly"
		width="960"
		form="mainForm">

		<psdi:tablebody norowmsg="No open requisitions found." enablefilter="true">
			<psdi:columndefinition columntype="link"	description="Requisition"			dataattribute="mrnum" 			href="reqdetail.jsp"	parameters="mrdetails"	returnvalues="mrnum"/>
			<psdi:columndefinition columntype="data"	description="Description"	dataattribute="description"		width="50%" />
			<psdi:columndefinition columntype="data"	description="Total Cost"	dataattribute="totalcost" />
			<psdi:columndefinition columntype="data"	description="Currency"		dataattribute="currencycode" sortable="false" />
			<psdi:columndefinition columntype="data"	description="Status"		dataattribute="status" />
		</psdi:tablebody>

	</psdi:table>

</form>

</psdi:grid>

<!-- end jsp\app\buyer\openreqs.jsp. -->
