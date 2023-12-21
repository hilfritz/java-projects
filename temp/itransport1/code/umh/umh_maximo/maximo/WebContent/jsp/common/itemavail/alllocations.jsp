<!-- begin jsp\common\alllocations.jsp.   -->
<%--
*********************************************************************************************************
Name: alllocations.jsp


Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm" method="post" action="viewitemavailability.jsp?tabletab=alllocations" >


<psdi:grid id="grid3" left="17" border="true" colwidths="980" vspacing="-19">

			<psdi:table id="alllocations_table"
				mbosetid="alllocations"
				scope="sacontext"
				rowsperpage="18"
				startrow="0"
				tabletype="dataonly"
				form="mainForm"
				width="962"
				vspacing="10">

				<psdi:tablebody norowmsg="No locations found."	enablefilter="open">
						<psdi:columndefinition description="Storeroom" 		  	 		dataattribute="location" 				sortable="true" width="20%"	/>
						<psdi:columndefinition description="Current Balance" 		 	dataattribute="curbaltotal"				sortable="false" width="20%"/>
						<psdi:columndefinition description="Qty Reserved"  		  	 	dataattribute="reservedqty" 			sortable="false" width="20%"	/>
						<psdi:columndefinition description="Expired" 			  	 	dataattribute="expiredqty" 				sortable="false" width="20%"/>
						<psdi:columndefinition description="Qty Available"  		 	dataattribute="avblbalance" 			sortable="false" width="10%"/>
						<psdi:columndefinition description="Physical Count"  		 	dataattribute="invbalances.physcnt" 	sortable="false" width="10%" 	showfilterfield="true"/>
				</psdi:tablebody>

			</psdi:table>

		<psdi:grid id="grid5" buttons="1" form="mainForm">
			<psdi:button text="OK" name="ok" default="true" />
		</psdi:grid>

</psdi:grid>

</form>
<!-- end jsp\common\alllocations.jsp.   -->
