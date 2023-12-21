<!-- begin jsp\app\routes\tabbar.jsp. -->
<%--
*********************************************************************************************************
Name: tabbar.jsp
Author: IB

This is the tabbar for the routes power app.  It is included in all the routes pages.

Copyright 2000 PSDI and MRO.com, Inc.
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
                  text="Route"
                  href="main.jsp" />

            <psdi:tab
                  tabid="linkdocs"
                  text="Attached Documents"
                  href="linkdocs.jsp" />
</psdi:tabgroup>

<!-- end jsp\app\routes\tabbar.jsp. -->