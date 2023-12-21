<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Towing Service Report</title>
</head>
<%@ include file="webaddress.jsp"%>
<body >

<%
	out.println("Serving report...");
	String selDate = request.getParameter("SelDate");
	String selDisplay = request.getParameter("DisplayType");
	

	//String dbid = DBuserid;			// "dbo/jurong@ithisdb"
	String dbid = Key1;
	//String dbid = "dbo/dbo@itrhis";
	String desformat = REPORTdesformat;	// "delimiteddata"
	String mimetype = REPORTmimetype;	// "application/vnd-excel"
	String redstr = "";
	
	redstr = REPORTweb;
	//redstr = redstr.concat("?report=emas22_zcha.rdf&userid=");
	
	redstr = redstr.concat("?");
	redstr = redstr.concat(dbid);
	redstr = redstr.concat("&report=emas22_zcha.rdf");
	redstr = redstr.concat("&p_selecteddate=");
	redstr = redstr.concat(selDate);
	redstr = redstr.concat("&destype=cache");
	
	if(selDisplay.equals("CSV"))
		redstr = redstr.concat("&desformat=delimiteddata");
	else{
		redstr = redstr.concat("&desformat=");
		redstr = redstr.concat(selDisplay);
	}
				
response.sendRedirect(redstr);
// //out.println(redstr);

//	response.sendRedirect(REPORTweb + "?report=emas22_zcha.rdf&userid=system/akt007@hist&desformat=" + selDisplay + "&p_selecteddate="+ selDate + "&destype=cache");
	//out.println("dbid = " + dbid);
	//out.println("Redirect string = " + redstr);
	
%>

</body>

</html>
