<!-- begin jsp\app\inventor\tabbar.jsp. -->
<%--
*********************************************************************************************************
Name: tabbar.jsp

This is the navbar for the inventory power app.  It is included in all the power app forms.

Copyright 2000 PSDI and MRO.com, Inc.
*********************************************************************************************************
--%>

<psdi:tabgroup id="main" tabcount="6" type="form" >
		<psdi:tab
			tabid="search"
			text="Search"
			href="search.jsp" />

		<psdi:tab
			tabid="main"
			text="Inventory"
			href="main.jsp" />

		<psdi:tab
			tabid="reorder"
			text="Reorder Details"
			href="reorder.jsp" />

		<psdi:tab
			tabid="rotateeq"
			text="Rotating Equipment"
			href="rotateeq.jsp" />

		<psdi:tab
			tabid="whereused"
			text="Where Used"
			href="whereused.jsp" />

		<psdi:tab
			tabid="linkdocs"
			text="Attached Documents"
			href="linkdocs.jsp" />
</psdi:tabgroup>


<!-- end jsp\app\inventor\tabbar.jsp. -->