<!-- begin jsp\app\craft\showlist.jsp. -->
<%--
*********************************************************************************************************
Name: showlist.jsp

Correct comment needed here.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>


<%@ include file="../../common/system/header.jsp" %>



<form name="mainForm" method="post" action="search.jsp?tabletab=results">

<psdi:grid id="grid1"  left="17" vspacing="-19" height="450" border="true">
	<psdi:grid id="grid2"  left="0" vspacing="-3">
		<psdi:table id="showlist"
			mbosetid="set"
			rowsperpage="20"
			startrow="0"
			scope="sacontext"
			tabletype="results"
			form="mainForm">


			<psdi:tablebody norowmsg="No crafts found."	enablefilter="true">
				<psdi:columndefinition columntype="results" description="Craft"  	dataattribute="laborcode"	width="200"/>
				<psdi:columndefinition description="Description"  	dataattribute="name" />
				<psdi:columndefinition description="Calendar"  	dataattribute="calnum" />
				<psdi:columndefinition description="Quantity"  	dataattribute="quantity" />
				<psdi:columndefinition description="Outside?"  	dataattribute="outside" />
			</psdi:tablebody>

		</psdi:table>
	</psdi:grid>
	<br>
</psdi:grid>
</form>


<!-- end jsp\app\craft\showlist.jsp. -->
