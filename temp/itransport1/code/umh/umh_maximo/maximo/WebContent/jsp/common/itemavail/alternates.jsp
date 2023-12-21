<!-- begin jsp\common\alternates.jsp.   -->
<%--
*********************************************************************************************************
Name: alternates.jsp


Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm" method="post" action="viewitemavailability.jsp?tabletab=alternates" >


<psdi:grid id="grid3" left="17" border="true" vspacing="-19" colwidths="980">

		<psdi:table id="alternates_table"
			mbosetid="alternates"
			scope="sacontext"
			rowsperpage="18"
			tabletype="dataonly"
			vspacing="10"
			width="962">

			<psdi:tablebody norowmsg="No alternate items found."	enablefilter="open">
					<psdi:columndefinition description="Item" 			  	 		dataattribute="ALTITEMNUM" 				sortable="true" />
					<psdi:columndefinition description="Description"	 		  	dataattribute="altitem.description" 	sortable="false" showfilterfield="true"/>
			</psdi:tablebody>

		</psdi:table>


		<psdi:grid id="grid5" buttons="1" form="mainForm" >
			<psdi:button text="OK" name="ok" default="true"/>
		</psdi:grid>

</psdi:grid>


</form>
<!-- end jsp\common\alternates.jsp.   -->
