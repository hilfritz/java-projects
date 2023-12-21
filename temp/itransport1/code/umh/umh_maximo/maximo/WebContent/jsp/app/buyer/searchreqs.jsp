<!-- begin jsp\app\buyer\searchreqs.jsp-->

<%--
*************************************************************************************
Name	:	searchreqs.jsp

This page allows the user to query existing mr records and link to other pages that allow
modification of those mrs.

Copyright 2000-2001 MRO Software, Inc.
*************************************************************************************
--%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.app.mr.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.* , psdi.jsp.app.inbox.*"%>

<%@ include file="../../common/system/header.jsp" %>

<%@ include file="getbeans.jsp" %>


<psdi:usembosetbean scope="sacontext" id="reqSearch" mboname="MR" classname="psdi.jsp.app.buyer.MRBean"/>

<psdi:handlerequest classname="psdi.jsp.app.buyer.SearchReqsHandler" />



<!-- search form -->
<form name="mainForm" action="search.jsp?delayedvalidation=mainForm" method="post">


<psdi:grid id="grid1" left="17"  height="300" vspacing="-4" border="true">

	<table width="97%" align="center">
		<tr>
			<td class="help">
				This screen displays your requisitions, listed by date entered.
			</td>
		</tr>
		<tr>
			<td class="help">
				To search for matching requisitions, type the appropriate information inn one or more fields and click <b>Find</b> .
			</td>
		</tr>
		<tr>
			<td class="help">
				To display a requisition's details or change its status, click the requisition number.
			</td>
		</tr>
	</table>

	<psdi:grid id="grid2" left="8" colwidths="960" border="true" >


		<psdi:grid id="grid3" colwidths="160,100,280,222,178" form="mainForm" vspacing="10">
			<psdi:textinput label="Requisition:"			gridrow="1" gridcol="2"	mboattribute="mrnum"		mbosetid="reqSearch"	query="true" defaultfocus="true"/>
			<psdi:textinput title="requisition description"	gridrow="1" gridcol="3"	mboattribute="description"	mbosetid="reqSearch"	query="true"	displaytype="DESCRIPTION"	title="Invoice Description"/>
			<psdi:textinput label="Status:"			gridrow="1" gridcol="5"	mboattribute="status" 		mbosetid="reqSearch"	query="true"	lookup="valuelist" />
		</psdi:grid>

		<psdi:grid id="grid4" colwidths="160,100,110,100,70,122,100" form="mainForm" border="false">
			<psdi:textinput label="Requested By:"	gridrow="1" gridcol="2"	mboattribute="requestedby"	mbosetid="reqSearch"	query="true" 	lookup="laboronly" />
			<psdi:textinput label="Vendor:"		gridrow="1" gridcol="4"	mboattribute="mrline.vendor"	mbosetid="reqSearch"	query="true"	lookup="companies"/>
			<psdi:textinput label="Item:"		gridrow="1" gridcol="6"	mboattribute="mrline.itemnum"	mbosetid="reqSearch"	query="true"	lookup="item"/>
		</psdi:grid>

		<psdi:grid id="grid6" colwidths="160,100,110,100,70,200" form="mainForm" border="false">
			<psdi:textinput label="Date Entered:"	gridrow="1" gridcol="2"	mboattribute="enterdate"	mbosetid="reqSearch"	query="true"	prepend=">="	displaytype="DATETIME"  lookup="datelookup"		title="enter date from"/>
			<psdi:textinput label="To:"		gridrow="1" gridcol="4"	mboattribute="enterdate"	mbosetid="reqSearch"	query="true"	prepend="<="	displaytype="DATETIME"  lookup="datelookup"		title="enter date to" />
		</psdi:grid>

		<psdi:grid id="grid5" buttons="2" form="mainForm" colwidths="960">
			<psdi:button text="Find"  name="find" default="true" />
			<psdi:button text="Reset" name="reset" />
		</psdi:grid>

	</psdi:grid>
<br>
	<psdi:table id="reqs"
			mbosetid="reqSearch"
			scope="sacontext"
			rowsperpage="12"
			tabletype="dataonly"
			width="962"
			form="mainForm"
                  vspacing="10">

			<psdi:tablebody norowmsg="No requisitions found.">
				<psdi:columndefinition columntype="link"	description="Requisition"		dataattribute="mrnum" 		href="reqdetail.jsp"	parameters="mrdetails"	returnvalues="mrnum"/>
				<psdi:columndefinition columntype="data"	description="Description"	dataattribute="description" />
				<psdi:columndefinition columntype="data"	description="Date Entered"	dataattribute="enterdate" />
				<psdi:columndefinition columntype="data"	description="Status"		dataattribute="status" />
				<psdi:columndefinition columntype="data"	description="Requested By"	dataattribute="requestedby" />
				<psdi:columndefinition columntype="data"	description="Total Cost"	dataattribute="totalcost" />
				<psdi:columndefinition columntype="data"	description="Currency"		dataattribute="currencycode" sortable="false"/>
			</psdi:tablebody>

	</psdi:table>
<br>
</psdi:grid>
</form>


<!-- end jsp\app\buyer\searchreqs.jsp-->
