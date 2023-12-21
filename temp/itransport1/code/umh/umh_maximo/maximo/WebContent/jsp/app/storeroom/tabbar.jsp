<!-- begin jsp\app\storeroom\tabbar.jsp. -->
<%-- 
*********************************************************************************************************
Name: tabbar.jsp
		
This is the tabbar for the storeroom power app.  It is included in all the storeroom pages.

Copyright 2000 PSDI and MRO.com, Inc.
*********************************************************************************************************
--%>


<psdi:tabgroup id="main" tabcount="3" type="form" >
	<psdi:tab
		tabid="search"
		text="Search"
		href="search.jsp" />

	<psdi:tab
		tabid="main"
		text="Storeroom"
		href="main.jsp" />

	<psdi:tab
		tabid="itemsstor"
		text="Items"
		href="itemsstor.jsp" />

</psdi:tabgroup>

<!-- end jsp\app\storeroom\tabbar.jsp. -->