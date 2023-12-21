<!-- begin jsp\app\receipts\tabbar.jsp. -->
<%--
*********************************************************************************************************
Name: tabbar.jsp

This is the tabbar for the receipts power app.  It is included in all the receipts pages.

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
									text="Material Receipts"
									href="main.jsp" />

								<psdi:tab

									tabid="servreceipts"
									text="Service Receipts"
									href="servreceipts.jsp" />

								<psdi:tab
									tabid="linkdocs"
									text="Attached Documents"
									href="linkdocs.jsp" />
						</psdi:tabgroup>
<!-- end jsp\app\receipts\tabbar.jsp. -->