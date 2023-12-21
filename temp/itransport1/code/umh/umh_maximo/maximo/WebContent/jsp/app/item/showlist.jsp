<!-- begin jsp\app\item\showlist.jsp. -->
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
				width="960">
				<psdi:tablebody norowmsg="No items found."	enablefilter="true">
					<psdi:columndefinition columntype="results" description="Item" 	 dataattribute="itemnum"  />
					<psdi:columndefinition description="Description" dataattribute="description" />
					<psdi:columndefinition description="Stock Type" dataattribute="stocktype" />
					<psdi:columndefinition description="Rotating?" dataattribute="rotating" />
				 </psdi:tablebody>

			</psdi:table>
	</psdi:grid>
	<br>
</psdi:grid>

</form>


<!-- end jsp\app\item\showlist.jsp. -->
