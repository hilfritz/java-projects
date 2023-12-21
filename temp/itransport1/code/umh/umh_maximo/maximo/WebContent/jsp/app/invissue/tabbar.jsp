<!-- begin jsp\app\invissue\tabbar.jsp. -->
<%--
*********************************************************************************************************
Name: tabbar.jsp

This is the navbar for the invissue power app.  It is included in all the power app forms.

Copyright 2000 PSDI and MRO.com, Inc.
*********************************************************************************************************
--%>

<psdi:tabgroup id="main" tabcount="4" type="form" >
		<psdi:tab
			tabid="search"
			width="6%"
			text="Search"
			href="search.jsp" />

		<psdi:tab
			tabid="main"
			width="5%"
			text="Issue"
			href="main.jsp" />

		<psdi:tab
			tabid="transferout"
			width="8%"
			text="Transfer Out"
			href="transferout.jsp" />

		<psdi:tab
			tabid="transferin"
			width="8%"
			text="Transfer In"
			href="transferin.jsp" />
</psdi:tabgroup>


<!-- end jsp\app\invissue\tabbar.jsp. -->