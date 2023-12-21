<!-- begin jsp\app\tstsc\tabbar.jsp. -->
<%--
*********************************************************************************************************
Name: tabbar.jsp

This is the tabbar for the service contracts power app.

author : adji
*********************************************************************************************************
--%>

<psdi:tabgroup id="main" tabcount="4" type="form" >
	<psdi:tab
		tabid="search"
		text="Search"
		href="search.jsp" />

	<psdi:tab
		tabid="main"
		text="Service Contract"
		href="main.jsp" />

	<psdi:tab
		tabid="mainCoverage"
		text="Service Coverage"
		href="mainCoverage.jsp" />


	<psdi:tab
		tabid="linkdocs"
		text="Attached Documents"
		href="linkdocs.jsp" />

</psdi:tabgroup>

<!-- end jsp\app\tstsc\tabbar.jsp. -->