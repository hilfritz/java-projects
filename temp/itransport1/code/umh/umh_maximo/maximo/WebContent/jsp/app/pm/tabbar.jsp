<!-- begin jsp\app\pm\tabbar.jsp. -->
<%--
*********************************************************************************************************
Name: tabbar.jsp

This is the tabbar for the pm power app.  It is included in all the pm pages.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>


		<psdi:tabgroup id="main" tabcount="7" type="form">
				<psdi:tab
					tabid="search"
					text="Search"
					href="search.jsp" />

				<psdi:tab
					tabid="main"
					text="PM"
					href="main.jsp" />

				<psdi:tab
					tabid="frequency"
					text="Frequency"
					href="frequency.jsp" />

				<psdi:tab
					tabid="jobplanseq"
					text="Job Plan Sequence"
					href="jobplanseq.jsp" />

				<psdi:tab
					tabid="pmhier"
					text="PM Hierarchy"
					href="pmhier.jsp" />

				<psdi:tab
					tabid="master"
					width="9%"
					text="Master PM"
					href="master.jsp" />

				<psdi:tab
					tabid="linkdocs"
					text="Attached Documents"
					href="linkdocs.jsp" />

		</psdi:tabgroup>



<!-- end jsp\app\pm\tabbar.jsp. -->