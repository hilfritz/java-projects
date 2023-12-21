<!-- begin jsp\app\invoice\showlist.jsp. -->
<%--
*********************************************************************************************************
Name: showlist.jsp

Correct comment needed here.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>



<form name="mainForm" method="post" action="search.jsp?tabletab=results">
	<psdi:grid id="grid1" vspacing="-19" left="17" border="true" height="450">

	<psdi:grid id="grid2" vspacing="-3">

		<psdi:table id="showlist"
		mbosetid="set"
		rowsperpage="20"
		tabletype="results"
		form="mainForm">

			<psdi:tablebody norowmsg="No invoices found." enablefilter="true">
				<psdi:columndefinition columntype="results" description="Invoice"  		dataattribute="invoicenum" width="100"/>
				<psdi:columndefinition description="Description"	dataattribute="description" width="628"/>
				<psdi:columndefinition description="Status"	dataattribute="status" width="100"/>
				<psdi:columndefinition description="Vendor"	dataattribute="vendorinvoicenum" width="100"/>
				<psdi:columndefinition description="PO"	dataattribute="ponum" width="100"/>
			</psdi:tablebody>

		</psdi:table>
	</psdi:grid>
<br>
</psdi:grid>
</form>
