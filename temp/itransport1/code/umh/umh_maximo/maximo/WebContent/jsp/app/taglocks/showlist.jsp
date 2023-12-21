<!-- begin jsp\app\taglocks\showlist.jsp. -->
<%--
*********************************************************************************************************
Name: showlist.jsp

This is the results page for the Lock Out / Tag Out search.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>


<%@ include file="../../common/system/header.jsp" %>


<form name="mainForm" method="post" action="search.jsp?tabletab=results">

<psdi:grid id="grid1" vspacing="-19" left="17" height="450" border="true">

	<psdi:grid id="grid2" left="0" vspacing="-3">

		<psdi:table id="showlist"
				mbosetid="set"
				scope="sacontext"
				startrow="0"
				rowsperpage="20"
				tabletype="results"
				form="mainForm">


			<psdi:tablebody norowmsg="No tag outs found." enablefilter="true">
				<psdi:columndefinition columntype="results" description="Tag Out ID"  	dataattribute="tagoutid" />
				<psdi:columndefinition description="Description"  dataattribute="description" />
				<psdi:columndefinition description="Location"  dataattribute="location" />
				<psdi:columndefinition description="Equipment"  dataattribute="eqnum" />
				<psdi:columndefinition description="Required State"  dataattribute="requiredstate" />
			</psdi:tablebody>

		</psdi:table>
	</psdi:grid>
	<br>
</psdi:grid>
</form>


<!-- end jsp\app\taglocks\showlist.jsp. -->
