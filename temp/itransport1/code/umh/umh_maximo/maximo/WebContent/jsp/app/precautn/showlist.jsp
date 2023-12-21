<!-- begin jsp\app\precautn\showlist.jsp. -->
<%--
*********************************************************************************************************
Name: showlist.jsp

This is the results page for the precautions search.

Copyright 2000 PSDI and MRO.com, Inc.
*********************************************************************************************************
--%>


<%@ include file="../../common/system/header.jsp" %>


<form name="mainForm" method="post" action="search.jsp?tabletab=results">

<psdi:grid id="grid1" vspacing="-19" left="17" border="true" height="450">

	<psdi:grid id="grid2" left="0" vspacing="-3">

		<psdi:table id="showlist"
			mbosetid="set"
			rowsperpage="20"
			tabletype="results"
			form="mainForm">


			<psdi:tablebody norowmsg="No safety precautions found." enablefilter="true">
				<psdi:columndefinition columntype="results" 	description="Precaution"		dataattribute="precautionid" 	width="464"/>
				<psdi:columndefinition 							description="Description"		dataattribute="description" 	width="464"/>
			</psdi:tablebody>

		</psdi:table>
	</psdi:grid>
	<br>

</psdi:grid>

</form>

<!-- end jsp\app\precautn\showlist.jsp. -->
