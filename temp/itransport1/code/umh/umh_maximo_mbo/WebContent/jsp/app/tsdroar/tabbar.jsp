<!-- begin jsp\app\location\tabbar.jsp. -->
<%--
*********************************************************************************************************
Name: tabbar.jsp

This is the tabbar for the equipment power app.

Copyright 2000 MRO.com, Inc.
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
				text="Road Opening Restriction"
				href="main.jsp" />
				
			<psdi:tab
				tabid="loopsListing"
				text="Faulty Loops Listing"
				href="loopsListing.jsp" />

				
			<psdi:tab
				tabid="workingFile"
				text="Working File - Monthly Faulty Loops"
				href="workingFile.jsp" />
				
				
			<%--	
			
			
			<psdi:tab
				tabid="loops"
				text="Loop Details"
				href="loops.jsp" />
				
				
				

			
			<psdi:tab
				tabid="additional"
				text="Additional Information"
				href="additional.jsp" />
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
				href="specifications.jsp" />

			<psdi:tab
				tabid="linkdocs"
				text="Attached Documents"
				href="linkdocs.jsp" />
				
				
				
				
				
		<psdi:tab
			tabid="ste_discrepancy_listing"
			text="Discrepancy Listing"
			href="ste_discrepancy_listing.jsp" />
			
			
			--%>
			
			
	</psdi:tabgroup>

<!-- end jsp\app\location\tabbar.jsp. -->