<!-- begin jsp\app\po\tabbar.jsp. -->
<%--
*********************************************************************************************************
Name: tabbar.jsp

This is the tabbar for the purchase order power app.  It is included in all the purchase order pages.

Copyright 2000-2003 MRO Software, Inc.
*********************************************************************************************************
--%>

						<psdi:tabgroup id="main" tabcount="4" type="form" >
								<psdi:tab
									tabid="search"
									text="Search"
									href="search.jsp" />

								<psdi:tab
									tabid="main"
									text="PO"
									href="main.jsp" />

								<psdi:tab
									tabid="polines"
									text="PO Lines"
									href="polines.jsp" />

								<psdi:tab
									tabid="linkdocs"
									text="Attached Documents"
									href="linkdocs.jsp" />
						</psdi:tabgroup>
<!-- end jsp\app\po\tabbar.jsp. -->