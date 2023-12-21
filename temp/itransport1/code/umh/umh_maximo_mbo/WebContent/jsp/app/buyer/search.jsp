<!-- begin jsp\app\buyer\main.jsp -->

<%--
*********************************************************************************************************
Name: main.jsp

This page displays requisitions and allows users to search for requisitions in Buyer.  It shows two
tabs, one containing open, draft and template requisitions, and one containing a page to search for
requisitions.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.buyer.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.* , psdi.jsp.app.inbox.* "%>

<%@ include file="../../common/system/header.jsp" %>

<%@ include file="getbeans.jsp" %>

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<%@ include file="../../common/system/ssnavbar.jsp" %>
<%@ include file="tabbar.jsp" %>


<html>

<head>
<title>MAXIMO - Desktop Requisitions - Requisitions</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>


<body>
<psdi:grid id="help_grid" border="true" left="15" vspacing="10" >
	<table class="help">
		<tr>
			<td class="helpspace">&nbsp;</td>
   	 		<td class="help"><IMG border="0" SRC="../../images/icon_details.gif">&nbsp;
					Use Desktop Requisitions to create and maintain your requisitions.
				<ul>
					<li>The <b>Requisitions</b> tab lists your open, draft, and template requisitions.  The Search Requisitions tab lets you search for other requisitions.</li>
					<li>To create a new requisition, click the <a href="main.jsp" ><b>Create Requisition</b></a> tab.  On this tab MAXIMO guides you through the steps of creating a new requisition.</li>
					<li>To receive items and services, click the <a href="receipt.jsp" ><b>Receiving</b></a> tab.</li>
					<li>When creating a requisition, MAXIMO uses several user defaults.  Click the <a href="defaults.jsp" ><b>Defaults</b></a> tab to modify your defaults. </li>
				</ul>
			</td>
		</tr>
	</table>
	
</psdi:grid>
	<table align="center" cellspacing="0" cellpadding="0" border="0" width="97%" style="position:relative;top=15">
		<tr>
			<td align="left">

				<psdi:tabgroup id="yourreqs" tabcount="4" type="table" param="tabletab" width="600">

					<psdi:tab
						width="150"
						default="true"
						tabid="qbe"
						text="Open Requisitions"
						href="search.jsp?tabletab=qbe" />

					<psdi:tab
						width="150"
						tabid="draftreqs"
						text="Draft Requisitions"
						href="search.jsp?tabletab=draftreqs" />

					<psdi:tab
						width="170"
						tabid="favreqs"
						text="Template Requisitions"
						href="search.jsp?tabletab=favreqs" />

					<psdi:tab
						width="150"
						tabid="search"
						text="Search Requisitions"
						href="search.jsp?tabletab=search" />

				</psdi:tabgroup>

			</td>
		</tr>
	</table>

	<psdi:tabbody tabgroup="yourreqs" tabid="qbe" 		include="openreqs.jsp" />
	<psdi:tabbody tabgroup="yourreqs" tabid="draftreqs" include="draftreqs.jsp" />
	<psdi:tabbody tabgroup="yourreqs" tabid="favreqs" 	include="favreqs.jsp" />
	<psdi:tabbody tabgroup="yourreqs" tabid="search" 	include="searchreqs.jsp"/>


</body>

</html>


<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\buyer\main.jsp -->