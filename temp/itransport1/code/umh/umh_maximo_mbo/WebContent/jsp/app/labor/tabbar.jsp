<!-- begin jsp\app\labor\tabbar.jsp. -->
<%--
*********************************************************************************************************
Name: tabbar.jsp
Author: IB

This is the tabbar for the labor power app.  It is included in all the labor pages.

Copyright 2000 PSDI and MRO.com, Inc.
*********************************************************************************************************
--%>


<psdi:tabgroup id="main" tabcount="3" type="form" >
	<psdi:tab
		tabid="search"
		text="Search"
		href="search.jsp" />

	<psdi:tab
		default="TRUE"
		tabid="main"
		text="Labor"
		href="main.jsp" />

	<psdi:tab
		tabid="linkdocs"
		text="Attached Documents"
		href="linkdocs.jsp" />

</psdi:tabgroup>

<!-- end jsp\app\labor\tabbar.jsp. -->