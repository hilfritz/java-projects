<!-- begin jsp\app\pr\bookmarks.jsp. -->
<%-- 
*********************************************************************************************************
Name: bookmarks.jsp
		
Favorite Records search for a Purchase Requisitions.  Part of the Purchase Requisitions search screens.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>


<form name="mainForm" action="post" action="search.jsp?tabletab=bookmarks"> 

<psdi:grid id="grid1" vspacing="-19" border="true" left="17" height="450" form="mainForm">
	<psdi:grid id="grid2" vspacing="-3" form="mainForm">
	
	<psdi:table id="bookmarkitems" 
		mbosetid="bookmarks" 
		rowsperpage="20" 
		tabletype="bookmark"
		form="mainForm"
		width="962">

			<psdi:tablebody norowmsg="No bookmark records found." enablefilter="false"> 	
						<psdi:columndefinition description="PR"  				dataattribute ="keyvalue"		sortable="true"	width="10%"/>
						<psdi:columndefinition description="Description"  		dataattribute ="description" 	sortable="false"	width="68%"/>
						<psdi:columndefinition description="Date Bookmarked"  	dataattribute ="enterdate"		sortable="true"		width="16%"/>
			</psdi:tablebody>
	</psdi:table> 				
					
	</psdi:grid> <!-- end Grid2-->
</psdi:grid> <!-- end Grid1-->
</form>
<!-- end jsp\app\pr\bookmarks.jsp. -->