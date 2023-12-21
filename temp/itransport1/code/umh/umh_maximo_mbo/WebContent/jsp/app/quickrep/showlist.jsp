<!-- begin jsp\app\quickrep\showlist.jsp. -->
<%--
*********************************************************************************************************
Name: showlist.jsp

This is the results page for the quick reporting search.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm" method="post" action="search.jsp?tabletab=results">

<psdi:grid id="grid1" vspacing="-19" border="true" left="17" height="470" >

	<psdi:grid id="grid2" vspacing="-3">

		<psdi:table id="showlist"
			mbosetid="set"
			scope="sacontext"
			rowsperpage="20"
			tabletype="results"
			form="mainForm">

			<psdi:tablebody   norowmsg="No work orders found." enablefilter="true">
				<psdi:columndefinition columntype="results" description="Work Order"  dataattribute="wonum"  />
				<psdi:columndefinition description="Description"  dataattribute="description" />
				<psdi:columndefinition description="Location"     dataattribute="location"  />
				<psdi:columndefinition description="Equipment"  dataattribute="eqnum"   />
				<psdi:columndefinition description="Status"  dataattribute="status"  />
				<psdi:columndefinition description="Scheduled Start"  dataattribute="schedstart"  />
				<psdi:columndefinition description="WO Priority"  dataattribute="wopriority" width="40" />
			</psdi:tablebody>

		</psdi:table>
	</psdi:grid>
	<br>
</psdi:grid>

</form>


<!-- end jsp\app\quickrep\showlist.jsp. -->
