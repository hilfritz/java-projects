<!-- begin jsp\app\failure\showlist.jsp. -->
<%--
*********************************************************************************************************
Name: showlist.jsp

This is the results page for the failure codes search.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>


<form name="mainForm" method="post" action="search.jsp?tabletab=results">

<psdi:grid id="grid1" left="17" vspacing="-19" border="true"	height="450">
	<psdi:grid id="grid2"  left="0" vspacing="-3">
		<psdi:table id="failureshowlist"
			mbosetid="set"
			scope="sacontext"
			rowsperpage="20"
			tabletype="results"
			form="mainForm">

			<psdi:tablebody noactioncolumn="true" norowmsg="No failure codes found."		enablefilter="true">
				<psdi:columndefinition columntype="results" description="Failure Class"  	dataattribute="failurecode"					width="200"/>
				<psdi:columndefinition description="Description"  					dataattribute="failurecode.description" 	width="726"	sortable="false"	showfilterfield="true"/>
			</psdi:tablebody>

		</psdi:table>
	</psdi:grid>
	<br>
</psdi:grid>

</form>




<!-- end jsp\app\failure\showlist.jsp. -->
