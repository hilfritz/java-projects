<!-- begin jsp\app\invoice\linesalloc.jsp. -->

<%-- 
*************************************************************************************
Name	:	linesalloc.jsp
      
This page is an include to select line items to receive the allocated costs.  
	
Copyright 2000-2001 MRO Software Inc.
*************************************************************************************
--%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.invoice.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>


<psdi:grid id="cinfo_grid1" border="true" colwidths="980" left="15" vspacing="-10" gridpadding="10" form="mainForm">		

	<table class="help">
		<tr>
			<td class="helpspace">&nbsp;</td>
   	 		<td class="help"><IMG border="0" SRC="../../images/icon_details.gif">&nbsp;
					This tab displays material and service lines from the invoice whose Prorate Service? box is not checked.  
				<ul>
					<li>Select lines that will receive the cost from the Services to Allocate tab by checking one or more of the rows; to select all rows, check the box on the header.  </li>
					<li>Click <b>Next Step</b> to go to the Review Allocations tab.  You can click the Services to Allocate tab to return to that step. </li>
					<li>Click <b>Cancel</b> to return to the Invoice Lines page without taking any action.</li>
				</ul>
			</td>
		</tr>
	</table>

	<div class="tabletitle">Select Line Items to Receive the Selected Service Costs</div>
	<psdi:table id="linesToAlloc" 
		mbosetid="linesalloc"
		tabletype="multiselect"
		rowsperpage="200"				
		form="mainForm">

		<psdi:grid id="cinfo_buttongrid2" buttons="2" buttonwidth="150,80" form="mainForm">
			<psdi:button 	text="Next Step" name="wizardnext" image="../../images/btn_calendar_next.gif" />
			<psdi:button 	text="Cancel" 				name="cancel"/> 
		</psdi:grid>

		<psdi:tablebody norowmsg="No unallocated services found." pageselectall="true"> 	
			<psdi:columndefinition description="Line"			dataattribute="invoicelinenum"/> 
			<psdi:columndefinition description="Item"			dataattribute="itemnum"/> 
			<psdi:columndefinition description="Description" 		dataattribute="description"/> 
			<psdi:columndefinition description="Line Cost" 			dataattribute="linecost"/>
		</psdi:tablebody>


		<psdi:grid id="cinfo_buttongrid" buttons="2" buttonwidth="150,80" form="mainForm">
			<psdi:button 	text="Next Step" name="wizardnext" image="../../images/btn_calendar_next.gif"	default="true"/>
			<psdi:button 	text="Cancel" 				name="cancel"/> 
		</psdi:grid>

	</psdi:table>

	<br>

</psdi:grid>	

<input type="hidden" name="buildtempsets" value="true">


<!-- end jsp\app\invoice\linesalloc.jsp-->

