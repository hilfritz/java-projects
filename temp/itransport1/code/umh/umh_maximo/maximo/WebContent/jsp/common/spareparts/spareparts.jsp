<!-- begin jsp\common\spareparts.jsp.   -->
<%--
*********************************************************************************************************
Name: spareparts.jsp

Spare Parts Dialog for Equipment.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>


<form name="mainForm" method="post" action="<%=request.getRequestURI() %>">

<%@ include file="../../common/lookup/searchselectallhelp.jsp" %>

<psdi:grid id="grid1" border="true" colwidths="980" vspacing="-5">
	<psdi:grid id="grid2" colwidths="275,300" form="mainForm">
		<psdi:textinput label="Enter Equipment to search for Spare Parts:" gridrow="1" gridcol="2" title="Equipment"	mbosetid="spareparts"		mboattribute="eqnum"		displaytype="DEFAULT"		query="true" 	lookup="equipment"		menutype="eqloc" />
	</psdi:grid>

	<psdi:grid id="grid3" buttons="2" form="mainForm"  buttonwidth="80,100">
		<psdi:button text="Refresh" 		name="queryfind" default="true" />
	 	<psdi:button text="Search the IPC" 	name="searchipc" />
	</psdi:grid>
</psdi:grid>
</form>

<form name="mainForm2" method="post" action="<%=request.getRequestURI() %>">

		<psdi:table id="Spare_PartsTable"
			mbosetid="spareparts"
			scope="sacontext"
			rowsperpage="200"
			vspacing="-10"
			tabletype="multiselect"
			form="mainForm2"
			tablebeanclass="psdi.jsp.common.spareparts.SparePartsTableBean">

			<psdi:grid id="grid4" buttons="2" form="mainForm2">
				<psdi:button text="OK" 				name="ok"  />
				<psdi:button text="Cancel"			name="cancel" />
			</psdi:grid>

			<psdi:tablebody norowmsg="No spare parts found."	enablefilter="open"	pageselectall="true">
					<psdi:columndefinition description="Item" 			  	 		dataattribute="itemnum"  				sortable="true" />
					<psdi:columndefinition description="Description" 			 	dataattribute="item.description" 		sortable="false"  showfilterfield="true"/>
					<psdi:columndefinition description="Quantity" 			  	 	dataattribute="quantity" 				sortable="true" />
					<psdi:columndefinition description="Remark"  				 	dataattribute="description" 			sortable="true" />
			</psdi:tablebody>

			<psdi:grid id="grid5" buttons="2" form="mainForm2"   >
				<psdi:button text="OK" 				name="ok"  />
				<psdi:button text="Cancel"			name="cancel" />
			</psdi:grid>
		</psdi:table>

</form>

<!-- end jsp\common\spareparts.jsp.   -->