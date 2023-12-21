<!-- begin jsp\app\inventor\showlist.jsp. -->
<%--
*********************************************************************************************************
Name: showlist.jsp

Correct comment needed here.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm" method="post" action="search.jsp?tabletab=results">

<psdi:grid id="grid1" left="17" vspacing="-19" border="true" height="450">
	<psdi:grid id="grid2"  left="0" vspacing="-3">
		<psdi:table id="showlist"
			  	mbosetid="set"
			  	rowsperpage="20"
			  	tabletype="results"
				form="mainForm"
				width="962">
				<psdi:tablebody norowmsg="No inventory records found." noactioncolumn="true"	enablefilter="true">
					  <psdi:columndefinition columntype="results" description="Item"  		dataattribute="itemnum"/>
					  <psdi:columndefinition description="Description"  dataattribute="item.description" sortable="false"/>
					  <psdi:columndefinition description="Storeroom"  	dataattribute="location"/>
					  <psdi:columndefinition description="Current Balance"  	dataattribute="curbaltotal" sortable="false"/>
					  <psdi:columndefinition description="Stock Type"  	dataattribute="item.stocktype" sortable="false"/>
					  <psdi:columndefinition description="ABC Type"  	dataattribute="abctype"  />

				</psdi:tablebody>

		</psdi:table>
	</psdi:grid>
	<br>
</psdi:grid>
</form>

<!-- end jsp\app\inventor\showlist.jsp. -->
