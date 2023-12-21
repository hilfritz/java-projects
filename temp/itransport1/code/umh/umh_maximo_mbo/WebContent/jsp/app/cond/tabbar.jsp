<!-- begin jsp\app\cond\tabbar.jsp. -->
<%--
*********************************************************************************************************
Name: tabbar.jsp

This is the navbar for the condition monitoring power app.  It is included in all the power app forms.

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
				text="Condition Monitoring"
				href="main.jsp" />

			<psdi:tab
				tabid="linkdocs"
				text="Attached Documents"
				href="linkdocs.jsp" />
	</psdi:tabgroup>

<!-- end jsp\app\cond\tabbar.jsp. -->