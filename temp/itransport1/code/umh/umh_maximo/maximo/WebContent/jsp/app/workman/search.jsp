<!-- begin jsp\app\workman\search.jsp. -->
<%--
*********************************************************************************************************
Name: search.jsp

This page is used to search for an assignment based on either the assignment's attributes or 
attributes of the Work Order that owns the assignment.  It is the main page of the Assignment 
Manager assignment tracking search.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="512kb" autoFlush="false" errorPage="../../common/system/error.jsp" %>

<%@ include file="../../common/system/header.jsp" %>

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<head>
	<title>MAXIMO - Assignment Manager - Search</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>


<%@ include file="../../common/system/navbar.jsp" %>

<%@ include file="tabbar.jsp" %>


<%-- ****
     Note that the Bookmark and Results tabs have been eliminated.  Bookmarks are simply not 
     used in this app.  The Results page was removed because the main page includes a table 
     of WMAssignments that is identical with what the Results table would look like.  Thus, 
     there was no need for both.
--%>

<psdi:tabgroup id="search" tabcount="3" type="table" param="tabletab" left="15">
		<psdi:tab
			tabid="qbe"
			text="Find"
			href="search.jsp?tabletab=qbe"
			default="true" />

		<psdi:tab
			tabid="advanced"
			text="Advanced"
			href="search.jsp?tabletab=advanced" />

		<psdi:tab
			tabid="stored"
			text="Saved Queries"
			href="search.jsp?tabletab=stored" />
</psdi:tabgroup>


<%-- ****
     Note that even though the Results tab has been eliminated, showlist.jsp is still 
     included below.  This is because when the user clicks the "Find" button on the 
     Find tab, the app "thinks" it's gone to the Results tab.  The result was that 
     it wasn't possible to return from the main page to the Search page because the 
     app tried to go to a tab that's no longer there.  The solution was to have a bit 
     of code in showlist.jsp that bounces the app to the main page; by having this 
     page exist, even though it's never displayed, the return also now works correctly.
--%>

<psdi:tabbody tabgroup="search" tabid="qbe" include="qbe.jsp" />
<psdi:tabbody tabgroup="search" tabid="advanced" include="advanced.jsp" />
<psdi:tabbody tabgroup="search" tabid="stored" include="stored.jsp" />

<psdi:tabbody tabgroup="search" tabid="results" include="showlist.jsp" />


<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\workman\search.jsp. -->