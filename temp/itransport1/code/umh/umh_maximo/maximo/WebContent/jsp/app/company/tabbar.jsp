<!-- begin jsp\app\company\tabbar.jsp. -->
<%--
*********************************************************************************************************
Name: tabbar.jsp

This is the tabbar for the companies power app.  It is included in all the companies pages.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>


<psdi:tabgroup id="main" tabcount="6" type="form" >
	<psdi:tab
		tabid="search"
		text="Search"
		href="search.jsp" />

	<psdi:tab
		tabid="main"
		text="Company"
		href="main.jsp" />

	<psdi:tab
		tabid="addresses"
		text="Addresses"
		href="addresses.jsp" />

	<psdi:tab
		tabid="contacts"
		text="Contacts"
		href="contacts.jsp" />

	<psdi:tab
		tabid="branches"
		text="Branches"
		href="branches.jsp" />

	<psdi:tab
		tabid="linkdocs"
		text="Attached Documents"
		href="linkdocs.jsp" />
</psdi:tabgroup>

				
<!-- end jsp\app\company\tabbar.jsp. -->