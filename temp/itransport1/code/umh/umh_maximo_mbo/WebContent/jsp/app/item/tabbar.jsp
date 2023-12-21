<!-- begin jsp\app\item\tabbar.jsp. -->
<%--
*********************************************************************************************************
Name: tabbar.jsp

This is the tabbar for the item power app.  It is included in all the item pages.

Copyright 2000 PSDI and MRO.com, Inc.
*********************************************************************************************************
--%>

<psdi:tabgroup id="main" tabcount="7" type="form" >
		<psdi:tab
			tabid="search"
			text="Search"
			href="search.jsp" />

		<psdi:tab
			tabid="main"
			text="Item"
			href="main.jsp" />

		<psdi:tab
			tabid="storeroom"
			text="Storerooms"
			href="storeroom.jsp" />

		<psdi:tab
			tabid="vendors"
			text="Vendors"
			href="vendors.jsp" />

		<psdi:tab
			tabid="specification"
			text="Specifications"
			href="specification.jsp" />

		<psdi:tab
			tabid="ias"
			text="Item Assembly Structure"
			href="ias.jsp" />

		<psdi:tab
			tabid="linkdocs"
			text="Attached Documents"
			href="linkdocs.jsp" />
</psdi:tabgroup>

<!-- end jsp\app\item\tabbar.jsp. -->