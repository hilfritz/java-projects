<!-- begin jsp\app\routes\showlist.jsp. -->
<%--
*********************************************************************************************************
Name: showlist.jsp

Correct comment needed here.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm" method="post" action="search.jsp?tabletab=results">

	<psdi:grid id="grid1"  vspacing="-19" left="17" border="true" height="450">
		<psdi:grid id="grid2" vspacing="-3" >

			<psdi:table id="showlist"
					mbosetid="set"
					rowsperpage="20"
					tabletype="results"
					form="mainForm"
					width="960">
				<psdi:tablebody norowmsg="No routes found." enablefilter="true">
					<psdi:columndefinition columntype="results" description="Route" 		dataattribute="route"  width="400"/>
					<psdi:columndefinition description="Description" dataattribute="description" width="528"/>
				 </psdi:tablebody>

			</psdi:table>

		</psdi:grid>
		<br>
	</psdi:grid>
</form>

<!-- end jsp\app\routes\showlist.jsp. -->
