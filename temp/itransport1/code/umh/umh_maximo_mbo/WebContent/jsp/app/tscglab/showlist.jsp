<!-- begin jsp\app\assignqu\showlist.jsp. -->
<%--
*********************************************************************************************************
Name: showlist.jsp

This is the results page for the labor groups search.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm" method="post" action="search.jsp?tabletab=results">

<psdi:grid id="grid1" left="17" vspacing="-19" border="true"	height="450"	>
	<psdi:grid id="grid2" vspacing="-3">
		<psdi:table id="showlist"
			mbosetid="set"
			scope="sacontext"
			rowsperpage="20"
			tabletype="results"
			form="mainForm">

			<psdi:tablebody norowmsg="No labor groups found"	enablefilter="true">
				<psdi:columndefinition columntype="results" description="Labor Group"  dataattribute="woassignmntqueueid"	width="200"/>
				<psdi:columndefinition description="Description"  dataattribute="description"								width="726"/>
			</psdi:tablebody>

		</psdi:table>
	</psdi:grid>
	<br>
</psdi:grid>

</form>

</body>
</html>



<!-- end jsp\app\assignqu\showlist.jsp. -->
