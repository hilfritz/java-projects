<!-- begin jsp\app\labrep\search.jsp. -->
<%--
*********************************************************************************************************
Name: search.jsp

This page is used to search by example for laborrep.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="512kb" autoFlush="false" errorPage="../../common/system/error.jsp" %>

<%@ include file="../../common/system/header.jsp" %>

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />


<head>
	<title>MAXIMO - Labor Reporting - Search</title>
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

<!-- end jsp\app\labrep\search.jsp. -->