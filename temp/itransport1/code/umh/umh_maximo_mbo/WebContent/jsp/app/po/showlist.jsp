<!-- begin jsp\app\po\showlist.jsp. -->
<%--
*********************************************************************************************************
Name: showlist.jsp

Correct comment needed here.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>



<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm" method="post" action="search.jsp?tabletab=results">

<psdi:grid id="grid1"  vspacing="-19" height="450" left="17" border="true">
	<psdi:grid id="grid2" vspacing="-3">

		<psdi:table id="showlist"
				mbosetid="set"
				rowsperpage="20"
				tabletype="results"
				form="mainForm">

				<psdi:tablebody norowmsg="No purchase orders found." enablefilter="true">
					<psdi:columndefinition columntype="results" description="PO" 	 dataattribute="ponum" />
					<psdi:columndefinition description="Description" dataattribute="description"  />
					<psdi:columndefinition description="Status"	dataattribute="status" />
					<psdi:columndefinition description="Follow Up Date"	dataattribute="followupdate" />
				 	<psdi:columndefinition description="Company"	dataattribute="vendor" />
				 	<psdi:columndefinition description="Total Cost"	dataattribute="totalcost" />
				 </psdi:tablebody>

		</psdi:table>

	</psdi:grid>
	<br>
</psdi:grid>
</form>


<!-- end jsp\app\po\showlist.jsp. -->
