<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Maintainence Report</title>
</head>
<%@ include file="webaddress.jsp"%>
<body link="#800080" alink="#800080">

<%
	String selYear=request.getParameter("SelYear");
	String selMonth=request.getParameter("SelMonth");
	String selDisplay = request.getParameter("DisplayType");
	
	//String dbid = DBuserid;
	String dbid = Key1;
	String desformat = REPORTdesformat;
	String redstr = "";
	
	redstr = REPORTweb;
	//redstr = redstr.concat("?report=glide35_zcha.rdf&userid=");
	//redstr = redstr.concat(dbid);
	
	redstr = redstr.concat("?");
	redstr = redstr.concat(dbid);
	redstr = redstr.concat("&report=glide35_zcha.rdf");
	
	redstr = redstr.concat("&p_selectedmonth=");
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
	//redstr = redstr.concat(displaytype);
	//redstr = redstr.concat(desformat);
			
	response.sendRedirect(redstr);

	
	//response.sendRedirect(REPORTweb + "?report=glide35_zcha.rdf&userid=dbo/jurong@ithisdb&desformat=PDF&p_selectedmonth=" + selYear + selMonth + "&destype=cache");
%>

</body>

</html>
