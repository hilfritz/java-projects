<!-- begin jsp\app\safeplan\tabbar.jsp. -->
<%--
*********************************************************************************************************
Name: tabbar.jsp

This is the tabbar for the safety plans tracking power app.

Copyright 2000 PSDI and MRO.com, Inc.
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
                  text="Safety Plan"
                  href="main.jsp" />

            <psdi:tab
                  tabid="hazprec"
                  text="Hazards and Precautions"
                  href="hazprec.jsp" />

            <psdi:tab
                  tabid="hazmaterial"
                  text="Hazardous Materials"
                  href="hazmaterial.jsp" />

            <psdi:tab
                  tabid="tagouts"
                  text="Tag Outs"
                  href="tagouts.jsp" />

            <psdi:tab
                  tabid="linkdocs"
                  text="Attached Documents"
                  href="linkdocs.jsp" />
</psdi:tabgroup>
<!-- end jsp\app\safeplan\tabbar.jsp. -->