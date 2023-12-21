<!-- begin jsp\app\invoice\editallocations.jsp.   -->
<%--
*********************************************************************************************************
Name: editallocations.jsp

This page is used to review and edit the allocated service amounts.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.invoice.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>


<psdi:grid id="cinfo_grid1" border="true" colwidths="980" left="15" vspacing="-10" gridpadding="10">

<table class="help">
		<tr>
			<td class="helpspace">&nbsp;</td>
   	 		<td class="help"><IMG border="0" SRC="../../images/icon_details.gif">&nbsp;
					Use this tab either to allocate the selected services automatically and/or edit the amounts to allocate manually.
				<ul>
				<li>The Services to Allocate table displays all services to be allocated, which you selected on the first tab.
				The Edit Service Allocations table displays the lines to receive the costs from the services to be prorated, which you selected on the second tab. 
				
				<li>The Total Services to Allocate field displays the sum of line costs from the Services to Allocate table.
				The Total Allocated Services field displays the allocated costs specified in the Edit Service Allocations table.  Initially this value reads 0.00.</li>
				<li>You can allocate costs in two ways:</li>
				<li>To distribute the Total Services to Allocate value proportionally to all of the lines in the bottom table, click <b>Prorate</b>.
				<li>To adjust the costs that are prorated manually, click the line you want to change and edit the Allocated Cost field.</li>
				<li>To apply the allocations, click <b>OK</b>.  To return to the previous steps, click any other tab.
				</ul>
			</td>
		</tr>
</table>

	<psdi:grid id="grid3" vspacing="0" colwidths="150,160,170,170,220" form="mainForm" border="false">
		<psdi:textinput label="Total Services to Allocate:"	gridrow="1" gridcol="3"	mboattribute="totaltoallocate"	mbosetid="rec" 	readonly="true"/>
		<psdi:textinput label="Total Allocated Services:"	gridrow="1" gridcol="5"	mboattribute="totalallocated"	mbosetid="rec" 	readonly="true"/>
	</psdi:grid>

	<br>
	<br>
	
	<psdi:table id="servicesToAlloc"
		mbosetid="servicestemp"
		rowsperpage="6"
		tabletype="readonly"
		title="Services to Allocate"
		form="mainForm">

		<psdi:tablebody norowmsg="No services to allocate found.">
			<psdi:columndefinition description="Code"		dataattribute="schargecode"/>
			<psdi:columndefinition description="Description" 	dataattribute="description"/>
			<psdi:columndefinition description="Line Cost" 		dataattribute="linecost"/>
			<psdi:columndefinition description="Allocated?" 	dataattribute="prorated"/>
		</psdi:tablebody>

	</psdi:table>

	<psdi:table id="editAllocations"
		mbosetid="linestemp"
		rowsperpage="6"
		form="mainForm"
		title="Edit Service Allocations"
		tabletype="editable"
		vspacing="10">

		<psdi:tablebody norowmsg="No line items to receive service costs.">
			<psdi:columndefinition description="Line"			dataattribute="invoicelinenum"/>
			<psdi:columndefinition description="Item"			dataattribute="itemnum"/>
			<psdi:columndefinition description="Description" 		dataattribute="description"/>
			<psdi:columndefinition description="Line Cost" 			dataattribute="linecost"/>
			<psdi:columndefinition description="Allocated Services" 	dataattribute="proratecost"/>
		</psdi:tablebody>


		<psdi:tabledetails>

			<psdi:grid id="grid5" colwidths="120,120,150,120,120,120,120,90" form="mainForm"  gridpadding="10" border="true">
				<psdi:textinput label="Line:"			gridrow="1" 	gridcol="2" 	mboattribute="invoicelinenum"	mbosetid="linestemp"/>
				<psdi:textinput label="Item:"			gridrow="2" 	gridcol="2" 	mboattribute="itemnum"		mbosetid="linestemp" />
				<psdi:textinput 				gridrow="2" 	gridcol="3" 	mboattribute="description"	mbosetid="linestemp"  lookup="longdesc"	displaytype="DESCRIPTION"  />
				<psdi:textinput label="Line Cost:"		gridrow="2" 	gridcol="6" 	mboattribute="linecost"		mbosetid="linestemp" readonly="true"/>
				<psdi:textinput label="Allocated Cost:"		gridrow="2" 	gridcol="8" 	mboattribute="proratecost"	mbosetid="linestemp"/>
			</psdi:grid>

		</psdi:tabledetails>

	</psdi:table>


	<psdi:grid id="grid10" buttons="3" form="mainForm" >
		<psdi:button text="Prorate" 	name="allocate" />
		<psdi:button text="OK" 		name="ok" 	default="true" />
		<psdi:button text="Cancel" 	name="cancel" />
	</psdi:grid>


</psdi:grid>
<br>
<br>


<!-- end jsp\app\invoice\editallocations.jsp.   -->