<!-- begin jsp\app\pr\showlist.jsp. -->
<%--
*********************************************************************************************************
Name: showlist.jsp

This is the results page for the job plans search.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>


<form name="mainForm" method="post" action="search.jsp?tabletab=results">

<psdi:grid id="grid1" vspacing="-19" left="17" border="true" height="450" form="mainForm">

	<psdi:grid id="grid2" vspacing="-3" form="mainForm">

		<psdi:table id="showlist"
		mbosetid="set"
		rowsperpage="20"
		tabletype="results"
		form="mainForm">

		<psdi:tablebody norowmsg="No purchase requisitions found." enablefilter="true">
			<psdi:columndefinition columntype="results" description="PR"  		dataattribute="prnum" />
			<psdi:columndefinition description="Description"	dataattribute="description" />
			<psdi:columndefinition description="Status"	dataattribute="status" />
			<psdi:columndefinition description="Vendor"	dataattribute="vendor" />
			<psdi:columndefinition description="Priority"	dataattribute="priority" />
			<psdi:columndefinition description="Required Date"	dataattribute="requireddate" />
			<psdi:columndefinition description="Total Cost"	dataattribute="totalcost" />
		</psdi:tablebody>

		</psdi:table>
	</psdi:grid>
<br>	
</psdi:grid>
</form>
<!-- end jsp\app\pr\showlist.jsp. -->
