<!-- begin jsp\app\tstloc\tabbar.jsp. -->
<%--
*********************************************************************************************************
Name: tabbar.jsp

This is the tabbar for the equipment power app.

Copyright 2000 MRO.com, Inc.
*********************************************************************************************************
--%>

	<psdi:tabgroup id="main" tabcount="11" type="form" >
			<psdi:tab
				tabid="search"
				text="Search"
				href="search.jsp" />

			<psdi:tab
				default="TRUE"
				tabid="main"
				text="Traffic Signal"
				href="main.jsp" />
				

				
			<psdi:tab
				tabid="controller"
				text="Controller"
				href="controller.jsp" />
				
			
			<psdi:tab
				tabid="poles"
				text="Pole"
				href="poles.jsp" />
				
				
				
			<psdi:tab
				tabid="aspect"
				text="Aspect"
				href="aspect.jsp" />
				
				
				
			<psdi:tab
				tabid="led"
				text="LED"
				href="led.jsp" />
				
				
				
			<psdi:tab
				tabid="features"
				text="Add. Features"
				href="features.jsp" />
				
			<%--	
			<psdi:tab
				tabid="resident"
				text="Equipment"
				href="resident.jsp" />

			<psdi:tab
				tabid="history"
				text="History"
				href="history.jsp" />

			<psdi:tab
				tabid="safepl"
				text="Safety"
				href="safepl.jsp" />

			<psdi:tab
				tabid="specifications"
				text="Specifications"
				href="specifications.jsp" />--%>
				
				
			<psdi:tab
				tabid="assetcost"
				text="Asset Cost"
				href="assetcost.jsp" />
				
				
				
				
				
				
				
				
			<psdi:tab
				tabid="modification"
				text="Modification"
				href="modification.jsp" />
				
				
				
			<psdi:tab
				tabid="linkdocs"
				text="Attached Documents"
				href="linkdocs.jsp" />
				
				
				
		<psdi:tab
			tabid="ste_discrepancy_listing"
			text="Discrepancy Listing"
			href="ste_discrepancy_listing.jsp" />
	
			
			
			
	</psdi:tabgroup>
	

	
	

<!-- end jsp\app\tstloc\tabbar.jsp.

	<select name="mytab">
		<option value="features.jsp">Features</value>
		<option value="modification.jsp">Modification</value>
		<option value="ste_discrepancy_listing.jsp">Discrepancy Listing</value>
		
	</select>
 -->