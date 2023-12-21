<!-- begin jsp\app\taglocks\tabbar.jsp. -->
<%--
*********************************************************************************************************
Name: tabbar.jsp

This is the tabbar for the lock out / tag out application of the power apps.
It is included in all the lock out / tag out forms.

Copyright 2000 PSDI and MRO.com, Inc.
*********************************************************************************************************
--%>
<psdi:tabgroup id="main" tabcount="3" type="form" >
            <psdi:tab
                  tabid="search"
                  text="Search"
                  href="search.jsp" />

            <psdi:tab
                  tabid="main"
                  text="Lock Out / Tag Out"
                  href="main.jsp" />

            <psdi:tab
                  tabid="linkdocs"
                  text="Attached Documents"
                  href="linkdocs.jsp" />
</psdi:tabgroup>

<!-- end jsp\app\taglocks\tabbar.jsp. -->