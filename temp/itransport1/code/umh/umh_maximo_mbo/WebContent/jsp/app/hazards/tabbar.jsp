<!-- begin jsp\app\hazards\tabbar.jsp. -->
<%--
*********************************************************************************************************
Name: tabbar.jsp

This is the tabbar for the safety hazards  power app.

Copyright 2000 PSDI and MRO.com, Inc.
*********************************************************************************************************
--%>
<psdi:tabgroup id="main" tabcount="5" type="form" >
            <psdi:tab
                  tabid="search"
                  text="Search"
                  href="search.jsp" />

            <psdi:tab
                  tabid="main"
                  text="Hazards"
                  href="main.jsp" />

            <psdi:tab
                  tabid="precautions"
                  text="Precautions"
                  href="precautions.jsp" />

            <psdi:tab
                  tabid="tagouts"
                  text="Tag Outs"
                  href="tagouts.jsp" />

            <psdi:tab
                  tabid="linkdocs"
                  text="Attached Documents"
                  href="linkdocs.jsp" />
</psdi:tabgroup>
<!-- end jsp\app\hazards\tabbar.jsp. -->