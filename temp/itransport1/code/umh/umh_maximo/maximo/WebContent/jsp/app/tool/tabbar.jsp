<!-- begin jsp\app\tool\tabbar.jsp. -->
<%--
*********************************************************************************************************
Name: tabbar.jsp
Author: IB

This is the tabbar for the tools power app.  It is included in all the tools pages.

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
		text="Tool"
		href="main.jsp" />

	<psdi:tab
		tabid="linkdocs"
		text="Attached Documents"
		href="linkdocs.jsp" />

</psdi:tabgroup>


<!-- end jsp\app\tool\tabbar.jsp. -->