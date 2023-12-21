<!-- begin jsp\app\invoice\servicesalloc.jsp -->

<%-- 
*************************************************************************************
Name	:	servicesalloc.jsp
      
This page is an include to allocate services.  
	
Copyright 2000 PSDI and MRO.COM
*************************************************************************************
--%>
<%@ page buffer="256kb" autoFlush="true" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.invoice.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>


<psdi:grid id="cinfo_grid1" border="true" colwidths="980" left="15" vspacing="-10" gridpadding="10" form="mainForm">

<table class="help">
	<tr>
		<td class="helpspace">&nbsp;</td>
		<td class="help"><IMG border="0" SRC="../../images/icon_details.gif">&nbsp;
				This tab displays lines from the invoice that have the Prorate Service? check box selected.
			<ul>
				<li>To select lines you want to allocate, select the check box on each line.</li>
				<li>To select all rows, select the check box on the heading.</li>
				<li>To go to the Line Items Receiving Allocated Cost tab, click <b>Next Step</b>. </li>
				<li>To return to the Invoice Lines page without taking any action, click <b>Cancel</b>.</li>
			</ul>
		</td>
	</tr>
</table>

	<psdi:table id="servicesToAlloc" 
		mbosetid="servicesalloc"
		tabletype="multiselect"
		rowsperpage="200"				
		title="Services to Allocate"
		form="mainForm">

		<psdi:grid id="cinfo_buttongrid2" buttons="2" buttonwidth="150,80" form="mainForm">
			<psdi:button 	text="Next Step" name="wizardnext" image="../../images/btn_calendar_next.gif" />
			<psdi:button 	text="Cancel" 			name="cancel"/> 
		</psdi:grid>
		
		<psdi:tablebody norowmsg="No unallocated services found." pageselectall="true"> 	
			<psdi:columndefinition description="Code"		dataattribute="schargecode"/> 
			<psdi:columndefinition description="Description" 	dataattribute="description"/> 
			<psdi:columndefinition description="Line Cost" 		dataattribute="linecost"/>
		</psdi:tablebody>

		<psdi:grid id="cinfo_buttongrid" buttons="2" buttonwidth="150,80" form="mainForm">
			<psdi:button 	text="Next Step" name="wizardnext" image="../../images/btn_calendar_next.gif"	default="true"/>
			<psdi:button 	text="Cancel" 			name="cancel"/> 
		</psdi:grid>
	</psdi:table>

	<br>

</psdi:grid>	




<!-- end jsp\app\invoice\servicesalloc.jsp -->

