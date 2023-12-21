<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>BOFY Report</title>
</head>

<%@ include file="webaddress.jsp"%>

<body>

<%
	String selDate = request.getParameter("SelDate");
	
	//String dbid = DBuserid;
	String dbid = Key1;
	String desformat = REPORTdesformat;
	String mimetype = REPORTmimetype;
	String redstr = "";
	
	redstr = REPJSPweb;
	//redstr = redstr.concat("glide32_zcha.jsp?userid=");
	//redstr = redstr.concat(dbid);
	
	redstr = redstr.concat("glide32_zcha.jsp?");
	redstr = redstr.concat(dbid);
	
	redstr = redstr.concat("&p_selecteddate=");
	redstr = redstr.concat(selDate);
	redstr = redstr.concat("&destype=cache");
	//redstr = redstr.concat("&destype=file");
	//redstr = redstr.concat("&desformat=");
	//redstr = redstr.concat(desformat);
	//redstr = redstr.concat("delimiteddata&desname=glide32.csv");
	
	//redstr = redstr.concat("&mimetype=");
	//redstr = redstr.concat(mimetype);
	//redstr = redstr.concat("&delimited_hdr=no");
			
	response.sendRedirect(redstr);
	//out.println("url: " + redstr + "<br>");
		
	//out.println(redstr);
	
	//response.sendRedirect("http://136.10.1.162/reports/glide32_zcha.jsp?userid=dbo/jurong@ithisdb&p_selectedmonth=200310&destype=cache");

	//response.sendRedirect(REPORTweb + "?report=glide32_zcha.jsp&userid=dbo/jurong@ithisdb&p_selecteddate="+ selDate + "&destype=cache&desformat=delimiteddata");
	

	
%>

</body>

</html>
