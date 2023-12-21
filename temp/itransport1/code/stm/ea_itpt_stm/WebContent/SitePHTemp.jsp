<html>

<head>
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<title>Display GLIDE phase diagram</title>
</head>

<body leftmargin="20" bgcolor="#CCCCFF">
<%	
	String selSiteID = request.getParameter("SelSite");
		
	session.setAttribute("siteid", selSiteID);
	
	out.println("sel: " + session.getAttribute("siteid"));

	response.sendRedirect("ShowGLIDEJunc.html");
%>



</body>
</html>
