<!-- begin jsp\app\invoice\bookmarks.jsp. -->
<%-- 
*********************************************************************************************************
Name: bookmarks.jsp
		
Favorite Records search for a invoice.  Part of the invoice search screens.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>


<form name="mainForm" action="post" action="search.jsp?tabletab=bookmarks"> 

<psdi:grid id="grid1" left="17" vspacing="-19" border="true" height="450" >
	<psdi:grid id="grid2"  left="0" vspacing="-3">

		<psdi:table id="bookmarkitems" 
			mbosetid="bookmarks" 
			rowsperpage="15" 
			tabletype="bookmark"
			width="960">

				<psdi:tablebody norowmsg="No Bookmark Records Found."> 	
						<psdi:columndefinition description="Invoice"  			dataattribute ="keyvalue"		sortable="true"		width="10%"/>
						<psdi:columndefinition description="Description"  		dataattribute ="description" 	sortable="false"	width="68%"/>
						<psdi:columndefinition description="Date Bookmarked"  	dataattribute ="enterdate"		sortable="true"		width="16%"/>
				</psdi:tablebody>
		</psdi:table> 				
	</psdi:grid>			
</psdi:grid> <!-- end Grid1-->

</form>


<!-- end jsp\app\invoice\bookmarks.jsp. -->