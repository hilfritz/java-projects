<!-- begin jsp\app\safeplan\bookmarks.jsp. -->
<%--
*********************************************************************************************************
Name: bookmarks.jsp

Favorite Records search for a safety plan.  Part of the safety plans search screens.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>
<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm" method="post" action="search.jsp?tabletab=bookmarks">

<psdi:grid id="grid1" vspacing="-19" left="17" border="true" height="450" >

	<psdi:grid id="grid2" vspacing="-3" left="0">

		<psdi:table id="bookmarkitems"
			mbosetid="bookmarks"
			scope="sacontext"
			form="mainForm"
			rowsperpage="20"
			tabletype="bookmark">

			<psdi:tablebody norowmsg="No bookmark records found." enablefilter="false">
				<psdi:columndefinition description="Safety Plan"  sortfield="keyvalue" dataattribute="keyvalue" width="10%"/>
				<psdi:columndefinition description="Description"  sortfield="keyvalue" dataattribute="description" width="68%"/>
				<psdi:columndefinition description="Date Bookmarked"  sortfield="keyvalue" dataattribute="enterdate" width="16%"/>
			</psdi:tablebody>

		</psdi:table>

	</psdi:grid> <!-- end Grid2-->

</psdi:grid> <!-- end Grid1-->

</form>


<!-- end jsp\app\safeplan\bookmarks.jsp. -->