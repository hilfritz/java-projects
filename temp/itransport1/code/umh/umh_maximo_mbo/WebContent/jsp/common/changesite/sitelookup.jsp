<!-- begin jsp\common\lookup\site.jsp-->
<%--
*************************************************************************************
Name:	siteLookup.jsp

Display a list of all sites available to the user.  When site is selected the user 
will be logged into it.

Copyright 2000 MRO Software, Inc.
*************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../common/system/error.jsp" 
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.*, psdi.util.*, psdi.security.*  " %>


<%@ include file="../../common/system/header.jsp" %>


<psdi:usembosetbean scope="sacontext" id="userSites" mboname="siteuser" classname="psdi.jsp.beans.MboSetBean"/>

<psdi:handlerequest classname="psdi.jsp.common.changesite.SiteChangeHandler" />

<%  
	MXSession mxs = (MXSession)session.getAttribute("MXSession");
	UserInfo userInfo = mxs.getUserInfo();
%>

<html>
<head>
	<!-- import the style sheet -->
	<link rel=stylesheet type="text/css" href="../../css/power.css">
	<title>MAXIMO - Select Site</title>
</head>

<body>

<psdi:dialogtitle title="Select Site" /> 

<%@ include file="../system/menubar.jsp" %>
<br>
<%@ include file="../../common/lookup/searchbar.jsp" %>

<form name="siteLookupForm" method="get">

<psdi:table id="sitelookuptbl"
  		mbosetid="userSites"
		tabletype="data"
		scope="sacontext" 
		rowsperpage="20"
		form="siteLookupForm"
		vspacing="-10">

	<psdi:tablebody norowmsg="No sites found."	enablefilter="open">
		<psdi:columndefinition columntype="link" href="sitelookup.jsp" description="" parameters="actions,newsite" returnvalues="{switchsite},siteid" image="../../images/lookup_select.gif" width="100" sortable="false" imagealttextkey="changeToSite" />				
		<psdi:columndefinition description="Site" dataattribute="siteid" width="20%"/>
		<psdi:columndefinition description="Description" dataattribute="site.description" width="80%"  showfilterfield="true" sortable="false"	/>
	</psdi:tablebody>

	<psdi:grid id="Tblbuttons" buttons="1">
		<psdi:button text="Cancel" name="cancel"/> 
	</psdi:grid>	

</psdi:table>

</form>

</body>
</html>
<%@ include file="../system/footer.jsp" %>
<!-- end jsp\common\lookup\site.jsp-->