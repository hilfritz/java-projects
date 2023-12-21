<!-- begin jsp\app\taglocks\bookmarks.jsp. -->
<%--
*********************************************************************************************************
Name: bookmarks.jsp

Favorite Records search for a Lock out / Tag Out.  Part of the Lock out / Tag Out search screens.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>


<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm" method="post" action="search.jsp?tabletab=bookmarks">

<psdi:grid id="grid1" vspacing="-19" left="17" border="true" height="450">
	<psdi:grid id="grid2" vspacing="-3" left="0">
		<psdi:table id="bookmarkitems"
			mbosetid="bookmarks"
			scope="sacontext"
			startrow="0"
			form="mainForm"
			rowsperpage="20"
			tabletype="bookmark">



<psdi:tablebody norowmsg="No Bookmark Records Found." enablefilter="false">
						<psdi:columndefinition description="Precaution"  dataattribute="keyvalue"  sortfield="keyvalue"	width="10%"/>
						<psdi:columndefinition description="Description"  dataattribute="description"	 sortfield="keyvalue" width="68%"/>
						<psdi:columndefinition description="Date Bookmarked"  dataattribute="enterdate"  sortfield="keyvalue"	width="16%"/>
</psdi:tablebody>


		</psdi:table>
	</psdi:grid> <!-- end Grid2-->
</psdi:grid> <!-- end Grid1-->
</form>



<!-- end jsp\app\taglocks\bookmarks.jsp. -->