<!-- begin search.jsp. -->

<%-- 
***************************************************************************************************
Name: search.jsp

Container page for Find, Advanced, Stored Queries, Bookmarks and Results pages
		
***************************************************************************************************
--%> 

<%@ page buffer="128kb" autoFlush="false" errorPage="../../common/system/error.jsp" %>
<%@ include file="../../common/system/header.jsp" %>

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" /> 	

<head>
	<title>MAXIMO - TCS Administration Application - Search</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>

<br>

<table align="center" cellspacing="0" cellpadding="0" border="0" width="97%" >
	<tr>
		<td align="left">
			<psdi:tabgroup id="search" tabcount="5" type="table" param="tabletab" width="50%">
					<psdi:tab
						default="TRUE"
						tabid="qbe"
						width="5%"
						text="Find"
						href="search.jsp?tabletab=qbe"
						width="15%"/>

					<psdi:tab
						tabid="advanced"
						width="5%"
						text="Advanced"
						href="search.jsp?tabletab=advanced"
						width="15%"/>	

					<psdi:tab
						tabid="stored"
						width="5%"
						text="Saved Queries"
						href="search.jsp?tabletab=stored"
						width="25%"/>	

					<psdi:tab
						tabid="bookmarks"
						width="8%"
						text="Bookmarks"
						href="search.jsp?tabletab=bookmarks"
						width="20%"/>
						
					<psdi:tab
						tabid="results"
						width="5%"
						text="Results"
						href="search.jsp?tabletab=results"
						width="15%"/>

			</psdi:tabgroup>
		</td>
	</tr>
</table>

<psdi:tabbody tabgroup="search" tabid="qbe" include="qbe.jsp" />
<psdi:tabbody tabgroup="search" tabid="advanced" include="advanced.jsp" />
<psdi:tabbody tabgroup="search" tabid="stored" include="stored.jsp" />
<psdi:tabbody tabgroup="search" tabid="bookmarks" include="bookmarks.jsp" />
<psdi:tabbody tabgroup="search" tabid="results" include="showlist.jsp" />


<%@ include file="../../common/system/footer.jsp" %>	

<!-- begin search.jsp. -->