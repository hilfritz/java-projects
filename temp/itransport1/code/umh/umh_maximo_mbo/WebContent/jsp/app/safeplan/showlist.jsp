<!-- begin jsp\app\safeplan\showlist.jsp. -->
<%--
*********************************************************************************************************
Name: showlist.jsp

This is the results page for the safety plans search.

Copyright 2000 PSDI and MRO.com, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm" method="post" action="search.jsp?tabletab=results">

<psdi:grid id="grid1" vspacing="-19" left="17" height="450" border="true">

	<psdi:grid id="grid2" left="0" vspacing="-3">

		<psdi:table id="showlist"
			mbosetid="set"
			scope="sacontext"
			rowsperpage="20"
			tabletype="results"
			form="mainForm">

			<psdi:tablebody norowmsg="No safety plans found." enablefilter="true">
				<psdi:columndefinition columntype="results" description="Safety Plan"  dataattribute="safetyplanid" width="164"/>
				<psdi:columndefinition description="Description"  dataattribute="description" width="764"/>
			</psdi:tablebody>

		</psdi:table>
	</psdi:grid>
<br>
</psdi:grid>

</form>

<!-- end jsp\app\safeplan\showlist.jsp. -->
