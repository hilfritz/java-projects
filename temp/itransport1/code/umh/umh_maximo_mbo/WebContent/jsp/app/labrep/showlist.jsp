<!-- begin jsp\app\labrep\showlist.jsp. -->
<%--
*********************************************************************************************************
Name: showlist.jsp

This is the results page for the labor reporting search.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm" method="post" action="search.jsp?tabletab=results">

<psdi:grid id="grid1" left="17" vspacing="-19" border="true" height="450">
	<psdi:grid id="grid2"  left="0" vspacing="-3">

		<psdi:table id="showlist"
			mbosetid="set"
			scope="sacontext"
			rowsperpage="22"
			tabletype="results"
			left="8"
			form="mainForm">

			<psdi:tablebody norowmsg="No labor reports found."	enablefilter="true">
				<psdi:columndefinition columntype="results" description="Labor Code"  dataattribute="laborcode"  />
				<psdi:columndefinition description="Description"  dataattribute="name" width="500" />
				<psdi:columndefinition description="Craft"  dataattribute="craft"  />
				<psdi:columndefinition description="Work Location"  dataattribute="worklocation"  />
			</psdi:tablebody>

		</psdi:table>

	</psdi:grid>
<br>
</psdi:grid>

</form>

</body>
</html>



<!-- end jsp\app\labrep\showlist.jsp. -->
