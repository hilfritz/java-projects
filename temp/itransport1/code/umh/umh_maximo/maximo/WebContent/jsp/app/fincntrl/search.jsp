<!-- begin jsp\app\fincntrl\search.jsp. -->
<%--
*********************************************************************************************************
Name: search.jsp

This page is used to search by example for a Project.

Copyright 2000-2002 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="512kb" autoFlush="false" errorPage="../../common/system/error.jsp" %>

<%@ include file="../../common/system/header.jsp" %>

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />


<head>
	<title>MAXIMO - Cost Management - Search</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<%@ include file="../../common/system/navbar.jsp" %>

<%@ include file="tabbar.jsp" %>

			<psdi:tabgroup id="search" tabcount="4" type="table" param="tabletab" left="15">
					<psdi:tab
						tabid="qbe"
						text="Find"
						href="search.jsp?tabletab=qbe"
						default="true"/>

					<psdi:tab
						tabid="advanced"
						text="Advanced"
						href="search.jsp?tabletab=advanced"/>

					<psdi:tab
						tabid="stored"
						text="Saved Queries"
						href="search.jsp?tabletab=stored"/>

					<psdi:tab
						tabid="results"
						text="Results"
						href="search.jsp?tabletab=results"/>

			</psdi:tabgroup>

<psdi:tabbody tabgroup="search" tabid="qbe" include="qbe.jsp" />
<psdi:tabbody tabgroup="search" tabid="advanced" include="advanced.jsp" />
<psdi:tabbody tabgroup="search" tabid="stored" include="stored.jsp" />
<psdi:tabbody tabgroup="search" tabid="results" include="showlist.jsp" />


<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\fincntrl\search.jsp. -->