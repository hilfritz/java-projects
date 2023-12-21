<!-- begin jsp\app\tsteqpt\tabbar.jsp. -->
<%--
*********************************************************************************************************
Name: tabbar.jsp

This is the navbar for the equipment power app.  It is included in all the power app forms.

Copyright 2000 PSDI and MRO.com, Inc.
*********************************************************************************************************
--%>

<psdi:tabgroup id="main" tabcount="4" type="form" >
		<psdi:tab
			tabid="search"
			text="Search"
			href="search.jsp" />

		<psdi:tab
			tabid="main"
			text="Equipment"
			href="main.jsp" />
<%--
		<psdi:tab
			tabid="sparepartsform"
			text="Spare Parts"
			href="sparepartsform.jsp" />

		<psdi:tab
			tabid="measpoints"
			text="Measurement"
			href="measpoints.jsp" />

		<psdi:tab
			tabid="safepl"
			text="Safety"
			href="safepl.jsp" />

		<psdi:tab
			tabid="meters"
			text="Meters"
			href="meters.jsp" />--%>

		<psdi:tab
			tabid="specifications"
			text="Specifications"
			href="specifications.jsp" />

		<psdi:tab
			tabid="linkdocs"
			text="Attached Documents"
			href="linkdocs.jsp" />
</psdi:tabgroup>

<!-- end jsp\app\tsteqpt\tabbar.jsp. -->