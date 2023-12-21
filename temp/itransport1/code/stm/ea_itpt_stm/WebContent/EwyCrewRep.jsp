<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Overall Performance of Recovery Crew (Open Expressway) </title>
</head>
<%@ include file="webaddress.jsp"%>
<body>

<%
	String selYear = request.getParameter("SelYear");
	String selMonth = request.getParameter("SelMonth");
	String selDisplay = request.getParameter("DisplayType");
	
	//String dbid = DBuserid;			// "dbo/jurong@ithisdb"
	String dbid = Key1;
	String desformat = REPORTdesformat;	// "delimiteddata"
	String mimetype = REPORTmimetype;	// "application/vnd-excel"
	String redstr = "";
	
	redstr = REPORTweb;
	//redstr = redstr.concat("?report=emas210_zcha.rdf&userid=");
	//redstr = redstr.concat(dbid);
	
	redstr = redstr.concat("?");
	redstr = redstr.concat(dbid);
	redstr = redstr.concat("&report=emas210_zcha.rdf");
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
	
	//redstr = redstr.concat("&desformat=");
	//redstr = redstr.concat(selDisplay);
				
	response.sendRedirect(redstr);

	//response.sendRedirect(REPORTweb + "rwservlet?report=emas210_zcha.rdf&userid=dbo/dbo@tt0103&desformat=" + selDisplay + "&P_selectedyear="+ selYear + "&destype=cache");
	
%>

</body>

</html>
