<!-- begin jsp\app\jobplan\showlist.jsp. -->
<%--
*********************************************************************************************************
Name: showlist.jsp

This is the results page for the job plans search.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>



<form name="mainForm" method="post" action="search.jsp?tabletab=results">
	<psdi:grid id="grid1" vspacing="-19" left="17" height="450" border="true">

		<psdi:grid id="grid2" left="0" vspacing="-3">

			<psdi:table id="showlist"
				mbosetid="set"
				rowsperpage="20"
				tabletype="results"
				form="mainForm">

				<psdi:tablebody norowmsg="No job plans found." enablefilter="true">
					<psdi:columndefinition columntype="results" description="Job Plan"  		dataattribute="jpnum" width="100"/>
					<psdi:columndefinition description="Description"	dataattribute="description" width="484"/>
					<psdi:columndefinition description="Duration"	dataattribute="jpduration" width="100"/>
					<psdi:columndefinition description="Lead Craft"	dataattribute="laborcode" width="100"/>
					<psdi:columndefinition description="Supervisor"	dataattribute="supervisor" width="100"/>
				</psdi:tablebody>

			</psdi:table>
		</psdi:grid>
		<br>
		</psdi:grid>
</form>


<!-- end jsp\app\jobplan\showlist.jsp. -->
