<html>

<head>
<%@ include file="webaddress.jsp"%>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Accident Along Expressway Report </title>
</head>
<body>

<%
	String selYear = request.getParameter("SelYear");
	String selMonth = request.getParameter("SelMonth");
	String selDisplay = request.getParameter("DisplayType");
	
	//String dbid = DBuserid;			// "dbo/jurong@ithisdb"
	String dbid = Key1;			// userid=dbo/jurong@ithisdb
	String desformat = REPORTdesformat;	// "delimiteddata"
	String mimetype = REPORTmimetype;	// "application/vnd-excel"
	String redstr = "";
	
	redstr = REPORTweb;
	//redstr = redstr.concat("?report=emas213_zcha.rdf&userid=");
	//redstr = redstr.concat("?report=emas213_zcha.rdf&");
	//redstr = redstr.concat(dbid);
	
	redstr = redstr.concat("?");
	redstr = redstr.concat(dbid);
	redstr = redstr.concat("&report=emas213_zcha.rdf");
	redstr = redstr.concat("&P_selectedyear=");
	redstr = redstr.concat(selYear);
	redstr = redstr.concat(selMonth);
		
	redstr = redstr.concat("&destype=cache");
	if(selDisplay.equals("CSV"))
		redstr = redstr.concat("&desformat=delimiteddata");
	else{
		redstr = redstr.concat("&desformat=");
		redstr = redstr.concat(selDisplay);
	}
	response.sendRedirect(redstr);
	
		
	//response.sendRedirect(REPORTweb + "?report=emas213_zcha.rdf&userid=dbo/dbo@tt0103&desformat=" + selDisplay + "&P_selectedyear="+ selYear + "&destype=cache");

	//out.println("http://10.66.19.12:8888/reports/rwservlet?report=emas213_zcha.rdf&userid=dbo/dbo@tt0103&desformat=PDF&P_selectedyear="+ selYear + "&destype=cache");
	
%>

</body>

</html>
