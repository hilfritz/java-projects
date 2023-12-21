<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>GLIDE Outstanding Detectors Quartery Report</title>
</head>


<%@ include file="webaddress.jsp"%>

<body>


<%
	String selInterval=request.getParameter("Interval");
	String comp = request.getParameter("Comp");
	
	String dbid = Key1;
	String desformat = REPORTdesformat;
	String mimetype = REPORTmimetype;
	String redstr = "";
	
	redstr = REPJSPweb;

	redstr = redstr.concat("glide37_zcha.jsp?");


	redstr = redstr.concat(dbid);

	redstr = redstr.concat("&p_interval=");
	redstr = redstr.concat(selInterval);

	redstr = redstr.concat("&p_com=");
	redstr = redstr.concat(comp);
	redstr = redstr.concat("&destype=cache");

	response.sendRedirect(redstr);

//	out.println(redstr);

%>

</body>

</html>
