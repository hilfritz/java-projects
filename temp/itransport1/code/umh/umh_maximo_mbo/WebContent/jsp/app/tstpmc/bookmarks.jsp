<!-- begin bookmarks.jsp. -->

<%-- 
*********************************************************************************************************
Name: bookmarks.jsp
		
Favorite Records Search

Copyright 2000 PSDI and MRO.com, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler"/> 
		
<form name="mainForm" method="post" action="search.jsp?tabletab=bookmarks"> 

	<psdi:grid id="grid1" left="16" vspacing="-20" border="true" height="450" >
		<psdi:grid id="grid2" vspacing="10" >
			<psdi:table		id="bookmarkitems" 
							mbosetid="bookmarks" 
							rowsperpage="15" 
							tabletype="bookmark"
							width="970">
				
				<psdi:tablebody norowmsg="No Data Found">
					<psdi:columndefinition  description="Contractor"  sortfield="keyvalue" dataattribute="keyvalue"		width="10%"/>
					<psdi:columndefinition  description="Description"  sortfield="keyvalue" dataattribute="description" sortable="false"	width="68%"/>
					<psdi:columndefinition  description="Date Bookmarked"  sortfield="keyvalue" dataattribute="enterdate"	width="16%"/>	
				</psdi:tablebody>

			</psdi:table>
		</psdi:grid>
	</psdi:grid>
</form>

<!-- end bookmarks.jsp. -->