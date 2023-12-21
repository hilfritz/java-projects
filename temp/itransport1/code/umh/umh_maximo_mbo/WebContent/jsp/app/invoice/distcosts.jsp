<!-- begin jsp\app\invoice\distcosts.jsp. Copyright 2000 PSDI and MRO.com, Inc. -->

<%--
*************************************************************************************
Name	:	distcosts.jsp

This page is an include to distribute costs.

Copyright 2000 PSDI and MRO.COM
*************************************************************************************
--%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.invoice.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>


<!-- Setup beans here -->
<psdi:usembosetbean scope="sacontext" 	id="invoicecost" 	parentmbo="invoiceline"		relationship="INVOICECOST" 	   classname="psdi.jsp.beans.MboSetBean" />

<!-- Invoicelines bean -->
<psdi:usembosetbean scope="sacontext" id="invoiceline" parentmbo="rec" relationship="INVOICELINE" orderby="invoicelinenum" classname="psdi.jsp.app.invoice.InvoiceLineBean" />

<psdi:dialogtitle title="Distribute Costs" />

<!-- Include handlers here -->
<psdi:handlerequest classname="psdi.jsp.app.invoice.DistributeCostsHandler" />


<html>

<head>
<title>MAXIMO - Invoices - Distribute Costs</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<%@ include file="../../common/system/menubar.jsp" %>
<br>

<psdi:helpgrid id="help" cssclass="helpgrid">
	<table width="100%" align="center">
		<tr>    
			<td width="3%" valign="top">
			<IMG border="0" SRC="../../images/icon_details.gif">
			</td>
			<td class="help" >
			<li>To distribute the cost of the current Invoice line to additional
			accounts, select&nbsp; <b>New Row</b>.</li>
			<li>Select&nbsp; <b>OK</b> to return.</li>
			</td>
		</tr>
	</table>	
</psdi:helpgrid>

<form name="mainForm" method="post" action="distcosts.jsp">

<psdi:grid id="grid1"  border="true" form="mainForm" height="160">

	<psdi:grid id="grid2" colwidths="100,90,90,90,80,90,100,90,110" border="true"  form="mainForm">
		<psdi:textinput label="Item:"			gridrow="1" gridcol="2"	mbosetid="invoiceline"	mboattribute="itemnum"	 readonly="true"/>
		<psdi:textinput title="Item Description" gridrow="1" gridcol="3" mbosetid="invoiceline" mboattribute="description" displaytype="DESCRIPTION" readonly="true"/>
		<psdi:textinput label="Quantity:"		gridrow="2" gridcol="2" mbosetid="invoiceline"		mboattribute="orderqty"	 readonly="true"/>
		<psdi:textinput label="Order Unit:"		gridrow="2" gridcol="4" mbosetid="invoiceline"		mboattribute="orderunit"	readonly="true"/>
		<psdi:textinput label="Conversion:"		gridrow="2" gridcol="6" mbosetid="invoiceline"		mboattribute="conversion"	readonly="true"/>
		<psdi:textinput label="Unit Cost:"		gridrow="2" gridcol="8" mbosetid="invoiceline"		mboattribute="unitcost"	 readonly="true"/>
		<psdi:textinput label="Line Cost:"		gridrow="2" gridcol="10" mbosetid="invoiceline"		mboattribute="linecost"	 readonly="true"/>
	</psdi:grid>

<br><br>
<% if (invoiceline.canDistributeLine()) { %>
		<div class="tabletitle">Add Additional Lines for Each Cost Distribution</div>
<% }
   else { %>
		<div class="tabletitle">View Cost Distribution Lines</div>
<% } %>

		<psdi:table id="invcostbl"
			mbosetid="invoicecost"
			scope="sacontext"
			rowsperpage="10"
			tabletype="<%= DistributeCostsHandler.getTableType(invoiceline) %>"
			form="mainForm">

			<psdi:tablebody norowmsg="No distributed costs found.">
				<psdi:columndefinition description="Percent"			dataattribute="percentage"/>
				<psdi:columndefinition description="GL Debit Account"	dataattribute="gldebitacct"/>
				<psdi:columndefinition description="Unit Cost"			dataattribute="unitcost"/>
				<psdi:columndefinition description="Line Cost"			dataattribute="linecostforui" sortable="false"/>
			</psdi:tablebody>


<% if (invoiceline.canDistributeLine()) { %>
			<psdi:grid id="buttongrid1" buttons="1" form="mainForm" form="mainForm">
				<psdi:tablebutton text="New Row" buttontype="new"	default="true"/>
			</psdi:grid>
<% } %>

			<psdi:tabledetails>

				<psdi:grid id="3" border="true" form="mainForm">

					<psdi:grid id="grid4" border="false" colwidths="110,110,100,110,100,110,120,110" form="mainForm" >
						<psdi:textinput label="Percent:"			gridrow="1" gridcol="2" 		mboattribute="percentage"		mbosetid="invoicecost"	displaytype="DEFAULT"	defaultfocus="true"/>
						<psdi:textinput label="Unit Cost:"	  		gridrow="1" gridcol="4" 		mboattribute="unitcost"			mbosetid="invoicecost"	displaytype="DEFAULT"/>
						<psdi:textinput label="Line Cost:"	  		gridrow="1" gridcol="6" 		mboattribute="linecostforui"			mbosetid="invoicecost"	displaytype="DEFAULT"/>
						<psdi:textinput label="GL Debit Account:"	gridrow="1" gridcol="8" 		mboattribute="gldebitacct"		mbosetid="invoicecost"	lookup="glnavigator"	displaytype="GLACCOUNT"/>
					</psdi:grid>

					<psdi:grid id="buttongrid2" buttons="3" form="mainForm">
						<psdi:tablebutton text="New Row"	buttontype="new" 	default="true"/>
						<psdi:tablebutton text="Done"  		buttontype="close"/>
						<psdi:tablebutton text="Delete"		buttontype="delete"/>
					</psdi:grid>

				</psdi:grid>

			</psdi:tabledetails>

		</psdi:table>

	<psdi:grid id="buttongrid3" buttons="1" form="mainForm" top="60">
		<psdi:button text="OK" 	name="ok"/>
	</psdi:grid>

</psdi:grid>
</form>

</body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\invoice\distcosts.jsp-->

