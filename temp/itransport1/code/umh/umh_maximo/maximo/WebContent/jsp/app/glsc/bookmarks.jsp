<!-- begin jsp\app\glsc\bookmarks.jsp. -->
<%-- 
*********************************************************************************************************
Name: bookmarks.jsp
		
Favorite Records search for a service contract.  

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>


<%@ include file="../../common/system/header.jsp" %>
		
<form name="mainForm" method="post" action="search.jsp?tabletab=bookmarks"> 
	
<psdi:grid id="grid1"  vspacing="-19" left="17" height="450" border="true" >
	<psdi:grid id="grid2" vspacing="-3" >
		<psdi:table id="bookmarkitems" 
			mbosetid="bookmarks" 
			scope="sacontext" 
			rowsperpage="20" 
			tabletype="bookmark"
			form="mainForm"
			>
			
			<psdi:tablebody norowmsg="No bookmark records found." enablefilter="false">
				<psdi:columndefinition description="Contract"  dataattribute="keyvalue"	sortable="true"		width="10%"/>
				<psdi:columndefinition description="Description"  dataattribute="description"sortable="false"	width="68%"/>
				<psdi:columndefinition description="Date Bookmarked"  dataattribute="enterdate"	sortable="true"	width="16%"/>
			</psdi:tablebody>		            

		</psdi:table>

	</psdi:grid>
	
</psdi:grid> <!-- end Grid1-->

</form>

<!-- end jsp\app\glsc\bookmarks.jsp. -->