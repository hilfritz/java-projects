<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Test GLIDE Phase Diagram</title>
</head>

<body bgcolor="#CCCCFF">

<%
	String siteID;
	siteID = request.getParameter("SelSite");
	out.println("Site: " + siteID + "<br>");
%>

<!--
<jsp:useBean id="phcfgBean" scope="page" class="TrafManage.PhaseBean"/>
<jsp:setProperty name="phcfgBean" property="siteID" value="<%= siteID %>"/> 

<%
	phcfgBean.makeConnection();

	phcfgBean.takeDown();
%>
-->

</body>

</html>
