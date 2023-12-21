<!-- begin jsp\app\hazards\showlist.jsp. -->
<%--
*********************************************************************************************************
Name: showlist.jsp

This is the results page for the safety hazards search.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>


<%@ include file="../../common/system/header.jsp" %>


<form name="mainForm" method="post" action="search.jsp?tabletab=results">

<psdi:grid id="grid1" vspacing="-19" left="17" border="true" height="450">

	<psdi:grid id="grid2" left="0" vspacing="-3">

		<psdi:table id="showlist"
				mbosetid="set"
				scope="sacontext"
				rowsperpage="20"
				tabletype="results"
				form="mainForm">


			<psdi:tablebody  norowmsg="No safety hazards found." enablefilter="true">
				<psdi:columndefinition columntype="results" description="Safety Hazard"  dataattribute="hazardid" width="90"/>
				<psdi:columndefinition description="Description"  dataattribute="description" width="480" />
				<psdi:columndefinition description="Type"  dataattribute="hazardtype" width="80"/>
				<psdi:columndefinition description="Precautions?"  dataattribute="precautionenabled" width="100"/>
				<psdi:columndefinition description="Hazardous Materials"  dataattribute="hazmatenabled" width="100"/>
				<psdi:columndefinition description="Tag Out Procedures?"  dataattribute="tagoutenabled" width="100"/>
			</psdi:tablebody>

		</psdi:table>

	</psdi:grid>
<br>
</psdi:grid>
</form>



<!-- end jsp\app\hazards\showlist.jsp. -->
