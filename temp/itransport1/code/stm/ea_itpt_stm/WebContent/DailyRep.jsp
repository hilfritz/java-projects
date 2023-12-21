<html>
<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>GLIDE Daily Report</title>
<%@ include file="webaddress.jsp"%>

</head>

<body>

<%
	String selDate = request.getParameter("SelDate");
	String selDisplay = request.getParameter("DisplayType");
	
	//String dbid = DBuserid;
	String dbid = Key1;
	String desformat = REPORTdesformat;
	String redstr = "";
	
	redstr = REPORTweb;
	//redstr = redstr.concat("?report=glide31_zcha.rdf&userid=");
	//redstr = redstr.concat(dbid);
	
	redstr = redstr.concat("?");
	redstr = redstr.concat(dbid);
	redstr = redstr.concat("&report=glide31_zcha.rdf");
	redstr = redstr.concat("&Date1=");
	redstr = redstr.concat(selDate);
	redstr = redstr.concat("&destype=cache");
	
	if(selDisplay.equals("CSV"))
		redstr = redstr.concat("&desformat=delimiteddata");
	else{
		redstr = redstr.concat("&desformat=");
		redstr = redstr.concat(selDisplay);
	}
	
	//redstr = redstr.concat("&desformat=");
	//redstr = redstr.concat(displaytype);
				
	response.sendRedirect(redstr);	
	//out.println("url: " + redstr + "<br>");

	//response.sendRedirect(REPORTweb + "?report=glide31_zcha.rdf&userid=dbo/jurong@ithisdb&desformat=PDF&Date1="+ selDate + "&destype=cache");
	//response.sendRedirect("http://10.66.8.168:8888/reports/rwservlet?report=http://10.66.8.168:8888:8888/examples/Tools/reports/glide31_zcha.rdf&userid=SCOTT/tiger@tt0103&desformat=PDF&Date1="+ selDate + "&destype=cache");
%>

</body>

</html>
