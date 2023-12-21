 <!-- begin jsp\app\tstjp\tabbar.jsp. -->
<%--
*********************************************************************************************************
Name: tabbar.jsp

This is the tabbar for the job plan application of the power apps.
It is included in all the job plans forms.

author : adji
*********************************************************************************************************
--%>

	<psdi:tabgroup id="main" tabcount="3" type="form" >
			<psdi:tab
				tabid="search"
				text="Search"
				href="search.jsp" />

			<psdi:tab
				default="TRUE"
				tabid="main"
				text="Job Plan"
				href="main.jsp" />
<%--


			<psdi:tab
				tabid="assets"
				text="Work Assets"
				href="assets.jsp" />
--%>
			

			<psdi:tab
				tabid="linkdocs"
				text="Attached Documents"
				href="linkdocs.jsp" />
	</psdi:tabgroup>

<!-- end jsp\app\tstjp\tabbar.jsp. -->