<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>EMAS Status Change Report</title>
</head>
<%@ include file="webaddress.jsp"%>
<body link="#800080" alink="#800080">
<%
	String selStartDate = request.getParameter("SelStartDate");
	String selStartHour = request.getParameter("SelStartHour");
	String selEndDate = request.getParameter("SelEndDate");
	String selEndHour = request.getParameter("SelEndHour");
	String selDisplay = request.getParameter("DisplayType");

	//String dbid = DBuserid;			// "dbo/jurong@ithisdb"
	String dbid = Key1;
	String desformat = REPORTdesformat;	// "delimiteddata"
	String mimetype = REPORTmimetype;	// "application/vnd-excel"
	String redstr = "";
	
	redstr = REPORTweb;
	//redstr = redstr.concat("?report=emas29_zcha.rdf&userid=");
	//redstr = redstr.concat(dbid);
	
	redstr = redstr.concat("?");
	redstr = redstr.concat(dbid);
	redstr = redstr.concat("&report=emas29_zcha.rdf");
	redstr = redstr.concat("&time1=");
	redstr = redstr.concat(selStartDate);
	redstr = redstr.concat(" ");
	redstr = redstr.concat(selStartHour);
	redstr = redstr.concat("00");
	redstr = redstr.concat("&time2=");
	redstr = redstr.concat(selEndDate);
	redstr = redstr.concat(" ");
	redstr = redstr.concat(selEndHour);
	redstr = redstr.concat("00");
	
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
	
	//response.sendRedirect(REPORTweb + "?report=emas29_zcha.rdf&userid=dbo/jurong@ithisdb&desformat=" + selDisplay + "&time1=" + selStartDate + " " + selStartHour + "00" + "&time2=" + selEndDate + " " + selEndHour + "00" + "&destype=cache");

%>

</body>

</html>
