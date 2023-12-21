<!-- begin jsp\app\craft\bookmarks.jsp. -->
<%-- 
*********************************************************************************************************
Name: bookmarks.jsp
		
Favorite Records search for a work order.  Part of the work order tracking search screens.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>
		
<form name="mainForm" method="post" action="search.jsp?tabletab=bookmarks"> 

<psdi:grid id="grid1" left="17" vspacing="-19" border="true"	height="450">
	<psdi:grid id="grid2"  left="0" vspacing="-3">
		<psdi:table id="bookmarkitems" 
			mbosetid="bookmarks" 
			scope="sacontext" 
			rowsperpage="20" 
			tabletype="bookmark"
			form="mainForm">
			
			<psdi:tablebody norowmsg="No bookmark records found."		enablefilter="false">
					<psdi:columndefinition description="Craft"  dataattribute="keyvalue"	sortable="true" width="10%"/>
					<psdi:columndefinition description="Description"  dataattribute="description" sortable="false"	width="68%"/>
					<psdi:columndefinition description="Date Bookmarked"  dataattribute="enterdate"  sortable="true"	width="16%"/>
			</psdi:tablebody>		          

		</psdi:table>
	</psdi:grid>
</psdi:grid> <!-- end Grid1-->
</form>


<!-- end jsp\app\craft\bookmarks.jsp. -->