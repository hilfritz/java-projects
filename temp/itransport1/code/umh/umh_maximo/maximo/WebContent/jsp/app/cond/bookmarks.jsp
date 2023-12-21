<!-- begin jsp\app\cond\bookmarks.jsp. -->
<%-- 
*********************************************************************************************************
Name: bookmarks.jsp
		
Favorite Records search for a measurement. 

Copyright 2000 MRO.com, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm" method="post" action="search.jsp?tabletab=bookmarks"> 

<psdi:grid id="grid1"  vspacing="-19" border="true"		left="17"	height="450"	>
	<psdi:grid id="grid2"  left="0" vspacing="-3">
	
		<psdi:table id="bookmarkitems" 
			mbosetid="bookmarks" 
			rowsperpage="20"
			form="mainForm"
			tabletype="bookmark">
			<psdi:tablebody norowmsg="No bookmark records found."		enablefilter="false">
						<psdi:columndefinition description="Point" 			dataattribute="keyvalue"	width="10%"/>
						<psdi:columndefinition description="Description"  		dataattribute="description" sortable="false"	width="68%"/>
						<psdi:columndefinition description="Date Bookmarked"  	dataattribute="enterdate"	width="16%"/>
			</psdi:tablebody>
		
		</psdi:table>
	</psdi:grid>
</psdi:grid> <!-- end Grid1-->
</form>

<!-- end jsp\app\cond\bookmarks.jsp. -->