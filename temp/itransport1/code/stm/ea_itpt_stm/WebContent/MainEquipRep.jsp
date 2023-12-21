<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Maintenance Report For EMAS Equipment and Connection</title>
</head>

<body background="../../images/back.jpg" link="#800080" alink="#800080">

<%
	String selDate;
	
	selDate = request.getParameter("datebox1");
	out.println("Sel Date: " + selDate + "<br>");

	response.sendRedirect("http://10.66.19.12:8888/reports/rwservlet?report=tewg63_zcha.rdf&userid=SCOTT/tiger@tt0103&desformat=PDF&Date1="+ selDate + "&destype=cache");
%>

</body>

</html>
