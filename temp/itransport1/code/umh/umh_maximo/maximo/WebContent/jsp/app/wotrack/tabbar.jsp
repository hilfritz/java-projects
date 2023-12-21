<!-- begin jsp\app\wotrack\tabbar.jsp. -->
<%-- 
*********************************************************************************************************
Name: tabbar.jsp
		
This is the tabbar for the work order tracking power app.  It is included in all the work order tracking pages.

Copyright 2003 MRO Software, Inc.
*********************************************************************************************************
--%>

<psdi:tabgroup id="main" tabcount="8" type="form" >
		<psdi:tab
			tabid="search"
			text="Search"
			href="search.jsp" />
			
		<psdi:tab
			tabid="main"
			text="Work Order"
			href="main.jsp" />
			
		<psdi:tab
			tabid="plans"
			text="Plans"
			href="plans.jsp" />

		<psdi:tab
			tabid="assignments"
			text="Assignments"
			href="assignments.jsp" />
			
		<psdi:tab
			tabid="actuals"
			text="Actuals"
			href="actuals.jsp" />
		
		<psdi:tab
			tabid="safepl"
			text="Safety Plan"
			href="safepl.jsp" />
			
		<psdi:tab
			tabid="failrep"
			text="Failure Reporting"
			href="failrep.jsp" />
			
		<psdi:tab
			tabid="linkdocs"
			text="Attached Documents"									
			href="linkdocs.jsp" />
		
</psdi:tabgroup>

<!-- end jsp\app\wotrack\tabbar.jsp. -->