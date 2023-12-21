<HTML>
<HEAD>
<META HTTP-EQUIV="PRAGMA" CONTENT="NO-CACHE">
<title>Show GIS Junction Page</title>
<base target="main">
</HEAD>
<%@ include file="webaddress.jsp"%>
<BODY bgcolor="#000080" text="#00FFFF" link="#FFFFFF" vlink="#FFFFFF" marginwidth = "10" marginheight = "0" alink="#FFFFFF">

<% 
	String selSiteID;
	
	selSiteID = (String)session.getAttribute("siteid");
	
	//response.sendRedirect("http://10.66.18.201/arcims/website/IMSTestHTML/jsp/gotoSite.jsp?siteId=" + selSiteID);
	//http://zhouliang.tt0103.cet/101
	//response.sendRedirect("http://zhouliang.tt0103.cet/arcims/website/STMMap/jsp/gotoSite.jsp?siteId=" + selSiteID);
	response.sendRedirect(STMGISweb + "gotoSite.jsp?siteId=" + selSiteID);
	
%>


</BODY>
</HTML>




