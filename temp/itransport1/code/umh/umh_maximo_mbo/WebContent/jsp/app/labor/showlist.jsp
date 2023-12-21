<!-- begin jsp\app\labor\showlist.jsp. -->
<%--
*********************************************************************************************************
Name: showlist.jsp

Correct comment needed here.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>


<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm" method="post" action="search.jsp?tabletab=results">

<psdi:grid id="grid1" left="17" vspacing="-19" height="450" border="true">
	<psdi:grid id="grid2"  left="0" vspacing="-3">
		<psdi:table id="showlist"
			mbosetid="set"
			scope="sacontext"
			rowsperpage="20"
			tabletype="results"
			form="mainForm">

			<psdi:tablebody norowmsg="No labor records found."	enablefilter="true">
				<psdi:columndefinition columntype="results" description="Labor" dataattribute="laborcode"	/>
				<psdi:columndefinition description="Name"  dataattribute="name"		/>
				<psdi:columndefinition description="Craft"  dataattribute="craft"	/>
				<psdi:columndefinition description="Calendar"  dataattribute="calnum"	/>
				<psdi:columndefinition description="Work Location"  dataattribute="worklocation"	/>
				<psdi:columndefinition description="Crew"  dataattribute="crewid"	/>
			</psdi:tablebody>

		</psdi:table>
	</psdi:grid>
	<br>
</psdi:grid>

</form>

<!-- end jsp\app\labor\showlist.jsp. -->
