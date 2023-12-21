 <!-- begin jsp\app\invoice\tabbar.jsp. -->
<%--
*********************************************************************************************************
Name: tabbar.jsp

This is the tabbar for the invoice application of the power apps.
It is included in all the invoice forms.

Copyright 2000-2003 MRO Software, Inc.
*********************************************************************************************************
--%>

						<psdi:tabgroup id="main" tabcount="4" type="form" >
								<psdi:tab
									tabid="search"
									text="Search"
									href="search.jsp" />

								<psdi:tab
									default="TRUE"
									tabid="main"
									text="Invoice"
									href="main.jsp" />

								<psdi:tab
									tabid="invlines"
									text="Invoice Lines"
									href="invlines.jsp" />

								<psdi:tab
									tabid="linkdocs"
									text="Attached Documents"
									href="linkdocs.jsp" />
						</psdi:tabgroup>

<!-- end jsp\app\invoice\tabbar.jsp. -->