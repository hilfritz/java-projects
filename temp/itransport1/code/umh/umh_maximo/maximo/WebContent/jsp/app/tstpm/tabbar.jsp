<!-- begin jsp\app\tstpm\tabbar.jsp. -->
<%--
*********************************************************************************************************
Name: tabbar.jsp

This is the tabbar for the pm power app.  It is included in all the pm pages.

author : adji
*********************************************************************************************************
--%>


		<psdi:tabgroup id="main" tabcount="4" type="form">
				<psdi:tab
					tabid="search"
					text="Search"
					href="search.jsp" />

				<psdi:tab
					tabid="main"
					text="PM"
					href="main.jsp" />

					
				<psdi:tab
					tabid="mainCoverage"
					text="PM Coverage"
					href="mainCoverage.jsp" />
					


<%--

				<psdi:tab
					tabid="jobplanseq"
					text="Job Plan Sequence"
					href="jobplanseq.jsp" />
					
				<psdi:tab
					tabid="frequency"
					text="Frequency"
					href="frequency.jsp" />
					
				<psdi:tab
					tabid="pmhier"
					text="PM Hierarchy"
					href="pmhier.jsp" />

				<psdi:tab
					tabid="master"
					width="9%"
					text="Master PM"
					href="master.jsp" />--%>


				<psdi:tab
					tabid="linkdocs"
					text="Attached Documents"
					href="linkdocs.jsp" />

		</psdi:tabgroup>



<!-- end jsp\app\tstpm\tabbar.jsp. -->