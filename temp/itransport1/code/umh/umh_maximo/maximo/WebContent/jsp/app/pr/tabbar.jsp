 <!-- begin jsp\app\pr\tabbar.jsp. -->
<%--
*********************************************************************************************************
Name: tabbar.jsp

This is the tabbar for the Purchase Requisitions application of the power apps.
It is included in all the PR forms.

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
									text="PR"
									href="main.jsp" />

								<psdi:tab
									tabid="prlines"
									text="PR Lines"
									href="prlines.jsp" />

								<psdi:tab
									tabid="linkdocs"
									text="Attached Documents"
									href="linkdocs.jsp" />

						</psdi:tabgroup>

<!-- end jsp\app\jobplan\tabbar.jsp. -->