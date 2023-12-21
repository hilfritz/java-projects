<!-- begin jsp\app\sgtwocm\bookmarks.jsp. -->
<%--
*********************************************************************************************************
Name: bookmarks.jsp

Favorite Records search for a work order.  Part of the work order tracking search screens.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>


<%@ include file="../../common/system/header.jsp" %>



<form name="mainForm" method="post" action="search.jsp?tabletab=bookmarks">

<psdi:grid id="grid1" vspacing="-19" left="17" border="true" height="450" >
      <psdi:grid id="grid2" vspacing="-3" left="0">
		<psdi:table id="bookmarkitems"
			mbosetid="bookmarks"
			scope="sacontext"
			startrow="0"
			rowsperpage="20"
			tabletype="bookmark"
			form="mainForm">


			<psdi:tablebody norowmsg="No bookmark records found." enablefilter="false">
				<psdi:columndefinition description="Work Order"  dataattribute="keyvalue" sortable="true" width="10%"/>
				<psdi:columndefinition description="Description"  dataattribute="description" sortable="false"	width="68%"/>
				<psdi:columndefinition description="Date Bookmarked"  dataattribute="enterdate"  sortable="true"	width="16%"/>
			</psdi:tablebody>
		</psdi:table>
	</psdi:grid> <!-- end Grid2-->
</psdi:grid> <!-- end Grid1-->
</form>
<!-- end jsp\app\sgtwocm\bookmarks.jsp. -->