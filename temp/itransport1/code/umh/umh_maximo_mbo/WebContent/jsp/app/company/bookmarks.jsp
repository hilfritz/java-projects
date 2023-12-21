<!-- begin jsp\app\company\bookmarks.jsp. -->
<%-- 
*********************************************************************************************************
Name: bookmarks.jsp
		
Favorite Records search for a company.  

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>

		
<form name="mainForm" method="post" action="search.jsp?tabletab=bookmarks"> 

<psdi:grid id="grid1" border="true" height="450" vspacing="-19" left="17">
	
	<psdi:grid id="grid2" vspacing="-3" left="0">
		
		<psdi:table id="bookmarkitems" 
			mbosetid="bookmarks" 
			scope="sacontext" 
			form="mainForm"
			rowsperpage="20" 
			tabletype="bookmark">
			
			
			<psdi:tablebody norowmsg="No bookmark records found." enablefilter="false">
				<psdi:columndefinition description="Company"  dataattribute="keyvalue"	sortable="true"		width="10%"/>
				<psdi:columndefinition description="Description"  dataattribute="description" sortable="false"	width="68%"/>
				<psdi:columndefinition description="Date Bookmarked"  dataattribute="enterdate"	sortable="true"	width="16%"/>
			</psdi:tablebody>		            

		</psdi:table>

	</psdi:grid> <!-- end Grid2-->

</psdi:grid> <!-- end Grid1-->

</form>
<!-- end jsp\app\company\bookmarks.jsp. -->