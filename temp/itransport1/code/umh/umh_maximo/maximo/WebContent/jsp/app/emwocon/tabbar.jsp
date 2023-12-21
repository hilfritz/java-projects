<!-- begin jsp\app\wotrack\tabbar.jsp. -->
<%-- 
*********************************************************************************************************
Name: tabbar.jsp
		
This is the tabbar for the work order tracking power app.  It is included in all the work order tracking pages.

Copyright 2003 MRO Software, Inc.
*********************************************************************************************************
--%>

<psdi:tabgroup id="main" tabcount="6" type="form" >
<%-- 
		<psdi:tab
			tabid="search"
			text="Search"
			href="search.jsp" />--%>
			
		<psdi:tab
			tabid="main"
			text="Work Order"
			href="main.jsp"  />
			
		<psdi:tab
			tabid="feedback"
			text="Contractor's Report"
			href="feedback.jsp"  />

			<psdi:tab
			tabid="telco"
			text="Telco"
			href="telco.jsp"  />

			<psdi:tab
			tabid="powergrid"
			text="Power Grid"
			href="powergrid.jsp"  />

			<psdi:tab
			tabid="others"
			text="Others"
			href="others.jsp"  />
			
		<psdi:tab
			tabid="linkdocs"
			text="Attached Documents"									
			href="linkdocs.jsp" />
		
</psdi:tabgroup>

<!-- end jsp\app\wotrack\tabbar.jsp. -->