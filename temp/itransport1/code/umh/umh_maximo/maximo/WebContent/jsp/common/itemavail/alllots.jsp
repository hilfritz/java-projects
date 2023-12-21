<!-- begin jsp\common\alllocations.jsp.   -->
<%--
*********************************************************************************************************
Name: alllocations.jsp

Move Modify Equipment.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm" method="post" action="viewitemavailability.jsp?tabletab=alllocations" >

 <psdi:grid id="grid3" left="17" border="true" colwidths="980" vspacing="-19">

		<psdi:table id="alllots_table"
			mbosetid="alllots"
			scope="sacontext"
			rowsperpage="18"
			tabletype="dataonly"
			form="mainForm"
			width="962"
			vspacing="10">

			<psdi:tablebody norowmsg="No balance information found."	enablefilter="open">
					<psdi:columndefinition description="Storeroom" 			  	 	dataattribute="location" 	   	sortable="true" />
					<psdi:columndefinition description="Bin"			 		  	dataattribute="binnum" 			sortable="true" />
					<psdi:columndefinition description="Lot"			 		  	dataattribute="lotnum" 			sortable="true" />
					<psdi:columndefinition description="Current Balance"   		  	dataattribute="curbal" 			sortable="true" />
					<psdi:columndefinition description="Physical Count"   		  	dataattribute="physcnt" 	   	sortable="true" />
					<psdi:columndefinition description="Physical Count Date"   	  	dataattribute="physcntdate"    	sortable="true" />
					<psdi:columndefinition description="Reconciled"   	  			dataattribute="reconciled" 	   	sortable="true" />
			</psdi:tablebody>

		</psdi:table>

		<psdi:grid id="grid5" buttons="1" form="mainForm">
			<psdi:button text="OK" name="ok" default="true" />
		</psdi:grid>

</psdi:grid>

</form>
<!-- end jsp\common\alllocations.jsp.   -->
