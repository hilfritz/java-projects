 <!-- begin jsp\app\rfq\tabbar.jsp. -->
<%--
*********************************************************************************************************
Name: tabbar.jsp

This is the tabbar for the rfq application of the power apps.
It is included in all the rfq forms.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>
						<psdi:tabgroup id="main" tabcount="6" type="form" >
								<psdi:tab
									tabid="search"
									text="Search"
									href="search.jsp" />

								<psdi:tab
									default="TRUE"
									tabid="main"
									text="RFQ"
									href="main.jsp"/>

								<psdi:tab
									tabid="rfqlines"
									text="RFQ Lines"
									href="rfqlines.jsp"/>

								<psdi:tab
									tabid="vendors"
									text="Vendors"
									href="vendors.jsp" />

									<psdi:tab
									tabid="quotations"
									text="Quotations"
									href="quotations.jsp" />

								<psdi:tab
									tabid="linkdocs"
									text="Attached Documents"
									href="linkdocs.jsp" />
						</psdi:tabgroup>

<!-- end jsp\app\rfq\tabbar.jsp. -->