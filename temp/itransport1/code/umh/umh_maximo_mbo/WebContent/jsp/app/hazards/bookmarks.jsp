<!-- begin jsp\app\hazards\bookmarks.jsp. -->
<%--
*********************************************************************************************************
Name: bookmarks.jsp

Favorite Records search for a safety hazard.  Part of the safety hazard search screens.

Copyright 2000 PSDI and MRO.com, Inc.
*********************************************************************************************************
--%>


<%@ include file="../../common/system/header.jsp" %>


<form name="mainForm" method="post" action="search.jsp?tabletab=bookmarks">

<psdi:grid id="grid1" vspacing="-19" left="17" border="true" height="450">
	<psdi:grid id="grid2" vspacing="-3" left="0">
		<psdi:table id="bookmarkitems"
			mbosetid="bookmarks"
			scope="sacontext"
			form="mainForm"
			rowsperpage="20"
			tabletype="bookmark">



			<psdi:tablebody norowmsg="No Bookmark Records Found." enablefilter="false">
				<psdi:columndefinition description="Safety Hazard"  dataattribute="keyvalue"	 sortfield="keyvalue" width="15%"/>
				<psdi:columndefinition description="Description"  dataattribute="description"  sortfield="keyvalue"	width="63%"/>
				<psdi:columndefinition description="Date Bookmarked"  dataattribute="enterdate"  sortfield="keyvalue"	width="16%"/>
			</psdi:tablebody>

		</psdi:table>

	</psdi:grid> <!-- end Grid2-->

</psdi:grid> <!-- end Grid1-->

</form>

<!-- end jsp\app\hazards\bookmarks.jsp. -->