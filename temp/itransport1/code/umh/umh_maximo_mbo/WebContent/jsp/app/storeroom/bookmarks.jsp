<!-- begin jsp\app\item\bookmarks.jsp. -->
<%--
*********************************************************************************************************
Name: bookmarks.jsp

Favorite Records search for an storeroom.  Part of the storeroom search screens.

Copyright 2000 PSDI and MRO.com, Inc.
*********************************************************************************************************
--%>



<%@ include file="../../common/system/header.jsp" %>


<form name="mainForm" method="post" action="search.jsp?tabletab=bookmarks">

<psdi:grid id="grid1"	left="17" vspacing="-19" border="true" height="450" >
	<psdi:grid id="grid2" vspacing="-3" >
		<psdi:table id="bookmarkstoreroom"
			mbosetid="bookmarks"
			rowsperpage="20"
			tabletype="bookmark"
			width="962">

				<psdi:tablebody norowmsg="No bookmark records found." enablefilter="false">
						<psdi:columndefinition  description="Storeroom"  sortfield="keyvalue" dataattribute="keyvalue"		width="10%"/>
						<psdi:columndefinition  description="Description"  sortfield="keyvalue" dataattribute="description" sortable="false"	width="68%"/>
						<psdi:columndefinition  description="Date Bookmarked"  sortfield="keyvalue" dataattribute="enterdate"	width="16%"/>

				 </psdi:tablebody>
		</psdi:table>
	</psdi:grid>
</psdi:grid> <!-- end Grid1-->
</form>



<!-- end jsp\app\storeroom\bookmarks.jsp. -->