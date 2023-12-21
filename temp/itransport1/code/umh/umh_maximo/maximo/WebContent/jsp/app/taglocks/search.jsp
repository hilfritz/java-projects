<!-- begin jsp\app\taglocks\search.jsp. -->
<%--
*********************************************************************************************************
Name: search.jsp

This page is the navbar used for the search page.
*********************************************************************************************************
--%>
<%@ page buffer="512kb" autoFlush="false" errorPage="../../common/system/error.jsp"%>

<%@ include file="../../common/system/header.jsp" %>

<!-- Handlers go here -->
<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<head>
	<title>MAXIMO - Lock Out / Tag Out - Search</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>
<psdi:tabgroup id="search" tabcount="5" type="table" param="tabletab" left="15">
          <psdi:tab
                tabid="qbe"
                text="Find"
                href="search.jsp?tabletab=qbe"/>

          <psdi:tab
                tabid="advanced"
                text="Advanced"
                href="search.jsp?tabletab=advanced"/>

          <psdi:tab
                tabid="stored"
                text="Saved Queries"
                href="search.jsp?tabletab=stored"/>

          <psdi:tab
                tabid="bookmarks"
                text="Bookmarks"
                href="search.jsp?tabletab=bookmarks"/>

          <psdi:tab
                tabid="results"
                text="Results"
                href="search.jsp?tabletab=results"/>

</psdi:tabgroup>
<psdi:tabbody tabgroup="search" tabid="qbe" include="qbe.jsp" />
<psdi:tabbody tabgroup="search" tabid="advanced" include="advanced.jsp" />
<psdi:tabbody tabgroup="search" tabid="stored" include="stored.jsp" />
<psdi:tabbody tabgroup="search" tabid="bookmarks" include="bookmarks.jsp" />
<psdi:tabbody tabgroup="search" tabid="results" include="showlist.jsp" />

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\taglocks\search.jsp. -->