<!-- begin jsp\app\inventor\bookmarks.jsp. -->
<%--
*********************************************************************************************************
Name: bookmarks.jsp

Favorite Records search for a work order.  Part of the inventory search screens.

Copyright 2000 MRO.com, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>


<form name="mainForm" method="post" action="search.jsp?tabletab=bookmarks">

<psdi:grid id="grid1" left="16" vspacing="-20" border="true" height="450" >
	<psdi:grid id="grid2" vspacing="10" >
		<psdi:table id="bookmarkitems"
			mbosetid="bookmarks"
			rowsperpage="20"
			tabletype="bookmark"
			width="970">
			<psdi:tablebody norowmsg="No bookmark records found.">

						<psdi:columndefinition description="Item"		 		dataattribute="keyvalue"	width="10%"/>
						<psdi:columndefinition description="Description" 	 	dataattribute="description" sortable="false"	width="68%"/>
						<psdi:columndefinition description="Date Bookmarked"  	dataattribute="enterdate"	width="16%"/>
			</psdi:tablebody>

		</psdi:table>
	</psdi:grid> <!-- end Grid2-->
</psdi:grid> <!-- end Grid1-->
</form>

<!-- end jsp\app\inventor\bookmarks.jsp. -->