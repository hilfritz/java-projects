 <!-- begin jsp\app\buyer\tabbar.jsp. -->
<%-- 
*********************************************************************************************************
Name: tabbar.jsp
		
This is the tabbar for the MAXIMO Buyer self service application.  
It is included in all of the main buyer forms.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>
						<psdi:tabgroup id="maingroup" tabcount="4" type="form" >
						
								<psdi:tab
									default="TRUE"
									tabid="search"
									text="Requisitions"
									href="search.jsp" />
									
								<psdi:tab
									tabid="main"
									text="Create Requisition"
									href="main.jsp" />

								<psdi:tab 
									tabid="receipt"
									text="Receiving"
									href="receipt.jsp" />
								
								<psdi:tab 
									tabid="defaults"
									text="Defaults"
									href="defaults.jsp" />
						</psdi:tabgroup>


<!-- end jsp\app\buyer\tabbar.jsp. -->